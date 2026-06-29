package com.fantasy.monitor.core.spi;

import com.fantasy.monitor.core.model.Decision;
import com.fantasy.monitor.core.model.NotifyResult;

/**
 * 通知器。
 *
 * 职责：
 * 根据决策结果，真正发送通知。
 *
 * 不负责：
 * 1. 采集数据
 * 2. 评估数据状态
 * 3. 决策是否需要通知
 */
public interface Notifier {

    /**
     * 发送通知。
     *
     * @param decision Decider 返回的决策结果
     * @return 通知发送结果
     */
    NotifyResult send(Decision decision);
}
