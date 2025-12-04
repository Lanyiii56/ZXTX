package com.travel.admin.travel.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.travel.admin.travel.mapper.TravelFavoriteMapper;
import com.travel.admin.travel.domain.TravelFavorite;
import com.travel.admin.travel.service.ITravelFavoriteService;

@Service
public class TravelFavoriteServiceImpl implements ITravelFavoriteService {
    @Autowired
    private TravelFavoriteMapper favoriteMapper;

    @Override
    public List<TravelFavorite> selectTravelFavoriteList(TravelFavorite favorite) {
        return favoriteMapper.selectTravelFavoriteList(favorite);
    }

    @Override
    public TravelFavorite selectTravelFavoriteById(Long id) {
        return favoriteMapper.selectTravelFavoriteById(id);
    }

    @Override
    public int insertTravelFavorite(TravelFavorite favorite) {
        return favoriteMapper.insertTravelFavorite(favorite);
    }

    @Override
    public int deleteTravelFavoriteById(Long id) {
        return favoriteMapper.deleteTravelFavoriteById(id);
    }

    @Override
    public int deleteTravelFavoriteByIds(Long[] ids) {
        return favoriteMapper.deleteTravelFavoriteByIds(ids);
    }
}
