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
import com.travel.admin.travel.domain.TravelRegion;
import com.travel.admin.travel.service.ITravelRegionService;

@RestController
@RequestMapping("/travel/region")
public class TravelRegionController extends BaseController
{
    @Autowired
    private ITravelRegionService travelRegionService;

    @PreAuthorize("@ss.hasPermi('travel:region:list')")
    @GetMapping("/list")
    public TableDataInfo list(TravelRegion travelRegion) {
        startPage();
        List<TravelRegion> list = travelRegionService.selectTravelRegionList(travelRegion);
        return getDataTable(list);
    }

    @GetMapping("/listAll")
    public AjaxResult listAll(TravelRegion travelRegion) {
        List<TravelRegion> list = travelRegionService.selectTravelRegionList(travelRegion);
        return success(list);
    }

    @PreAuthorize("@ss.hasPermi('travel:region:export')")
    @Log(title = "地区管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TravelRegion travelRegion) {
        List<TravelRegion> list = travelRegionService.selectTravelRegionList(travelRegion);
        ExcelUtil<TravelRegion> util = new ExcelUtil<TravelRegion>(TravelRegion.class);
        util.exportExcel(response, list, "地区数据");
    }

    @PreAuthorize("@ss.hasPermi('travel:region:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(travelRegionService.selectTravelRegionById(id));
    }

    @PreAuthorize("@ss.hasPermi('travel:region:add')")
    @Log(title = "地区管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TravelRegion travelRegion) {
        return toAjax(travelRegionService.insertTravelRegion(travelRegion));
    }

    @PreAuthorize("@ss.hasPermi('travel:region:edit')")
    @Log(title = "地区管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TravelRegion travelRegion) {
        return toAjax(travelRegionService.updateTravelRegion(travelRegion));
    }

    @PreAuthorize("@ss.hasPermi('travel:region:remove')")
    @Log(title = "地区管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(travelRegionService.deleteTravelRegionByIds(ids));
    }
}
