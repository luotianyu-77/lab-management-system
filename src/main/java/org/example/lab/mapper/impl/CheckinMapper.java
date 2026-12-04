package org.example.lab.mapper.impl;

import org.example.lab.mapper.BaseMapper;
import org.example.lab.pojo.entity.Checkin;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

/**
 * 签到记录 DAO。
 *
 * @author 课设
 */
@Repository
public class CheckinMapper extends BaseMapper<Checkin> {

    @Override
    protected String tableName() {
        return "checkin";
    }

    @Override
    protected String idColumn() {
        return "checkin_id";
    }

    @Override
    protected Class<Checkin> beanClass() {
        return Checkin.class;
    }

    /**
     * 新增签到记录。
     */
    public int insert(Checkin checkin) {
        String sql = "INSERT INTO checkin(apply_id, checkin_time, state) VALUES (?, NOW(), ?)";
        KeyHolder holder = new GeneratedKeyHolder();
        jdbcTemplate.update(conn -> {
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, checkin.getApplyId());
            ps.setString(2, checkin.getState());
            return ps;
        }, holder);
        Number key = holder.getKey();
        return key == null ? -1 : key.intValue();
    }

    /**
     * 按申请查询签到记录。
     */
    public List<Checkin> findByApplyId(Integer applyId) {
        return jdbcTemplate.query(
                "SELECT * FROM checkin WHERE apply_id = ? ORDER BY checkin_time DESC",
                rowMapper(), applyId);
    }
}
