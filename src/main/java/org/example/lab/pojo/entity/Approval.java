package org.example.lab.pojo.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 审批记录。
 *
 * @author 课设
 */
@Data
public class Approval {

    /** 审批ID */
    private Integer approveId;

    /** 申请ID */
    private Integer applyId;

    /** 审批人ID */
    private Integer approver;

    /** 审批时间 */
    private LocalDateTime approveTime;

    /** 结果：APPROVE 通过 / REJECT 驳回 */
    private String result;

    /** 审批意见（驳回必填原因） */
    private String comment;
}
