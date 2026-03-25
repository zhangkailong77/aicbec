<template>
  <ContentWrap>
    <!-- 搜索栏 -->
    <el-form ref="queryFormRef" :inline="true" :model="queryParams" class="-mb-15px" label-width="100px">
      <el-form-item label="学校名称" prop="schoolName">
        <el-input
v-model="queryParams.schoolName" class="!w-240px" clearable placeholder="请输入学校名称"
          @keyup.enter="handleQuery" />
      </el-form-item>
      <el-form-item label="团队名称" prop="teamName">
        <el-input
v-model="queryParams.teamName" class="!w-240px" clearable placeholder="请输入团队名称"
          @keyup.enter="handleQuery" />
      </el-form-item>
      <el-form-item label="队长姓名" prop="leaderName">
        <el-input
v-model="queryParams.leaderName" class="!w-240px" clearable placeholder="请输入队长姓名"
          @keyup.enter="handleQuery" />
      </el-form-item>
      <el-form-item label="队长国家" prop="leaderCountry">
        <el-select v-model="queryParams.leaderCountry" class="!w-240px" clearable placeholder="请选择国家">
          <el-option
v-for="item in countryList" :key="item.countryCode" :label="item.countryNameZh"
            :value="item.countryCode" />
        </el-select>
      </el-form-item>
      <el-form-item label="队长手机" prop="leaderPhone">
        <el-input
v-model="queryParams.leaderPhone" class="!w-240px" clearable placeholder="请输入队长手机"
          @keyup.enter="handleQuery" />
      </el-form-item>
      <el-form-item label="队长邮箱" prop="leaderEmail">
        <el-input
v-model="queryParams.leaderEmail" class="!w-240px" clearable placeholder="请输入队长邮箱"
          @keyup.enter="handleQuery" />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" class="!w-240px" clearable placeholder="全部">
          <el-option label="全部" :value="''" />
          <el-option label="未审核" :value="0" />
          <el-option label="审核通过" :value="1" />
          <el-option label="拒绝" :value="2" />
        </el-select>
      </el-form-item>
      <el-form-item label="时间范围" prop="dateRange">
        <el-date-picker
v-model="dateRange" type="datetimerange" range-separator="至" start-placeholder="开始时间"
          end-placeholder="结束时间" value-format="YYYY-MM-DD HH:mm:ss" class="!w-400px" />
      </el-form-item>
      <el-form-item>
        <el-button @click="handleQuery">
          <Icon class="mr-5px" icon="ep:search" />搜索
        </el-button>
        <el-button @click="resetQuery">
          <Icon class="mr-5px" icon="ep:refresh" />重置
        </el-button>
      </el-form-item>
    </el-form>
  </ContentWrap>

  <!-- 报名列表表格 -->
  <ContentWrap>
    <el-table v-loading="loading" :data="list" stripe>
      <el-table-column align="center" label="ID" prop="id" width="80" />
      <el-table-column align="center" label="国家" prop="leaderCountry">
        <template #default="{ row }">
          {{ row.leaderCountry ? countryCodeToNameZh(row.leaderCountry) : '' }}
        </template>
      </el-table-column>
      <el-table-column align="center" label="学校名称" prop="schoolName" />
      <el-table-column align="center" label="团队名称" prop="teamName" />
      <el-table-column align="center" label="队长姓名" prop="leaderName" />
      <el-table-column align="center" label="队长联系方式" prop="leaderPhone" />
      <el-table-column align="center" label="队长邮箱" prop="leaderEmail" />
      <el-table-column align="center" label="团队形象照">
        <template #default="{ row }">
          <el-image
            v-if="row.teamPhotoUrl"
            :src="row.teamPhotoUrl"
            :preview-src-list="[row.teamPhotoUrl]"
            fit="cover"
            style="width: 60px; height: 60px; border-radius: 4px; cursor: pointer;"
            preview-teleported
          />
          <span v-else class="text-gray-400">暂无</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="团队承诺书">
        <template #default="{ row }">
          <el-button
            v-if="row.teamCommitmentUrl	"
            type="primary"
            link
            @click="downloadFile(row.teamCommitmentUrl	)"
          >
            下载
          </el-button>
          <span v-else class="text-gray-400">暂无</span>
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
          <el-tag :type="statusTagType(row.status)">{{ statusText(row.status) }}</el-tag>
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
    <Pagination
v-model:limit="queryParams.pageSize" v-model:page="queryParams.pageNo" :total="total"
      @pagination="getList" />
  </ContentWrap>

  <!-- 详情弹窗 -->
  <el-dialog v-model="detailVisible" title="报名详情" width="1000px">
    <el-form :model="detailForm" ref="detailFormRef" label-width="150px" label-position="left">
      <!-- 基本信息 -->
      <el-divider content-position="left">基本信息</el-divider>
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
          <el-form-item label="学校名称">
            <el-input v-model="detailForm.schoolName" disabled />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="团队名称">
            <el-input v-model="detailForm.teamName" disabled />
          </el-form-item>
        </el-col>
      </el-row>

      <!-- 队长信息 -->
      <el-divider content-position="left">队长信息</el-divider>
      <el-row :gutter="20">
        <el-col :span="8">
          <el-form-item label="队长姓名">
            <el-input v-model="detailForm.leaderName" disabled />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="队长国家">
            <el-input :value="countryCodeToNameZh(detailForm.leaderCountry)" disabled />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="队长手机">
            <el-input v-model="detailForm.leaderPhone" disabled />
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="队长邮箱">
            <el-input v-model="detailForm.leaderEmail" disabled />
          </el-form-item>
        </el-col>
      </el-row>

      <!-- 队员信息 -->
      <el-divider content-position="left">队员信息</el-divider>
      <el-row :gutter="20">
        <el-col :span="8">
          <el-form-item label="队员1姓名">
            <el-input v-model="detailForm.memberName1" disabled />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="队员1国家">
            <el-input :value="countryCodeToNameZh(detailForm.memberCountry1)" disabled />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="队员1学校">
            <el-input v-model="detailForm.memberSchool1" disabled />
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="8">
          <el-form-item label="队员2姓名">
            <el-input v-model="detailForm.memberName2" disabled />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="队员2国家">
            <el-input :value="countryCodeToNameZh(detailForm.memberCountry2)" disabled />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="队员2学校">
            <el-input v-model="detailForm.memberSchool2" disabled />
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="8">
          <el-form-item label="队员3姓名">
            <el-input v-model="detailForm.memberName3" disabled />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="队员3国家">
            <el-input :value="countryCodeToNameZh(detailForm.memberCountry3)" disabled />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="队员3学校">
            <el-input v-model="detailForm.memberSchool3" disabled />
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="8">
          <el-form-item label="队员4姓名">
            <el-input v-model="detailForm.memberName4" disabled />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="队员4国家">
            <el-input :value="countryCodeToNameZh(detailForm.memberCountry4)" disabled />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="队员4学校">
            <el-input v-model="detailForm.memberSchool4" disabled />
          </el-form-item>
        </el-col>
      </el-row>

      <!-- 指导老师信息 -->
      <el-divider content-position="left">指导老师信息</el-divider>
      <el-row :gutter="20">
        <el-col :span="6">
          <el-form-item label="指导老师1姓名">
            <el-input v-model="detailForm.teacherName1" disabled />
          </el-form-item>
        </el-col>
        <el-col :span="6">
          <el-form-item label="指导老师1手机">
            <el-input v-model="detailForm.teacherPhone1" disabled />
          </el-form-item>
        </el-col>
        <el-col :span="6">
          <el-form-item label="指导老师1学院">
            <el-input v-model="detailForm.teacherCollege1" disabled />
          </el-form-item>
        </el-col>
        <el-col :span="6">
          <el-form-item label="指导老师1职务">
            <el-input v-model="detailForm.teacherOffice1" disabled />
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="6">
          <el-form-item label="指导老师2姓名">
            <el-input v-model="detailForm.teacherName2" disabled />
          </el-form-item>
        </el-col>
        <el-col :span="6">
          <el-form-item label="指导老师2手机">
            <el-input v-model="detailForm.teacherPhone2" disabled />
          </el-form-item>
        </el-col>
        <el-col :span="6">
          <el-form-item label="指导老师2学院">
            <el-input v-model="detailForm.teacherCollege2" disabled />
          </el-form-item>
        </el-col>
        <el-col :span="6">
          <el-form-item label="指导老师2职务">
            <el-input v-model="detailForm.teacherOffice2" disabled />
          </el-form-item>
        </el-col>
      </el-row>

      <!-- 佐证材料 -->
      <el-divider content-position="left">佐证材料</el-divider>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="团队形象照">
            <el-image
              v-if="detailForm.teamPhoto"
              :src="detailForm.teamPhoto"
              :preview-src-list="[detailForm.teamPhoto]"
              fit="cover"
              style="width: 120px; height: 120px; border-radius: 8px; cursor: pointer;"
              preview-teleported
            />
            <span v-else class="text-gray-400">暂无</span>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="团队承诺书">
            <el-button
              v-if="detailForm.teamCommitment"
              type="success"
              @click="downloadFile(detailForm.teamCommitment)"
            >
              下载
            </el-button>
            <span v-else class="text-gray-400">暂无</span>
          </el-form-item>
        </el-col>
      </el-row>
      <el-form-item label="佐证材料（PDF）">
        <el-button
v-if="detailForm.certificateUrl" type="success"
          @click="downloadFile(detailForm.certificateUrl)">下载</el-button>
        <span v-else>暂无材料</span>
      </el-form-item>

      <!-- 状态信息 -->
      <el-divider content-position="left">状态信息</el-divider>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="审核状态">
            <el-tag :type="statusTagType(detailForm.status)">{{ statusText(detailForm.status) }}</el-tag>
          </el-form-item>
        </el-col>
      </el-row>
    </el-form>
    <template #footer>
      <el-button @click="detailVisible = false">关闭</el-button>
    </template>
  </el-dialog>
</template>

<script lang="ts" setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getSchoolContestPage, updateSchoolContest, deleteSchoolContest, reviewSchoolContest, getSchoolContestVO, getCountryList } from '@/api/system/apply'
// 添加上传URL常量
const uploadUrl = import.meta.env.VITE_UPLOAD_URL
console.log(uploadUrl)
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

const loading = ref(false)
const total = ref(0)
const list = ref<getSchoolContestVO[]>([])
const dateRange = ref<[string, string] | undefined>(undefined)
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  schoolName: '',
  teamName: '',
  leaderName: '',
  leaderCountry: '',
  leaderPhone: '',
  leaderEmail: '',
  status: '',
  startTime: '',
  endTime: ''
})
const queryFormRef = ref()

// 详情弹窗相关
const detailVisible = ref(false)
const detailForm = reactive<getSchoolContestVO>({
  id: 0,
  schoolName: '', //学校名称
  teamName: '', //团队名称
  leaderName: '', //队长姓名
  leaderCountry: '', //队长国家
  leaderPhone: '', //队长手机号码
  leaderEmail: '', //队长邮箱
  memberName1: '', //队员1姓名
  memberCountry1: '', //队员1国家
  memberSchool1: '', //队员1  
  memberName2: '', //队员2姓名
  memberCountry2: '', //队员2国家
  memberSchool2: '', //队员2  
  memberName3: '', //队员3姓名
  memberCountry3: '', //队员3国家
  memberSchool3: '', //队员3  
  memberName4: '', //队员4姓名
  memberCountry4: '', //队员4国家
  memberSchool4: '', //队员4学校
  teacherName1: '', //指导老师1姓名
  teacherPhone1: '', //指导老师1电话
  teacherCollege1: '', //指导老师1学院
  teacherOffice1: '', //指导老师1职务
  teacherName2: '', //指导老师2姓名
  teacherPhone2: '', //指导老师2电话
  teacherCollege2: '', //指导老师2学院
  teacherOffice2: '', //指导老师2职务
  certificateUrl: '', //佐证材料链接
  teamPhotoUrl: '', //团队形象照
  teamCommitmentUrl: '', //团队承诺书
  updateTime: '', //申请时间
  status: 0 //0未审核，1审核通过，2拒绝
})
const detailFormRef = ref()

const countryList = ref<any[]>([])
// 国家code转中文名
const countryCodeToNameZh = (code: string) => {
  if (!code) return ''
  const found = countryList.value.find(item => item.countryCode === code)
  return found ? found.countryNameZh : code
}

// 获取报名列表
const getList = async () => {
  loading.value = true
  try {
    const res = await getSchoolContestPage(queryParams)
    list.value = res.list as getSchoolContestVO[] || []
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

// 打开详情弹窗
const openDetail = (row: getSchoolContestVO) => {
  Object.assign(detailForm, row)
  detailVisible.value = true
}

// 审核操作（通过/拒绝）
const handleReview = async (id: number, status: number) => {
  await ElMessageBox.confirm(`确定要${status === 1 ? '通过' : '拒绝'}该报名吗？`, '提示', { type: status === 1 ? 'success' : 'warning' })
  await reviewSchoolContest({ id, status })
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
  await deleteSchoolContest(id)
  ElMessage.success('删除成功')
  getList()
}

// 文件下载
const downloadFile = (url: string) => {
  window.open(url, '_blank')
}

onMounted(async () => {
  countryList.value = await getCountryList()
  getList()
})
</script>
