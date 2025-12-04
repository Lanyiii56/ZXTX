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
import com.travel.admin.travel.domain.TravelUser;
import com.travel.admin.travel.service.ITravelUserService;

@RestController
@RequestMapping("/travel/user")
public class TravelUserController extends BaseController
{
    @Autowired
    private ITravelUserService travelUserService;

    @PreAuthorize("@ss.hasPermi('travel:user:list')")
    @GetMapping("/list")
    public TableDataInfo list(TravelUser travelUser) {
        startPage();
        List<TravelUser> list = travelUserService.selectTravelUserList(travelUser);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('travel:user:export')")
    @Log(title = "前台用户", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TravelUser travelUser) {
        List<TravelUser> list = travelUserService.selectTravelUserList(travelUser);
        ExcelUtil<TravelUser> util = new ExcelUtil<TravelUser>(TravelUser.class);
        util.exportExcel(response, list, "用户数据");
    }

    @PreAuthorize("@ss.hasPermi('travel:user:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(travelUserService.selectTravelUserById(id));
    }

    @PreAuthorize("@ss.hasPermi('travel:user:add')")
    @Log(title = "前台用户", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TravelUser travelUser) {
        if (!travelUserService.checkUsernameUnique(travelUser)) {
            return error("新增用户'" + travelUser.getUsername() + "'失败，用户名已存在");
        }
        return toAjax(travelUserService.insertTravelUser(travelUser));
    }

    @PreAuthorize("@ss.hasPermi('travel:user:edit')")
    @Log(title = "前台用户", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TravelUser travelUser) {
        return toAjax(travelUserService.updateTravelUser(travelUser));
    }

    @PreAuthorize("@ss.hasPermi('travel:user:remove')")
    @Log(title = "前台用户", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(travelUserService.deleteTravelUserByIds(ids));
    }
}
