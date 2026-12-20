<template>
  <div class="app-container">
    <!-- <gen:begin key="vue-template"> -->
    <!-- 页头：一眼看清「我在哪个页面、这页能干什么」 -->
    <div class="page-head">
      <div class="page-head__main">
        <h2 class="page-title">村民人口档案</h2>
        <p class="page-desc">维护村民人口档案数据，可按条件筛选、编辑与导出</p>
      </div>
      <div class="page-head__meta">
        <span class="meta-pill">{{ total }} 条记录</span>
      </div>
    </div>
    <!-- 列表 -->
    <el-card shadow="never" class="table-card">
      <template #header><div class="card-header">
        <div class="card-title">
          <span class="title">村民人口档案</span>
          <span class="subtitle">共 {{ total }} 条</span>
        </div>
        <div class="card-actions">
          <el-button v-hasPermi="['village_affairs_village_resident:add']" type="primary" icon="Plus" size="small" @click="openDialog()">新增村民人口档案</el-button>
          <el-button icon="Download" size="small" @click="handleExport">导出</el-button>
        </div>
      </div></template>

      <el-table
        v-loading="loading"
        :data="list"
        class="data-table"
        stripe
        header-cell-class-name="table-head-cell"
        empty-text="暂无数据"
      >
        <el-table-column prop="residentName" label="名称" min-width="140" show-overflow-tooltip />
        <el-table-column prop="idCard" label="身份证号" min-width="140" show-overflow-tooltip />
        <el-table-column prop="gender" label="性别" min-width="140" show-overflow-tooltip />
        <el-table-column prop="birthDate" label="日期" width="120" align="center" />
        <el-table-column prop="ethnicity" label="民族" min-width="140" show-overflow-tooltip />
        <el-table-column prop="phone" label="手机号" min-width="140" show-overflow-tooltip />
        <el-table-column prop="education" label="文化程度" min-width="140" show-overflow-tooltip />
        <el-table-column prop="occupation" label="职业" min-width="140" show-overflow-tooltip />
        <el-table-column prop="householdId" label="householdID" width="194" align="right" show-overflow-tooltip />
        <el-table-column prop="villageId" label="villageID" width="166" align="right" show-overflow-tooltip />
        <el-table-column prop="gridId" label="gridID" width="124" align="right" show-overflow-tooltip />
        <el-table-column prop="status" label="状态" min-width="130" show-overflow-tooltip
          :formatter="(row) => dictText('sys_status', row.status)" />
        <el-table-column prop="remark" label="备注" min-width="140" show-overflow-tooltip />
        <el-table-column prop="ownerId" label="责任人" width="110" align="right" show-overflow-tooltip />
        <el-table-column prop="priority" label="优先级" width="110" align="right" show-overflow-tooltip />
        <el-table-column prop="source" label="来源" min-width="140" show-overflow-tooltip />
        <el-table-column prop="version" label="版本" min-width="140" show-overflow-tooltip />
        <el-table-column prop="effectiveDate" label="生效日期" width="120" align="center" />
        <el-table-column prop="expireDate" label="失效日期" width="120" align="center" />
        <el-table-column prop="attachmentCount" label="附件数" width="110" align="right" show-overflow-tooltip />
        <el-table-column prop="updateTime" label="更新时间" width="170" align="center" />
        <el-table-column label="操作" width="216" fixed="right" align="center">
          <template #default="{ row }">
            <el-button type="text" @click="openDetail(row)">详情</el-button>
            <el-button v-hasPermi="['village_affairs_village_resident:edit']" type="text" @click="openDialog(row)">编辑</el-button>
            <el-button v-hasPermi="['village_affairs_village_resident:remove']" type="text" class="danger-btn" @click="handleDelete(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <el-pagination
        class="pagination"
        background
        layout="total, sizes, prev, pager, next, jumper"
        :total="total"
        :page-sizes="[10, 20, 50]"
        :page-size="query.size"
        v-model:current-page="query.page"
        @size-change="handleSizeChange"
        @current-change="fetchList"
      />
    </el-card>

    <!-- 新增/编辑弹窗 -->
    <el-dialog :title="form.id ? '编辑村民人口档案' : '新增村民人口档案'" v-model="dialogVisible" width="760px" top="6vh" class="form-dialog">
      <el-form ref="form" :model="form" :rules="rules" label-width="96px">
        <el-row :gutter="20">
          <el-col :span="12">
        <el-form-item label="名称" prop="residentName">
          <el-input v-model="form.residentName" placeholder="请输入名称" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="身份证号" prop="idCard">
          <el-input v-model="form.idCard" placeholder="请输入身份证号" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="性别" prop="gender">
          <el-input v-model="form.gender" placeholder="请输入性别" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="日期" prop="birthDate">
          <el-date-picker v-model="form.birthDate" type="date" value-format="yyyy-MM-dd" placeholder="请选择日期" style="width: 100%" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="民族" prop="ethnicity">
          <el-input v-model="form.ethnicity" placeholder="请输入民族" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="手机号" prop="phone">
          <el-input v-model="form.phone" placeholder="请输入手机号" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="文化程度" prop="education">
          <el-input v-model="form.education" placeholder="请输入文化程度" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="职业" prop="occupation">
          <el-input v-model="form.occupation" placeholder="请输入职业" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="householdID" prop="householdId">
          <el-input-number v-model="form.householdId" controls-position="right" style="width: 100%" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="villageID" prop="villageId">
          <el-input-number v-model="form.villageId" controls-position="right" style="width: 100%" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="gridID" prop="gridId">
          <el-input-number v-model="form.gridId" controls-position="right" style="width: 100%" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="状态" prop="status">
          <el-select v-model="form.status" placeholder="请选择状态" clearable style="width: 100%">
            <el-option v-for="d in dicts.sys_status || []" :key="d.value" :label="d.label" :value="d.value" />
          </el-select>
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" placeholder="请输入备注" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="责任人" prop="ownerId">
          <el-input-number v-model="form.ownerId" controls-position="right" style="width: 100%" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="优先级" prop="priority">
          <el-input-number v-model="form.priority" controls-position="right" style="width: 100%" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="来源" prop="source">
          <el-input v-model="form.source" placeholder="请输入来源" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="版本" prop="version">
          <el-input v-model="form.version" placeholder="请输入版本" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="生效日期" prop="effectiveDate">
          <el-date-picker v-model="form.effectiveDate" type="date" value-format="yyyy-MM-dd" placeholder="请选择生效日期" style="width: 100%" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="失效日期" prop="expireDate">
          <el-date-picker v-model="form.expireDate" type="date" value-format="yyyy-MM-dd" placeholder="请选择失效日期" style="width: 100%" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="附件数" prop="attachmentCount">
          <el-input-number v-model="form.attachmentCount" controls-position="right" style="width: 100%" />
        </el-form-item>
          </el-col>
        </el-row>
      </el-form>


      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="submitting" @click="submitForm">确定</el-button>
      </template>
    </el-dialog>

    <!-- 详情抽屉（只读）。主子表：宽抽屉 + el-tabs，tab1 主表字段，tab2..N 每张明细一张只读表；
         数据复用 /with-children 一次拉全，不逐 tab 发请求 -->
    <el-drawer title="村民人口档案详情" v-model="detailVisible" size="420px">
      <div class="detail-body">
        <div class="detail-row">
          <span class="detail-label">名称</span>
          <span class="detail-value">{{ detail.residentName }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">身份证号</span>
          <span class="detail-value">{{ detail.idCard }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">性别</span>
          <span class="detail-value">{{ detail.gender }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">日期</span>
          <span class="detail-value">{{ detail.birthDate }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">民族</span>
          <span class="detail-value">{{ detail.ethnicity }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">手机号</span>
          <span class="detail-value">{{ detail.phone }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">文化程度</span>
          <span class="detail-value">{{ detail.education }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">职业</span>
          <span class="detail-value">{{ detail.occupation }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">householdID</span>
          <span class="detail-value">{{ detail.householdId }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">villageID</span>
          <span class="detail-value">{{ detail.villageId }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">gridID</span>
          <span class="detail-value">{{ detail.gridId }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">状态</span>
          <span class="detail-value">{{ dictText('sys_status', detail.status) }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">备注</span>
          <span class="detail-value">{{ detail.remark }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">责任人</span>
          <span class="detail-value">{{ detail.ownerId }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">优先级</span>
          <span class="detail-value">{{ detail.priority }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">来源</span>
          <span class="detail-value">{{ detail.source }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">版本</span>
          <span class="detail-value">{{ detail.version }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">生效日期</span>
          <span class="detail-value">{{ detail.effectiveDate }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">失效日期</span>
          <span class="detail-value">{{ detail.expireDate }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">附件数</span>
          <span class="detail-value">{{ detail.attachmentCount }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">创建时间</span>
          <span class="detail-value">{{ detail.createTime }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">更新时间</span>
          <span class="detail-value">{{ detail.updateTime }}</span>
        </div>
      </div>
    </el-drawer>

    <!-- <gen:end key="vue-template"> -->
  </div>
</template>

<script>
import {
  getVillageResidentList,
  exportVillageResident,
  createVillageResident,
  updateVillageResident,
  deleteVillageResident
} from '@/api/village_resident'
// 字典兜底、唯一性查重、导入失败明细下载都直接用通用 request，不依赖宿主是否提供专用 api 模块
import request from '@/utils/request'

const defaultForm = () => ({
  id: undefined,
  residentName: '',
  idCard: '',
  gender: '',
  birthDate: undefined,
  ethnicity: '',
  phone: '',
  education: '',
  occupation: '',
  householdId: undefined,
  villageId: undefined,
  gridId: undefined,
  status: '',
  remark: '',
  ownerId: undefined,
  priority: undefined,
  source: '',
  version: '',
  effectiveDate: undefined,
  expireDate: undefined,
  attachmentCount: undefined,
})

export default {
  name: 'VillageResident',
  data() {
    return {
      // <gen:begin key="vue-data">
      loading: false,
      list: [],
      total: 0,
      query: { page: 1, size: 10 },
      dialogVisible: false,
      submitting: false,
      detailVisible: false,
      detail: {},
      dicts: { sys_status: [] },
      rules: {
        residentName: [{ max: 128, message: '名称长度不能超过128个字符', trigger: 'blur' }],
        idCard: [{ max: 64, message: '身份证号长度不能超过64个字符', trigger: 'blur' }],
        gender: [{ max: 64, message: '性别长度不能超过64个字符', trigger: 'blur' }],
        ethnicity: [{ max: 64, message: '民族长度不能超过64个字符', trigger: 'blur' }],
        phone: [{ max: 20, message: '手机号长度不能超过20个字符', trigger: 'blur' }],
        education: [{ max: 64, message: '文化程度长度不能超过64个字符', trigger: 'blur' }],
        occupation: [{ max: 64, message: '职业长度不能超过64个字符', trigger: 'blur' }],
        remark: [{ max: 512, message: '备注长度不能超过512个字符', trigger: 'blur' }],
        source: [{ max: 64, message: '来源长度不能超过64个字符', trigger: 'blur' }],
        version: [{ max: 32, message: '版本长度不能超过32个字符', trigger: 'blur' }],
      },
      form: defaultForm()
      // <gen:end key="vue-data">
    }
  },
  created() {
    this.loadDicts()
    this.fetchList()
  },
  methods: {
    // <gen:begin key="vue-methods">
    async loadDicts() {
      const codes = ['sys_status']
      await Promise.all(codes.map(async code => {
        try {
          // 直接走通用 request，不依赖宿主工程是否提供 @/api/dict；
          // 宿主没有字典接口时这里会抛错，下面 catch 把选项降级为空数组，页面照常可用
          const res = await request({ url: '/api/demo/system/dict/data/type/' + code, method: 'get' })
          this.dicts[code] = (res && res.data) || []
        } catch (e) {
          this.dicts[code] = []
        }
      }))
    },
    dictText(code, value) {
      const hit = (this.dicts[code] || []).find(d => String(d.value) === String(value))
      return hit ? hit.label : (value === undefined || value === null ? '' : value)
    },
    async fetchList() {
      this.loading = true
      try {
        const res = await getVillageResidentList(this.query)
        // api 层 getVillageResidentList 以 toPageData 包装：data 里是 {list,total}，不是 MP 原始 {records,total}
        this.list = res.data.list || res.data.records || []
        this.total = res.data.total || 0
      } catch (e) {
        this.list = []
        this.total = 0
      } finally {
        this.loading = false
      }
    },
    handleSearch() {
      this.query.page = 1
      this.fetchList()
    },
    handleReset() {
      this.query = { page: 1, size: this.query.size }
      this.fetchList()
    },
    handleSizeChange(size) {
      this.query.size = size
      this.query.page = 1
      this.fetchList()
    },
    openDetail(row) {
      this.detail = row || {}
      this.detailVisible = true
    },
    openDialog(row) {
      this.form = row ? { ...defaultForm(), ...row } : defaultForm()
      this.dialogVisible = true
      this.$nextTick(() => {
        if (this.$refs.form) this.$refs.form.clearValidate()
      })
    },
    async submitForm() {
      const valid = await this.$refs.form.validate().catch(() => false)
      if (!valid) return
      this.submitting = true
      try {
        if (this.form.id) {
          await updateVillageResident(this.form.id, this.form)
        } else {
          await createVillageResident(this.form)
        }
        this.$message.success(this.form.id ? '更新成功' : '创建成功')
        this.dialogVisible = false
        this.fetchList()
      } catch (e) {
        // 拦截器已提示；V9.17 唯一冲突(400)时按 data.field 把红字落到对应表单项，弹窗不关
        
      } finally {
        this.submitting = false
      }
    },
    handleDelete(row) {
      this.$confirm(`确定删除该村民人口档案吗？`, '提示', { type: 'warning' })
        .then(async () => {
          await deleteVillageResident(row.id)
          this.$message.success('删除成功')
          if (this.list.length === 1 && this.query.page > 1) this.query.page--
          this.fetchList()
        })
        .catch(() => {})
    },
    async handleExport() {
      try {
        const res = await exportVillageResident(this.query)
        const blob = new Blob([res.data], { type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' })
        const url = window.URL.createObjectURL(blob)
        const a = document.createElement('a')
        a.href = url
        a.download = '村民人口档案.xlsx'
        a.click()
        window.URL.revokeObjectURL(url)
      } catch (e) { /* 拦截器已提示 */ }
    }
    // <gen:end key="vue-methods">
    // ===== 以下为手写区：自定义方法写在这里，重新生成不会被覆盖 =====
  }
}
</script>

<style scoped>
/* <gen:begin key="vue-style"> */
/* ===== 语义变量：全局 :global(:root) 兜底 teleport 弹窗，组件根再定义一次保证 scoped 生效 ===== */
:global(:root){
  --app-text: #1f2d50;
  --app-text-secondary: #7c87a3;
  --app-text-placeholder: #9fa8bd;
  --app-primary: #3d6df5;
  --app-primary-soft: #ecf0fe;
  --app-border: #e9eef8;
  --app-bg-hover: #f5f8fe;
  --app-danger: #d64545;
  --app-success: #0f9d58;
  --app-warn: #d98a16;
  --app-mono: ui-monospace, SFMono-Regular, Menlo, Consolas, monospace;
}

.app-container {
  padding: 0;
  background: transparent;

  --app-text: #1f2d50;
  --app-text-secondary: #7c87a3;
  --app-text-placeholder: #9fa8bd;
  --app-primary: #3d6df5;
  --app-primary-soft: #ecf0fe;
  --app-border: #e9eef8;
  --app-bg-hover: #f5f8fe;
  --app-danger: #d64545;
  --app-success: #0f9d58;
  --app-warn: #d98a16;
  --app-mono: ui-monospace, SFMono-Regular, Menlo, Consolas, monospace;
}

/* ===== 页头 ===== */
.page-head {
  display: flex;
  align-items: flex-start;
  justify-content: space-between;
  gap: 16px;
  margin-bottom: 14px;
  padding-bottom: 12px;
  border-bottom: 1px solid var(--app-border);
}

.page-title {
  margin: 0;
  font-size: 21px;
  font-weight: 700;
  color: var(--app-text);
  letter-spacing: 0.2px;
}

.page-desc {
  margin: 6px 0 0;
  font-size: 12px;
  color: var(--app-text-secondary);
}

.page-head__meta {
  display: flex;
  align-items: center;
  gap: 8px;
  padding-top: 4px;
}

.meta-pill {
  padding: 3px 10px;
  border: 1px solid var(--app-border);
  border-radius: 4px;
  background: transparent;
  color: var(--app-primary);
  font-family: var(--app-mono);
  font-size: 12px;
  font-weight: 500;
}

/* ===== 卡片：去阴影，1px 边框建层级 ===== */
.filter-card,
.table-card {
  border: 1px solid var(--app-border);
  border-radius: 6px;
  box-shadow: none;
}

.filter-card {
  margin-bottom: 14px;
}

.filter-card :deep(.el-card__body) {
  padding: 16px 18px 2px;
}

.filter-card :deep(.el-form-item) {
  margin-right: 16px;
  margin-bottom: 14px;
}

.filter-card :deep(.el-form-item__label) {
  color: var(--app-text-secondary);
  font-size: 13px;
}

.table-card :deep(.el-card__header) {
  padding: 12px 18px;
  border-bottom: 1px solid var(--app-border);
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.card-title {
  display: flex;
  align-items: baseline;
}

.card-title .title {
  font-size: 15px;
  font-weight: 700;
  color: var(--app-text);
}

.card-title .subtitle {
  margin-left: 10px;
  font-size: 12px;
  color: var(--app-text-placeholder);
}

.card-actions :deep(.el-button + .el-button) {
  margin-left: 8px;
}

/* ===== 表格 ===== */
.data-table :deep(.table-head-cell) {
  background: var(--app-bg-hover) !important;
  color: var(--app-text-secondary);
  font-weight: 600;
}

.data-table :deep(td) {
  padding: 10px 0;
}

.data-table :deep(.el-table__row:hover > td) {
  background: var(--app-bg-hover);
}

/* 状态标签：色点 + 文字 + 边框三重编码，色点跟随 currentColor */
.data-table :deep(.el-tag) {
  border-radius: 3px;
  border: 1px solid currentColor;
}

.data-table :deep(.el-tag::before) {
  content: '';
  display: inline-block;
  width: 6px;
  height: 6px;
  margin-right: 5px;
  border-radius: 50%;
  background: currentColor;
  vertical-align: 1px;
}

/* 数据列等宽：ID/数字/日期 */
.data-table :deep(.cell) {
  font-variant-numeric: tabular-nums;
}

.data-table :deep(.el-button--text) {
  padding: 3px 6px;
  color: var(--app-primary);
  font-weight: 400;
}

/* ===== 分页：细边框，选中态实心 ===== */
.pagination {
  margin-top: 16px;
  text-align: right;
}

.pagination :deep(.el-pager li) {
  border: 1px solid var(--app-border);
  border-radius: 4px;
  font-family: var(--app-mono);
}

.pagination :deep(.el-pager li.is-active) {
  border-color: var(--app-primary);
  color: var(--app-primary);
}

.danger-btn {
  color: var(--app-danger);
}

/* ===== 子表 / 详情 / 导入 ===== */
.child-bar {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 8px;
}

.child-tip {
  color: var(--app-text-placeholder);
  font-size: 12px;
}

.import-summary {
  margin-bottom: 8px;
}

.import-tpl-tip {
  margin-bottom: 10px;
  padding: 8px 12px;
  background: var(--app-bg-hover);
  border: 1px solid var(--app-border);
  border-radius: 4px;
  font-size: 12px;
  line-height: 1.7;
  color: var(--app-text-secondary);
}

.import-summary .ok {
  color: var(--app-success);
}

.import-summary .bad {
  color: var(--app-danger);
}

.import-fail-box {
  max-height: 200px;
  overflow: auto;
  padding: 8px;
  background: var(--app-bg-hover);
  border: 1px solid var(--app-border);
  border-radius: 4px;
}

.import-fail-head {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 4px;
  font-weight: 600;
}

.import-fail {
  color: var(--app-danger);
  font-size: 12px;
  line-height: 20px;
}

.import-fail-more {
  color: var(--app-text-placeholder);
  font-size: 12px;
}

.child-table {
  margin-bottom: 8px;
}

.detail-body {
  padding: 0 20px;
}

.detail-row {
  display: flex;
  padding: 8px 0;
  border-bottom: 1px solid var(--app-border);
  font-size: 13px;
}

.detail-label {
  width: 110px;
  color: var(--app-text-secondary);
  flex-shrink: 0;
}

.detail-value {
  color: var(--app-text);
  word-break: break-all;
}

.import-result {
  margin-top: 12px;
  font-size: 13px;
}

</style>
<!-- <gen:end key="vue-style"> -->
