package com.fantasy.monitor.core.model;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 通知发送结果。
 *
 * 表达：
 * 一次通知发送动作的执行结果。
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotifyResult {

    /**
     * 原始决策结果。
     */
    private Decision decision;

    /**
     * 是否发送成功。
     */
    private Boolean success;

    /**
     * 结果说明。
     *
     * 例如：
     * 通知发送成功
     * 当前决策不需要通知，跳过发送
     * 飞书接口调用失败
     */
    private String message;

    /**
     * 通知发送时间。
     */
    private LocalDateTime notifyTime;
}
