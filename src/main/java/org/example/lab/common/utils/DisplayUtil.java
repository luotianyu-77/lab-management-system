package org.example.lab.common.utils;

import org.example.lab.common.constant.Status;

/**
 * 展示辅助：状态编码转中文文案，便于控制台与界面统一显示。
 *
 * @author 课设
 */
public final class DisplayUtil {

    private DisplayUtil() {
    }

    /**
     * 申请状态中文。
     */
    public static String applyStatus(String status) {
        if (status == null) {
            return "未知";
        }
        return switch (status) {
            case Status.APPLY_PENDING -> "待审批";
            case Status.APPLY_APPROVED -> "已通过";
            case Status.APPLY_REJECTED -> "已驳回";
            case Status.APPLY_CHECKED_IN -> "已签到";
            case Status.APPLY_ABSENT -> "未赴约";
            case Status.APPLY_CANCELED -> "已撤回";
            default -> status;
        };
    }

    /**
     * 处理状态中文。
     */
    public static String handleState(String state) {
        if (state == null) {
            return "未知";
        }
        return switch (state) {
            case Status.HANDLE_PENDING -> "待处理";
            case Status.HANDLE_REPAIRING -> "维修中";
            case Status.HANDLE_RESOLVED -> "已修复";
            default -> state;
        };
    }

    /**
     * 登记类型中文。
     */
    public static String damageType(String type) {
        if (type == null) {
            return "未知";
        }
        return switch (type) {
            case Status.DAMAGE_ABNORMAL -> "使用异常";
            case Status.DAMAGE_BROKEN -> "设备损坏";
            default -> type;
        };
    }

    /**
     * 候补状态中文。
     */
    public static String waitStatus(String status) {
        if (status == null) {
            return "未知";
        }
        return switch (status) {
            case Status.WAIT_WAITING -> "等待中";
            case Status.WAIT_PROMOTED -> "已递补";
            case Status.WAIT_GIVEN_UP -> "已放弃";
            default -> status;
        };
    }
}
