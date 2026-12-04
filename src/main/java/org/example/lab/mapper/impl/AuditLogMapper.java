package org.example.lab.mapper.impl;

import org.example.lab.mapper.BaseMapper;
import org.example.lab.pojo.entity.AuditLog;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;

/**
 * 审计日志 DAO。
 *
 * @author 课设
 */
@Repository
public class AuditLogMapper extends BaseMapper<AuditLog> {

    @Override
    protected String tableName() {
        return "audit_log";
    }

    @Override
    protected String idColumn() {
        return "log_id";
    }

    @Override
    protected Class<AuditLog> beanClass() {
        return AuditLog.class;
    }

    /**
     * 写入一条审计日志。
     */
    public int insert(AuditLog log) {
        String sql = "INSERT INTO audit_log(user_id, action, target_type, target_id, detail) VALUES (?, ?, ?, ?, ?)";
        KeyHolder holder = new GeneratedKeyHolder();
        jdbcTemplate.update(conn -> {
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, log.getUserId());
            ps.setString(2, log.getAction());
            ps.setString(3, log.getTargetType());
            if (log.getTargetId() == null) {
                ps.setNull(4, java.sql.Types.INTEGER);
            } else {
                ps.setInt(4, log.getTargetId());
            }
            ps.setString(5, log.getDetail());
            return ps;
        }, holder);
        Number key = holder.getKey();
        return key == null ? -1 : key.intValue();
    }
}
