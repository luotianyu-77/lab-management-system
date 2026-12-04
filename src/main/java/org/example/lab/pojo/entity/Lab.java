package org.example.lab.pojo.entity;

import lombok.Data;

/**
 * 实验室档案。
 *
 * @author 课设
 */
@Data
public class Lab {

    /** 实验室ID */
    private Integer labId;

    /** 实验室名称 */
    private String labName;

    /** 位置 */
    private String location;

    /** 额定容量（人数） */
    private Integer capacity;

    /** 配套设备说明 */
    private String equipmentDesc;

    /** 状态：1 启用 0 停用 */
    private Integer status;
}
