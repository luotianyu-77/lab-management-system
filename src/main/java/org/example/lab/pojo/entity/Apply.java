package org.example.lab.pojo.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 实验室使用申请。
 *
 * @author 课设
 */
@Data
public class Apply {

    /** 申请ID */
    private Integer applyId;

    /** 申请人ID */
    private Integer userId;

    /** 申请实验室ID */
    private Integer labId;

    /** 申请时段ID */
    private Integer slotId;

    /** 申请时间 */
    private LocalDateTime applyDate;

    /** 申请人数 */
    private Integer attendCount;

    /** 设备需求 */
    private String equipNeed;

    /** 状态：PENDING/APPROVED/REJECTED/CHECKED_IN/ABSENT/CANCELED */
    private String status;

    /** 备注 */
    private String remark;
}
