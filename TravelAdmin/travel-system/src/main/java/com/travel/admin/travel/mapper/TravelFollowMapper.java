package com.travel.admin.travel.mapper;

import java.util.List;
import com.travel.admin.travel.domain.TravelFollow;

public interface TravelFollowMapper
{
    List<TravelFollow> selectTravelFollowList(TravelFollow travelFollow);
    TravelFollow selectTravelFollowById(Long id);
    int deleteTravelFollowById(Long id);
    int deleteTravelFollowByIds(Long[] ids);
}
