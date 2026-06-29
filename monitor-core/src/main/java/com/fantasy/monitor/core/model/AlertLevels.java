package com.fantasy.monitor.core.model;

import java.util.Objects;

/**
 * 默认告警级别常量。
 */
public final class AlertLevels {

    public static final AlertLevel P0 = AlertLevel.builder()
            .code("P0")
            .name("紧急告警")
            .severity(4)
            .build();

    public static final AlertLevel P1 = AlertLevel.builder()
            .code("P1")
            .name("重要告警")
            .severity(3)
            .build();

    public static final AlertLevel P2 = AlertLevel.builder()
            .code("P2")
            .name("普通告警")
            .severity(2)
            .build();

    public static final AlertLevel P3 = AlertLevel.builder()
            .code("P3")
            .name("低优先级告警")
            .severity(1)
            .build();

    private AlertLevels() {
    }

    public static boolean isHighPriority(AlertLevel level) {
        return level != null
                && level.getSeverity() != null
                && level.getSeverity() >= 3;
    }

    public static boolean isSameLevel(AlertLevel a, AlertLevel b) {
        if (a == null || b == null) {
            return false;
        }
        return Objects.equals(a.getCode(), b.getCode());
    }
}
