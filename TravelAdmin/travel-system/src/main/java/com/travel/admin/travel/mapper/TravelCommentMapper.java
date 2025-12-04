package com.travel.admin.travel.mapper;

import java.util.List;
import com.travel.admin.travel.domain.TravelComment;

public interface TravelCommentMapper
{
    public TravelComment selectTravelCommentById(Long id);
    public List<TravelComment> selectTravelCommentList(TravelComment travelComment);
    public int deleteTravelCommentById(Long id);
    public int deleteTravelCommentByIds(Long[] ids);
}
