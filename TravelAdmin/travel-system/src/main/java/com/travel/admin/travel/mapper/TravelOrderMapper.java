package com.travel.admin.travel.mapper;

import java.util.List;
import com.travel.admin.travel.domain.TravelOrder;

public interface TravelOrderMapper
{
    public TravelOrder selectTravelOrderById(Long id);
    public List<TravelOrder> selectTravelOrderList(TravelOrder travelOrder);
    public int insertTravelOrder(TravelOrder travelOrder);
    public int updateTravelOrder(TravelOrder travelOrder);
    public int deleteTravelOrderById(Long id);
    public int deleteTravelOrderByIds(Long[] ids);
}
