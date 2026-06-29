package com.fantasy.monitor.core.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 评估状态。
 *
 * 不使用 enum，是为了保留扩展性。
 *
 * code：表达状态编码，方便展示和识别
 * name：表达状态名称，方便展示
 * severity：表达严重程度，方便下游 AlertDecider 理解语义
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EvaluationStatus {

    /**
     * 状态编码。
     *
     * 例如：
     * NORMAL
     * WARN
     * ERROR
     * CRITICAL
     * P1
     * P2
     */
    private String code;

    /**
     * 状态名称。
     *
     * 例如：
     * 正常
     * 警告
     * 异常
     * 严重异常
     */
    private String name;

    /**
     * 严重程度。
     *
     * 约定：
     * 0 = 正常
     * 数值越大，越严重
     */
    private Integer severity;
}
