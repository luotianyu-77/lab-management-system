package org.example.lab.pojo.entity;

import lombok.Data;

/**
 * 设备台账。
 *
 * @author 课设
 */
@Data
public class Equipment {

    /** 设备ID */
    private Integer equipId;

    /** 所属实验室ID */
    private Integer labId;

    /** 设备名称 */
    private String equipName;

    /** 总台数 */
    private Integer totalCount;

    /** 可用台数 */
    private Integer usableCount;

    /** 状态：1 在用 0 报废 */
    private Integer status;
}
