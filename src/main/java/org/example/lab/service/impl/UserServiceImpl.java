package org.example.lab.service.impl;

import org.example.lab.service.AuditService;
import org.example.lab.service.MessageService;
import org.example.lab.service.LabService;
import org.example.lab.service.CheckinService;
import org.example.lab.service.ApplyService;
import org.example.lab.service.ApprovalService;
import org.example.lab.service.DamageService;
import org.example.lab.service.ReportService;
import org.example.lab.service.WaitlistService;

import org.example.lab.service.UserService;

import org.example.lab.common.constant.Status;
import org.example.lab.common.exception.BusinessException;
import org.example.lab.mapper.impl.UserMapper;
import org.example.lab.pojo.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 用户服务：登录、查询、信用分调整。
 *
 * @author 课设
 */
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userDao;

    @Autowired
    private AuditService auditService;

    /**
     * 账号密码登录，成功后写审计日志。
     *
     * @return 登录用户对象
     */
    public User login(String username, String password) {
        User user = userDao.findByUsername(username);
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        if (!user.getPassword().equals(password)) {
            throw new BusinessException("密码错误");
        }
        if (user.getStatus() == null || user.getStatus() == 0) {
            throw new BusinessException("账号已停用，请联系管理员");
        }
        auditService.log(user.getUserId(), Status.ACT_LOGIN, "USER", user.getUserId(), "登录系统");
        return user;
    }

    public User getById(Integer userId) {
        return userDao.findById(userId);
    }

    public List<User> listAll() {
        return userDao.findAll();
    }

    /**
     * 调整信用分（正数加分，负数扣分），最低为 0。
     */
    public void adjustCredit(Integer userId, int delta) {
        User user = getById(userId);
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        int score = Math.max(0, user.getCreditScore() + delta);
        userDao.updateCreditScore(userId, score);
    }

    /**
     * 判断用户信用分是否允许预约。
     */
    public boolean canReserve(Integer userId) {
        User user = getById(userId);
        return user != null && user.getCreditScore() >= CREDIT_LIMIT;
    }
}
