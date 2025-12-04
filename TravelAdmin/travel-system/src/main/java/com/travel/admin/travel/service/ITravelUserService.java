package com.travel.admin.travel.service;

import java.util.List;
import com.travel.admin.travel.domain.TravelUser;

public interface ITravelUserService
{
    public TravelUser selectTravelUserById(Long id);
    public List<TravelUser> selectTravelUserList(TravelUser travelUser);
    public int insertTravelUser(TravelUser travelUser);
    public int updateTravelUser(TravelUser travelUser);
    public int deleteTravelUserByIds(Long[] ids);
    public int deleteTravelUserById(Long id);
    public boolean checkUsernameUnique(TravelUser travelUser);
}
