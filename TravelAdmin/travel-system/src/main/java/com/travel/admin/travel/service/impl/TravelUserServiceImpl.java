package com.travel.admin.travel.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.travel.admin.common.constant.UserConstants;
import com.travel.admin.common.utils.DateUtils;
import com.travel.admin.common.utils.StringUtils;
import com.travel.admin.travel.domain.TravelUser;
import com.travel.admin.travel.mapper.TravelUserMapper;
import com.travel.admin.travel.service.ITravelUserService;

@Service
public class TravelUserServiceImpl implements ITravelUserService
{
    @Autowired
    private TravelUserMapper travelUserMapper;

    @Override
    public TravelUser selectTravelUserById(Long id) {
        return travelUserMapper.selectTravelUserById(id);
    }

    @Override
    public List<TravelUser> selectTravelUserList(TravelUser travelUser) {
        return travelUserMapper.selectTravelUserList(travelUser);
    }

    @Override
    public int insertTravelUser(TravelUser travelUser) {
        travelUser.setCreateTime(DateUtils.getNowDate());
        return travelUserMapper.insertTravelUser(travelUser);
    }

    @Override
    public int updateTravelUser(TravelUser travelUser) {
        travelUser.setUpdateTime(DateUtils.getNowDate());
        return travelUserMapper.updateTravelUser(travelUser);
    }

    @Override
    public int deleteTravelUserByIds(Long[] ids) {
        return travelUserMapper.deleteTravelUserByIds(ids);
    }

    @Override
    public int deleteTravelUserById(Long id) {
        return travelUserMapper.deleteTravelUserById(id);
    }

    @Override
    public boolean checkUsernameUnique(TravelUser travelUser) {
        Long id = StringUtils.isNull(travelUser.getId()) ? -1L : travelUser.getId();
        TravelUser info = travelUserMapper.checkUsernameUnique(travelUser.getUsername());
        if (StringUtils.isNotNull(info) && info.getId().longValue() != id.longValue()) {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }
}
