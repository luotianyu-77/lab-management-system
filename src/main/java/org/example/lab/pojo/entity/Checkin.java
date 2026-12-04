package org.example.lab.pojo.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 签到记录。
 *
 * @author 课设
 */
@Data
public class Checkin {

    /** 签到ID */
    private Integer checkinId;

    /** 申请ID */
    private Integer applyId;

    /** 签到时间 */
    private LocalDateTime checkinTime;

    /** 状态：CHECKED_IN 已签到 / ABSENT 未赴约 */
    private String state;
}
