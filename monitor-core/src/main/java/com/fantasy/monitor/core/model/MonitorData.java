package com.fantasy.monitor.core.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 监控采集数据。
 *
 * 表达一次采集动作的输出。
 *
 * 注意：
 * MonitorData 只是原始采集数据，
 * 不表示正常、异常、告警。
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MonitorData {

    /**
     * 被监控对象。
     */
    private MonitorTarget target;

    /**
     * 指标编码。
     *
     * 用来说明 value 对应的指标含义。
     */
    private String metricCode;

    /**
     * 指标值。
     *
     * 统一使用数值表达。
     *
     * 示例：
     * CPU 使用率：82.5
     * 内存使用率：68.3
     * 应用存活：1 正常，0 异常
     * 任务状态：1 成功，0 失败
     * 任务延迟分钟数：35
     */
    private BigDecimal value;

    /**
     * 采集时间。
     */
    private LocalDateTime collectTime;
}
