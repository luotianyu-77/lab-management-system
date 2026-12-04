package org.example.lab.mapper.impl;

import org.example.lab.mapper.BaseMapper;
import org.example.lab.pojo.entity.Lab;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;

/**
 * 实验室档案 DAO。
 *
 * @author 课设
 */
@Repository
public class LabMapper extends BaseMapper<Lab> {

    @Override
    protected String tableName() {
        return "lab";
    }

    @Override
    protected String idColumn() {
        return "lab_id";
    }

    @Override
    protected Class<Lab> beanClass() {
        return Lab.class;
    }

    /**
     * 新增实验室，回填主键。
     */
    public int insert(Lab lab) {
        String sql = "INSERT INTO lab(lab_name, location, capacity, equipment_desc, status) VALUES (?, ?, ?, ?, ?)";
        KeyHolder holder = new GeneratedKeyHolder();
        jdbcTemplate.update(conn -> {
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, lab.getLabName());
            ps.setString(2, lab.getLocation());
            ps.setInt(3, lab.getCapacity());
            ps.setString(4, lab.getEquipmentDesc());
            ps.setInt(5, lab.getStatus() == null ? 1 : lab.getStatus());
            return ps;
        }, holder);
        Number key = holder.getKey();
        return key == null ? -1 : key.intValue();
    }
}
