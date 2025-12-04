package com.travel.admin.travel.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.travel.admin.common.annotation.Excel;
import com.travel.admin.common.annotation.Excel.ColumnType;
import com.travel.admin.common.core.domain.BaseEntity;

/**
 * 订单表 travel_order
 */
public class TravelOrder extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    @Excel(name = "订单ID", cellType = ColumnType.NUMERIC)
    private Long id;

    @Excel(name = "用户ID", cellType = ColumnType.NUMERIC)
    private Long userId;

    @Excel(name = "用户名")
    private String userName;

    @Excel(name = "景点ID", cellType = ColumnType.NUMERIC)
    private Long spotId;

    @Excel(name = "景点名称")
    private String spotName;

    @Excel(name = "订单金额", cellType = ColumnType.NUMERIC)
    private BigDecimal amount;

    @Excel(name = "订单状态", readConverterExp = "PENDING=待支付,PAID=已支付,COMPLETED=已完成,CANCELLED=已取消,REFUNDED=已退款")
    private String orderStatus;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "游玩日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date visitDate;

    @Excel(name = "游客数量", cellType = ColumnType.NUMERIC)
    private Integer visitorCount;

    @Excel(name = "联系人")
    private String contactName;

    @Excel(name = "联系电话")
    private String contactPhone;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date createdAt;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updatedAt;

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
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getOrderStatus() { return orderStatus; }
    public void setOrderStatus(String orderStatus) { this.orderStatus = orderStatus; }
    public Date getVisitDate() { return visitDate; }
    public void setVisitDate(Date visitDate) { this.visitDate = visitDate; }
    public Integer getVisitorCount() { return visitorCount; }
    public void setVisitorCount(Integer visitorCount) { this.visitorCount = visitorCount; }
    public String getContactName() { return contactName; }
    public void setContactName(String contactName) { this.contactName = contactName; }
    public String getContactPhone() { return contactPhone; }
    public void setContactPhone(String contactPhone) { this.contactPhone = contactPhone; }
    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }
    public Date getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Date updatedAt) { this.updatedAt = updatedAt; }
}
