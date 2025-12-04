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
import com.travel.admin.travel.domain.TravelFavorite;
import com.travel.admin.travel.service.ITravelFavoriteService;

@RestController
@RequestMapping("/travel/favorite")
public class TravelFavoriteController extends BaseController {
    @Autowired
    private ITravelFavoriteService favoriteService;

    @PreAuthorize("@ss.hasPermi('travel:favorite:list')")
    @GetMapping("/list")
    public TableDataInfo list(TravelFavorite favorite) {
        startPage();
        List<TravelFavorite> list = favoriteService.selectTravelFavoriteList(favorite);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('travel:favorite:export')")
    @Log(title = "景点收藏", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(TravelFavorite favorite, javax.servlet.http.HttpServletResponse response) {
        List<TravelFavorite> list = favoriteService.selectTravelFavoriteList(favorite);
        ExcelUtil<TravelFavorite> util = new ExcelUtil<>(TravelFavorite.class);
        util.exportExcel(response, list, "景点收藏数据");
    }

    @PreAuthorize("@ss.hasPermi('travel:favorite:query')")
    @GetMapping("/{id}")
    public AjaxResult getInfo(@PathVariable Long id) {
        return success(favoriteService.selectTravelFavoriteById(id));
    }

    @PreAuthorize("@ss.hasPermi('travel:favorite:remove')")
    @Log(title = "景点收藏", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(favoriteService.deleteTravelFavoriteByIds(ids));
    }
}
