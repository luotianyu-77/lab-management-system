package org.example.lab.service;

import org.example.lab.pojo.entity.Approval;

import java.util.List;

/**
 * 审批服务接口：通过 / 驳回，留痕并通知申请人；驳回释放名额后触发候补递补。
 *
 * @author 课设
 */
public interface ApprovalService {

    /**
     * 审批申请。
     *
     * @param applyId  申请ID
     * @param adminId  审批人ID（管理员）
     * @param result   APPROVE 通过 / REJECT 驳回
     * @param comment  审批意见（驳回必填原因）
     */
    void approve(Integer applyId, Integer adminId, String result, String comment);

    /**
     * 查询某申请的审批记录。
     */
    List<Approval> listByApply(Integer applyId);
}
