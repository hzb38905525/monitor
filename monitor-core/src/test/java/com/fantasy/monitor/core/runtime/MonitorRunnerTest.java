package com.fantasy.monitor.core.runtime;

import com.fantasy.monitor.core.model.AlertLevels;
import com.fantasy.monitor.core.model.CollectRequest;
import com.fantasy.monitor.core.model.Decision;
import com.fantasy.monitor.core.model.EvaluationResult;
import com.fantasy.monitor.core.model.EvaluationStatuses;
import com.fantasy.monitor.core.model.MonitorData;
import com.fantasy.monitor.core.model.MonitorTarget;
import com.fantasy.monitor.core.model.NotifyResult;
import com.fantasy.monitor.core.model.NotifyResults;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

class MonitorRunnerTest {

    @Test
    void shouldSendNotificationWhenDecisionRequiresNotify() {
        CollectRequest request = request();
        MonitorData monitorData = monitorData();
        EvaluationResult evaluationResult = evaluationResult(monitorData);
        Decision decision = notifyDecision(evaluationResult);
        NotifyResult expectedResult = NotifyResults.success(decision, "通知发送成功");

        MonitorRunner runner = new MonitorRunner(
                actualRequest -> {
                    assertSame(request, actualRequest);
                    return monitorData;
                },
                actualMonitorData -> {
                    assertSame(monitorData, actualMonitorData);
                    return evaluationResult;
                },
                actualEvaluationResult -> {
                    assertSame(evaluationResult, actualEvaluationResult);
                    return decision;
                },
                actualDecision -> {
                    assertSame(decision, actualDecision);
                    return expectedResult;
                }
        );

        NotifyResult actualResult = runner.run(request);

        assertSame(expectedResult, actualResult);
        assertTrue(actualResult.getSuccess());
        assertSame(decision, actualResult.getDecision());
    }

    @Test
    void shouldSkipNotifierWhenDecisionDoesNotRequireNotify() {
        MonitorData monitorData = monitorData();
        EvaluationResult evaluationResult = evaluationResult(monitorData);
        Decision decision = Decision.builder()
                .evaluationResult(evaluationResult)
                .shouldNotify(false)
                .reason("当前状态正常，不需要通知")
                .decideTime(LocalDateTime.now())
                .build();

        MonitorRunner runner = new MonitorRunner(
                request -> monitorData,
                actualMonitorData -> evaluationResult,
                actualEvaluationResult -> decision,
                actualDecision -> fail("不需要通知时不应该调用 Notifier")
        );

        NotifyResult result = runner.run(request());

        assertTrue(result.getSuccess());
        assertSame(decision, result.getDecision());
        assertEquals("当前决策不需要通知，跳过发送", result.getMessage());
        assertNotNull(result.getNotifyTime());
    }

    @Test
    void shouldReturnFailureWhenNotifierReturnsFailure() {
        MonitorData monitorData = monitorData();
        EvaluationResult evaluationResult = evaluationResult(monitorData);
        Decision decision = notifyDecision(evaluationResult);
        NotifyResult failureResult = NotifyResults.failure(decision, "通知发送失败");

        MonitorRunner runner = new MonitorRunner(
                request -> monitorData,
                actualMonitorData -> evaluationResult,
                actualEvaluationResult -> decision,
                actualDecision -> failureResult
        );

        NotifyResult result = runner.run(request());

        assertSame(failureResult, result);
        assertFalse(result.getSuccess());
        assertEquals("通知发送失败", result.getMessage());
    }

    @Test
    void shouldPropagateCollectorException() {
        IllegalStateException failure = new IllegalStateException("采集失败");
        MonitorRunner runner = new MonitorRunner(
                request -> {
                    throw failure;
                },
                monitorData -> fail("采集失败后不应该继续评估"),
                evaluationResult -> fail("采集失败后不应该继续决策"),
                decision -> fail("采集失败后不应该继续通知")
        );

        IllegalStateException actualFailure = assertThrows(
                IllegalStateException.class,
                () -> runner.run(request())
        );

        assertSame(failure, actualFailure);
    }

    @Test
    void shouldPropagateEvaluatorException() {
        IllegalStateException failure = new IllegalStateException("评估失败");
        MonitorRunner runner = new MonitorRunner(
                request -> monitorData(),
                monitorData -> {
                    throw failure;
                },
                evaluationResult -> fail("评估失败后不应该继续决策"),
                decision -> fail("评估失败后不应该继续通知")
        );

        IllegalStateException actualFailure = assertThrows(
                IllegalStateException.class,
                () -> runner.run(request())
        );

        assertSame(failure, actualFailure);
    }

    @Test
    void shouldPropagateDeciderException() {
        IllegalStateException failure = new IllegalStateException("决策失败");
        MonitorRunner runner = new MonitorRunner(
                request -> monitorData(),
                monitorData -> evaluationResult(monitorData),
                evaluationResult -> {
                    throw failure;
                },
                decision -> fail("决策失败后不应该继续通知")
        );

        IllegalStateException actualFailure = assertThrows(
                IllegalStateException.class,
                () -> runner.run(request())
        );

        assertSame(failure, actualFailure);
    }

    @Test
    void shouldPropagateNotifierException() {
        IllegalStateException failure = new IllegalStateException("通知异常");
        MonitorRunner runner = new MonitorRunner(
                request -> monitorData(),
                monitorData -> evaluationResult(monitorData),
                evaluationResult -> notifyDecision(evaluationResult),
                decision -> {
                    throw failure;
                }
        );

        IllegalStateException actualFailure = assertThrows(
                IllegalStateException.class,
                () -> runner.run(request())
        );

        assertSame(failure, actualFailure);
    }

    private static CollectRequest request() {
        return CollectRequest.builder()
                .target(target())
                .metricCode("CPU_USAGE")
                .build();
    }

    private static MonitorTarget target() {
        return MonitorTarget.builder()
                .targetId("prod:server-001")
                .targetName("生产服务器 001")
                .build();
    }

    private static MonitorData monitorData() {
        return MonitorData.builder()
                .target(target())
                .metricCode("CPU_USAGE")
                .value(new BigDecimal("82.5"))
                .collectTime(LocalDateTime.now())
                .build();
    }

    private static EvaluationResult evaluationResult(MonitorData monitorData) {
        return EvaluationResult.builder()
                .monitorData(monitorData)
                .status(EvaluationStatuses.ERROR)
                .message("CPU 使用率超过阈值")
                .evaluateTime(LocalDateTime.now())
                .build();
    }

    private static Decision notifyDecision(EvaluationResult evaluationResult) {
        return Decision.builder()
                .evaluationResult(evaluationResult)
                .shouldNotify(true)
                .alertLevel(AlertLevels.P2)
                .reason("当前状态为 ERROR，触发 P2 通知")
                .decideTime(LocalDateTime.now())
                .build();
    }
}
