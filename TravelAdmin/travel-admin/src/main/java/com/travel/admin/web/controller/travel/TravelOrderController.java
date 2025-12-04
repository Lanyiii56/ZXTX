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
import com.travel.admin.travel.domain.TravelOrder;
import com.travel.admin.travel.service.ITravelOrderService;

@RestController
@RequestMapping("/travel/order")
public class TravelOrderController extends BaseController
{
    @Autowired
    private ITravelOrderService travelOrderService;

    @PreAuthorize("@ss.hasPermi('travel:order:list')")
    @GetMapping("/list")
    public TableDataInfo list(TravelOrder travelOrder) {
        startPage();
        List<TravelOrder> list = travelOrderService.selectTravelOrderList(travelOrder);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('travel:order:export')")
    @Log(title = "订单管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TravelOrder travelOrder) {
        List<TravelOrder> list = travelOrderService.selectTravelOrderList(travelOrder);
        ExcelUtil<TravelOrder> util = new ExcelUtil<TravelOrder>(TravelOrder.class);
        util.exportExcel(response, list, "订单数据");
    }

    @PreAuthorize("@ss.hasPermi('travel:order:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(travelOrderService.selectTravelOrderById(id));
    }

    @PreAuthorize("@ss.hasPermi('travel:order:edit')")
    @Log(title = "订单管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TravelOrder travelOrder) {
        return toAjax(travelOrderService.updateTravelOrder(travelOrder));
    }

    @PreAuthorize("@ss.hasPermi('travel:order:remove')")
    @Log(title = "订单管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(travelOrderService.deleteTravelOrderByIds(ids));
    }
}
