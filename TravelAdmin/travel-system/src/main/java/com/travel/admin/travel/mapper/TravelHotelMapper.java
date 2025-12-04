package com.travel.admin.travel.mapper;

import java.util.List;
import com.travel.admin.travel.domain.TravelHotel;

public interface TravelHotelMapper
{
    public TravelHotel selectTravelHotelById(Long id);
    public List<TravelHotel> selectTravelHotelList(TravelHotel travelHotel);
    public int insertTravelHotel(TravelHotel travelHotel);
    public int updateTravelHotel(TravelHotel travelHotel);
    public int deleteTravelHotelById(Long id);
    public int deleteTravelHotelByIds(Long[] ids);
}
