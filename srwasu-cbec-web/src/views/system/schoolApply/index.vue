<template>
  <ContentWrap>
    <!-- 搜索栏 -->
    <el-form ref="queryFormRef" :inline="true" :model="queryParams" class="-mb-15px" label-width="100px">
      <el-form-item label="学校名称" prop="schoolName">
        <el-input
v-model="queryParams.schoolName" class="!w-240px" clearable placeholder="请输入学校名称"
          @keyup.enter="handleQuery" />
      </el-form-item>
      <el-form-item label="学校负责人" prop="schoolLeaderName">
        <el-input
v-model="queryParams.schoolLeaderName" class="!w-240px" clearable placeholder="请输入学校负责人"
          @keyup.enter="handleQuery" />
      </el-form-item>
      <el-form-item label="联系方式" prop="phone">
        <el-input
v-model="queryParams.phone" class="!w-240px" clearable placeholder="请输入联系方式"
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
      <el-table-column align="center" label="学校名称" prop="schoolName" />
      <el-table-column align="center" label="学校负责人" prop="schoolLeaderName" />
      <el-table-column align="center" label="联系方式" prop="phone" />
      <el-table-column align="center" label="报名表">
        <template #default="{ row }">
          <el-button
v-if="row.registrationFormUrl" type="primary" link
            @click="downloadFile(row.registrationFormUrl)">下载</el-button>
        </template>
      </el-table-column>
      <el-table-column align="center" label="参赛知情证明书">
        <template #default="{ row }">
          <el-image
v-if="row.certificateUrl" :src="row.certificateUrl"
            style="width: 40px; height: 40px; cursor: pointer" :preview-src-list="[row.certificateUrl]"
            preview-teleported />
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
  <el-dialog v-model="detailVisible" title="报名详情" width="500px">
    <el-form :model="detailForm" :rules="detailRules" ref="detailFormRef" label-width="150px" label-position="left">
      <el-form-item label="ID" prop="id">
        <el-input v-model="detailForm.id" disabled />
      </el-form-item>
      <el-form-item label="国家" prop="country" required>
        <template v-if="editMode">
          <el-select v-model="detailForm.country" placeholder="请选择国家" style="width: 100%">
            <el-option
              v-for="item in countryList"
              :key="item.countryCode"
              :label="item.countryNameZh"
              :value="item.countryCode"
            />
          </el-select>
        </template>
        <template v-else>
          <span>{{ countryCodeToNameZh(detailForm.country) }}</span>
        </template>
      </el-form-item>
      <el-form-item label="学校名称" prop="schoolName" required>
        <el-input v-model="detailForm.schoolName" :disabled="!editMode" />
      </el-form-item>
      <el-form-item label="学校负责人" prop="schoolLeaderName" required>
        <el-input v-model="detailForm.schoolLeaderName" :disabled="!editMode" />
      </el-form-item>
      <el-form-item label="联系方式" prop="phone" required>
        <el-input v-model="detailForm.phone" :disabled="!editMode" maxlength="11" />
      </el-form-item>
      <el-form-item label="报名表" prop="registrationFormUrl" required>
        <template v-if="editMode">
          <el-upload
:show-file-list="false" :auto-upload="false" :limit="1" :on-change="handleFileChange"
            :before-remove="() => false" :disabled="!editMode">
            <el-button v-if="!detailForm.registrationFormUrl" type="primary">上传文件</el-button>
          </el-upload>
          <template v-if="detailForm.registrationFormUrl">
            <el-button type="success" @click="downloadFile(detailForm.registrationFormUrl)">下载</el-button>
          </template>
        </template>
        <template v-else>
          <el-button
v-if="detailForm.registrationFormUrl" type="success"
            @click="downloadFile(detailForm.registrationFormUrl)">下载</el-button>
        </template>
      </el-form-item>
      <el-form-item label="企业授权证明书" prop="certificateUrl" required>
        <template v-if="editMode">
          <el-upload
:show-file-list="false" :auto-upload="false" :limit="1" :on-change="handleImgChange"
            :before-remove="() => false" :disabled="!editMode" accept="image/*">
            <el-button v-if="!detailForm.certificateUrl" type="primary">上传图片</el-button>
          </el-upload>
          <template v-if="detailForm.certificateUrl">
            <el-image
:src="detailForm.certificateUrl" style="width: 60px; height: 60px;"
              :preview-src-list="[detailForm.certificateUrl]" />
          </template>
        </template>
        <template v-else>
          <el-image
v-if="detailForm.certificateUrl" :src="detailForm.certificateUrl" style="width: 60px; height: 60px;"
            :preview-src-list="[detailForm.certificateUrl]" />
        </template>
      </el-form-item>
    </el-form>
    <template #footer>
      <el-button v-if="editMode" type="primary" @click="submitEdit">保存</el-button>
      <el-button @click="detailVisible = false">关闭</el-button>
      <el-button v-if="!editMode" @click="editMode = true">编辑</el-button>
    </template>
  </el-dialog>

  <!-- 上传进度弹窗 -->
  <el-dialog v-model="uploadDialogVisible" title="文件上传" width="400px" :close-on-click-modal="false" :show-close="false">
    <el-progress
:percentage="uploadProgress"
      :status="uploadStatus === 'error' ? 'exception' : (uploadStatus === 'success' ? 'success' : '')" />
    <div v-if="uploadStatus === 'uploading'">正在上传...</div>
    <div v-else-if="uploadStatus === 'success'">上传成功</div>
    <div v-else-if="uploadStatus === 'error'">上传失败</div>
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
  schoolLeaderName: '',
  phone: '',
  status: '',
  startTime: '',
  endTime: ''
})
const queryFormRef = ref()

// 详情弹窗相关
const detailVisible = ref(false)
const editMode = ref(false)
const detailForm = reactive<getSchoolContestVO>({
  id: 0,
  country: '',
  schoolName: '',
  schoolLeaderName: '',
  schoolLeaderOffice: '',
  phone: '',
  registrationFormUrl: '',
  certificateUrl: '',
  updateTime: '',
  status: 0
})
const detailFormRef = ref()
const detailRules = {
  schoolName: [{ required: true, message: '学校名称不能为空', trigger: 'blur' }],
  schoolLeaderName: [{ required: true, message: '学校负责人不能为空', trigger: 'blur' }],
  phone: [
    { required: true, message: '联系方式不能为空', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号', trigger: 'blur' }
  ],
  registrationFormUrl: [{ required: true, message: '请上传报名表', trigger: 'change' }],
  certificateUrl: [{ required: true, message: '请上传企业授权证明书', trigger: 'change' }],
  status: [{ required: true, message: '请选择状态', trigger: 'change' }],
  country: [{ required: true, message: '请选择国家', trigger: 'change' }],
}

// 上传进度相关状态
const uploadProgress = ref(0)
const uploadStatus = ref<'idle' | 'uploading' | 'success' | 'error'>('idle')
const uploadDialogVisible = ref(false)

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
  editMode.value = false
}

// 提交编辑保存
const submitEdit = async () => {
  await updateSchoolContest(detailForm)
  ElMessage.success('保存成功')
  detailVisible.value = false
  getList()
}

// 审核操作（通过/拒绝）
const handleReview = async (id: number, status: number) => {
  await ElMessageBox.confirm(`确定要${status === 1 ? '通过' : '拒绝'}该报名吗？`, '提示', { type: status === 1 ? 'success' : 'warning' })
  await reviewSchoolContest({ id, status })
  ElMessage.success('操作成功')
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

// 文件上传/删除
const handleFileChange = async (file: any) => {
  const formData = new FormData()
  formData.append('file', file.raw)
  uploadProgress.value = 0
  uploadStatus.value = 'uploading'
  uploadDialogVisible.value = true
  try {
    await new Promise<void>((resolve, reject) => {
      const xhr = new XMLHttpRequest()
      xhr.open('POST', uploadUrl)
      xhr.upload.onprogress = (event) => {
        if (event.lengthComputable) {
          uploadProgress.value = Math.round((event.loaded / event.total) * 100)
        }
      }
      xhr.onload = () => {
        if (xhr.status === 200) {
          const res = JSON.parse(xhr.responseText)
          detailForm.registrationFormUrl = res.url
          uploadStatus.value = 'success'
          ElMessage.success('上传成功')
          setTimeout(() => uploadDialogVisible.value = false, 800)
          resolve()
        } else {
          uploadStatus.value = 'error'
          ElMessage.error('上传失败')
          setTimeout(() => uploadDialogVisible.value = false, 800)
          reject()
        }
      }
      xhr.onerror = () => {
        uploadStatus.value = 'error'
        ElMessage.error('上传失败')
        setTimeout(() => uploadDialogVisible.value = false, 800)
        reject()
      }
      xhr.send(formData)
    })
  } catch { }
}
// 图片上传/删除
const handleImgChange = async (file: any) => {
  const formData = new FormData()
  formData.append('file', file.raw)
  uploadProgress.value = 0
  uploadStatus.value = 'uploading'
  uploadDialogVisible.value = true
  try {
    await new Promise<void>((resolve, reject) => {
      const xhr = new XMLHttpRequest()
      xhr.open('POST', uploadUrl)
      xhr.upload.onprogress = (event) => {
        if (event.lengthComputable) {
          uploadProgress.value = Math.round((event.loaded / event.total) * 100)
        }
      }
      xhr.onload = () => {
        if (xhr.status === 200) {
          const res = JSON.parse(xhr.responseText)
          detailForm.certificateUrl = res.url
          uploadStatus.value = 'success'
          ElMessage.success('上传成功')
          setTimeout(() => uploadDialogVisible.value = false, 800)
          resolve()
        } else {
          uploadStatus.value = 'error'
          ElMessage.error('上传失败')
          setTimeout(() => uploadDialogVisible.value = false, 800)
          reject()
        }
      }
      xhr.onerror = () => {
        uploadStatus.value = 'error'
        ElMessage.error('上传失败')
        setTimeout(() => uploadDialogVisible.value = false, 800)
        reject()
      }
      xhr.send(formData)
    })
  } catch { }
}

onMounted(async () => {
  countryList.value = await getCountryList()
  getList()
})
</script>
