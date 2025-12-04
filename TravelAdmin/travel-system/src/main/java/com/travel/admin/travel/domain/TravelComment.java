package com.travel.admin.travel.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.travel.admin.common.annotation.Excel;
import com.travel.admin.common.annotation.Excel.ColumnType;
import com.travel.admin.common.core.domain.BaseEntity;

/**
 * 评论表 travel_comment
 */
public class TravelComment extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    @Excel(name = "评论ID", cellType = ColumnType.NUMERIC)
    private Long id;

    @Excel(name = "用户ID", cellType = ColumnType.NUMERIC)
    private Long userId;

    @Excel(name = "用户名")
    private String userName;

    @Excel(name = "景点ID", cellType = ColumnType.NUMERIC)
    private Long spotId;

    @Excel(name = "景点名称")
    private String spotName;

    @Excel(name = "评论内容")
    private String content;

    @Excel(name = "评分", cellType = ColumnType.NUMERIC)
    private Integer rating;

    @Excel(name = "点赞数", cellType = ColumnType.NUMERIC)
    private Integer likes;

    private Long parentId;
    private Long replyToUserId;
    private String replyToUserName;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "评论时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date createdAt;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
    public Long getSpotId() { return spotId; }
    public void setSpotId(Long spotId) { this.spotId = spotId; }
    public String getSpotName() { return spotName; }
    public void setSpotName(String spotName) { this.spotName = spotName; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public Integer getRating() { return rating; }
    public void setRating(Integer rating) { this.rating = rating; }
    public Integer getLikes() { return likes; }
    public void setLikes(Integer likes) { this.likes = likes; }
    public Long getParentId() { return parentId; }
    public void setParentId(Long parentId) { this.parentId = parentId; }
    public Long getReplyToUserId() { return replyToUserId; }
    public void setReplyToUserId(Long replyToUserId) { this.replyToUserId = replyToUserId; }
    public String getReplyToUserName() { return replyToUserName; }
    public void setReplyToUserName(String replyToUserName) { this.replyToUserName = replyToUserName; }
    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }
}
