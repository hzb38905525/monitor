package com.fantasy.monitor.core.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 告警级别。
 *
 * 告警级别不等于异常等级。
 *
 * EvaluationStatus：表示数据本身有多异常
 * AlertLevel：表示这次通知的优先级有多高
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AlertLevel {

    /**
     * 告警级别编码。
     *
     * 例如：
     * P0
     * P1
     * P2
     * P3
     */
    private String code;

    /**
     * 告警级别名称。
     *
     * 例如：
     * 紧急告警
     * 重要告警
     * 普通告警
     * 低优先级告警
     */
    private String name;

    /**
     * 通知优先级权重。
     *
     * 约定：
     * 数值越大，通知优先级越高。
     */
    private Integer priorityWeight;
}
