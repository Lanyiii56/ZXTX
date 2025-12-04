<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch">
      <el-form-item label="订单号" prop="orderNo">
        <el-input v-model="queryParams.orderNo" placeholder="请输入订单号" clearable @keyup.enter.native="handleQuery"/>
      </el-form-item>
      <el-form-item label="订单状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
          <el-option label="待支付" value="0"/>
          <el-option label="已支付" value="1"/>
          <el-option label="已完成" value="2"/>
          <el-option label="已取消" value="3"/>
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5"><el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['travel:order:remove']">删除</el-button></el-col>
      <el-col :span="1.5"><el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['travel:order:export']">导出</el-button></el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="orderList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="ID" align="center" prop="id" width="60" />
      <el-table-column label="订单号" align="center" prop="orderNo" width="180" />
      <el-table-column label="用户ID" align="center" prop="userId" width="80" />
      <el-table-column label="订单类型" align="center" prop="orderType">
        <template slot-scope="scope">
          <span v-if="scope.row.orderType === 'spot'">景点</span>
          <span v-else-if="scope.row.orderType === 'hotel'">酒店</span>
          <span v-else>{{ scope.row.orderType }}</span>
        </template>
      </el-table-column>
      <el-table-column label="金额" align="center" prop="amount" />
      <el-table-column label="状态" align="center" prop="status">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.status === 0" type="warning">待支付</el-tag>
          <el-tag v-else-if="scope.row.status === 1" type="success">已支付</el-tag>
          <el-tag v-else-if="scope.row.status === 2" type="info">已完成</el-tag>
          <el-tag v-else-if="scope.row.status === 3" type="danger">已取消</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="创建时间" align="center" prop="createdAt" width="160" />
      <el-table-column label="操作" align="center" width="150">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['travel:order:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['travel:order:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList"/>

    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="订单号"><el-input v-model="form.orderNo" disabled /></el-form-item>
        <el-form-item label="订单状态" prop="status">
          <el-select v-model="form.status" placeholder="请选择状态" style="width:100%">
            <el-option label="待支付" :value="0"/>
            <el-option label="已支付" :value="1"/>
            <el-option label="已完成" :value="2"/>
            <el-option label="已取消" :value="3"/>
          </el-select>
        </el-form-item>
        <el-form-item label="备注" prop="remark"><el-input v-model="form.remark" type="textarea" :rows="3" /></el-form-item>
      </el-form>
      <div slot="footer"><el-button type="primary" @click="submitForm">确 定</el-button><el-button @click="cancel">取 消</el-button></div>
    </el-dialog>
  </div>
</template>

<script>
import { listOrder, getOrder, delOrder, updateOrder } from "@/api/travel/order";

export default {
  name: "TravelOrder",
  data() {
    return {
      loading: true, ids: [], single: true, multiple: true, showSearch: true, total: 0, orderList: [],
      title: "", open: false,
      queryParams: { pageNum: 1, pageSize: 10, orderNo: null, status: null },
      form: {},
      rules: {}
    };
  },
  created() { this.getList(); },
  methods: {
    getList() {
      this.loading = true;
      listOrder(this.queryParams).then(res => { this.orderList = res.rows; this.total = res.total; this.loading = false; });
    },
    cancel() { this.open = false; this.reset(); },
    reset() { this.form = { id: null, orderNo: null, status: null, remark: null }; this.resetForm("form"); },
    handleQuery() { this.queryParams.pageNum = 1; this.getList(); },
    resetQuery() { this.resetForm("queryForm"); this.handleQuery(); },
    handleSelectionChange(selection) { this.ids = selection.map(item => item.id); this.single = selection.length!==1; this.multiple = !selection.length; },
    handleUpdate(row) { this.reset(); getOrder(row.id || this.ids).then(res => { this.form = res.data; this.open = true; this.title = "修改订单"; }); },
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          updateOrder(this.form).then(res => { this.$modal.msgSuccess("修改成功"); this.open = false; this.getList(); });
        }
      });
    },
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除订单编号为"' + ids + '"的数据项？').then(() => delOrder(ids)).then(() => { this.getList(); this.$modal.msgSuccess("删除成功"); }).catch(() => {});
    },
    handleExport() { this.download('travel/order/export', { ...this.queryParams }, `order_${new Date().getTime()}.xlsx`); }
  }
};
</script>
