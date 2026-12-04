package org.example.lab.pojo.entity;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * 实验室开放时段。
 *
 * @author 课设
 */
@Data
public class TimeSlot {

    /** 时段ID */
    private Integer slotId;

    /** 实验室ID */
    private Integer labId;

    /** 使用日期 */
    private LocalDate slotDate;

    /** 开始时间 */
    private LocalTime startTime;

    /** 结束时间 */
    private LocalTime endTime;

    /** 状态：OPEN 可约 / FULL 已满 / DISABLED 停用 */
    private String status;
}
