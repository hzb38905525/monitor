package com.fantasy.monitor.core.impl;

import com.fantasy.monitor.core.model.AlertLevel;
import com.fantasy.monitor.core.model.Decision;
import com.fantasy.monitor.core.model.EvaluationResult;
import com.fantasy.monitor.core.model.EvaluationStatus;
import com.fantasy.monitor.core.spi.Decider;

/**
 * 基于评估状态 severity 的简单默认决策器。
 *
 * severity = 0 时不通知。
 * severity = 1 时触发 P3 告警。
 * severity = 2 时触发 P2 告警。
 * severity = 3 时触发 P1 告警。
 * severity >= 4 时触发 P0 告警。
 *
 * 不处理连续异常、时间窗口、静默、恢复通知等复杂策略。
 */
public class SimpleDecider implements Decider {

    @Override
    public Decision decide(EvaluationResult evaluationResult) {
        EvaluationStatus status = evaluationResult.getStatus();
        Integer severity = status.getSeverity();

        if (NumberEvaluationStatuses.isNormal(status)) {
            return Decision.skipped(evaluationResult, "当前评估状态不需要通知");
        }

        return Decision.abnormalNotify(
                evaluationResult,
                alertLevel(severity),
                "当前评估状态为异常，触发告警"
        );
    }

    private AlertLevel alertLevel(int severity) {
        if (severity >= NumberEvaluationStatuses.ERROR_SEVERITY) {
            return GeneralAlertLevels.P0;
        }
        if (severity >= NumberEvaluationStatuses.WARN_SEVERITY) {
            return GeneralAlertLevels.P1;
        }
        return GeneralAlertLevels.P2;
    }
}
