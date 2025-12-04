<template>
  <div class="app-container dashboard-container">
    <!-- 统计卡片 -->
    <el-row :gutter="20" class="stat-cards">
      <el-col :xs="12" :sm="8" :md="6" :lg="4">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-icon" style="background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);">
            <i class="el-icon-location-outline"></i>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ overview.spotCount || 0 }}</div>
            <div class="stat-label">景点总数</div>
          </div>
        </el-card>
      </el-col>
      <el-col :xs="12" :sm="8" :md="6" :lg="4">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-icon" style="background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);">
            <i class="el-icon-office-building"></i>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ overview.hotelCount || 0 }}</div>
            <div class="stat-label">酒店总数</div>
          </div>
        </el-card>
      </el-col>
      <el-col :xs="12" :sm="8" :md="6" :lg="4">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-icon" style="background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);">
            <i class="el-icon-food"></i>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ overview.foodCount || 0 }}</div>
            <div class="stat-label">美食总数</div>
          </div>
        </el-card>
      </el-col>
      <el-col :xs="12" :sm="8" :md="6" :lg="4">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-icon" style="background: linear-gradient(135deg, #43e97b 0%, #38f9d7 100%);">
            <i class="el-icon-user"></i>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ overview.userCount || 0 }}</div>
            <div class="stat-label">用户总数</div>
          </div>
        </el-card>
      </el-col>
      <el-col :xs="12" :sm="8" :md="6" :lg="4">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-icon" style="background: linear-gradient(135deg, #fa709a 0%, #fee140 100%);">
            <i class="el-icon-chat-dot-round"></i>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ overview.commentCount || 0 }}</div>
            <div class="stat-label">评论总数</div>
          </div>
        </el-card>
      </el-col>
      <el-col :xs="12" :sm="8" :md="6" :lg="4">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-icon" style="background: linear-gradient(135deg, #a8edea 0%, #fed6e3 100%);">
            <i class="el-icon-s-order"></i>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ overview.orderCount || 0 }}</div>
            <div class="stat-label">订单总数</div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 图表区域 -->
    <el-row :gutter="20" class="chart-row">
      <el-col :xs="24" :lg="12">
        <el-card class="chart-card" shadow="hover">
          <div slot="header" class="chart-header">
            <span>各地区景点分布</span>
          </div>
          <div ref="regionChart" class="chart-container"></div>
        </el-card>
      </el-col>
      <el-col :xs="24" :lg="12">
        <el-card class="chart-card" shadow="hover">
          <div slot="header" class="chart-header">
            <span>景点评分分布</span>
          </div>
          <div ref="ratingChart" class="chart-container"></div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 热门景点和最新评论 -->
    <el-row :gutter="20" class="data-row">
      <el-col :xs="24" :lg="14">
        <el-card class="data-card" shadow="hover">
          <div slot="header" class="chart-header">
            <span>热门景点 TOP10</span>
          </div>
          <el-table :data="topSpots" size="small" stripe>
            <el-table-column label="排名" width="60" align="center">
              <template slot-scope="scope">
                <el-tag :type="scope.$index < 3 ? 'danger' : 'info'" size="small">{{ scope.$index + 1 }}</el-tag>
              </template>
            </el-table-column>
            <el-table-column label="景点名称" prop="name" :show-overflow-tooltip="true" />
            <el-table-column label="所属地区" prop="regionName" width="100" />
            <el-table-column label="评分" width="80" align="center">
              <template slot-scope="scope">
                <span style="color: #ff9900; font-weight: bold;">{{ scope.row.rating || '-' }}</span>
              </template>
            </el-table-column>
            <el-table-column label="评论数" prop="commentCount" width="80" align="center" />
          </el-table>
        </el-card>
      </el-col>
      <el-col :xs="24" :lg="10">
        <el-card class="data-card" shadow="hover">
          <div slot="header" class="chart-header">
            <span>最新评论</span>
          </div>
          <div class="comment-list">
            <div v-for="(item, index) in recentComments" :key="index" class="comment-item">
              <div class="comment-header">
                <span class="comment-user">{{ item.userName || '匿名用户' }}</span>
                <el-rate v-model="item.rating" disabled :max="5" size="small" />
              </div>
              <div class="comment-content">{{ item.content }}</div>
              <div class="comment-footer">
                <span class="comment-spot">{{ item.spotName }}</span>
                <span class="comment-time">{{ item.createdAt }}</span>
              </div>
            </div>
            <el-empty v-if="recentComments.length === 0" description="暂无评论"></el-empty>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import * as echarts from 'echarts'
import { getOverview, getSpotByRegion, getRatingDistribution, getTopSpots, getRecentComments } from "@/api/travel/statistics"

export default {
  name: "TravelDashboard",
  data() {
    return {
      overview: {},
      topSpots: [],
      recentComments: [],
      regionChart: null,
      ratingChart: null
    }
  },
  mounted() {
    this.loadData()
    window.addEventListener('resize', this.handleResize)
  },
  beforeDestroy() {
    window.removeEventListener('resize', this.handleResize)
    if (this.regionChart) this.regionChart.dispose()
    if (this.ratingChart) this.ratingChart.dispose()
  },
  methods: {
    async loadData() {
      try {
        // 加载概览数据
        const overviewRes = await getOverview()
        this.overview = overviewRes.data || {}

        // 加载热门景点
        const topSpotsRes = await getTopSpots()
        this.topSpots = topSpotsRes.data || []

        // 加载最新评论
        const commentsRes = await getRecentComments()
        this.recentComments = commentsRes.data || []

        // 加载图表数据
        this.initRegionChart()
        this.initRatingChart()
      } catch (error) {
        console.error('加载数据失败:', error)
      }
    },
    async initRegionChart() {
      try {
        const res = await getSpotByRegion()
        const data = res.data || []
        
        this.regionChart = echarts.init(this.$refs.regionChart)
        this.regionChart.setOption({
          tooltip: { trigger: 'axis', axisPointer: { type: 'shadow' } },
          grid: { left: '3%', right: '4%', bottom: '3%', containLabel: true },
          xAxis: { 
            type: 'category', 
            data: data.map(item => item.regionName),
            axisLabel: { rotate: 30, interval: 0 }
          },
          yAxis: { type: 'value', name: '景点数量' },
          series: [{
            name: '景点数量',
            type: 'bar',
            data: data.map(item => item.count),
            itemStyle: {
              color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
                { offset: 0, color: '#667eea' },
                { offset: 1, color: '#764ba2' }
              ])
            },
            barWidth: '60%'
          }]
        })
      } catch (error) {
        console.error('加载地区图表失败:', error)
      }
    },
    async initRatingChart() {
      try {
        const res = await getRatingDistribution()
        const data = res.data || []
        
        this.ratingChart = echarts.init(this.$refs.ratingChart)
        this.ratingChart.setOption({
          tooltip: { trigger: 'item', formatter: '{b}: {c} ({d}%)' },
          legend: { orient: 'vertical', left: 'left', top: 'center' },
          series: [{
            name: '评分分布',
            type: 'pie',
            radius: ['40%', '70%'],
            center: ['60%', '50%'],
            avoidLabelOverlap: false,
            itemStyle: { borderRadius: 10, borderColor: '#fff', borderWidth: 2 },
            label: { show: false, position: 'center' },
            emphasis: {
              label: { show: true, fontSize: 16, fontWeight: 'bold' }
            },
            labelLine: { show: false },
            data: data.map(item => ({
              name: item.ratingRange,
              value: item.count
            })),
            color: ['#43e97b', '#4facfe', '#f093fb', '#fa709a', '#ff9a9e']
          }]
        })
      } catch (error) {
        console.error('加载评分图表失败:', error)
      }
    },
    handleResize() {
      if (this.regionChart) this.regionChart.resize()
      if (this.ratingChart) this.ratingChart.resize()
    }
  }
}
</script>

<style scoped>
.dashboard-container {
  padding: 20px;
  background: #f5f7fa;
  min-height: calc(100vh - 84px);
}

.stat-cards {
  margin-bottom: 20px;
}

.stat-card {
  display: flex;
  align-items: center;
  padding: 15px;
  margin-bottom: 15px;
}

.stat-card :deep(.el-card__body) {
  display: flex;
  align-items: center;
  width: 100%;
  padding: 15px;
}

.stat-icon {
  width: 50px;
  height: 50px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 15px;
  flex-shrink: 0;
}

.stat-icon i {
  font-size: 24px;
  color: #fff;
}

.stat-info {
  flex: 1;
}

.stat-value {
  font-size: 24px;
  font-weight: bold;
  color: #303133;
  line-height: 1.2;
}

.stat-label {
  font-size: 13px;
  color: #909399;
  margin-top: 4px;
}

.chart-row, .data-row {
  margin-bottom: 20px;
}

.chart-card, .data-card {
  margin-bottom: 15px;
}

.chart-header {
  font-size: 16px;
  font-weight: 600;
  color: #303133;
}

.chart-container {
  height: 300px;
}

.comment-list {
  max-height: 350px;
  overflow-y: auto;
}

.comment-item {
  padding: 12px 0;
  border-bottom: 1px solid #ebeef5;
}

.comment-item:last-child {
  border-bottom: none;
}

.comment-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 8px;
}

.comment-user {
  font-weight: 600;
  color: #303133;
}

.comment-content {
  font-size: 14px;
  color: #606266;
  line-height: 1.5;
  margin-bottom: 8px;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.comment-footer {
  display: flex;
  justify-content: space-between;
  font-size: 12px;
  color: #909399;
}

.comment-spot {
  color: #409eff;
}
</style>
