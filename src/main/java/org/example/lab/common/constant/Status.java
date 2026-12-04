package org.example.lab.common.constant;

/**
 * 系统状态常量集中定义。
 * 数据库中以英文编码存储，Java 层引用本类常量，避免散落的字符串字面量。
 *
 * @author 课设
 */
public final class Status {

    private Status() {
    }

    /** 角色 */
    public static final String ROLE_STUDENT = "STUDENT";
    public static final String ROLE_ADMIN = "ADMIN";

    /** 申请状态 */
    public static final String APPLY_PENDING = "PENDING";      // 待审批
    public static final String APPLY_APPROVED = "APPROVED";      // 已通过
    public static final String APPLY_REJECTED = "REJECTED";     // 已驳回
    public static final String APPLY_CHECKED_IN = "CHECKED_IN";   // 已签到
    public static final String APPLY_ABSENT = "ABSENT";         // 未赴约
    public static final String APPLY_CANCELED = "CANCELED";     // 已撤回

    /** 审批结果 */
    public static final String APPROVE_PASS = "APPROVE";
    public static final String APPROVE_REJECT = "REJECT";

    /** 签到状态 */
    public static final String CHECKIN_DONE = "CHECKED_IN";
    public static final String CHECKIN_ABSENT = "ABSENT";

    /** 登记类型 */
    public static final String DAMAGE_ABNORMAL = "ABNORMAL";     // 使用异常
    public static final String DAMAGE_BROKEN = "DAMAGE";         // 设备损坏

    /** 处理状态 */
    public static final String HANDLE_PENDING = "PENDING";
    public static final String HANDLE_REPAIRING = "REPAIRING";
    public static final String HANDLE_RESOLVED = "RESOLVED";

    /** 时段状态 */
    public static final String SLOT_OPEN = "OPEN";
    public static final String SLOT_FULL = "FULL";
    public static final String SLOT_DISABLED = "DISABLED";

    /** 候补状态 */
    public static final String WAIT_WAITING = "WAITING";
    public static final String WAIT_PROMOTED = "PROMOTED";
    public static final String WAIT_GIVEN_UP = "GIVEN_UP";

    /** 消息类型 */
    public static final String MSG_APPROVAL = "APPROVAL";
    public static final String MSG_CHECKIN = "CHECKIN";
    public static final String MSG_WAITLIST = "WAITLIST";
    public static final String MSG_DAMAGE = "DAMAGE";

    /** 审计动作 */
    public static final String ACT_LOGIN = "LOGIN";
    public static final String ACT_APPLY = "APPLY";
    public static final String ACT_CANCEL = "CANCEL";
    public static final String ACT_APPROVE = "APPROVE";
    public static final String ACT_CHECKIN = "CHECKIN";
    public static final String ACT_DAMAGE = "DAMAGE";
    public static final String ACT_HANDLE = "HANDLE";
    public static final String ACT_WAITLIST = "WAITLIST";
}
