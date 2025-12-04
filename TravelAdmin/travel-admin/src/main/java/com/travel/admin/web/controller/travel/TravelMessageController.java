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
import com.travel.admin.travel.domain.TravelMessage;
import com.travel.admin.travel.service.ITravelMessageService;

/**
 * 消息管理Controller
 */
@RestController
@RequestMapping("/travel/message")
public class TravelMessageController extends BaseController
{
    @Autowired
    private ITravelMessageService travelMessageService;

    @PreAuthorize("@ss.hasPermi('travel:message:list')")
    @GetMapping("/list")
    public TableDataInfo list(TravelMessage travelMessage) {
        startPage();
        List<TravelMessage> list = travelMessageService.selectTravelMessageList(travelMessage);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('travel:message:export')")
    @Log(title = "消息管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TravelMessage travelMessage) {
        List<TravelMessage> list = travelMessageService.selectTravelMessageList(travelMessage);
        ExcelUtil<TravelMessage> util = new ExcelUtil<TravelMessage>(TravelMessage.class);
        util.exportExcel(response, list, "消息数据");
    }

    @PreAuthorize("@ss.hasPermi('travel:message:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(travelMessageService.selectTravelMessageById(id));
    }

    @PreAuthorize("@ss.hasPermi('travel:message:remove')")
    @Log(title = "消息管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(travelMessageService.deleteTravelMessageByIds(ids));
    }
}
