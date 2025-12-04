package com.travel.admin.travel.service;

import java.util.List;
import com.travel.admin.travel.domain.TravelAchievement;

public interface ITravelAchievementService {
    List<TravelAchievement> selectTravelAchievementList(TravelAchievement achievement);
    TravelAchievement selectTravelAchievementById(Long id);
    int insertTravelAchievement(TravelAchievement achievement);
    int updateTravelAchievement(TravelAchievement achievement);
    int deleteTravelAchievementById(Long id);
    int deleteTravelAchievementByIds(Long[] ids);
}
