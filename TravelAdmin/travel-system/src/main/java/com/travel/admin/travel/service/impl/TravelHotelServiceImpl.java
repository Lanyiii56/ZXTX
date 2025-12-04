package com.travel.admin.travel.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.travel.admin.common.utils.DateUtils;
import com.travel.admin.travel.domain.TravelHotel;
import com.travel.admin.travel.mapper.TravelHotelMapper;
import com.travel.admin.travel.service.ITravelHotelService;

@Service
public class TravelHotelServiceImpl implements ITravelHotelService
{
    @Autowired
    private TravelHotelMapper travelHotelMapper;

    @Override
    public TravelHotel selectTravelHotelById(Long id) {
        return travelHotelMapper.selectTravelHotelById(id);
    }

    @Override
    public List<TravelHotel> selectTravelHotelList(TravelHotel travelHotel) {
        return travelHotelMapper.selectTravelHotelList(travelHotel);
    }

    @Override
    public int insertTravelHotel(TravelHotel travelHotel) {
        travelHotel.setCreateTime(DateUtils.getNowDate());
        return travelHotelMapper.insertTravelHotel(travelHotel);
    }

    @Override
    public int updateTravelHotel(TravelHotel travelHotel) {
        return travelHotelMapper.updateTravelHotel(travelHotel);
    }

    @Override
    public int deleteTravelHotelByIds(Long[] ids) {
        return travelHotelMapper.deleteTravelHotelByIds(ids);
    }

    @Override
    public int deleteTravelHotelById(Long id) {
        return travelHotelMapper.deleteTravelHotelById(id);
    }
}
