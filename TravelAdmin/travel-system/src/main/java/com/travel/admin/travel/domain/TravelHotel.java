package com.travel.admin.travel.domain;

import java.math.BigDecimal;
import com.travel.admin.common.annotation.Excel;
import com.travel.admin.common.annotation.Excel.ColumnType;
import com.travel.admin.common.core.domain.BaseEntity;

/**
 * 酒店表 travel_hotel
 */
public class TravelHotel extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    @Excel(name = "酒店ID", cellType = ColumnType.NUMERIC)
    private Long id;

    @Excel(name = "地区ID", cellType = ColumnType.NUMERIC)
    private Long regionId;

    @Excel(name = "所属地区")
    private String regionName;

    @Excel(name = "酒店名称")
    private String name;

    @Excel(name = "酒店描述")
    private String description;

    @Excel(name = "地址")
    private String address;

    @Excel(name = "最低价格", cellType = ColumnType.NUMERIC)
    private BigDecimal priceMin;

    @Excel(name = "最高价格", cellType = ColumnType.NUMERIC)
    private BigDecimal priceMax;

    @Excel(name = "评分", cellType = ColumnType.NUMERIC)
    private BigDecimal rating;

    @Excel(name = "评论数", cellType = ColumnType.NUMERIC)
    private Integer commentCount;

    @Excel(name = "星级", cellType = ColumnType.NUMERIC)
    private Integer stars;

    private BigDecimal latitude;
    private BigDecimal longitude;
    private String imageUrl;
    private String facilities;

    @Excel(name = "联系电话")
    private String phone;

    @Excel(name = "入住时间")
    private String checkInTime;

    @Excel(name = "退房时间")
    private String checkOutTime;

    private String ctripUrl;
    private String meituanUrl;
    private String qunarUrl;
    private String bookingUrl;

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
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public BigDecimal getPriceMin() { return priceMin; }
    public void setPriceMin(BigDecimal priceMin) { this.priceMin = priceMin; }
    public BigDecimal getPriceMax() { return priceMax; }
    public void setPriceMax(BigDecimal priceMax) { this.priceMax = priceMax; }
    public BigDecimal getRating() { return rating; }
    public void setRating(BigDecimal rating) { this.rating = rating; }
    public Integer getCommentCount() { return commentCount; }
    public void setCommentCount(Integer commentCount) { this.commentCount = commentCount; }
    public Integer getStars() { return stars; }
    public void setStars(Integer stars) { this.stars = stars; }
    public BigDecimal getLatitude() { return latitude; }
    public void setLatitude(BigDecimal latitude) { this.latitude = latitude; }
    public BigDecimal getLongitude() { return longitude; }
    public void setLongitude(BigDecimal longitude) { this.longitude = longitude; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public String getFacilities() { return facilities; }
    public void setFacilities(String facilities) { this.facilities = facilities; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getCheckInTime() { return checkInTime; }
    public void setCheckInTime(String checkInTime) { this.checkInTime = checkInTime; }
    public String getCheckOutTime() { return checkOutTime; }
    public void setCheckOutTime(String checkOutTime) { this.checkOutTime = checkOutTime; }
    public String getCtripUrl() { return ctripUrl; }
    public void setCtripUrl(String ctripUrl) { this.ctripUrl = ctripUrl; }
    public String getMeituanUrl() { return meituanUrl; }
    public void setMeituanUrl(String meituanUrl) { this.meituanUrl = meituanUrl; }
    public String getQunarUrl() { return qunarUrl; }
    public void setQunarUrl(String qunarUrl) { this.qunarUrl = qunarUrl; }
    public String getBookingUrl() { return bookingUrl; }
    public void setBookingUrl(String bookingUrl) { this.bookingUrl = bookingUrl; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
