package com.travel.admin.travel.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.travel.admin.travel.mapper.TravelItineraryMapper;
import com.travel.admin.travel.domain.TravelItinerary;
import com.travel.admin.travel.service.ITravelItineraryService;

@Service
public class TravelItineraryServiceImpl implements ITravelItineraryService {
    @Autowired
    private TravelItineraryMapper itineraryMapper;

    @Override
    public List<TravelItinerary> selectTravelItineraryList(TravelItinerary itinerary) {
        return itineraryMapper.selectTravelItineraryList(itinerary);
    }

    @Override
    public TravelItinerary selectTravelItineraryById(Long id) {
        return itineraryMapper.selectTravelItineraryById(id);
    }

    @Override
    public int insertTravelItinerary(TravelItinerary itinerary) {
        return itineraryMapper.insertTravelItinerary(itinerary);
    }

    @Override
    public int updateTravelItinerary(TravelItinerary itinerary) {
        return itineraryMapper.updateTravelItinerary(itinerary);
    }

    @Override
    public int deleteTravelItineraryById(Long id) {
        return itineraryMapper.deleteTravelItineraryById(id);
    }

    @Override
    public int deleteTravelItineraryByIds(Long[] ids) {
        return itineraryMapper.deleteTravelItineraryByIds(ids);
    }
}
