package com.travel.admin.travel.mapper;

import java.util.List;
import com.travel.admin.travel.domain.TravelRegion;

public interface TravelRegionMapper
{
    public TravelRegion selectTravelRegionById(Long id);
    public List<TravelRegion> selectTravelRegionList(TravelRegion travelRegion);
    public int insertTravelRegion(TravelRegion travelRegion);
    public int updateTravelRegion(TravelRegion travelRegion);
    public int deleteTravelRegionById(Long id);
    public int deleteTravelRegionByIds(Long[] ids);
}
