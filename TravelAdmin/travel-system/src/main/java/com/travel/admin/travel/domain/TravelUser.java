package com.travel.admin.travel.domain;

import com.travel.admin.common.annotation.Excel;
import com.travel.admin.common.annotation.Excel.ColumnType;
import com.travel.admin.common.core.domain.BaseEntity;

/**
 * 前台用户表 travel_user
 */
public class TravelUser extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    @Excel(name = "用户ID", cellType = ColumnType.NUMERIC)
    private Long id;

    @Excel(name = "用户名")
    private String username;

    private String password;

    @Excel(name = "昵称")
    private String nickname;

    @Excel(name = "手机号")
    private String phone;

    @Excel(name = "邮箱")
    private String email;

    @Excel(name = "年龄", cellType = ColumnType.NUMERIC)
    private Integer age;

    @Excel(name = "性别")
    private String gender;

    private String avatarUrl;

    @Excel(name = "座右铭")
    private String motto;

    @Excel(name = "积分", cellType = ColumnType.NUMERIC)
    private Integer points;

    @Excel(name = "等级")
    private String level;

    @Excel(name = "状态", readConverterExp = "0=正常,1=停用")
    private String status;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getNickname() { return nickname; }
    public void setNickname(String nickname) { this.nickname = nickname; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public String getAvatarUrl() { return avatarUrl; }
    public void setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; }
    public String getMotto() { return motto; }
    public void setMotto(String motto) { this.motto = motto; }
    public Integer getPoints() { return points; }
    public void setPoints(Integer points) { this.points = points; }
    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
