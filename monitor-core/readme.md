# monitor-core

`monitor-core` 是监控框架的核心模块，只表达一次监控执行的基础模型、扩展点和主流程。

它不依赖 Spring，也不负责定时调度、批量执行、配置绑定、重试、持久化或外部通知客户端的具体实现。

## 核心流程

一次监控执行由 `MonitorRunner` 串联完成：

```text
CollectRequest
    -> Collector.collect
    -> Evaluator.evaluate
    -> Decider.decide
    -> Notifier.send
    -> NotifyResult
```

各阶段职责如下：

- `Collector`：采集原始监控数据，返回 `MonitorData`。
- `Evaluator`：评估原始数据状态，返回 `EvaluationResult`。
- `Decider`：根据评估结果决策是否通知，返回 `Decision`。
- `Notifier`：根据决策结果发送通知，返回 `NotifyResult`。
- `MonitorRunner`：只负责按顺序串联以上阶段，不承载具体业务规则。

## 职责边界

`monitor-core` 只提供核心抽象和稳定主流程。

它应该负责：

- 定义监控目标、采集请求、采集数据、评估结果、决策结果、通知结果等核心模型。
- 定义采集、评估、决策、通知四类扩展点。
- 提供一次监控执行的主流程编排。
- 提供少量稳定、通用的默认能力。

它不应该负责：

- 定时任务、批量调度、线程池和执行计划。
- Spring Boot 自动装配和配置属性绑定。
- 数据库表结构、执行历史持久化和查询。
- 具体监控指标的采集规则。
- 具体业务指标的评估规则。
- 飞书、短信、邮件等外部通知客户端实现。
- 全局异常处理、告警降级和运维侧重试策略。

这些能力应该放在 starter、autoconfigure、业务接入层或独立适配模块中。

## 不可空约定

核心链路默认采用不可空契约。

调用方应保证：

- `MonitorRunner.run` 的 `CollectRequest` 不为空。
- `CollectRequest.target` 和 `CollectRequest.metricCode` 不为空。
- `Collector.collect` 返回的 `MonitorData` 不为空。
- `Evaluator.evaluate` 返回的 `EvaluationResult` 不为空。
- `Decider.decide` 返回的 `Decision` 不为空。
- `Notifier.send` 返回的 `NotifyResult` 不为空。

各阶段实现不需要为明显违反契约的空值做层层兜底。

如果调用方传入空值，或扩展点返回空值，属于调用契约被破坏。实现可以直接失败，不应通过空返回、默认值、静默跳过或只打印日志来掩盖问题。

## 失败语义

监控执行失败时应明确失败，不吞异常。

推荐语义如下：

- `Collector` 采集失败时抛出异常。
- `Evaluator` 评估失败时抛出异常。
- `Decider` 决策失败时抛出异常。
- `Notifier` 调用外部通知失败时，可以返回 `NotifyResult.failure(...)`，因为这是通知动作自身的业务结果。
- 非预期异常应继续向外抛出，由执行入口统一捕获。

`MonitorRunner` 不负责把所有异常转换成 `NotifyResult`。

原因是采集、评估或决策阶段失败时，可能还没有形成 `Decision`，此时强行返回 `NotifyResult` 会混淆“监控执行失败”和“通知发送失败”两个不同语义。

后续如果需要表达完整运行结果，可以新增独立的运行结果模型，例如 `MonitorRunResult`，而不是把所有失败都塞进 `NotifyResult`。

## 统一异常处理位置

统一异常处理应该放在执行边界，而不是散落在每个核心方法中。

适合捕获异常的位置包括：

- Spring 定时任务入口。
- 批量监控执行器。
- HTTP 或 RPC 调用入口。
- starter 自动装配出的外层执行服务。
- 业务系统自己的调度编排层。

这些边界可以负责：

- 记录完整异常日志。
- 标记本次监控执行失败。
- 决定是否继续执行下一项监控任务。
- 决定是否触发重试、降级或运维告警。

## 跳过通知

当 `Decider` 返回 `DecisionType.SKIP` 时，`MonitorRunner` 不调用 `Notifier`，而是返回跳过通知的 `NotifyResult`。

跳过通知表示本次监控链路正常完成，只是当前状态不需要发送通知。

## 决策类型

`Decision` 使用 `DecisionType` 表达一次评估后的处理结论：

- `ABNORMAL_NOTIFY`：需要发送异常通知，可以携带告警级别。
- `RECOVERY_NOTIFY`：需要发送恢复正常通知。
- `SKIP`：不需要发送通知。

## 默认决策器

`SimpleDecider` 是 `monitor-core` 提供的内置默认 `Decider`。

它基于 `EvaluationStatus.severity` 决定是否通知和告警级别：

- `severity = 0`：不通知。
- `severity = 1`：通知，告警级别为 `P3`。
- `severity = 2`：通知，告警级别为 `P2`。
- `severity >= 3`：通知，告警级别为 `P1`。

`NumberEvaluationStatuses` 提供了一组遵循该 severity 约定的内置评估状态，业务 evaluator 可以直接复用，也可以按相同约定返回自己的 `EvaluationStatus`。

## 后续演进

建议按以下顺序推进：

1. 为 `MonitorRunner` 补充契约测试，固定正常通知、跳过通知、异常传播等行为。
2. 在 Spring Boot autoconfigure 模块中组装默认 `MonitorRunner`。
3. 提供一个最小示例，验证 starter 的接入体验。



Collector   → 采集者
Evaluator   → 评估者
Decider → 决策者
Notifier    → 发送者
