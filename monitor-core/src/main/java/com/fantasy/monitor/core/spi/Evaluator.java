package com.fantasy.monitor.core.spi;

import com.fantasy.monitor.core.model.EvaluationResult;
import com.fantasy.monitor.core.model.MonitorData;

/**
 * 监控数据评估器。
 *
 * 职责：
 * 根据采集到的监控数据，评估当前数据状态。
 *
 * 不负责：
 * 1. 采集数据
 * 2. 决策是否告警
 * 3. 发送告警
 * 4. 规定具体评估规则从哪里来
 */
public interface Evaluator {

    /**
     * 评估监控数据状态。
     *
     * @param monitorData Collector 返回的监控数据
     * @return 评估结果
     */
    EvaluationResult evaluate(MonitorData monitorData);
}
