<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch">
      <el-form-item label="景点名称" prop="spotName">
        <el-input v-model="queryParams.spotName" placeholder="请输入景点名称" clearable @keyup.enter.native="handleQuery"/>
      </el-form-item>
      <el-form-item label="用户名" prop="userName">
        <el-input v-model="queryParams.userName" placeholder="请输入用户名" clearable @keyup.enter.native="handleQuery"/>
      </el-form-item>
      <el-form-item label="评分" prop="rating">
        <el-select v-model="queryParams.rating" placeholder="请选择评分" clearable>
          <el-option v-for="i in 5" :key="i" :label="i + '星'" :value="i"/>
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5"><el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['travel:comment:remove']">删除</el-button></el-col>
      <el-col :span="1.5"><el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['travel:comment:export']">导出</el-button></el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="commentList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="ID" align="center" prop="id" width="60" />
      <el-table-column label="景点" align="center" width="150">
        <template slot-scope="scope">
          <span>{{ scope.row.spotName || '景点#' + scope.row.spotId }}</span>
        </template>
      </el-table-column>
      <el-table-column label="用户" align="center" width="120">
        <template slot-scope="scope">
          <span>{{ scope.row.userName || '用户#' + scope.row.userId }}</span>
        </template>
      </el-table-column>
      <el-table-column label="评论内容" align="left" prop="content" :show-overflow-tooltip="true" min-width="200" />
      <el-table-column label="评分" align="center" width="130">
        <template slot-scope="scope">
          <el-rate v-model="scope.row.rating" disabled :max="5" :colors="['#99A9BF', '#F7BA2A', '#FF9900']"/>
        </template>
      </el-table-column>
      <el-table-column label="点赞数" align="center" width="80">
        <template slot-scope="scope">
          <el-tag size="small" type="danger">{{ scope.row.likes || 0 }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="评论时间" align="center" prop="createdAt" width="160" />
      <el-table-column label="操作" align="center" width="120">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-view" @click="handleView(scope.row)">查看</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['travel:comment:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList"/>

    <!-- 评论详情对话框 -->
    <el-dialog title="评论详情" :visible.sync="viewOpen" width="500px" append-to-body>
      <el-descriptions :column="1" border>
        <el-descriptions-item label="评论ID">{{ viewData.id }}</el-descriptions-item>
        <el-descriptions-item label="景点">{{ viewData.spotName || '景点#' + viewData.spotId }}</el-descriptions-item>
        <el-descriptions-item label="用户">{{ viewData.userName || '用户#' + viewData.userId }}</el-descriptions-item>
        <el-descriptions-item label="评分">
          <el-rate v-model="viewData.rating" disabled :max="5"/>
        </el-descriptions-item>
        <el-descriptions-item label="评论内容">{{ viewData.content }}</el-descriptions-item>
        <el-descriptions-item label="点赞数">{{ viewData.likes || 0 }}</el-descriptions-item>
        <el-descriptions-item label="评论时间">{{ viewData.createdAt }}</el-descriptions-item>
        <el-descriptions-item label="回复用户" v-if="viewData.replyToUserName">{{ viewData.replyToUserName }}</el-descriptions-item>
      </el-descriptions>
      <div slot="footer"><el-button @click="viewOpen = false">关 闭</el-button></div>
    </el-dialog>
  </div>
</template>

<script>
import { listComment, delComment } from "@/api/travel/comment";

export default {
  name: "Comment",
  data() {
    return {
      loading: true, ids: [], single: true, multiple: true, showSearch: true, total: 0, commentList: [],
      queryParams: { pageNum: 1, pageSize: 10, spotName: null, userName: null, rating: null },
      viewOpen: false,
      viewData: {}
    };
  },
  created() { this.getList(); },
  methods: {
    getList() {
      this.loading = true;
      listComment(this.queryParams).then(res => { 
        this.commentList = res.rows; 
        this.total = res.total; 
        this.loading = false; 
      });
    },
    handleQuery() { this.queryParams.pageNum = 1; this.getList(); },
    resetQuery() { this.resetForm("queryForm"); this.handleQuery(); },
    handleSelectionChange(selection) { this.ids = selection.map(item => item.id); this.single = selection.length!==1; this.multiple = !selection.length; },
    handleView(row) {
      this.viewData = row;
      this.viewOpen = true;
    },
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除评论编号为"' + ids + '"的数据项？').then(() => delComment(ids)).then(() => { 
        this.getList(); 
        this.$modal.msgSuccess("删除成功"); 
      }).catch(() => {});
    },
    handleExport() { this.download('travel/comment/export', { ...this.queryParams }, `comment_${new Date().getTime()}.xlsx`); }
  }
};
</script>
