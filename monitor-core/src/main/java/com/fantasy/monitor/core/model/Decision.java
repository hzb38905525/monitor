package com.fantasy.monitor.core.model;

import java.time.LocalDateTime;
import lombok.Getter;

/**
 * 决策结果。
 *
 * 表达：
 * 一份 EvaluationResult 经过 Decider 决策后，
 * 得到的通知处理结论。
 */
@Getter
public class Decision {

    /**
     * 原始评估结果。
     */
    private final EvaluationResult evaluationResult;

    /**
     * 决策类型。
     *
     * 目前包括：
     * 1. 需要异常通知
     * 2. 需要恢复正常通知
     * 3. 不需要通知
     */
    private final DecisionType type;

    /**
     * 告警级别。
     *
     * 注意：
     * 这是告警级别，不是异常等级。
     *
     * 异常等级在 EvaluationResult.status 里。
     *
     * 异常通知时有值。
     * 恢复正常通知和不需要通知时可以为空。
     */
    private final AlertLevel alertLevel;

    /**
     * 决策原因。
     *
     * 例如：
     * 当前状态为 ERROR，触发 P2 通知
     * 当前状态为 WARN，暂不通知
     * 当前状态严重程度为 3，触发 P1 通知
     */
    private final String reason;

    /**
     * 决策时间。
     */
    private final LocalDateTime decideTime;

    private Decision(
            EvaluationResult evaluationResult,
            DecisionType type,
            AlertLevel alertLevel,
            String reason,
            LocalDateTime decideTime
    ) {
        this.evaluationResult = evaluationResult;
        this.type = type;
        this.alertLevel = alertLevel;
        this.reason = reason;
        this.decideTime = decideTime;
    }

    public static Decision abnormalNotify(
            EvaluationResult evaluationResult,
            AlertLevel alertLevel,
            String reason
    ) {
        if (alertLevel == null) {
            throw new IllegalArgumentException("异常通知告警级别不能为空");
        }

        return new Decision(
                evaluationResult,
                DecisionType.ABNORMAL_NOTIFY,
                alertLevel,
                reason,
                LocalDateTime.now()
        );
    }

    public static Decision recoveryNotify(EvaluationResult evaluationResult, String reason) {
        return new Decision(
                evaluationResult,
                DecisionType.RECOVERY_NOTIFY,
                null,
                reason,
                LocalDateTime.now()
        );
    }

    public static Decision skipped(EvaluationResult evaluationResult, String reason) {
        return new Decision(
                evaluationResult,
                DecisionType.SKIP,
                null,
                reason,
                LocalDateTime.now()
        );
    }

    public Boolean getShouldNotify() {
        return type.shouldNotify();
    }
}
