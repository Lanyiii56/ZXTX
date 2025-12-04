package com.travel.admin.travel.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.travel.admin.common.utils.DateUtils;
import com.travel.admin.travel.domain.TravelOrder;
import com.travel.admin.travel.mapper.TravelOrderMapper;
import com.travel.admin.travel.service.ITravelOrderService;

@Service
public class TravelOrderServiceImpl implements ITravelOrderService
{
    @Autowired
    private TravelOrderMapper travelOrderMapper;

    @Override
    public TravelOrder selectTravelOrderById(Long id) {
        return travelOrderMapper.selectTravelOrderById(id);
    }

    @Override
    public List<TravelOrder> selectTravelOrderList(TravelOrder travelOrder) {
        return travelOrderMapper.selectTravelOrderList(travelOrder);
    }

    @Override
    public int updateTravelOrder(TravelOrder travelOrder) {
        travelOrder.setUpdatedAt(DateUtils.getNowDate());
        return travelOrderMapper.updateTravelOrder(travelOrder);
    }

    @Override
    public int deleteTravelOrderByIds(Long[] ids) {
        return travelOrderMapper.deleteTravelOrderByIds(ids);
    }

    @Override
    public int deleteTravelOrderById(Long id) {
        return travelOrderMapper.deleteTravelOrderById(id);
    }
}
