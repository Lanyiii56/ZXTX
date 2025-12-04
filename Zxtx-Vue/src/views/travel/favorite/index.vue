<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch">
      <el-form-item label="用户名" prop="userName">
        <el-input v-model="queryParams.userName" placeholder="请输入用户名" clearable @keyup.enter.native="handleQuery"/>
      </el-form-item>
      <el-form-item label="景点名称" prop="spotName">
        <el-input v-model="queryParams.spotName" placeholder="请输入景点名称" clearable @keyup.enter.native="handleQuery"/>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5"><el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['travel:favorite:remove']">删除</el-button></el-col>
      <el-col :span="1.5"><el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['travel:favorite:export']">导出</el-button></el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="favoriteList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="ID" align="center" prop="id" width="60" />
      <el-table-column label="用户" align="center" prop="userName" width="120">
        <template slot-scope="scope">{{ scope.row.userName || '用户#' + scope.row.userId }}</template>
      </el-table-column>
      <el-table-column label="景点" align="center" prop="spotName" :show-overflow-tooltip="true">
        <template slot-scope="scope">{{ scope.row.spotName || '景点#' + scope.row.spotId }}</template>
      </el-table-column>
      <el-table-column label="收藏时间" align="center" prop="createTime" width="160" />
      <el-table-column label="操作" align="center" width="100">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['travel:favorite:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList"/>
  </div>
</template>

<script>
import { listFavorite, delFavorite } from "@/api/travel/favorite";

export default {
  name: "TravelFavorite",
  data() {
    return {
      loading: true, ids: [], multiple: true, showSearch: true, total: 0, favoriteList: [],
      queryParams: { pageNum: 1, pageSize: 10, userName: null, spotName: null }
    };
  },
  created() { this.getList(); },
  methods: {
    getList() {
      this.loading = true;
      listFavorite(this.queryParams).then(res => { this.favoriteList = res.rows; this.total = res.total; this.loading = false; });
    },
    handleQuery() { this.queryParams.pageNum = 1; this.getList(); },
    resetQuery() { this.resetForm("queryForm"); this.handleQuery(); },
    handleSelectionChange(selection) { this.ids = selection.map(item => item.id); this.multiple = !selection.length; },
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除该收藏记录？').then(() => delFavorite(ids)).then(() => { this.getList(); this.$modal.msgSuccess("删除成功"); }).catch(() => {});
    },
    handleExport() { this.download('travel/favorite/export', { ...this.queryParams }, `favorite_${new Date().getTime()}.xlsx`); }
  }
};
</script>
