package com.travel.admin.travel.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.travel.admin.common.utils.DateUtils;
import com.travel.admin.travel.domain.TravelRegion;
import com.travel.admin.travel.mapper.TravelRegionMapper;
import com.travel.admin.travel.service.ITravelRegionService;

@Service
public class TravelRegionServiceImpl implements ITravelRegionService
{
    @Autowired
    private TravelRegionMapper travelRegionMapper;

    @Override
    public TravelRegion selectTravelRegionById(Long id) {
        return travelRegionMapper.selectTravelRegionById(id);
    }

    @Override
    public List<TravelRegion> selectTravelRegionList(TravelRegion travelRegion) {
        return travelRegionMapper.selectTravelRegionList(travelRegion);
    }

    @Override
    public int insertTravelRegion(TravelRegion travelRegion) {
        travelRegion.setCreateTime(DateUtils.getNowDate());
        return travelRegionMapper.insertTravelRegion(travelRegion);
    }

    @Override
    public int updateTravelRegion(TravelRegion travelRegion) {
        return travelRegionMapper.updateTravelRegion(travelRegion);
    }

    @Override
    public int deleteTravelRegionByIds(Long[] ids) {
        return travelRegionMapper.deleteTravelRegionByIds(ids);
    }

    @Override
    public int deleteTravelRegionById(Long id) {
        return travelRegionMapper.deleteTravelRegionById(id);
    }
}
