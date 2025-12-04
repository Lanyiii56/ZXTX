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
import com.travel.admin.travel.domain.TravelAchievement;
import com.travel.admin.travel.service.ITravelAchievementService;

@RestController
@RequestMapping("/travel/achievement")
public class TravelAchievementController extends BaseController {
    @Autowired
    private ITravelAchievementService achievementService;

    @PreAuthorize("@ss.hasPermi('travel:achievement:list')")
    @GetMapping("/list")
    public TableDataInfo list(TravelAchievement achievement) {
        startPage();
        List<TravelAchievement> list = achievementService.selectTravelAchievementList(achievement);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('travel:achievement:export')")
    @Log(title = "用户成就", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(TravelAchievement achievement, javax.servlet.http.HttpServletResponse response) {
        List<TravelAchievement> list = achievementService.selectTravelAchievementList(achievement);
        ExcelUtil<TravelAchievement> util = new ExcelUtil<>(TravelAchievement.class);
        util.exportExcel(response, list, "用户成就数据");
    }

    @PreAuthorize("@ss.hasPermi('travel:achievement:query')")
    @GetMapping("/{id}")
    public AjaxResult getInfo(@PathVariable Long id) {
        return success(achievementService.selectTravelAchievementById(id));
    }

    @PreAuthorize("@ss.hasPermi('travel:achievement:add')")
    @Log(title = "用户成就", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TravelAchievement achievement) {
        return toAjax(achievementService.insertTravelAchievement(achievement));
    }

    @PreAuthorize("@ss.hasPermi('travel:achievement:edit')")
    @Log(title = "用户成就", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TravelAchievement achievement) {
        return toAjax(achievementService.updateTravelAchievement(achievement));
    }

    @PreAuthorize("@ss.hasPermi('travel:achievement:remove')")
    @Log(title = "用户成就", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(achievementService.deleteTravelAchievementByIds(ids));
    }
}
