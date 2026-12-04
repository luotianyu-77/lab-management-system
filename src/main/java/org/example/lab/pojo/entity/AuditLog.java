package org.example.lab.pojo.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 审计日志：记录关键操作的操作人、动作、对象与详情。
 *
 * @author 课设
 */
@Data
public class AuditLog {

    /** 日志ID */
    private Integer logId;

    /** 操作人ID */
    private Integer userId;

    /** 动作：LOGIN/APPLY/CANCEL/APPROVE/CHECKIN/DAMAGE/HANDLE 等 */
    private String action;

    /** 操作对象类型 */
    private String targetType;

    /** 操作对象ID */
    private Integer targetId;

    /** 详情 */
    private String detail;

    /** 操作时间 */
    private LocalDateTime createTime;
}
