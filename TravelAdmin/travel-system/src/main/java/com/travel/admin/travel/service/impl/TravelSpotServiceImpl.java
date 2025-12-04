package com.travel.admin.travel.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.travel.admin.common.utils.DateUtils;
import com.travel.admin.travel.domain.TravelSpot;
import com.travel.admin.travel.mapper.TravelSpotMapper;
import com.travel.admin.travel.service.ITravelSpotService;

@Service
public class TravelSpotServiceImpl implements ITravelSpotService
{
    @Autowired
    private TravelSpotMapper travelSpotMapper;

    @Override
    public TravelSpot selectTravelSpotById(Long id) {
        return travelSpotMapper.selectTravelSpotById(id);
    }

    @Override
    public List<TravelSpot> selectTravelSpotList(TravelSpot travelSpot) {
        return travelSpotMapper.selectTravelSpotList(travelSpot);
    }

    @Override
    public int insertTravelSpot(TravelSpot travelSpot) {
        travelSpot.setCreateTime(DateUtils.getNowDate());
        return travelSpotMapper.insertTravelSpot(travelSpot);
    }

    @Override
    public int updateTravelSpot(TravelSpot travelSpot) {
        return travelSpotMapper.updateTravelSpot(travelSpot);
    }

    @Override
    public int deleteTravelSpotByIds(Long[] ids) {
        return travelSpotMapper.deleteTravelSpotByIds(ids);
    }

    @Override
    public int deleteTravelSpotById(Long id) {
        return travelSpotMapper.deleteTravelSpotById(id);
    }
}
