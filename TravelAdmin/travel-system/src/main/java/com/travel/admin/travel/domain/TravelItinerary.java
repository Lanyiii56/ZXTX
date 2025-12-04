package com.travel.admin.travel.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.travel.admin.common.annotation.Excel;
import com.travel.admin.common.core.domain.BaseEntity;

/**
 * 行程收藏表 saved_itineraries
 */
public class TravelItinerary extends BaseEntity {
    private static final long serialVersionUID = 1L;

    private Long id;

    @Excel(name = "用户ID")
    private Long userId;

    @Excel(name = "行程名称")
    private String name;

    @Excel(name = "行程数据")
    private String itineraryData;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "创建时间", dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "更新时间", dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    // 关联字段
    private String userName;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getItineraryData() { return itineraryData; }
    public void setItineraryData(String itineraryData) { this.itineraryData = itineraryData; }
    @Override
    public Date getCreateTime() { return createTime; }
    @Override
    public void setCreateTime(Date createTime) { this.createTime = createTime; }
    @Override
    public Date getUpdateTime() { return updateTime; }
    @Override
    public void setUpdateTime(Date updateTime) { this.updateTime = updateTime; }
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
}
