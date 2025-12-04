package com.travel.admin.travel.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.travel.admin.common.utils.DateUtils;
import com.travel.admin.travel.domain.TravelFood;
import com.travel.admin.travel.mapper.TravelFoodMapper;
import com.travel.admin.travel.service.ITravelFoodService;

@Service
public class TravelFoodServiceImpl implements ITravelFoodService
{
    @Autowired
    private TravelFoodMapper travelFoodMapper;

    @Override
    public TravelFood selectTravelFoodById(Long id) {
        return travelFoodMapper.selectTravelFoodById(id);
    }

    @Override
    public List<TravelFood> selectTravelFoodList(TravelFood travelFood) {
        return travelFoodMapper.selectTravelFoodList(travelFood);
    }

    @Override
    public int insertTravelFood(TravelFood travelFood) {
        travelFood.setCreateTime(DateUtils.getNowDate());
        return travelFoodMapper.insertTravelFood(travelFood);
    }

    @Override
    public int updateTravelFood(TravelFood travelFood) {
        return travelFoodMapper.updateTravelFood(travelFood);
    }

    @Override
    public int deleteTravelFoodByIds(Long[] ids) {
        return travelFoodMapper.deleteTravelFoodByIds(ids);
    }

    @Override
    public int deleteTravelFoodById(Long id) {
        return travelFoodMapper.deleteTravelFoodById(id);
    }
}
