package com.travel.admin.travel.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.travel.admin.travel.domain.TravelComment;
import com.travel.admin.travel.mapper.TravelCommentMapper;
import com.travel.admin.travel.service.ITravelCommentService;

@Service
public class TravelCommentServiceImpl implements ITravelCommentService
{
    @Autowired
    private TravelCommentMapper travelCommentMapper;

    @Override
    public TravelComment selectTravelCommentById(Long id) {
        return travelCommentMapper.selectTravelCommentById(id);
    }

    @Override
    public List<TravelComment> selectTravelCommentList(TravelComment travelComment) {
        return travelCommentMapper.selectTravelCommentList(travelComment);
    }

    @Override
    public int deleteTravelCommentByIds(Long[] ids) {
        return travelCommentMapper.deleteTravelCommentByIds(ids);
    }

    @Override
    public int deleteTravelCommentById(Long id) {
        return travelCommentMapper.deleteTravelCommentById(id);
    }
}
