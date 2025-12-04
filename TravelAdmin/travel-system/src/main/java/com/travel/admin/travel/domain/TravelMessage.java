package com.travel.admin.travel.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.travel.admin.common.annotation.Excel;
import com.travel.admin.common.core.domain.BaseEntity;

/**
 * 消息表 messages
 */
public class TravelMessage extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    @Excel(name = "消息ID")
    private Long id;

    @Excel(name = "发送者ID")
    private Long senderId;
    
    private String senderName;

    @Excel(name = "接收者ID")
    private Long receiverId;
    
    private String receiverName;

    @Excel(name = "消息内容")
    private String content;

    @Excel(name = "消息类型")
    private String type;

    @Excel(name = "是否已读")
    private Boolean isRead;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "发送时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getSenderId() { return senderId; }
    public void setSenderId(Long senderId) { this.senderId = senderId; }
    public String getSenderName() { return senderName; }
    public void setSenderName(String senderName) { this.senderName = senderName; }
    public Long getReceiverId() { return receiverId; }
    public void setReceiverId(Long receiverId) { this.receiverId = receiverId; }
    public String getReceiverName() { return receiverName; }
    public void setReceiverName(String receiverName) { this.receiverName = receiverName; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public Boolean getIsRead() { return isRead; }
    public void setIsRead(Boolean isRead) { this.isRead = isRead; }
    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }
}
