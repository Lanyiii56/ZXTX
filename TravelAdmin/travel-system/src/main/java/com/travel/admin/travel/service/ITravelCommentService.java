package com.travel.admin.travel.service;

import java.util.List;
import com.travel.admin.travel.domain.TravelComment;

public interface ITravelCommentService
{
    public TravelComment selectTravelCommentById(Long id);
    public List<TravelComment> selectTravelCommentList(TravelComment travelComment);
    public int deleteTravelCommentByIds(Long[] ids);
    public int deleteTravelCommentById(Long id);
}
