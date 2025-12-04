package com.travel.admin.travel.service;

import java.util.List;
import com.travel.admin.travel.domain.TravelFavorite;

public interface ITravelFavoriteService {
    List<TravelFavorite> selectTravelFavoriteList(TravelFavorite favorite);
    TravelFavorite selectTravelFavoriteById(Long id);
    int insertTravelFavorite(TravelFavorite favorite);
    int deleteTravelFavoriteById(Long id);
    int deleteTravelFavoriteByIds(Long[] ids);
}
