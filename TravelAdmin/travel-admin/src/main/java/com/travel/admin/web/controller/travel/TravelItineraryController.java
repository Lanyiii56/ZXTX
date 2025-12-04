package com.travel.admin.web.controller.travel;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import com.travel.admin.common.annotation.Log;
import com.travel.admin.common.core.controller.BaseController;
import com.travel.admin.common.core.domain.AjaxResult;
import com.travel.admin.common.core.page.TableDataInfo;
import com.travel.admin.common.enums.BusinessType;
import com.travel.admin.common.utils.poi.ExcelUtil;
import com.travel.admin.travel.domain.TravelItinerary;
import com.travel.admin.travel.service.ITravelItineraryService;

@RestController
@RequestMapping("/travel/itinerary")
public class TravelItineraryController extends BaseController {
    @Autowired
    private ITravelItineraryService itineraryService;

    @PreAuthorize("@ss.hasPermi('travel:itinerary:list')")
    @GetMapping("/list")
    public TableDataInfo list(TravelItinerary itinerary) {
        startPage();
        List<TravelItinerary> list = itineraryService.selectTravelItineraryList(itinerary);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('travel:itinerary:export')")
    @Log(title = "行程收藏", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(TravelItinerary itinerary, javax.servlet.http.HttpServletResponse response) {
        List<TravelItinerary> list = itineraryService.selectTravelItineraryList(itinerary);
        ExcelUtil<TravelItinerary> util = new ExcelUtil<>(TravelItinerary.class);
        util.exportExcel(response, list, "行程收藏数据");
    }

    @PreAuthorize("@ss.hasPermi('travel:itinerary:query')")
    @GetMapping("/{id}")
    public AjaxResult getInfo(@PathVariable Long id) {
        return success(itineraryService.selectTravelItineraryById(id));
    }

    @PreAuthorize("@ss.hasPermi('travel:itinerary:edit')")
    @Log(title = "行程收藏", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TravelItinerary itinerary) {
        return toAjax(itineraryService.updateTravelItinerary(itinerary));
    }

    @PreAuthorize("@ss.hasPermi('travel:itinerary:remove')")
    @Log(title = "行程收藏", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(itineraryService.deleteTravelItineraryByIds(ids));
    }
}
