package org.example.lab.mapper.impl;

import org.example.lab.mapper.BaseMapper;
import org.example.lab.pojo.entity.Message;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

/**
 * 站内消息 DAO。
 *
 * @author 课设
 */
@Repository
public class MessageMapper extends BaseMapper<Message> {

    @Override
    protected String tableName() {
        return "message";
    }

    @Override
    protected String idColumn() {
        return "msg_id";
    }

    @Override
    protected Class<Message> beanClass() {
        return Message.class;
    }

    /**
     * 发送消息（新增）。
     */
    public int insert(Message message) {
        String sql = "INSERT INTO message(receiver_id, type, content, is_read) VALUES (?, ?, ?, 0)";
        KeyHolder holder = new GeneratedKeyHolder();
        jdbcTemplate.update(conn -> {
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, message.getReceiverId());
            ps.setString(2, message.getType());
            ps.setString(3, message.getContent());
            return ps;
        }, holder);
        Number key = holder.getKey();
        return key == null ? -1 : key.intValue();
    }

    /**
     * 查询某用户的消息（未读在前）。
     */
    public List<Message> findByReceiverId(Integer receiverId) {
        return jdbcTemplate.query(
                "SELECT * FROM message WHERE receiver_id = ? ORDER BY is_read ASC, create_time DESC",
                rowMapper(), receiverId);
    }

    /**
     * 统计未读消息数。
     */
    public int countUnread(Integer receiverId) {
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM message WHERE receiver_id = ? AND is_read = 0",
                Integer.class, receiverId);
        return count == null ? 0 : count;
    }

    /**
     * 标记消息为已读。
     */
    public void markRead(Integer msgId) {
        jdbcTemplate.update("UPDATE message SET is_read = 1 WHERE msg_id = ?", msgId);
    }
}
