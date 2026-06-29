package com.fantasy.monitor.core.model;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 决策结果。
 *
 * 表达：
 * 一份 EvaluationResult 经过 Decider 决策后，
 * 是否需要进入通知流程，以及通知级别。
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Decision {

    /**
     * 原始评估结果。
     */
    private EvaluationResult evaluationResult;

    /**
     * 是否需要通知。
     */
    private Boolean shouldNotify;

    /**
     * 告警级别。
     *
     * 注意：
     * 这是告警级别，不是异常等级。
     *
     * 异常等级在 EvaluationResult.status 里。
     *
     * 如果 shouldNotify = false，可以为空。
     */
    private AlertLevel alertLevel;

    /**
     * 决策原因。
     *
     * 例如：
     * 当前状态为 ERROR，触发 P2 通知
     * 当前状态为 WARN，暂不通知
     * 当前状态严重程度为 3，触发 P1 通知
     */
    private String reason;

    /**
     * 决策时间。
     */
    private LocalDateTime decideTime;
}
