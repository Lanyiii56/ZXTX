package com.travel.admin.travel.mapper;

import java.util.List;
import com.travel.admin.travel.domain.TravelFood;

public interface TravelFoodMapper
{
    public TravelFood selectTravelFoodById(Long id);
    public List<TravelFood> selectTravelFoodList(TravelFood travelFood);
    public int insertTravelFood(TravelFood travelFood);
    public int updateTravelFood(TravelFood travelFood);
    public int deleteTravelFoodById(Long id);
    public int deleteTravelFoodByIds(Long[] ids);
}
