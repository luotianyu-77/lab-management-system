package org.example.lab.service;

import org.example.lab.pojo.entity.Apply;

import java.util.List;

/**
 * 申请服务接口：提交申请、撤回、查询。
 * <p>
 * 校验规则：身份与角色、信用分、时段/实验室可用性、同人同时段冲突、容量余量。
 * </p>
 *
 * @author 课设
 */
public interface ApplyService {

    /**
     * 提交使用申请。
     *
     * @param userId      申请人ID
     * @param labId       实验室ID
     * @param slotId      时段ID
     * @param attendCount 申请人数
     * @param equipNeed   设备需求
     * @param remark      备注
     * @return 生成的申请记录
     */
    Apply submit(Integer userId, Integer labId, Integer slotId,
                 Integer attendCount, String equipNeed, String remark);

    /**
     * 撤回待审批申请。
     */
    void cancel(Integer applyId, Integer userId);

    Apply getById(Integer applyId);

    /**
     * 我的申请列表。
     */
    List<Apply> myApplies(Integer userId);

    /**
     * 按状态查询申请（管理员用）。
     */
    List<Apply> listByStatus(String status);

    List<Apply> listAll();

    /**
     * 申请状态更新（供审批/签到等内部调用）。
     */
    void updateStatus(Integer applyId, String status);
}
