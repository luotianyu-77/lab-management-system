package org.example.lab.mapper.impl;

import org.example.lab.common.constant.Status;
import org.example.lab.mapper.BaseMapper;
import org.example.lab.pojo.entity.Apply;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

/**
 * 使用申请 DAO。
 *
 * @author 课设
 */
@Repository
public class ApplyMapper extends BaseMapper<Apply> {

    @Override
    protected String tableName() {
        return "apply";
    }

    @Override
    protected String idColumn() {
        return "apply_id";
    }

    @Override
    protected Class<Apply> beanClass() {
        return Apply.class;
    }

    /**
     * 新增申请，回填申请ID。
     */
    public int insert(Apply apply) {
        String sql = "INSERT INTO apply(user_id, lab_id, slot_id, attend_count, equip_need, status, remark) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";
        KeyHolder holder = new GeneratedKeyHolder();
        jdbcTemplate.update(conn -> {
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, apply.getUserId());
            ps.setInt(2, apply.getLabId());
            ps.setInt(3, apply.getSlotId());
            ps.setInt(4, apply.getAttendCount());
            ps.setString(5, apply.getEquipNeed());
            ps.setString(6, apply.getStatus() == null ? Status.APPLY_PENDING : apply.getStatus());
            ps.setString(7, apply.getRemark());
            return ps;
        }, holder);
        Number key = holder.getKey();
        int applyId = key == null ? -1 : key.intValue();
        apply.setApplyId(applyId);
        return applyId;
    }

    /**
     * 按申请人查询申请记录。
     */
    public List<Apply> findByUserId(Integer userId) {
        return jdbcTemplate.query(
                "SELECT * FROM apply WHERE user_id = ? ORDER BY apply_date DESC", rowMapper(), userId);
    }

    /**
     * 按状态查询（管理员审批列表用）。
     */
    public List<Apply> findByStatus(String status) {
        return jdbcTemplate.query(
                "SELECT * FROM apply WHERE status = ? ORDER BY apply_date ASC", rowMapper(), status);
    }

    /**
     * 更新申请状态。
     */
    public void updateStatus(Integer applyId, String status) {
        jdbcTemplate.update("UPDATE apply SET status = ? WHERE apply_id = ?", status, applyId);
    }

    /**
     * 统计某时段已占用人数（已通过 + 已签到），用于容量校验。
     */
    public int countOccupiedBySlot(Integer slotId) {
        Integer sum = jdbcTemplate.queryForObject(
                "SELECT COALESCE(SUM(attend_count), 0) FROM apply WHERE slot_id = ? " +
                        "AND status IN (?, ?)",
                Integer.class, slotId, Status.APPLY_APPROVED, Status.APPLY_CHECKED_IN);
        return sum == null ? 0 : sum;
    }

    /**
     * 判断同一用户在同一时段是否已有待审批/已通过的有效申请（冲突校验）。
     */
    public boolean existsActiveByUserSlot(Integer userId, Integer slotId) {
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM apply WHERE user_id = ? AND slot_id = ? AND status IN (?, ?)",
                Integer.class, userId, slotId, Status.APPLY_PENDING, Status.APPLY_APPROVED);
        return count != null && count > 0;
    }
}
