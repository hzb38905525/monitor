package com.fantasy.monitor.core.model;

import java.time.LocalDateTime;

/**
 * 通知结果工具类。
 */
public final class NotifyResults {

    private NotifyResults() {
    }

    public static NotifyResult success(Decision decision, String message) {
        return NotifyResult.builder()
                .decision(decision)
                .success(true)
                .message(message)
                .notifyTime(LocalDateTime.now())
                .build();
    }

    public static NotifyResult failure(Decision decision, String message) {
        return NotifyResult.builder()
                .decision(decision)
                .success(false)
                .message(message)
                .notifyTime(LocalDateTime.now())
                .build();
    }

    public static NotifyResult skipped(Decision decision, String message) {
        return NotifyResult.builder()
                .decision(decision)
                .success(true)
                .message(message)
                .notifyTime(LocalDateTime.now())
                .build();
    }
}
