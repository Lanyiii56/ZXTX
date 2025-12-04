package com.travel.admin.travel.domain;

import java.math.BigDecimal;
import com.travel.admin.common.annotation.Excel;
import com.travel.admin.common.annotation.Excel.ColumnType;
import com.travel.admin.common.core.domain.BaseEntity;

public class TravelSpot extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @Excel(name = "景点ID", cellType = ColumnType.NUMERIC)
    private Long id;

    @Excel(name = "地区ID", cellType = ColumnType.NUMERIC)
    private Long regionId;

    @Excel(name = "景点名称")
    private String name;

    @Excel(name = "景点描述")
    private String description;

    @Excel(name = "地址")
    private String address;

    @Excel(name = "门票价格", cellType = ColumnType.NUMERIC)
    private BigDecimal ticketPrice;

    @Excel(name = "开放时间")
    private String openTime;

    @Excel(name = "关闭时间")
    private String closeTime;

    @Excel(name = "建议游玩时长", cellType = ColumnType.NUMERIC)
    private Integer recommendedDuration;

    @Excel(name = "评分", cellType = ColumnType.NUMERIC)
    private BigDecimal rating;

    @Excel(name = "评论数", cellType = ColumnType.NUMERIC)
    private Integer commentCount;

    private BigDecimal latitude;
    private BigDecimal longitude;
    private String imageUrl;
    private String tags;
    private String regionName;
    
    @Excel(name = "状态", readConverterExp = "0=正常,1=停用")
    private String status;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getRegionId() { return regionId; }
    public void setRegionId(Long regionId) { this.regionId = regionId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public BigDecimal getTicketPrice() { return ticketPrice; }
    public void setTicketPrice(BigDecimal ticketPrice) { this.ticketPrice = ticketPrice; }
    public String getOpenTime() { return openTime; }
    public void setOpenTime(String openTime) { this.openTime = openTime; }
    public String getCloseTime() { return closeTime; }
    public void setCloseTime(String closeTime) { this.closeTime = closeTime; }
    public Integer getRecommendedDuration() { return recommendedDuration; }
    public void setRecommendedDuration(Integer recommendedDuration) { this.recommendedDuration = recommendedDuration; }
    public BigDecimal getRating() { return rating; }
    public void setRating(BigDecimal rating) { this.rating = rating; }
    public Integer getCommentCount() { return commentCount; }
    public void setCommentCount(Integer commentCount) { this.commentCount = commentCount; }
    public BigDecimal getLatitude() { return latitude; }
    public void setLatitude(BigDecimal latitude) { this.latitude = latitude; }
    public BigDecimal getLongitude() { return longitude; }
    public void setLongitude(BigDecimal longitude) { this.longitude = longitude; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public String getTags() { return tags; }
    public void setTags(String tags) { this.tags = tags; }
    public String getRegionName() { return regionName; }
    public void setRegionName(String regionName) { this.regionName = regionName; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
