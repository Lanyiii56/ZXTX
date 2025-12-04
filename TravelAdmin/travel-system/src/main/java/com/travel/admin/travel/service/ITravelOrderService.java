package com.travel.admin.travel.service;

import java.util.List;
import com.travel.admin.travel.domain.TravelOrder;

public interface ITravelOrderService
{
    public TravelOrder selectTravelOrderById(Long id);
    public List<TravelOrder> selectTravelOrderList(TravelOrder travelOrder);
    public int updateTravelOrder(TravelOrder travelOrder);
    public int deleteTravelOrderByIds(Long[] ids);
    public int deleteTravelOrderById(Long id);
}
