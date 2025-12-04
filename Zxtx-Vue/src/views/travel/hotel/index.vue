<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch">
      <el-form-item label="酒店名称" prop="name">
        <el-input v-model="queryParams.name" placeholder="请输入酒店名称" clearable @keyup.enter.native="handleQuery"/>
      </el-form-item>
      <el-form-item label="所属地区" prop="regionId">
        <el-select v-model="queryParams.regionId" placeholder="请选择地区" clearable filterable>
          <el-option v-for="item in regionList" :key="item.id" :label="item.name" :value="item.id"/>
        </el-select>
      </el-form-item>
      <el-form-item label="星级" prop="stars">
        <el-select v-model="queryParams.stars" placeholder="请选择星级" clearable>
          <el-option v-for="i in 5" :key="i" :label="i + '星'" :value="i"/>
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5"><el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['travel:hotel:add']">新增</el-button></el-col>
      <el-col :span="1.5"><el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['travel:hotel:remove']">删除</el-button></el-col>
      <el-col :span="1.5"><el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['travel:hotel:export']">导出</el-button></el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="hotelList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="ID" align="center" prop="id" width="60" />
      <el-table-column label="图片" align="center" width="80">
        <template slot-scope="scope">
          <el-image v-if="scope.row.imageUrl" :src="scope.row.imageUrl" :preview-src-list="[scope.row.imageUrl]" style="width: 50px; height: 50px; border-radius: 4px;" fit="cover"/>
          <span v-else>-</span>
        </template>
      </el-table-column>
      <el-table-column label="酒店名称" align="center" prop="name" :show-overflow-tooltip="true" min-width="150" />
      <el-table-column label="所属地区" align="center" prop="regionName" width="100" />
      <el-table-column label="价格区间" align="center" width="120">
        <template slot-scope="scope">
          <span>¥{{ scope.row.priceMin || 0 }} - ¥{{ scope.row.priceMax || 0 }}</span>
        </template>
      </el-table-column>
      <el-table-column label="星级" align="center" width="120">
        <template slot-scope="scope">
          <el-rate v-model="scope.row.stars" disabled :max="5" :colors="['#F7BA2A', '#F7BA2A', '#F7BA2A']"/>
        </template>
      </el-table-column>
      <el-table-column label="评分" align="center" width="80">
        <template slot-scope="scope">
          <el-tag :type="scope.row.rating >= 4.5 ? 'success' : scope.row.rating >= 4 ? '' : 'warning'" size="small">
            {{ scope.row.rating || '-' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="联系电话" align="center" prop="phone" width="120" :show-overflow-tooltip="true" />
      <el-table-column label="状态" align="center" width="80">
        <template slot-scope="scope">
          <el-switch v-model="scope.row.status" active-value="0" inactive-value="1" @change="handleStatusChange(scope.row)"/>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" width="150">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['travel:hotel:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['travel:hotel:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList"/>

    <el-dialog :title="title" :visible.sync="open" width="750px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="酒店名称" prop="name"><el-input v-model="form.name" placeholder="请输入酒店名称" /></el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属地区" prop="regionId">
              <el-select v-model="form.regionId" placeholder="请选择地区" style="width:100%" filterable>
                <el-option v-for="item in regionList" :key="item.id" :label="item.name" :value="item.id"/>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="酒店描述" prop="description"><el-input v-model="form.description" type="textarea" :rows="3" placeholder="请输入酒店描述" /></el-form-item>
        <el-form-item label="地址" prop="address"><el-input v-model="form.address" placeholder="请输入详细地址" /></el-form-item>
        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="最低价格" prop="priceMin"><el-input-number v-model="form.priceMin" :precision="0" :min="0" style="width:100%" /></el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="最高价格" prop="priceMax"><el-input-number v-model="form.priceMax" :precision="0" :min="0" style="width:100%" /></el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="星级" prop="stars">
              <el-rate v-model="form.stars" :max="5" style="margin-top: 8px;"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="联系电话" prop="phone"><el-input v-model="form.phone" placeholder="如: 010-12345678" /></el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="入住时间" prop="checkInTime"><el-input v-model="form.checkInTime" placeholder="如: 14:00" /></el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="退房时间" prop="checkOutTime"><el-input v-model="form.checkOutTime" placeholder="如: 12:00" /></el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="纬度" prop="latitude"><el-input-number v-model="form.latitude" :precision="6" :min="-90" :max="90" style="width:100%" /></el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="经度" prop="longitude"><el-input-number v-model="form.longitude" :precision="6" :min="-180" :max="180" style="width:100%" /></el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="图片地址" prop="imageUrl">
          <el-input v-model="form.imageUrl" placeholder="请输入图片URL地址" />
          <div v-if="form.imageUrl" style="margin-top: 10px;">
            <el-image :src="form.imageUrl" style="width: 200px; height: 120px; border-radius: 4px;" fit="cover" :preview-src-list="[form.imageUrl]"/>
          </div>
        </el-form-item>
        <el-form-item label="设施服务" prop="facilities">
          <el-input v-model="form.facilities" type="textarea" :rows="2" placeholder="JSON格式，如：[&quot;免费WiFi&quot;,&quot;停车场&quot;,&quot;健身房&quot;]" />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio label="0">正常</el-radio>
            <el-radio label="1">停用</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      <div slot="footer"><el-button type="primary" @click="submitForm">确 定</el-button><el-button @click="cancel">取 消</el-button></div>
    </el-dialog>
  </div>
</template>

<script>
import { listHotel, getHotel, delHotel, addHotel, updateHotel } from "@/api/travel/hotel";
import { listAllRegion } from "@/api/travel/region";

export default {
  name: "Hotel",
  data() {
    return {
      loading: true, ids: [], single: true, multiple: true, showSearch: true, total: 0, hotelList: [], regionList: [],
      title: "", open: false,
      queryParams: { pageNum: 1, pageSize: 10, name: null, regionId: null, stars: null },
      form: {},
      rules: { 
        name: [{ required: true, message: "酒店名称不能为空", trigger: "blur" }],
        regionId: [{ required: true, message: "请选择所属地区", trigger: "change" }]
      }
    };
  },
  created() { this.getList(); this.getRegionList(); },
  methods: {
    getList() {
      this.loading = true;
      listHotel(this.queryParams).then(res => { 
        this.hotelList = res.rows; 
        this.total = res.total; 
        this.loading = false; 
      });
    },
    getRegionList() { listAllRegion({}).then(res => { this.regionList = res.data; }); },
    cancel() { this.open = false; this.reset(); },
    reset() { 
      this.form = { 
        id: null, regionId: null, name: null, description: null, address: null, 
        priceMin: 0, priceMax: 0, stars: 3, phone: null, imageUrl: null,
        latitude: null, longitude: null, facilities: null, checkInTime: '14:00', checkOutTime: '12:00', status: "0"
      }; 
      this.resetForm("form"); 
    },
    handleQuery() { this.queryParams.pageNum = 1; this.getList(); },
    resetQuery() { this.resetForm("queryForm"); this.handleQuery(); },
    handleSelectionChange(selection) { this.ids = selection.map(item => item.id); this.single = selection.length!==1; this.multiple = !selection.length; },
    handleAdd() { this.reset(); this.open = true; this.title = "添加酒店"; },
    handleUpdate(row) { 
      this.reset(); 
      getHotel(row.id || this.ids).then(res => { 
        this.form = res.data; 
        this.open = true; 
        this.title = "修改酒店"; 
      }); 
    },
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) { 
            updateHotel(this.form).then(res => { 
              this.$modal.msgSuccess("修改成功"); 
              this.open = false; 
              this.getList(); 
            }); 
          } else { 
            addHotel(this.form).then(res => { 
              this.$modal.msgSuccess("新增成功"); 
              this.open = false; 
              this.getList(); 
            }); 
          }
        }
      });
    },
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除酒店编号为"' + ids + '"的数据项？').then(() => delHotel(ids)).then(() => { 
        this.getList(); 
        this.$modal.msgSuccess("删除成功"); 
      }).catch(() => {});
    },
    handleStatusChange(row) {
      let text = row.status === "0" ? "启用" : "停用";
      this.$modal.confirm('确认要' + text + '"' + row.name + '"吗？').then(() => {
        return updateHotel({ id: row.id, status: row.status });
      }).then(() => {
        this.$modal.msgSuccess(text + "成功");
      }).catch(() => {
        row.status = row.status === "0" ? "1" : "0";
      });
    },
    handleExport() { this.download('travel/hotel/export', { ...this.queryParams }, `hotel_${new Date().getTime()}.xlsx`); }
  }
};
</script>
