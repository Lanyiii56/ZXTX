<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch">
      <el-form-item label="用户名" prop="userName">
        <el-input v-model="queryParams.userName" placeholder="请输入用户名" clearable @keyup.enter.native="handleQuery"/>
      </el-form-item>
      <el-form-item label="行程名称" prop="name">
        <el-input v-model="queryParams.name" placeholder="请输入行程名称" clearable @keyup.enter.native="handleQuery"/>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5"><el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['travel:itinerary:remove']">删除</el-button></el-col>
      <el-col :span="1.5"><el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['travel:itinerary:export']">导出</el-button></el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="itineraryList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="ID" align="center" prop="id" width="60" />
      <el-table-column label="用户" align="center" prop="userName" width="120">
        <template slot-scope="scope">{{ scope.row.userName || '用户#' + scope.row.userId }}</template>
      </el-table-column>
      <el-table-column label="行程名称" align="center" prop="name" :show-overflow-tooltip="true" />
      <el-table-column label="创建时间" align="center" prop="createTime" width="160" />
      <el-table-column label="更新时间" align="center" prop="updateTime" width="160" />
      <el-table-column label="操作" align="center" width="150">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-view" @click="handleView(scope.row)">查看</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['travel:itinerary:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList"/>

    <!-- 行程详情对话框 -->
    <el-dialog title="行程详情" :visible.sync="detailOpen" width="700px" append-to-body>
      <el-descriptions :column="2" border>
        <el-descriptions-item label="行程名称">{{ detailData.name }}</el-descriptions-item>
        <el-descriptions-item label="用户">{{ detailData.userName }}</el-descriptions-item>
        <el-descriptions-item label="创建时间">{{ detailData.createTime }}</el-descriptions-item>
        <el-descriptions-item label="更新时间">{{ detailData.updateTime }}</el-descriptions-item>
      </el-descriptions>
      <div style="margin-top: 15px;">
        <h4>行程数据：</h4>
        <el-card shadow="never" style="max-height: 400px; overflow-y: auto;">
          <pre style="white-space: pre-wrap; word-wrap: break-word; font-size: 12px;">{{ formatItineraryData(detailData.itineraryData) }}</pre>
        </el-card>
      </div>
      <div slot="footer"><el-button @click="detailOpen = false">关 闭</el-button></div>
    </el-dialog>
  </div>
</template>

<script>
import { listItinerary, getItinerary, delItinerary } from "@/api/travel/itinerary";

export default {
  name: "TravelItinerary",
  data() {
    return {
      loading: true, ids: [], multiple: true, showSearch: true, total: 0, itineraryList: [],
      queryParams: { pageNum: 1, pageSize: 10, userName: null, name: null },
      detailOpen: false, detailData: {}
    };
  },
  created() { this.getList(); },
  methods: {
    getList() {
      this.loading = true;
      listItinerary(this.queryParams).then(res => { this.itineraryList = res.rows; this.total = res.total; this.loading = false; });
    },
    handleQuery() { this.queryParams.pageNum = 1; this.getList(); },
    resetQuery() { this.resetForm("queryForm"); this.handleQuery(); },
    handleSelectionChange(selection) { this.ids = selection.map(item => item.id); this.multiple = !selection.length; },
    handleView(row) {
      getItinerary(row.id).then(res => { this.detailData = res.data; this.detailOpen = true; });
    },
    formatItineraryData(data) {
      if (!data) return '无数据';
      try { return JSON.stringify(JSON.parse(data), null, 2); }
      catch { return data; }
    },
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除该行程记录？').then(() => delItinerary(ids)).then(() => { this.getList(); this.$modal.msgSuccess("删除成功"); }).catch(() => {});
    },
    handleExport() { this.download('travel/itinerary/export', { ...this.queryParams }, `itinerary_${new Date().getTime()}.xlsx`); }
  }
};
</script>
