package org.example.lab.service;

import org.example.lab.pojo.entity.Apply;

/**
 * 签到服务接口：到场签到加分；逾期未签到由后台线程标记未赴约并扣分。
 *
 * @author 课设
 */
public interface CheckinService {

    /**
     * 到场签到。
     */
    void checkin(Integer applyId, Integer userId);

    /**
     * 标记申请为未赴约（后台逾期扫描调用），扣减信用分。
     */
    void markAbsent(Apply apply);
}
