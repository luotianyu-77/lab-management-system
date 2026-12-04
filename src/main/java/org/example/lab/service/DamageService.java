package org.example.lab.service;

import org.example.lab.pojo.entity.DamageRecord;

import java.util.List;

/**
 * 异常 / 损坏登记服务接口：登记上报与维修状态闭环。
 *
 * @author 课设
 */
public interface DamageService {

    /**
     * 登记使用异常或设备损坏。
     *
     * @param applyId     关联申请ID
     * @param reporterId  登记人ID
     * @param type        ABNORMAL 使用异常 / DAMAGE 设备损坏
     * @param description 情况描述
     */
    void report(Integer applyId, Integer reporterId, String type, String description);

    /**
     * 推进处理状态：PENDING → REPAIRING → RESOLVED。
     */
    void handle(Integer damageId, String nextState, Integer adminId);

    List<DamageRecord> listAll();

    List<DamageRecord> listByState(String handleState);
}
