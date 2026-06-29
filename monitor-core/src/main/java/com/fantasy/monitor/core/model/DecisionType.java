package com.fantasy.monitor.core.model;

/**
 * 决策类型。
 *
 * 表达一次评估结果进入通知流程前的业务处理结论。
 */
public enum DecisionType {

    /**
     * 需要发送异常通知。
     */
    ABNORMAL_NOTIFY(true),

    /**
     * 需要发送恢复正常通知。
     */
    RECOVERY_NOTIFY(true),

    /**
     * 不需要发送通知。
     */
    SKIP(false);

    private final boolean shouldNotify;

    DecisionType(boolean shouldNotify) {
        this.shouldNotify = shouldNotify;
    }

    public boolean shouldNotify() {
        return shouldNotify;
    }
}
