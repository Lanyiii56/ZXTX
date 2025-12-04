package com.travel.admin.travel.mapper;

import java.util.List;
import com.travel.admin.travel.domain.TravelSpot;

public interface TravelSpotMapper
{
    public TravelSpot selectTravelSpotById(Long id);
    public List<TravelSpot> selectTravelSpotList(TravelSpot travelSpot);
    public int insertTravelSpot(TravelSpot travelSpot);
    public int updateTravelSpot(TravelSpot travelSpot);
    public int deleteTravelSpotById(Long id);
    public int deleteTravelSpotByIds(Long[] ids);
}
