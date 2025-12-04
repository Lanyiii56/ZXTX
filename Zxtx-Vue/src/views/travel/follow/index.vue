<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch">
      <el-form-item label="关注者" prop="followerName">
        <el-input v-model="queryParams.followerName" placeholder="请输入关注者" clearable @keyup.enter.native="handleQuery"/>
      </el-form-item>
      <el-form-item label="被关注者" prop="followingName">
        <el-input v-model="queryParams.followingName" placeholder="请输入被关注者" clearable @keyup.enter.native="handleQuery"/>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5"><el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['travel:follow:remove']">删除</el-button></el-col>
      <el-col :span="1.5"><el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['travel:follow:export']">导出</el-button></el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="followList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="ID" align="center" prop="id" width="60" />
      <el-table-column label="关注者" align="center" prop="followerName" width="150">
        <template slot-scope="scope">
          <span>{{ scope.row.followerName || '用户#' + scope.row.followerId }}</span>
        </template>
      </el-table-column>
      <el-table-column label="被关注者" align="center" prop="followingName" width="150">
        <template slot-scope="scope">
          <span>{{ scope.row.followingName || '用户#' + scope.row.followingId }}</span>
        </template>
      </el-table-column>
      <el-table-column label="关注时间" align="center" prop="createTime" width="180" />
      <el-table-column label="操作" align="center" width="100">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['travel:follow:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList"/>
  </div>
</template>

<script>
import { listFollow, delFollow } from "@/api/travel/follow";

export default {
  name: "Follow",
  data() {
    return {
      loading: true, ids: [], multiple: true, showSearch: true, total: 0, followList: [],
      queryParams: { pageNum: 1, pageSize: 10, followerName: null, followingName: null }
    };
  },
  created() { this.getList(); },
  methods: {
    getList() {
      this.loading = true;
      listFollow(this.queryParams).then(res => { 
        this.followList = res.rows; 
        this.total = res.total; 
        this.loading = false; 
      });
    },
    handleQuery() { this.queryParams.pageNum = 1; this.getList(); },
    resetQuery() { this.resetForm("queryForm"); this.handleQuery(); },
    handleSelectionChange(selection) { this.ids = selection.map(item => item.id); this.multiple = !selection.length; },
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除关注编号为"' + ids + '"的数据项？').then(() => delFollow(ids)).then(() => { 
        this.getList(); 
        this.$modal.msgSuccess("删除成功"); 
      }).catch(() => {});
    },
    handleExport() { this.download('travel/follow/export', { ...this.queryParams }, `follow_${new Date().getTime()}.xlsx`); }
  }
};
</script>
