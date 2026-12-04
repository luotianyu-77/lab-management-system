package org.example.lab.service.impl;

import org.example.lab.service.UserService;
import org.example.lab.service.MessageService;
import org.example.lab.service.LabService;
import org.example.lab.service.CheckinService;
import org.example.lab.service.ApplyService;
import org.example.lab.service.ApprovalService;
import org.example.lab.service.DamageService;
import org.example.lab.service.ReportService;
import org.example.lab.service.WaitlistService;

import org.example.lab.service.AuditService;

import org.example.lab.mapper.impl.AuditLogMapper;
import org.example.lab.pojo.entity.AuditLog;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 审计日志服务：记录并查询关键操作。
 *
 * @author 课设
 */
@Service
public class AuditServiceImpl implements AuditService {

    @Autowired
    private AuditLogMapper auditLogDao;

    /**
     * 写入一条审计日志。
     *
     * @param userId     操作人ID
     * @param action     动作编码（见 {@link org.example.lab.common.constant.Status}）
     * @param targetType 操作对象类型
     * @param targetId   操作对象ID（可空）
     * @param detail     详情
     */
    public void log(Integer userId, String action, String targetType, Integer targetId, String detail) {
        AuditLog auditLog = new AuditLog();
        auditLog.setUserId(userId);
        auditLog.setAction(action);
        auditLog.setTargetType(targetType);
        auditLog.setTargetId(targetId);
        auditLog.setDetail(detail);
        auditLogDao.insert(auditLog);
    }

    /**
     * 查询全部审计日志（时间倒序由 DAO 保证，此处直接返回）。
     */
    public List<AuditLog> listAll() {
        return auditLogDao.findAll();
    }
}
