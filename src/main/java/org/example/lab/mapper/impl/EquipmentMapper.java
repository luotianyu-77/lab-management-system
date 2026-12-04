package org.example.lab.mapper.impl;

import org.example.lab.mapper.BaseMapper;
import org.example.lab.pojo.entity.Equipment;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 设备台账 DAO。
 *
 * @author 课设
 */
@Repository
public class EquipmentMapper extends BaseMapper<Equipment> {

    @Override
    protected String tableName() {
        return "equipment";
    }

    @Override
    protected String idColumn() {
        return "equip_id";
    }

    @Override
    protected Class<Equipment> beanClass() {
        return Equipment.class;
    }

    /**
     * 按实验室查询设备。
     */
    public List<Equipment> findByLabId(Integer labId) {
        return jdbcTemplate.query(
                "SELECT * FROM equipment WHERE lab_id = ? AND status = 1", rowMapper(), labId);
    }

    /**
     * 更新可用台数（损坏扣减 / 修复恢复）。
     */
    public void updateUsableCount(Integer equipId, Integer usableCount) {
        jdbcTemplate.update("UPDATE equipment SET usable_count = ? WHERE equip_id = ?",
                usableCount, equipId);
    }
}
