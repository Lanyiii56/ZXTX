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
import com.travel.admin.travel.domain.TravelSpot;
import com.travel.admin.travel.service.ITravelSpotService;

@RestController
@RequestMapping("/travel/spot")
public class TravelSpotController extends BaseController
{
    @Autowired
    private ITravelSpotService travelSpotService;

    @PreAuthorize("@ss.hasPermi('travel:spot:list')")
    @GetMapping("/list")
    public TableDataInfo list(TravelSpot travelSpot) {
        startPage();
        List<TravelSpot> list = travelSpotService.selectTravelSpotList(travelSpot);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('travel:spot:export')")
    @Log(title = "景点管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TravelSpot travelSpot) {
        List<TravelSpot> list = travelSpotService.selectTravelSpotList(travelSpot);
        ExcelUtil<TravelSpot> util = new ExcelUtil<TravelSpot>(TravelSpot.class);
        util.exportExcel(response, list, "景点数据");
    }

    @PreAuthorize("@ss.hasPermi('travel:spot:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(travelSpotService.selectTravelSpotById(id));
    }

    @PreAuthorize("@ss.hasPermi('travel:spot:add')")
    @Log(title = "景点管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TravelSpot travelSpot) {
        return toAjax(travelSpotService.insertTravelSpot(travelSpot));
    }

    @PreAuthorize("@ss.hasPermi('travel:spot:edit')")
    @Log(title = "景点管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TravelSpot travelSpot) {
        return toAjax(travelSpotService.updateTravelSpot(travelSpot));
    }

    @PreAuthorize("@ss.hasPermi('travel:spot:remove')")
    @Log(title = "景点管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(travelSpotService.deleteTravelSpotByIds(ids));
    }
}
