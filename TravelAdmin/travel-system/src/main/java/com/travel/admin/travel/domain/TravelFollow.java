package com.travel.admin.travel.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.travel.admin.common.annotation.Excel;
import com.travel.admin.common.core.domain.BaseEntity;

/**
 * 关注表 follows
 */
public class TravelFollow extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    @Excel(name = "关注ID")
    private Long id;

    @Excel(name = "关注者ID")
    private Long followerId;
    
    private String followerName;

    @Excel(name = "被关注者ID")
    private Long followingId;
    
    private String followingName;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "关注时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getFollowerId() { return followerId; }
    public void setFollowerId(Long followerId) { this.followerId = followerId; }
    public String getFollowerName() { return followerName; }
    public void setFollowerName(String followerName) { this.followerName = followerName; }
    public Long getFollowingId() { return followingId; }
    public void setFollowingId(Long followingId) { this.followingId = followingId; }
    public String getFollowingName() { return followingName; }
    public void setFollowingName(String followingName) { this.followingName = followingName; }
    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }
}
