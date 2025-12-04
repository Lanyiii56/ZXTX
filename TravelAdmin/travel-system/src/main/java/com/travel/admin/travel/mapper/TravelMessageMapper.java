package com.travel.admin.travel.mapper;

import java.util.List;
import com.travel.admin.travel.domain.TravelMessage;

public interface TravelMessageMapper
{
    List<TravelMessage> selectTravelMessageList(TravelMessage travelMessage);
    TravelMessage selectTravelMessageById(Long id);
    int deleteTravelMessageById(Long id);
    int deleteTravelMessageByIds(Long[] ids);
}
