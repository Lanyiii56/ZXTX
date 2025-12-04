<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch">
      <el-form-item label="发送者" prop="senderName">
        <el-input v-model="queryParams.senderName" placeholder="请输入发送者" clearable @keyup.enter.native="handleQuery"/>
      </el-form-item>
      <el-form-item label="接收者" prop="receiverName">
        <el-input v-model="queryParams.receiverName" placeholder="请输入接收者" clearable @keyup.enter.native="handleQuery"/>
      </el-form-item>
      <el-form-item label="消息类型" prop="type">
        <el-select v-model="queryParams.type" placeholder="请选择类型" clearable>
          <el-option label="文本" value="text"/>
          <el-option label="图片" value="image"/>
          <el-option label="系统" value="system"/>
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5"><el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['travel:message:remove']">删除</el-button></el-col>
      <el-col :span="1.5"><el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['travel:message:export']">导出</el-button></el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="messageList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="ID" align="center" prop="id" width="60" />
      <el-table-column label="发送者" align="center" prop="senderName" width="120" />
      <el-table-column label="接收者" align="center" prop="receiverName" width="120" />
      <el-table-column label="消息内容" align="left" prop="content" :show-overflow-tooltip="true" min-width="200" />
      <el-table-column label="类型" align="center" width="80">
        <template slot-scope="scope">
          <el-tag size="small" :type="scope.row.type === 'system' ? 'warning' : ''">{{ scope.row.type || '文本' }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="已读" align="center" width="80">
        <template slot-scope="scope">
          <el-tag size="small" :type="scope.row.isRead ? 'success' : 'info'">{{ scope.row.isRead ? '已读' : '未读' }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="发送时间" align="center" prop="createTime" width="160" />
      <el-table-column label="操作" align="center" width="100">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['travel:message:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList"/>
  </div>
</template>

<script>
import { listMessage, delMessage } from "@/api/travel/message";

export default {
  name: "Message",
  data() {
    return {
      loading: true, ids: [], multiple: true, showSearch: true, total: 0, messageList: [],
      queryParams: { pageNum: 1, pageSize: 10, senderName: null, receiverName: null, type: null }
    };
  },
  created() { this.getList(); },
  methods: {
    getList() {
      this.loading = true;
      listMessage(this.queryParams).then(res => { 
        this.messageList = res.rows; 
        this.total = res.total; 
        this.loading = false; 
      });
    },
    handleQuery() { this.queryParams.pageNum = 1; this.getList(); },
    resetQuery() { this.resetForm("queryForm"); this.handleQuery(); },
    handleSelectionChange(selection) { this.ids = selection.map(item => item.id); this.multiple = !selection.length; },
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除消息编号为"' + ids + '"的数据项？').then(() => delMessage(ids)).then(() => { 
        this.getList(); 
        this.$modal.msgSuccess("删除成功"); 
      }).catch(() => {});
    },
    handleExport() { this.download('travel/message/export', { ...this.queryParams }, `message_${new Date().getTime()}.xlsx`); }
  }
};
</script>
