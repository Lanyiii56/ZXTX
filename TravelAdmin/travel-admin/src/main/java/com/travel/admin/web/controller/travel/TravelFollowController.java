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
import com.travel.admin.travel.domain.TravelFollow;
import com.travel.admin.travel.service.ITravelFollowService;

/**
 * 关注管理Controller
 */
@RestController
@RequestMapping("/travel/follow")
public class TravelFollowController extends BaseController
{
    @Autowired
    private ITravelFollowService travelFollowService;

    @PreAuthorize("@ss.hasPermi('travel:follow:list')")
    @GetMapping("/list")
    public TableDataInfo list(TravelFollow travelFollow) {
        startPage();
        List<TravelFollow> list = travelFollowService.selectTravelFollowList(travelFollow);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('travel:follow:export')")
    @Log(title = "关注管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TravelFollow travelFollow) {
        List<TravelFollow> list = travelFollowService.selectTravelFollowList(travelFollow);
        ExcelUtil<TravelFollow> util = new ExcelUtil<TravelFollow>(TravelFollow.class);
        util.exportExcel(response, list, "关注数据");
    }

    @PreAuthorize("@ss.hasPermi('travel:follow:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(travelFollowService.selectTravelFollowById(id));
    }

    @PreAuthorize("@ss.hasPermi('travel:follow:remove')")
    @Log(title = "关注管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(travelFollowService.deleteTravelFollowByIds(ids));
    }
}
