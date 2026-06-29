package com.fantasy.monitor.core.spi;

import com.fantasy.monitor.core.model.Decision;
import com.fantasy.monitor.core.model.EvaluationResult;

/**
 * 决策器。
 *
 * 职责：
 * 根据评估结果，决策是否需要进入通知流程。
 *
 * 不负责：
 * 1. 采集数据
 * 2. 评估数据状态
 * 3. 组织通知内容
 * 4. 发送通知
 */
public interface Decider {

    /**
     * 根据评估结果，决策是否需要通知，以及通知级别。
     *
     * @param evaluationResult Evaluator 返回的评估结果
     * @return 决策结果
     */
    Decision decide(EvaluationResult evaluationResult);
}
