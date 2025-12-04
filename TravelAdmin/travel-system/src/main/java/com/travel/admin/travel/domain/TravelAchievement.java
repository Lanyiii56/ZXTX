package com.travel.admin.travel.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.travel.admin.common.annotation.Excel;
import com.travel.admin.common.core.domain.BaseEntity;

/**
 * 用户成就表 user_achievements
 */
public class TravelAchievement extends BaseEntity {
    private static final long serialVersionUID = 1L;

    private Long id;

    @Excel(name = "用户ID")
    private Long userId;

    @Excel(name = "成就ID")
    private String achievementId;

    @Excel(name = "成就名称")
    private String achievementName;

    @Excel(name = "成就图标")
    private String achievementIcon;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "解锁时间", dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date unlockedAt;

    // 关联字段
    private String userName;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getAchievementId() { return achievementId; }
    public void setAchievementId(String achievementId) { this.achievementId = achievementId; }
    public String getAchievementName() { return achievementName; }
    public void setAchievementName(String achievementName) { this.achievementName = achievementName; }
    public String getAchievementIcon() { return achievementIcon; }
    public void setAchievementIcon(String achievementIcon) { this.achievementIcon = achievementIcon; }
    public Date getUnlockedAt() { return unlockedAt; }
    public void setUnlockedAt(Date unlockedAt) { this.unlockedAt = unlockedAt; }
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
}
