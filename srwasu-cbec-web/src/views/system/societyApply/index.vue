<template>
  <!-- 社会报名管理页面 -->
  <ContentWrap>
    <!-- 搜索栏 -->
    <el-form ref="queryFormRef" :inline="true" :model="queryParams" class="-mb-15px" label-width="100px">
      <el-form-item label="公司名称" prop="companyName">
        <el-input
v-model="queryParams.companyName" class="!w-240px" clearable placeholder="请输入公司名称"
          @keyup.enter="handleQuery" />
      </el-form-item>
      <el-form-item label="项目名称" prop="projectName">
        <el-input
v-model="queryParams.projectName" class="!w-240px" clearable placeholder="请输入项目名称"
          @keyup.enter="handleQuery" />
      </el-form-item>
      <el-form-item label="项目负责人" prop="projectLeader">
        <el-input
v-model="queryParams.projectLeader" class="!w-240px" clearable placeholder="请输入项目负责人"
          @keyup.enter="handleQuery" />
      </el-form-item>
      <el-form-item label="联系方式" prop="phone">
        <el-input
v-model="queryParams.phone" class="!w-240px" clearable placeholder="请输入联系方式"
          @keyup.enter="handleQuery" />
      </el-form-item>
      <el-form-item label="时间范围" prop="dateRange">
        <el-date-picker
v-model="dateRange" type="datetimerange" range-separator="至" start-placeholder="开始时间"
          end-placeholder="结束时间" value-format="YYYY-MM-DD HH:mm:ss" class="!w-400px" />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" class="!w-240px" clearable placeholder="全部">
          <el-option label="全部" :value="''" />
          <el-option label="未审核" :value="0" />
          <el-option label="审核通过" :value="1" />
          <el-option label="拒绝" :value="2" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button @click="handleQuery">
          <Icon class="mr-5px" icon="ep:search" />
          搜索
        </el-button>
        <el-button @click="resetQuery">
          <Icon class="mr-5px" icon="ep:refresh" />
          重置
        </el-button>
      </el-form-item>
    </el-form>
  </ContentWrap>

  <!-- 报名列表表格 -->
  <ContentWrap>
    <el-table v-loading="loading" :data="list" stripe>
      <!-- ID列 -->
      <el-table-column align="center" label="ID" prop="id" width="80" />
      <el-table-column align="center" label="国家" prop="country">
        <template #default="{ row }">
          {{ row.country ? countryCodeToNameZh(row.country) : '' }}
        </template>
      </el-table-column>
      <el-table-column align="center" label="公司名称" prop="companyName" />
      <el-table-column align="center" label="项目名称" prop="projectName" />
      <el-table-column align="center" label="项目负责人" prop="projectLeader" />
      <el-table-column align="center" label="联系方式" prop="phone" />
      <el-table-column align="center" label="邮箱" prop="email" />
      <el-table-column align="center" label="团队承诺书（PDF）">
        <template #default="{ row }">
          <el-button
v-if="row.teamCommitmentUrl" type="primary" link
            @click="downloadFile(row.teamCommitmentUrl)">下载</el-button>
          <span v-else>暂无材料</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="佐证材料（PDF）">
        <template #default="{ row }">
          <el-button
v-if="row.certificateUrl" type="primary" link
            @click="downloadFile(row.certificateUrl)">下载</el-button>
        </template>
      </el-table-column>
      <el-table-column align="center" label="申请时间" prop="updateTime" />
      <el-table-column align="center" label="状态">
        <template #default="{ row }">
          <el-tag :type="statusTagType(row.status)">
            {{ statusText(row.status) }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column align="center" width="200px" label="操作">
        <template #default="scope">
          <el-button link type="primary" @click="openDetail(scope.row)">详情</el-button>
          <el-button link type="danger" @click="handleDelete(scope.row.id)">删除</el-button>
          <el-button
v-if="scope.row.status === 0" link type="success"
            @click="handleReview(scope.row.id, 1)">通过</el-button>
          <el-button
v-if="scope.row.status === 0" link type="danger"
            @click="handleReview(scope.row.id, 2)">拒绝</el-button>
        </template>
      </el-table-column>
    </el-table>
    <!-- 分页组件 -->
    <Pagination
v-model:limit="queryParams.pageSize" v-model:page="queryParams.pageNo" :total="total"
      @pagination="getList" />
  </ContentWrap>
  <!-- 详情弹窗 -->
  <el-dialog v-model="detailVisible" title="报名详情" width="700px">
    <!-- 详情表单，只展示信息 -->
    <el-form :model="detailForm" ref="detailFormRef" label-width="150px" label-position="left">
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="ID">
            <el-input v-model="detailForm.id" disabled />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="申请时间">
            <el-input v-model="detailForm.updateTime" disabled />
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="国家">
            <el-input :value="countryCodeToNameZh(detailForm.country)" disabled />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="公司名称">
            <el-input v-model="detailForm.companyName" disabled />
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="项目名称">
            <el-input v-model="detailForm.projectName" disabled />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="项目负责人">
            <el-input v-model="detailForm.projectLeader" disabled />
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="联系方式">
            <el-input v-model="detailForm.phone" disabled />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="邮箱">
            <el-input v-model="detailForm.email" disabled />
          </el-form-item>
        </el-col>
      </el-row>
      <el-form-item label="佐证材料（PDF）">
        <el-button v-if="detailForm.certificateUrl" type="success" @click="downloadFile(detailForm.certificateUrl)">下载</el-button>
        <span v-else>暂无材料</span>
      </el-form-item>
      <el-form-item label="团队承诺书（PDF）">
        <el-button v-if="detailForm.teamCommitmentUrl" type="success" @click="downloadFile(detailForm.teamCommitmentUrl)">下载</el-button>
        <span v-else>暂无材料</span>
      </el-form-item>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="审核状态">
            <el-tag :type="statusTagType(detailForm.status)">{{ statusText(detailForm.status) }}</el-tag>
          </el-form-item>
        </el-col>
      </el-row>
      <!-- 成员列表 -->
      <el-form-item v-if="detailForm.members && detailForm.members.length > 0" label="成员列表">
        <el-table :data="detailForm.members" border style="width: 100%">
          <el-table-column label="序号" type="index" width="60" align="center" />
          <el-table-column label="姓名" prop="name" align="center" />
          <el-table-column label="国家" prop="country" align="center">
            <template #default="{ row }">
              {{ row.country ? countryCodeToNameZh(row.country) : '' }}
            </template>
          </el-table-column>
        </el-table>
      </el-form-item>
    </el-form>
    <template #footer>
      <el-button @click="detailVisible = false">关闭</el-button>
    </template>
  </el-dialog>
</template>

<script lang="ts" setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getSocialContestPage, deleteSocialContest, reviewSocialContest, getSocialContestVO, getCountryList } from '@/api/system/apply'

// 状态字典映射函数
const statusText = (status: number) => {
  switch (status) {
    case 0: return '未审核'
    case 1: return '审核通过'
    case 2: return '拒绝'
    default: return '-'
  }
}
const statusTagType = (status: number) => {
  switch (status) {
    case 0: return ''
    case 1: return 'success'
    case 2: return 'danger'
    default: return ''
  }
}

// 加载状态
const loading = ref(false)
// 分页总数
const total = ref(0)
// 列表数据
const list = ref<getSocialContestVO[]>([])
// 搜索参数
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  companyName: '',
  projectName: '',
  projectLeader: '',
  phone: '',
  status: '',
  startTime: '',
  endTime: ''
})
const queryFormRef = ref()
const dateRange = ref<[string, string] | undefined>(undefined)

// 详情弹窗相关
const detailVisible = ref(false) // 弹窗显示状态
// 详情表单数据
const detailForm = reactive<getSocialContestVO>({
  id: 0,
  country: '',
  companyName: '',
  projectName: '',
  projectLeader: '',
  phone: '',
  email: '',
  certificateUrl: '',
  teamCommitmentUrl: '',
  status: 0,
  updateTime: '',
  members: []
})

// 获取报名列表
const getList = async () => {
  loading.value = true
  try {
    const res = await getSocialContestPage(queryParams)
    list.value = res.list as getSocialContestVO[] || []
    total.value = res.total || 0
  } finally {
    loading.value = false
  }
}

// 搜索操作
const handleQuery = () => {
  queryParams.pageNo = 1
  if (Array.isArray(dateRange.value) && dateRange.value.length === 2) {
    queryParams.startTime = dateRange.value[0] || ''
    queryParams.endTime = dateRange.value[1] || ''
  } else {
    queryParams.startTime = ''
    queryParams.endTime = ''
  }
  getList()
}

// 重置搜索表单
const resetQuery = () => {
  queryFormRef.value.resetFields()
  dateRange.value = undefined
  handleQuery()
}

// 打开详情弹窗，获取详情数据
const openDetail = async (row: getSocialContestVO) => {
  Object.assign(detailForm, row)
  detailVisible.value = true
}

// 审核操作（通过/拒绝）
const handleReview = async (id: number, status: number) => {
  await ElMessageBox.confirm(`确定要${status === 1 ? '通过' : '拒绝'}该报名吗？`, '提示', { type: status === 1 ? 'success' : 'warning' })
  await reviewSocialContest({ id, status })
  if (status === 1) {
    ElMessage.success('操作成功，已发送邮件通知')
  } else {
    ElMessage.success('操作成功')
  }
  getList()
}

// 删除操作，带二次确认
const handleDelete = async (id: number) => {
  await ElMessageBox.confirm('确定要删除该报名吗？', '提示', { type: 'warning' })
  await deleteSocialContest(id)
  ElMessage.success('删除成功')
  getList()
}

// 文件下载
const downloadFile = (url: string) => {
  window.open(url, '_blank')
}

// 初始化国家列表
const countryList = ref<any[]>([])

// 页面初始化加载
onMounted(async () => {
  countryList.value = await getCountryList()
  getList()
})

// 国家code转中文名
const countryCodeToNameZh = (code: string) => {
  if (!code) return ''
  const found = countryList.value.find(item => item.countryCode === code)
  return found ? found.countryNameZh : code
}
</script>
