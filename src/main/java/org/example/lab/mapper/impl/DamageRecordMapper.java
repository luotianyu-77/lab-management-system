package org.example.lab.mapper.impl;

import org.example.lab.mapper.BaseMapper;
import org.example.lab.pojo.entity.DamageRecord;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

/**
 * 异常 / 损坏登记 DAO。
 *
 * @author 课设
 */
@Repository
public class DamageRecordMapper extends BaseMapper<DamageRecord> {

    @Override
    protected String tableName() {
        return "damage_record";
    }

    @Override
    protected String idColumn() {
        return "damage_id";
    }

    @Override
    protected Class<DamageRecord> beanClass() {
        return DamageRecord.class;
    }

    /**
     * 新增登记记录。
     */
    public int insert(DamageRecord record) {
        String sql = "INSERT INTO damage_record(apply_id, reporter, type, description, handle_state) " +
                "VALUES (?, ?, ?, ?, ?)";
        KeyHolder holder = new GeneratedKeyHolder();
        jdbcTemplate.update(conn -> {
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, record.getApplyId());
            ps.setInt(2, record.getReporter());
            ps.setString(3, record.getType());
            ps.setString(4, record.getDescription());
            ps.setString(5, record.getHandleState() == null ? "PENDING" : record.getHandleState());
            return ps;
        }, holder);
        Number key = holder.getKey();
        return key == null ? -1 : key.intValue();
    }

    /**
     * 按处理状态查询。
     */
    public List<DamageRecord> findByState(String handleState) {
        return jdbcTemplate.query(
                "SELECT * FROM damage_record WHERE handle_state = ? ORDER BY report_time ASC",
                rowMapper(), handleState);
    }

    /**
     * 更新处理状态。
     */
    public void updateState(Integer damageId, String handleState) {
        jdbcTemplate.update("UPDATE damage_record SET handle_state = ? WHERE damage_id = ?",
                handleState, damageId);
    }
}
