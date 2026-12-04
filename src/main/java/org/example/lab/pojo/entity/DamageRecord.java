package org.example.lab.pojo.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 使用异常 / 设备损坏登记。
 *
 * @author 课设
 */
@Data
public class DamageRecord {

    /** 登记ID */
    private Integer damageId;

    /** 关联申请ID */
    private Integer applyId;

    /** 登记人ID */
    private Integer reporter;

    /** 类型：ABNORMAL 使用异常 / DAMAGE 设备损坏 */
    private String type;

    /** 情况描述 */
    private String description;

    /** 登记时间 */
    private LocalDateTime reportTime;

    /** 处理状态：PENDING 待处理 / REPAIRING 维修中 / RESOLVED 已修复 */
    private String handleState;
}
