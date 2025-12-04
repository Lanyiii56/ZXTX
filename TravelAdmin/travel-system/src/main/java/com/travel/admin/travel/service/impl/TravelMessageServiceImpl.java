package com.travel.admin.travel.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.travel.admin.travel.mapper.TravelMessageMapper;
import com.travel.admin.travel.domain.TravelMessage;
import com.travel.admin.travel.service.ITravelMessageService;

@Service
public class TravelMessageServiceImpl implements ITravelMessageService
{
    @Autowired
    private TravelMessageMapper travelMessageMapper;

    @Override
    public List<TravelMessage> selectTravelMessageList(TravelMessage travelMessage) {
        return travelMessageMapper.selectTravelMessageList(travelMessage);
    }

    @Override
    public TravelMessage selectTravelMessageById(Long id) {
        return travelMessageMapper.selectTravelMessageById(id);
    }

    @Override
    public int deleteTravelMessageById(Long id) {
        return travelMessageMapper.deleteTravelMessageById(id);
    }

    @Override
    public int deleteTravelMessageByIds(Long[] ids) {
        return travelMessageMapper.deleteTravelMessageByIds(ids);
    }
}
