package com.travel.admin.travel.mapper;

import java.util.List;
import com.travel.admin.travel.domain.TravelAchievement;

public interface TravelAchievementMapper {
    List<TravelAchievement> selectTravelAchievementList(TravelAchievement achievement);
    TravelAchievement selectTravelAchievementById(Long id);
    int insertTravelAchievement(TravelAchievement achievement);
    int updateTravelAchievement(TravelAchievement achievement);
    int deleteTravelAchievementById(Long id);
    int deleteTravelAchievementByIds(Long[] ids);
}
