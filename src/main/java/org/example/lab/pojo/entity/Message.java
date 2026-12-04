package org.example.lab.pojo.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 站内消息。
 *
 * @author 课设
 */
@Data
public class Message {

    /** 消息ID */
    private Integer msgId;

    /** 接收人ID */
    private Integer receiverId;

    /** 类型：APPROVAL/CHECKIN/WAITLIST/DAMAGE */
    private String type;

    /** 消息内容 */
    private String content;

    /** 是否已读：0 未读 1 已读 */
    private Integer isRead;

    /** 创建时间 */
    private LocalDateTime createTime;
}
