package com.travel.admin.travel.service;

import java.util.List;
import com.travel.admin.travel.domain.TravelMessage;

public interface ITravelMessageService
{
    List<TravelMessage> selectTravelMessageList(TravelMessage travelMessage);
    TravelMessage selectTravelMessageById(Long id);
    int deleteTravelMessageById(Long id);
    int deleteTravelMessageByIds(Long[] ids);
}
