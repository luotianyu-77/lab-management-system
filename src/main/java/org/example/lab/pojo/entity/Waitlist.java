package org.example.lab.pojo.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 候补排队记录：时段约满后排队，有名额时按序号递补。
 *
 * @author 课设
 */
@Data
public class Waitlist {

    /** 候补ID */
    private Integer waitId;

    /** 候补人ID */
    private Integer userId;

    /** 实验室ID */
    private Integer labId;

    /** 时段ID */
    private Integer slotId;

    /** 申请人数 */
    private Integer attendCount;

    /** 设备需求 */
    private String equipNeed;

    /** 排队序号 */
    private Integer queueNo;

    /** 状态：WAITING 等待中 / PROMOTED 已递补 / GIVEN_UP 已放弃 */
    private String status;

    /** 提交时间 */
    private LocalDateTime createTime;
}
