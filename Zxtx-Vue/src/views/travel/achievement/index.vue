<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch">
      <el-form-item label="用户名" prop="userName">
        <el-input v-model="queryParams.userName" placeholder="请输入用户名" clearable @keyup.enter.native="handleQuery"/>
      </el-form-item>
      <el-form-item label="成就名称" prop="achievementName">
        <el-input v-model="queryParams.achievementName" placeholder="请输入成就名称" clearable @keyup.enter.native="handleQuery"/>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5"><el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['travel:achievement:add']">新增</el-button></el-col>
      <el-col :span="1.5"><el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['travel:achievement:remove']">删除</el-button></el-col>
      <el-col :span="1.5"><el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['travel:achievement:export']">导出</el-button></el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="achievementList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="ID" align="center" prop="id" width="60" />
      <el-table-column label="用户" align="center" prop="userName" width="120">
        <template slot-scope="scope">{{ scope.row.userName || '用户#' + scope.row.userId }}</template>
      </el-table-column>
      <el-table-column label="成就图标" align="center" width="80">
        <template slot-scope="scope">
          <span style="font-size: 24px;">{{ scope.row.achievementIcon || '🏆' }}</span>
        </template>
      </el-table-column>
      <el-table-column label="成就ID" align="center" prop="achievementId" width="120" />
      <el-table-column label="成就名称" align="center" prop="achievementName" :show-overflow-tooltip="true" />
      <el-table-column label="解锁时间" align="center" prop="unlockedAt" width="160" />
      <el-table-column label="操作" align="center" width="150">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['travel:achievement:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['travel:achievement:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList"/>

    <!-- 添加/修改对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="用户ID" prop="userId"><el-input-number v-model="form.userId" :min="1" placeholder="请输入用户ID" style="width: 100%;" /></el-form-item>
        <el-form-item label="成就ID" prop="achievementId"><el-input v-model="form.achievementId" placeholder="请输入成就ID" /></el-form-item>
        <el-form-item label="成就名称" prop="achievementName"><el-input v-model="form.achievementName" placeholder="请输入成就名称" /></el-form-item>
        <el-form-item label="成就图标" prop="achievementIcon"><el-input v-model="form.achievementIcon" placeholder="请输入成就图标(emoji)" /></el-form-item>
      </el-form>
      <div slot="footer"><el-button type="primary" @click="submitForm">确 定</el-button><el-button @click="cancel">取 消</el-button></div>
    </el-dialog>
  </div>
</template>

<script>
import { listAchievement, getAchievement, addAchievement, updateAchievement, delAchievement } from "@/api/travel/achievement";

export default {
  name: "TravelAchievement",
  data() {
    return {
      loading: true, ids: [], single: true, multiple: true, showSearch: true, total: 0, achievementList: [],
      title: "", open: false,
      queryParams: { pageNum: 1, pageSize: 10, userName: null, achievementName: null },
      form: {},
      rules: {
        userId: [{ required: true, message: "用户ID不能为空", trigger: "blur" }],
        achievementId: [{ required: true, message: "成就ID不能为空", trigger: "blur" }],
        achievementName: [{ required: true, message: "成就名称不能为空", trigger: "blur" }]
      }
    };
  },
  created() { this.getList(); },
  methods: {
    getList() {
      this.loading = true;
      listAchievement(this.queryParams).then(res => { this.achievementList = res.rows; this.total = res.total; this.loading = false; });
    },
    cancel() { this.open = false; this.reset(); },
    reset() { this.form = { id: null, userId: null, achievementId: null, achievementName: null, achievementIcon: null }; this.resetForm("form"); },
    handleQuery() { this.queryParams.pageNum = 1; this.getList(); },
    resetQuery() { this.resetForm("queryForm"); this.handleQuery(); },
    handleSelectionChange(selection) { this.ids = selection.map(item => item.id); this.single = selection.length!==1; this.multiple = !selection.length; },
    handleAdd() { this.reset(); this.open = true; this.title = "添加成就"; },
    handleUpdate(row) { this.reset(); getAchievement(row.id || this.ids).then(res => { this.form = res.data; this.open = true; this.title = "修改成就"; }); },
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) { updateAchievement(this.form).then(res => { this.$modal.msgSuccess("修改成功"); this.open = false; this.getList(); }); }
          else { addAchievement(this.form).then(res => { this.$modal.msgSuccess("新增成功"); this.open = false; this.getList(); }); }
        }
      });
    },
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除该成就记录？').then(() => delAchievement(ids)).then(() => { this.getList(); this.$modal.msgSuccess("删除成功"); }).catch(() => {});
    },
    handleExport() { this.download('travel/achievement/export', { ...this.queryParams }, `achievement_${new Date().getTime()}.xlsx`); }
  }
};
</script>
