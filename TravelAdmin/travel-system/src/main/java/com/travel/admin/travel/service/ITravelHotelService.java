package com.travel.admin.travel.service;

import java.util.List;
import com.travel.admin.travel.domain.TravelHotel;

public interface ITravelHotelService
{
    public TravelHotel selectTravelHotelById(Long id);
    public List<TravelHotel> selectTravelHotelList(TravelHotel travelHotel);
    public int insertTravelHotel(TravelHotel travelHotel);
    public int updateTravelHotel(TravelHotel travelHotel);
    public int deleteTravelHotelByIds(Long[] ids);
    public int deleteTravelHotelById(Long id);
}
