package com.travel.admin.travel.service;

import java.util.List;
import com.travel.admin.travel.domain.TravelSpot;

public interface ITravelSpotService
{
    public TravelSpot selectTravelSpotById(Long id);
    public List<TravelSpot> selectTravelSpotList(TravelSpot travelSpot);
    public int insertTravelSpot(TravelSpot travelSpot);
    public int updateTravelSpot(TravelSpot travelSpot);
    public int deleteTravelSpotByIds(Long[] ids);
    public int deleteTravelSpotById(Long id);
}
