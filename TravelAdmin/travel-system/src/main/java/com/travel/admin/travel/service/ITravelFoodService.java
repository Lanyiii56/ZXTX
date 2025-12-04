package com.travel.admin.travel.service;

import java.util.List;
import com.travel.admin.travel.domain.TravelFood;

public interface ITravelFoodService
{
    public TravelFood selectTravelFoodById(Long id);
    public List<TravelFood> selectTravelFoodList(TravelFood travelFood);
    public int insertTravelFood(TravelFood travelFood);
    public int updateTravelFood(TravelFood travelFood);
    public int deleteTravelFoodByIds(Long[] ids);
    public int deleteTravelFoodById(Long id);
}
