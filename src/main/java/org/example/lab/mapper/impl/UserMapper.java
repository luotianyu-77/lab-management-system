package org.example.lab.mapper.impl;

import org.example.lab.mapper.BaseMapper;
import org.example.lab.pojo.entity.User;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

/**
 * 用户表 DAO。
 *
 * @author 课设
 */
@Repository
public class UserMapper extends BaseMapper<User> {

    @Override
    protected String tableName() {
        return "`user`";
    }

    @Override
    protected String idColumn() {
        return "user_id";
    }

    @Override
    protected Class<User> beanClass() {
        return User.class;
    }

    /**
     * 按登录名查询用户。
     */
    public User findByUsername(String username) {
        String sql = "SELECT * FROM `user` WHERE username = ?";
        List<User> list = jdbcTemplate.query(sql, rowMapper(), username);
        return list.isEmpty() ? null : list.get(0);
    }

    /**
     * 新增用户，回填自增主键。
     *
     * @return 用户ID
     */
    public int insert(User user) {
        String sql = "INSERT INTO `user`(username, password, real_name, role, credit_score, status) " +
                "VALUES (?, ?, ?, ?, ?, ?)";
        KeyHolder holder = new GeneratedKeyHolder();
        PreparedStatementCreator creator = conn -> {
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getRealName());
            ps.setString(4, user.getRole());
            ps.setInt(5, user.getCreditScore() == null ? 100 : user.getCreditScore());
            ps.setInt(6, user.getStatus() == null ? 1 : user.getStatus());
            return ps;
        };
        jdbcTemplate.update(creator, holder);
        Number key = holder.getKey();
        Integer userId = key == null ? null : key.intValue();
        user.setUserId(userId);
        return userId == null ? -1 : userId;
    }

    /**
     * 更新信用分。
     */
    public void updateCreditScore(Integer userId, Integer creditScore) {
        jdbcTemplate.update("UPDATE `user` SET credit_score = ? WHERE user_id = ?", creditScore, userId);
    }
}
