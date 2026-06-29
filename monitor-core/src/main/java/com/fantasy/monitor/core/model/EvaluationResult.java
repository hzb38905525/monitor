package com.fantasy.monitor.core.model;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 监控数据评估结果。
 *
 * 表达：
 * 一份 MonitorData 经过 Evaluator 评估后，得到的当前状态。
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EvaluationResult {

    /**
     * 原始监控数据。
     */
    private MonitorData monitorData;

    /**
     * 评估状态。
     *
     * 例如：
     * NORMAL
     * WARN
     * ERROR
     * CRITICAL
     */
    private EvaluationStatus status;

    /**
     * 评估说明。
     *
     * 例如：
     * CPU 使用率 85，超过 80，评估为 ERROR
     */
    private String message;

    /**
     * 评估时间。
     */
    private LocalDateTime evaluateTime;
}
