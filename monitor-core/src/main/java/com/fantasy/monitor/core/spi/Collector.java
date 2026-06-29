package com.fantasy.monitor.core.spi;

import com.fantasy.monitor.core.model.CollectRequest;
import com.fantasy.monitor.core.model.MonitorData;

/**
 * 监控数据采集器。
 *
 * 职责：
 * 只负责采集监控原始数据。
 *
 * 不负责：
 * 1. 判断数据状态
 * 2. 决策是否告警
 * 3. 发送告警
 * 4. 决定自己是否支持某类采集
 */
public interface Collector {

    /**
     * 采集监控数据。
     *
     * @param request 采集请求，描述“采集谁的什么数据”
     * @return 采集到的监控数据
     */
    MonitorData collect(CollectRequest request);
}
