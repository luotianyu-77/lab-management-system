package org.example.lab.mapper;

import org.example.lab.common.utils.BeanMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import java.util.List;

/**
 * 通用 DAO 抽象基类（泛型 + 反射映射复用）。
 * <p>
 * 子类只需提供表名、主键列名与实体类型；通用的按主键查询、全量查询、删除、计数
 * 由基类通过 {@link JdbcTemplate} 完成，结果行交给 {@link BeanMapper} 反射映射。
 * </p>
 *
 * @param <T> 实体类型
 * @author 课设
 */
public abstract class BaseMapper<T> {

    @Autowired
    protected JdbcTemplate jdbcTemplate;

    /** @return 数据库表名 */
    protected abstract String tableName();

    /** @return 主键列名 */
    protected abstract String idColumn();

    /** @return 实体类型 */
    protected abstract Class<T> beanClass();

    /**
     * 通用 RowMapper：反射把一行记录映射为实体。
     */
    protected RowMapper<T> rowMapper() {
        return (rs, rowNum) -> BeanMapper.mapRow(rs, beanClass());
    }

    /**
     * 按主键查询。
     */
    public T findById(Integer id) {
        String sql = "SELECT * FROM " + tableName() + " WHERE " + idColumn() + " = ?";
        List<T> list = jdbcTemplate.query(sql, rowMapper(), id);
        return list.isEmpty() ? null : list.get(0);
    }

    /**
     * 查询全部记录。
     */
    public List<T> findAll() {
        String sql = "SELECT * FROM " + tableName();
        return jdbcTemplate.query(sql, rowMapper());
    }

    /**
     * 按主键删除。
     *
     * @return 删除影响行数
     */
    public int deleteById(Integer id) {
        String sql = "DELETE FROM " + tableName() + " WHERE " + idColumn() + " = ?";
        return jdbcTemplate.update(sql, id);
    }

    /**
     * 统计记录总数。
     */
    public int count() {
        Integer total = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM " + tableName(), Integer.class);
        return total == null ? 0 : total;
    }
}
