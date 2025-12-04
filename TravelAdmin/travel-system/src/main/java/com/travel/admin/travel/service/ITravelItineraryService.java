package com.travel.admin.travel.service;

import java.util.List;
import com.travel.admin.travel.domain.TravelItinerary;

public interface ITravelItineraryService {
    List<TravelItinerary> selectTravelItineraryList(TravelItinerary itinerary);
    TravelItinerary selectTravelItineraryById(Long id);
    int insertTravelItinerary(TravelItinerary itinerary);
    int updateTravelItinerary(TravelItinerary itinerary);
    int deleteTravelItineraryById(Long id);
    int deleteTravelItineraryByIds(Long[] ids);
}
