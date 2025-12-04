package com.travel.admin.travel.domain;

import java.math.BigDecimal;
import com.travel.admin.common.annotation.Excel;
import com.travel.admin.common.annotation.Excel.ColumnType;
import com.travel.admin.common.core.domain.BaseEntity;

/**
 * 美食表 travel_food
 */
public class TravelFood extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    @Excel(name = "美食ID", cellType = ColumnType.NUMERIC)
    private Long id;

    @Excel(name = "地区ID", cellType = ColumnType.NUMERIC)
    private Long regionId;

    @Excel(name = "所属地区")
    private String regionName;

    @Excel(name = "美食名称")
    private String name;

    @Excel(name = "美食描述")
    private String description;

    @Excel(name = "美食类型")
    private String category;

    @Excel(name = "最低价格", cellType = ColumnType.NUMERIC)
    private BigDecimal priceMin;

    @Excel(name = "最高价格", cellType = ColumnType.NUMERIC)
    private BigDecimal priceMax;

    @Excel(name = "地址")
    private String address;

    @Excel(name = "营业时间")
    private String openTime;

    @Excel(name = "用餐时长(分钟)", cellType = ColumnType.NUMERIC)
    private Integer diningTime;

    @Excel(name = "评分", cellType = ColumnType.NUMERIC)
    private BigDecimal rating;

    @Excel(name = "评论数", cellType = ColumnType.NUMERIC)
    private Integer commentCount;

    private BigDecimal latitude;
    private BigDecimal longitude;
    private String imageUrl;

    @Excel(name = "标签")
    private String tags;

    @Excel(name = "状态", readConverterExp = "0=正常,1=停用")
    private String status;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getRegionId() { return regionId; }
    public void setRegionId(Long regionId) { this.regionId = regionId; }
    public String getRegionName() { return regionName; }
    public void setRegionName(String regionName) { this.regionName = regionName; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public BigDecimal getPriceMin() { return priceMin; }
    public void setPriceMin(BigDecimal priceMin) { this.priceMin = priceMin; }
    public BigDecimal getPriceMax() { return priceMax; }
    public void setPriceMax(BigDecimal priceMax) { this.priceMax = priceMax; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getOpenTime() { return openTime; }
    public void setOpenTime(String openTime) { this.openTime = openTime; }
    public Integer getDiningTime() { return diningTime; }
    public void setDiningTime(Integer diningTime) { this.diningTime = diningTime; }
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
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
