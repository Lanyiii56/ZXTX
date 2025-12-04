package com.travel.admin.web.controller.travel;

import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;
import com.travel.admin.common.core.controller.BaseController;
import com.travel.admin.common.core.domain.AjaxResult;

/**
 * 旅游数据统计控制器
 */
@RestController
@RequestMapping("/travel/statistics")
public class TravelStatisticsController extends BaseController {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    /**
     * 获取统计概览数据
     */
    @GetMapping("/overview")
    public AjaxResult getOverview() {
        Map<String, Object> result = new HashMap<>();
        
        // 景点统计
        Integer spotCount = jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM travel_spot WHERE status = '0' OR status IS NULL", Integer.class);
        result.put("spotCount", spotCount != null ? spotCount : 0);
        
        // 酒店统计
        Integer hotelCount = jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM travel_hotel WHERE status = '0' OR status IS NULL", Integer.class);
        result.put("hotelCount", hotelCount != null ? hotelCount : 0);
        
        // 美食统计
        Integer foodCount = jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM travel_food WHERE status = '0' OR status IS NULL", Integer.class);
        result.put("foodCount", foodCount != null ? foodCount : 0);
        
        // 用户统计
        Integer userCount = jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM travel_user", Integer.class);
        result.put("userCount", userCount != null ? userCount : 0);
        
        // 评论统计
        Integer commentCount = jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM travel_comment", Integer.class);
        result.put("commentCount", commentCount != null ? commentCount : 0);
        
        // 订单统计
        Integer orderCount = jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM travel_order", Integer.class);
        result.put("orderCount", orderCount != null ? orderCount : 0);
        
        // 地区统计
        Integer regionCount = jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM travel_region", Integer.class);
        result.put("regionCount", regionCount != null ? regionCount : 0);
        
        return success(result);
    }

    /**
     * 获取各地区景点数量统计
     */
    @GetMapping("/spot-by-region")
    public AjaxResult getSpotByRegion() {
        return success(jdbcTemplate.queryForList(
            "SELECT r.name as regionName, COUNT(s.id) as count " +
            "FROM travel_region r " +
            "LEFT JOIN travel_spot s ON r.id = s.region_id " +
            "GROUP BY r.id, r.name " +
            "HAVING count > 0 " +
            "ORDER BY count DESC " +
            "LIMIT 10"
        ));
    }

    /**
     * 获取评分分布统计
     */
    @GetMapping("/rating-distribution")
    public AjaxResult getRatingDistribution() {
        return success(jdbcTemplate.queryForList(
            "SELECT " +
            "CASE " +
            "  WHEN rating >= 4.5 THEN '4.5-5.0' " +
            "  WHEN rating >= 4.0 THEN '4.0-4.5' " +
            "  WHEN rating >= 3.5 THEN '3.5-4.0' " +
            "  WHEN rating >= 3.0 THEN '3.0-3.5' " +
            "  ELSE '3.0以下' " +
            "END as ratingRange, " +
            "COUNT(*) as count " +
            "FROM travel_spot " +
            "WHERE rating IS NOT NULL " +
            "GROUP BY ratingRange " +
            "ORDER BY ratingRange DESC"
        ));
    }

    /**
     * 获取热门景点TOP10
     */
    @GetMapping("/top-spots")
    public AjaxResult getTopSpots() {
        return success(jdbcTemplate.queryForList(
            "SELECT s.id, s.name, s.rating, s.comment_count as commentCount, r.name as regionName " +
            "FROM travel_spot s " +
            "LEFT JOIN travel_region r ON s.region_id = r.id " +
            "WHERE s.status = '0' OR s.status IS NULL " +
            "ORDER BY s.rating DESC, s.comment_count DESC " +
            "LIMIT 10"
        ));
    }

    /**
     * 获取最新评论
     */
    @GetMapping("/recent-comments")
    public AjaxResult getRecentComments() {
        return success(jdbcTemplate.queryForList(
            "SELECT c.id, c.content, c.rating, c.created_at as createdAt, " +
            "s.name as spotName, u.username as userName " +
            "FROM travel_comment c " +
            "LEFT JOIN travel_spot s ON c.spot_id = s.id " +
            "LEFT JOIN travel_user u ON c.user_id = u.id " +
            "ORDER BY c.created_at DESC " +
            "LIMIT 5"
        ));
    }
}
