package org.example.lab.mapper.impl;

import org.example.lab.mapper.BaseMapper;
import org.example.lab.pojo.entity.TimeSlot;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

/**
 * 开放时段 DAO。
 *
 * @author 课设
 */
@Repository
public class TimeSlotMapper extends BaseMapper<TimeSlot> {

    @Override
    protected String tableName() {
        return "time_slot";
    }

    @Override
    protected String idColumn() {
        return "slot_id";
    }

    @Override
    protected Class<TimeSlot> beanClass() {
        return TimeSlot.class;
    }

    /**
     * 按日期查询当天所有开放时段（联表带出实验室名称）。
     */
    public List<TimeSlot> findByDate(LocalDate date) {
        String sql = "SELECT s.* FROM time_slot s WHERE s.slot_date = ? ORDER BY s.lab_id, s.start_time";
        return jdbcTemplate.query(sql, rowMapper(), date);
    }

    /**
     * 更新时段状态。
     */
    public void updateStatus(Integer slotId, String status) {
        jdbcTemplate.update("UPDATE time_slot SET status = ? WHERE slot_id = ?", status, slotId);
    }
}
