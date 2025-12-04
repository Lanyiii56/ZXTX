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
import com.travel.admin.travel.domain.TravelFood;
import com.travel.admin.travel.service.ITravelFoodService;

@RestController
@RequestMapping("/travel/food")
public class TravelFoodController extends BaseController
{
    @Autowired
    private ITravelFoodService travelFoodService;

    @PreAuthorize("@ss.hasPermi('travel:food:list')")
    @GetMapping("/list")
    public TableDataInfo list(TravelFood travelFood) {
        startPage();
        List<TravelFood> list = travelFoodService.selectTravelFoodList(travelFood);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('travel:food:export')")
    @Log(title = "美食管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TravelFood travelFood) {
        List<TravelFood> list = travelFoodService.selectTravelFoodList(travelFood);
        ExcelUtil<TravelFood> util = new ExcelUtil<TravelFood>(TravelFood.class);
        util.exportExcel(response, list, "美食数据");
    }

    @PreAuthorize("@ss.hasPermi('travel:food:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(travelFoodService.selectTravelFoodById(id));
    }

    @PreAuthorize("@ss.hasPermi('travel:food:add')")
    @Log(title = "美食管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TravelFood travelFood) {
        return toAjax(travelFoodService.insertTravelFood(travelFood));
    }

    @PreAuthorize("@ss.hasPermi('travel:food:edit')")
    @Log(title = "美食管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TravelFood travelFood) {
        return toAjax(travelFoodService.updateTravelFood(travelFood));
    }

    @PreAuthorize("@ss.hasPermi('travel:food:remove')")
    @Log(title = "美食管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(travelFoodService.deleteTravelFoodByIds(ids));
    }
}
