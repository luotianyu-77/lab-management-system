package org.example.lab.service;

import org.example.lab.pojo.entity.Message;

import java.util.List;

/**
 * 站内消息服务接口。
 *
 * @author 课设
 */
public interface MessageService {

    /**
     * 向指定用户发送一条站内消息。
     *
     * @param receiverId 接收人ID
     * @param type       消息类型（见 {@link org.example.lab.common.constant.Status}）
     * @param content    消息内容
     */
    void send(Integer receiverId, String type, String content);

    /**
     * 查询某用户的全部消息。
     */
    List<Message> listByUser(Integer userId);

    /**
     * 未读消息数。
     */
    int unreadCount(Integer userId);

    /**
     * 标记单条消息已读。
     */
    void markRead(Integer msgId);
}
