package com.fantasy.monitor.core.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 被监控对象。
 *
 * 只表达“监控谁”。
 *
 * 不表达：
 * 1. 采集什么
 * 2. 怎么采集
 * 3. 怎么判断
 * 4. 是否告警
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MonitorTarget {

    /**
     * 被监控对象唯一标识。
     *
     * 要求在监控系统内全局唯一。
     *
     * 例如：
     * prod:server-001
     * prod:order-service
     * prod:profit-sharing-job
     */
    private String targetId;

    /**
     * 被监控对象展示名称。
     *
     * 只用于展示、日志、结果描述。
     * 不参与采集逻辑判断。
     */
    private String targetName;
}
