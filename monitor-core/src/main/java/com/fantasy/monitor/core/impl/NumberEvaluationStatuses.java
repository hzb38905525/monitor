package com.fantasy.monitor.core.impl;

import com.fantasy.monitor.core.model.EvaluationStatus;
import java.util.Objects;

/**
 * 数值型评估状态常量。
 *
 * 这里提供一组使用 severity 表达严重程度的内置状态，
 * 不表示系统内全部评估状态。
 *
 * 业务可以按自己的评估语义定义新的 EvaluationStatus，
 * 不需要修改 Evaluator 接口。
 */
    public final class NumberEvaluationStatuses {

    public static final String NORMAL_CODE = "0";
    public static final String NORMAL_NAME = "正常";
    public static final int NORMAL_SEVERITY = 0;

    public static final String MINOR_CODE = "1";
    public static final String MINOR_NAME = "轻微";
    public static final int MINOR_SEVERITY = 1;

    public static final String WARN_CODE = "2";
    public static final String WARN_NAME = "警告";
    public static final int WARN_SEVERITY = 2;

    public static final String ERROR_CODE = "3";
    public static final String ERROR_NAME = "严重";
    public static final int ERROR_SEVERITY = 3;

    public static final EvaluationStatus NORMAL = EvaluationStatus.builder()
            .code(NORMAL_CODE)
            .name(NORMAL_NAME)
            .severity(NORMAL_SEVERITY)
            .build();

    public static final EvaluationStatus MINOR = EvaluationStatus.builder()
            .code(MINOR_CODE)
            .name(MINOR_NAME)
            .severity(MINOR_SEVERITY)
            .build();

    public static final EvaluationStatus WARN = EvaluationStatus.builder()
            .code(WARN_CODE)
            .name(WARN_NAME)
            .severity(WARN_SEVERITY)
            .build();

    public static final EvaluationStatus ERROR = EvaluationStatus.builder()
            .code(ERROR_CODE)
            .name(ERROR_NAME)
            .severity(ERROR_SEVERITY)
            .build();

    private NumberEvaluationStatuses() {
    }

    public static boolean isNormal(EvaluationStatus status) {
        return status != null && Objects.equals(status.getSeverity(), NORMAL_SEVERITY);
    }
}
