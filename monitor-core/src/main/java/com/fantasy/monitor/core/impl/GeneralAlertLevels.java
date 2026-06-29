package com.fantasy.monitor.core.impl;

import com.fantasy.monitor.core.model.AlertLevel;

/**
 * 通用告警级别常量。
 */
public final class GeneralAlertLevels {

    public static final String P0_CODE = "P0";
    public static final String P0_NAME = "紧急告警";
    public static final int P0_PRIORITY_WEIGHT = 4;

    public static final String P1_CODE = "P1";
    public static final String P1_NAME = "重要告警";
    public static final int P1_PRIORITY_WEIGHT = 3;

    public static final String P2_CODE = "P2";
    public static final String P2_NAME = "普通告警";
    public static final int P2_PRIORITY_WEIGHT = 2;

    public static final AlertLevel P0 = AlertLevel.builder()
            .code(P0_CODE)
            .name(P0_NAME)
            .priorityWeight(P0_PRIORITY_WEIGHT)
            .build();

    public static final AlertLevel P1 = AlertLevel.builder()
            .code(P1_CODE)
            .name(P1_NAME)
            .priorityWeight(P1_PRIORITY_WEIGHT)
            .build();

    public static final AlertLevel P2 = AlertLevel.builder()
            .code(P2_CODE)
            .name(P2_NAME)
            .priorityWeight(P2_PRIORITY_WEIGHT)
            .build();

    private GeneralAlertLevels() {
    }

    public static boolean isHighPriority(AlertLevel level) {
        return level != null
                && level.getPriorityWeight() != null
                && level.getPriorityWeight() >= P1_PRIORITY_WEIGHT;
    }
}
