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
import com.travel.admin.travel.domain.TravelComment;
import com.travel.admin.travel.service.ITravelCommentService;

@RestController
@RequestMapping("/travel/comment")
public class TravelCommentController extends BaseController
{
    @Autowired
    private ITravelCommentService travelCommentService;

    @PreAuthorize("@ss.hasPermi('travel:comment:list')")
    @GetMapping("/list")
    public TableDataInfo list(TravelComment travelComment) {
        startPage();
        List<TravelComment> list = travelCommentService.selectTravelCommentList(travelComment);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('travel:comment:export')")
    @Log(title = "评论管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TravelComment travelComment) {
        List<TravelComment> list = travelCommentService.selectTravelCommentList(travelComment);
        ExcelUtil<TravelComment> util = new ExcelUtil<TravelComment>(TravelComment.class);
        util.exportExcel(response, list, "评论数据");
    }

    @PreAuthorize("@ss.hasPermi('travel:comment:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(travelCommentService.selectTravelCommentById(id));
    }

    @PreAuthorize("@ss.hasPermi('travel:comment:remove')")
    @Log(title = "评论管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(travelCommentService.deleteTravelCommentByIds(ids));
    }
}
