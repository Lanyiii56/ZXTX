package com.travel.admin.travel.service;

import java.util.List;
import com.travel.admin.travel.domain.TravelFollow;

public interface ITravelFollowService
{
    List<TravelFollow> selectTravelFollowList(TravelFollow travelFollow);
    TravelFollow selectTravelFollowById(Long id);
    int deleteTravelFollowById(Long id);
    int deleteTravelFollowByIds(Long[] ids);
}
