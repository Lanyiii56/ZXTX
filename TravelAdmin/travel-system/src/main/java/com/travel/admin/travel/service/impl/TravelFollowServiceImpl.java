package com.travel.admin.travel.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.travel.admin.travel.mapper.TravelFollowMapper;
import com.travel.admin.travel.domain.TravelFollow;
import com.travel.admin.travel.service.ITravelFollowService;

@Service
public class TravelFollowServiceImpl implements ITravelFollowService
{
    @Autowired
    private TravelFollowMapper travelFollowMapper;

    @Override
    public List<TravelFollow> selectTravelFollowList(TravelFollow travelFollow) {
        return travelFollowMapper.selectTravelFollowList(travelFollow);
    }

    @Override
    public TravelFollow selectTravelFollowById(Long id) {
        return travelFollowMapper.selectTravelFollowById(id);
    }

    @Override
    public int deleteTravelFollowById(Long id) {
        return travelFollowMapper.deleteTravelFollowById(id);
    }

    @Override
    public int deleteTravelFollowByIds(Long[] ids) {
        return travelFollowMapper.deleteTravelFollowByIds(ids);
    }
}
