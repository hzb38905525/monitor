package com.fantasy.monitor.core.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 采集请求。
 *
 * 表达一次采集动作的输入：
 * 1. 采集谁：target
 * 2. 采集什么：metricCode
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CollectRequest {

    /**
     * 被监控对象。
     */
    private MonitorTarget target;

    /**
     * 指标编码。
     *
     * 例如：
     * CPU_USAGE
     * MEMORY_USAGE
     * DISK_USAGE
     * APP_ALIVE
     * PROFIT_SHARING_JOB_STATUS
     */
    private String metricCode;
}
