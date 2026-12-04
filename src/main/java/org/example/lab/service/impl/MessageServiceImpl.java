package org.example.lab.service.impl;

import org.example.lab.service.UserService;
import org.example.lab.service.AuditService;
import org.example.lab.service.LabService;
import org.example.lab.service.CheckinService;
import org.example.lab.service.ApplyService;
import org.example.lab.service.ApprovalService;
import org.example.lab.service.DamageService;
import org.example.lab.service.ReportService;
import org.example.lab.service.WaitlistService;

import org.example.lab.service.MessageService;

import org.example.lab.mapper.impl.MessageMapper;
import org.example.lab.pojo.entity.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 站内消息服务。
 *
 * @author 课设
 */
@Service
public class MessageServiceImpl implements MessageService {

    @Autowired
    private MessageMapper messageDao;

    /**
     * 向指定用户发送一条站内消息。
     *
     * @param receiverId 接收人ID
     * @param type       消息类型（见 {@link org.example.lab.common.constant.Status}）
     * @param content    消息内容
     */
    public void send(Integer receiverId, String type, String content) {
        Message message = new Message();
        message.setReceiverId(receiverId);
        message.setType(type);
        message.setContent(content);
        messageDao.insert(message);
    }

    /**
     * 查询某用户的全部消息。
     */
    public List<Message> listByUser(Integer userId) {
        return messageDao.findByReceiverId(userId);
    }

    /**
     * 未读消息数。
     */
    public int unreadCount(Integer userId) {
        return messageDao.countUnread(userId);
    }

    /**
     * 标记单条消息已读。
     */
    public void markRead(Integer msgId) {
        messageDao.markRead(msgId);
    }
}
