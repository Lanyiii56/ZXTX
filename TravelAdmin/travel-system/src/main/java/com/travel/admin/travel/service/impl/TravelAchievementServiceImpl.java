package com.travel.admin.travel.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.travel.admin.travel.mapper.TravelAchievementMapper;
import com.travel.admin.travel.domain.TravelAchievement;
import com.travel.admin.travel.service.ITravelAchievementService;

@Service
public class TravelAchievementServiceImpl implements ITravelAchievementService {
    @Autowired
    private TravelAchievementMapper achievementMapper;

    @Override
    public List<TravelAchievement> selectTravelAchievementList(TravelAchievement achievement) {
        return achievementMapper.selectTravelAchievementList(achievement);
    }

    @Override
    public TravelAchievement selectTravelAchievementById(Long id) {
        return achievementMapper.selectTravelAchievementById(id);
    }

    @Override
    public int insertTravelAchievement(TravelAchievement achievement) {
        return achievementMapper.insertTravelAchievement(achievement);
    }

    @Override
    public int updateTravelAchievement(TravelAchievement achievement) {
        return achievementMapper.updateTravelAchievement(achievement);
    }

    @Override
    public int deleteTravelAchievementById(Long id) {
        return achievementMapper.deleteTravelAchievementById(id);
    }

    @Override
    public int deleteTravelAchievementByIds(Long[] ids) {
        return achievementMapper.deleteTravelAchievementByIds(ids);
    }
}
