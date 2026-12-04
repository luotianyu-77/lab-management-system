package org.example.lab.service.rule;

import org.example.lab.pojo.entity.Lab;
import org.example.lab.pojo.entity.TimeSlot;
import org.example.lab.pojo.entity.User;
import lombok.Data;

/**
 * 申请校验上下文：在执行规则链前准备好的快照数据，供各规则读取。
 *
 * @author 课设
 */
@Data
public class ApplyContext {

    /** 申请人 */
    private User user;

    /** 申请实验室 */
    private Lab lab;

    /** 申请时段 */
    private TimeSlot slot;

    /** 申请人数 */
    private int attendCount;

    /** 该时段已占用人数 */
    private int occupied;

    /** 该用户在该时段是否已有有效申请 */
    private boolean userActiveExists;
}
