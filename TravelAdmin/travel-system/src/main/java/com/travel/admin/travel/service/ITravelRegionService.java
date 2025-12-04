package com.travel.admin.travel.service;

import java.util.List;
import com.travel.admin.travel.domain.TravelRegion;

public interface ITravelRegionService
{
    public TravelRegion selectTravelRegionById(Long id);
    public List<TravelRegion> selectTravelRegionList(TravelRegion travelRegion);
    public int insertTravelRegion(TravelRegion travelRegion);
    public int updateTravelRegion(TravelRegion travelRegion);
    public int deleteTravelRegionByIds(Long[] ids);
    public int deleteTravelRegionById(Long id);
}
