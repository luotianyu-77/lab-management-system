package org.example.lab.mapper.impl;

import org.example.lab.mapper.BaseMapper;
import org.example.lab.pojo.entity.Approval;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

/**
 * 审批记录 DAO。
 *
 * @author 课设
 */
@Repository
public class ApprovalMapper extends BaseMapper<Approval> {

    @Override
    protected String tableName() {
        return "approval";
    }

    @Override
    protected String idColumn() {
        return "approve_id";
    }

    @Override
    protected Class<Approval> beanClass() {
        return Approval.class;
    }

    /**
     * 新增审批记录。
     */
    public int insert(Approval approval) {
        String sql = "INSERT INTO approval(apply_id, approver, approve_time, result, comment) " +
                "VALUES (?, ?, NOW(), ?, ?)";
        KeyHolder holder = new GeneratedKeyHolder();
        jdbcTemplate.update(conn -> {
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, approval.getApplyId());
            ps.setInt(2, approval.getApprover());
            ps.setString(3, approval.getResult());
            ps.setString(4, approval.getComment());
            return ps;
        }, holder);
        Number key = holder.getKey();
        return key == null ? -1 : key.intValue();
    }

    /**
     * 按申请查询审批记录。
     */
    public List<Approval> findByApplyId(Integer applyId) {
        return jdbcTemplate.query(
                "SELECT * FROM approval WHERE apply_id = ? ORDER BY approve_time ASC",
                rowMapper(), applyId);
    }
}
