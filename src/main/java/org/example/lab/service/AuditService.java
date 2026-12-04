package org.example.lab.service;

import org.example.lab.pojo.entity.AuditLog;

import java.util.List;

/**
 * 审计日志服务接口：记录并查询关键操作。
 *
 * @author 课设
 */
public interface AuditService {

    /**
     * 写入一条审计日志。
     *
     * @param userId     操作人ID
     * @param action     动作编码（见 {@link org.example.lab.common.constant.Status}）
     * @param targetType 操作对象类型
     * @param targetId   操作对象ID（可空）
     * @param detail     详情
     */
    void log(Integer userId, String action, String targetType, Integer targetId, String detail);

    /**
     * 查询全部审计日志（时间倒序由 DAO 保证，此处直接返回）。
     */
    List<AuditLog> listAll();
}
