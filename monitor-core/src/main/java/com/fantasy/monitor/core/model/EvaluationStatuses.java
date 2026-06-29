package com.fantasy.monitor.core.model;

import java.util.Objects;

/**
 * 评估状态常量。
 *
 * 这里只提供默认状态，
 * 后续如果业务需要 P0、P1、P2 等状态，可以新增状态对象，
 * 不需要修改 Evaluator 接口。
 */
public final class EvaluationStatuses {

    public static final EvaluationStatus NORMAL = EvaluationStatus.builder()
            .code("NORMAL")
            .name("正常")
            .severity(0)
            .build();

    public static final EvaluationStatus WARN = EvaluationStatus.builder()
            .code("WARN")
            .name("警告")
            .severity(1)
            .build();

    public static final EvaluationStatus ERROR = EvaluationStatus.builder()
            .code("ERROR")
            .name("异常")
            .severity(2)
            .build();

    public static final EvaluationStatus CRITICAL = EvaluationStatus.builder()
            .code("CRITICAL")
            .name("严重异常")
            .severity(3)
            .build();

    public static final EvaluationStatus UNKNOWN = EvaluationStatus.builder()
            .code("UNKNOWN")
            .name("未知")
            .severity(-1)
            .build();

    private EvaluationStatuses() {
    }

    public static boolean isNormal(EvaluationStatus status) {
        return status != null && Objects.equals(status.getSeverity(), 0);
    }

    public static boolean isAbnormal(EvaluationStatus status) {
        return status != null
                && status.getSeverity() != null
                && status.getSeverity() > 0;
    }

    public static boolean isUnknown(EvaluationStatus status) {
        return status != null && Objects.equals(status.getSeverity(), -1);
    }
}
