package org.example.lab.service;

import org.example.lab.pojo.entity.User;

import java.util.List;

/**
 * 用户服务接口：登录、查询、信用分调整。
 *
 * @author 课设
 */
public interface UserService {

    /** 信用分低于该阈值禁止提交新申请 */
    int CREDIT_LIMIT = 60;

    /**
     * 账号密码登录，成功后写审计日志。
     *
     * @return 登录用户对象
     */
    User login(String username, String password);

    User getById(Integer userId);

    List<User> listAll();

    /**
     * 调整信用分（正数加分，负数扣分），最低为 0。
     */
    void adjustCredit(Integer userId, int delta);

    /**
     * 判断用户信用分是否允许预约。
     */
    boolean canReserve(Integer userId);
}
