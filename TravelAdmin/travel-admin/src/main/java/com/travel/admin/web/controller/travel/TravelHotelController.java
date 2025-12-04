package com.travel.admin.web.controller.travel;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import com.travel.admin.common.annotation.Log;
import com.travel.admin.common.core.controller.BaseController;
import com.travel.admin.common.core.domain.AjaxResult;
import com.travel.admin.common.core.page.TableDataInfo;
import com.travel.admin.common.enums.BusinessType;
import com.travel.admin.common.utils.poi.ExcelUtil;
import com.travel.admin.travel.domain.TravelHotel;
import com.travel.admin.travel.service.ITravelHotelService;

@RestController
@RequestMapping("/travel/hotel")
public class TravelHotelController extends BaseController
{
    @Autowired
    private ITravelHotelService travelHotelService;

    @PreAuthorize("@ss.hasPermi('travel:hotel:list')")
    @GetMapping("/list")
    public TableDataInfo list(TravelHotel travelHotel) {
        startPage();
        List<TravelHotel> list = travelHotelService.selectTravelHotelList(travelHotel);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('travel:hotel:export')")
    @Log(title = "酒店管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TravelHotel travelHotel) {
        List<TravelHotel> list = travelHotelService.selectTravelHotelList(travelHotel);
        ExcelUtil<TravelHotel> util = new ExcelUtil<TravelHotel>(TravelHotel.class);
        util.exportExcel(response, list, "酒店数据");
    }

    @PreAuthorize("@ss.hasPermi('travel:hotel:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(travelHotelService.selectTravelHotelById(id));
    }

    @PreAuthorize("@ss.hasPermi('travel:hotel:add')")
    @Log(title = "酒店管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TravelHotel travelHotel) {
        return toAjax(travelHotelService.insertTravelHotel(travelHotel));
    }

    @PreAuthorize("@ss.hasPermi('travel:hotel:edit')")
    @Log(title = "酒店管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TravelHotel travelHotel) {
        return toAjax(travelHotelService.updateTravelHotel(travelHotel));
    }

    @PreAuthorize("@ss.hasPermi('travel:hotel:remove')")
    @Log(title = "酒店管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(travelHotelService.deleteTravelHotelByIds(ids));
    }
}
