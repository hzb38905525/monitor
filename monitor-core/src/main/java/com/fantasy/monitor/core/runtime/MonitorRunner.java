package com.fantasy.monitor.core.runtime;

import com.fantasy.monitor.core.model.CollectRequest;
import com.fantasy.monitor.core.model.Decision;
import com.fantasy.monitor.core.model.EvaluationResult;
import com.fantasy.monitor.core.model.MonitorData;
import com.fantasy.monitor.core.model.NotifyResult;
import com.fantasy.monitor.core.model.NotifyResults;
import com.fantasy.monitor.core.spi.Collector;
import com.fantasy.monitor.core.spi.Decider;
import com.fantasy.monitor.core.spi.Evaluator;
import com.fantasy.monitor.core.spi.Notifier;

/**
 * 监控执行器。
 *
 * 职责：
 * 只负责把采集、评估、决策、通知串联成一次完整执行。
 */
public class MonitorRunner {

    private final Collector collector;
    private final Evaluator evaluator;
    private final Decider decider;
    private final Notifier notifier;

    public MonitorRunner(
            Collector collector,
            Evaluator evaluator,
            Decider decider,
            Notifier notifier
    ) {
        this.collector = collector;
        this.evaluator = evaluator;
        this.decider = decider;
        this.notifier = notifier;
    }

    public NotifyResult run(CollectRequest request) {
        MonitorData monitorData = collector.collect(request);
        EvaluationResult evaluationResult = evaluator.evaluate(monitorData);
        Decision decision = decider.decide(evaluationResult);

        if (!Boolean.TRUE.equals(decision.getShouldNotify())) {
            return NotifyResults.skipped(decision, "当前决策不需要通知，跳过发送");
        }

        return notifier.send(decision);
    }
}
