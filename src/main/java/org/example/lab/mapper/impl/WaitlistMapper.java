package org.example.lab.mapper.impl;

import org.example.lab.common.constant.Status;
import org.example.lab.mapper.BaseMapper;
import org.example.lab.pojo.entity.Waitlist;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

/**
 * 候补排队 DAO。
 *
 * @author 课设
 */
@Repository
public class WaitlistMapper extends BaseMapper<Waitlist> {

    @Override
    protected String tableName() {
        return "waitlist";
    }

    @Override
    protected String idColumn() {
        return "wait_id";
    }

    @Override
    protected Class<Waitlist> beanClass() {
        return Waitlist.class;
    }

    /**
     * 某时段当前最大排队序号。
     */
    public int maxQueueNo(Integer slotId) {
        Integer max = jdbcTemplate.queryForObject(
                "SELECT COALESCE(MAX(queue_no), 0) FROM waitlist WHERE slot_id = ? AND status = ?",
                Integer.class, slotId, Status.WAIT_WAITING);
        return max == null ? 0 : max;
    }

    /**
     * 新增候补，排队序号 = 当前序号 + 1。
     */
    public int insert(Waitlist waitlist) {
        waitlist.setQueueNo(maxQueueNo(waitlist.getSlotId()) + 1);
        String sql = "INSERT INTO waitlist(user_id, lab_id, slot_id, attend_count, equip_need, queue_no, status) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";
        KeyHolder holder = new GeneratedKeyHolder();
        jdbcTemplate.update(conn -> {
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, waitlist.getUserId());
            ps.setInt(2, waitlist.getLabId());
            ps.setInt(3, waitlist.getSlotId());
            ps.setInt(4, waitlist.getAttendCount());
            ps.setString(5, waitlist.getEquipNeed());
            ps.setInt(6, waitlist.getQueueNo());
            ps.setString(7, Status.WAIT_WAITING);
            return ps;
        }, holder);
        Number key = holder.getKey();
        int waitId = key == null ? -1 : key.intValue();
        waitlist.setWaitId(waitId);
        return waitId;
    }

    /**
     * 按序号升序查询某时段等待中的候补记录。
     */
    public List<Waitlist> findWaitingBySlot(Integer slotId) {
        return jdbcTemplate.query(
                "SELECT * FROM waitlist WHERE slot_id = ? AND status = ? ORDER BY queue_no ASC",
                rowMapper(), slotId, Status.WAIT_WAITING);
    }

    /**
     * 更新候补状态。
     */
    public void updateStatus(Integer waitId, String status) {
        jdbcTemplate.update("UPDATE waitlist SET status = ? WHERE wait_id = ?", status, waitId);
    }
}
