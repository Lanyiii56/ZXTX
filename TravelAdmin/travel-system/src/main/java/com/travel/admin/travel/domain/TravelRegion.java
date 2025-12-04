package com.travel.admin.travel.domain;

import com.travel.admin.common.annotation.Excel;
import com.travel.admin.common.annotation.Excel.ColumnType;
import com.travel.admin.common.core.domain.BaseEntity;

/**
 * 地区表 travel_region
 */
public class TravelRegion extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    @Excel(name = "地区ID", cellType = ColumnType.NUMERIC)
    private Long id;

    @Excel(name = "地区名称")
    private String name;

    @Excel(name = "地区描述")
    private String description;

    private String imageUrl;

    @Excel(name = "状态", readConverterExp = "0=正常,1=停用")
    private String status;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
