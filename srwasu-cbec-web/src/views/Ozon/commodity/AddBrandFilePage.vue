<template>
  <div class="page-container">
    <div class="add-brand-file-page">
      <div class="breadcrumb">
        <el-link @click="router.push('/ozonProduct/mybrandsFile')" :underline="false">品牌文件</el-link>
      </div>

      <div class="header">
        <h1 class="title">{{ isEdit ? '编辑文件' : '添加文件' }}</h1>
        <div class="header-buttons">
          <template v-if="currentStep === 1">
            <el-button class="cancel-btn" @click="handleCancel">取消</el-button>
            <el-button type="primary" class="continue-btn" @click="handleContinue">继续</el-button>
          </template>
          <template v-if="currentStep === 2">
            <el-button class="cancel-btn" @click="currentStep = 1">返回</el-button>
            <el-button type="primary" class="continue-btn" @click="handleSubmit">完成</el-button>
          </template>
        </div>
      </div>

      <div class="steps">
        <div class="step" :class="{ active: currentStep === 1 }">
          <span class="step-number">1</span>
          主要信息
        </div>
        <div class="step" :class="{ active: currentStep === 2 }">
          <span class="step-number">2</span>
          上传文件
        </div>
      </div>


      <!-- 第一步表单 -->
      <div v-if="currentStep === 1">
        <div class="section-header">
          <h2 class="section-title">请指定基本信息</h2>
          <div class="tip-box">
            如果您是商标持有者，并希望控制品牌的销售，请使用
            <span class="brand-link">品牌代表</span>
            部分
          </div>
        </div>
        <div class="form-content">
          <div class="form-item" v-if="isEdit">
            <OzonCustomInput v-model="form.name" label="品牌" disabled required />
          </div>
          <div class="form-item" v-else>
            <OzonCustomDrop v-model="form.id" label="品牌" required :options="breadList" />
          </div>

          <div class="form-item">
            <OzonCustomDrop v-model="form.fileType" label="文件类型" :options="fileTypeOptions" />
          </div>

          <div class="form-item">
            <OzonCustomInput v-model="form.registerCode" label="商标注册证编号" />
          </div>

          <div class="form-item">
            <OzonCustomInput v-model="form.fileDesc" label="描述" type="textarea" :rows="4" />
          </div>

          <div class="form-item date-row">
            <div class="date-item">
              <OzonCustomDatePicker
v-model="form.signParty" label="签发日期" value-format="YYYY-MM-DD HH:mm:ss"
                format="YYYY-MM-DD" @change="handleDateChange('signParty')" />
            </div>
            <div class="date-item">
              <OzonCustomDatePicker
v-model="form.endTime" label="到期日期" value-format="YYYY-MM-DD HH:mm:ss"
                format="YYYY-MM-DD" @change="handleDateChange('endTime')" />
            </div>
          </div>

          <div class="form-item">
            <OzonCustomInput v-model="form.comment" label="评论" type="textarea" :rows="4" />
            <div class="input-tip">
              质量监管服务信息，这将加快文件的验证。例如，在文件的哪一页上，您可以找到销售权的确认
            </div>
          </div>
        </div>
      </div>

      <!-- 第二步上传文件 -->
      <div v-if="currentStep === 2" class="upload-section">
        <div class="section-header">
          <h2 class="section-title">请上传文件</h2>
        </div>

        <div class="upload-area">
          <el-upload
ref="uploadRef" class="upload-box" drag :action="uploadUrl" :show-file-list="false" :limit="1"
            :on-success="handleUploadSuccess" :on-error="handleUploadError" :before-upload="beforeUpload"
            accept=".pdf,.jpg,.jpeg,.png">
            <div class="upload-content">
              <el-icon class="upload-icon">
                <Document />
              </el-icon>
              <div class="upload-text">
                请选择文件或将文件拖到此处
              </div>
              <div class="upload-tip">
                文件格式为 PDF、JPG、PNG，文件不超过 10 MB
              </div>
            </div>
          </el-upload>
        </div>

        <div class="file-list" v-if="form.fileUrl">
          <div class="file-item">
            <div class="file-info">
              <el-icon class="file-icon">
                <Document />
              </el-icon>
              <span class="file-name">{{ getFileName(form.fileUrl) }}</span>
            </div>
            <el-icon class="delete-icon" @click="removeFile">
              <Delete />
            </el-icon>
          </div>
        </div>
      </div>

      <!-- 上传状态提示 -->
      <div v-if="uploadStatus.show" class="upload-status-tip">
        <div class="upload-status-content" :class="uploadStatus.type">
          <div class="status-icon">
            <el-icon v-if="uploadStatus.type === 'uploading'" class="loading">
              <Loading />
            </el-icon>
            <el-icon v-else-if="uploadStatus.type === 'success'" class="success">
              <CircleCheckFilled />
            </el-icon>
            <el-icon v-else-if="uploadStatus.type === 'error'" class="error">
              <CircleCloseFilled />
            </el-icon>
          </div>
          <span class="status-text">{{ uploadStatus.message }}</span>
          <el-progress 
            v-if="uploadStatus.type === 'uploading'"
            :percentage="uploadProgress" 
            :show-text="false"
            :stroke-width="2"
            class="upload-progress"
          />
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { Document, Delete, Loading, CircleCheckFilled, CircleCloseFilled } from '@element-plus/icons-vue'
import OzonCustomInput from '@/views/Ozon/components/OzonCustomInput.vue'
import OzonCustomDrop from '@/views/Ozon/components/OzonCustomDrop.vue'
import OzonCustomDatePicker from '@/views/Ozon/components/OzonCustomDatePicker.vue'
import { getNoBreadListApi, addProductBrandFlieApi, updateProductBrandFileApi, } from '@/api/ozon/warehouse/index'
import { ElMessage } from 'element-plus'

const router = useRouter()
const route = useRoute()

// 判断是否为编辑模式
const isEdit = ref(false)

// 表单数据
const form = ref({
  "id": "",      // 选取的品牌ID
  "name": "", // 品牌名称
  "fileType": "", // 文件类型
  "registerCode": "", // 商标注册证编号
  "fileDesc": "", // 描述
  "signParty": "", // 签发日期
  "endTime": "",  // 到期日期
  "comment": "",  // 评论
  "fileUrl": "",  // 文件路径
})

// 获取团队信息
const TeamInfo = JSON.parse(localStorage.getItem('TeamInfo') as string)

// 步骤控制
const currentStep = ref(1)

// 上传组件引用
const uploadRef = ref()

// 上传地址
const uploadUrl = import.meta.env.VITE_UPLOAD_URL

// 上传状态
const uploadStatus = ref({
  show: false,
  type: 'uploading' as 'uploading' | 'success' | 'error',
  message: ''
})

// 上传进度
const uploadProgress = ref(0)

// 显示上传状态提示
const showUploadStatus = (type: 'uploading' | 'success' | 'error', message: string) => {
  uploadStatus.value = {
    show: true,
    type,
    message
  }
  
  // 成功或失败状态3秒后自动隐藏
  if (type !== 'uploading') {
    uploadProgress.value = 100
    setTimeout(() => {
      uploadStatus.value.show = false
      uploadProgress.value = 0
    }, 3000)
  }
  // 上传中状态添加进度效果
  else {
    uploadProgress.value = 0
    const interval = setInterval(() => {
      if (uploadProgress.value < 90) {
        uploadProgress.value += 10
      } else {
        clearInterval(interval)
      }
    }, 500)
  }
}

// 取消按钮处理
const handleCancel = () => {
  router.back()
}

// 继续按钮处理
const handleContinue = () => {
  currentStep.value = 2
}

// 移除已上传文件
const removeFile = () => {
  form.value.fileUrl = ''
  uploadRef.value?.clearFiles() // 清除上传组件的文件
  // 清除所有状态
  uploadStatus.value.show = false
  uploadProgress.value = 0
}

// 文件上传成功回调
const handleUploadSuccess = (response: any) => {
  // 清除上传中状态
  uploadStatus.value.show = false
  uploadProgress.value = 100
  form.value.fileUrl = response.data
  showUploadStatus('success', '文件上传成功')
}

// 文件上传失败回调
const handleUploadError = () => {
  // 清除上传中状态
  uploadStatus.value.show = false
  uploadProgress.value = 0
  showUploadStatus('error', '上传失败，请重试')
}

// 文件上传前的验证
const beforeUpload = (file: File) => {
  // 验证文件类型
  const isValidType = ['application/pdf', 'image/jpeg', 'image/png'].includes(file.type)
  // 验证文件大小（10MB）
  const isLt10M = file.size / 1024 / 1024 < 10

  if (!isValidType) {
    ElMessage.error('只能上传 PDF、JPG 或 PNG 格式的文件!')
    return false
  }
  if (!isLt10M) {
    ElMessage.error('文件大小不能超过 10MB!')
    return false
  }
  // 显示上传中状态
  showUploadStatus('uploading', '正在上传文件...')
  return true
}

// 从文件URL中获取文件名
const getFileName = (url: string) => {
  if (!url) return ''
  return url.split('/').pop() || url
}

// 初始化编辑数据
const initEditData = () => {
  let rowData = route.query.row
  if (rowData) {
    rowData = JSON.parse(rowData as string)
    isEdit.value = true
    // 将路由参数转换回对象
    const editData = typeof rowData === 'string' ? JSON.parse(rowData) : rowData
    // 填充表单数据
    form.value = {
      id: editData.id,
      name: editData.name,
      fileType: editData.fileType,
      registerCode: editData.registerCode,
      fileDesc: editData.fileDesc,
      signParty: editData.signParty,
      endTime: editData.endTime,
      comment: editData.comment,
      fileUrl: editData.fileUrl
    }
  }
}

// 提交表单
const handleSubmit = async () => {
  // 验证文件是否已上传
  if (!form.value.fileUrl) {
    ElMessage.error('请上传文件')
    return
  }

  try {
    if (isEdit.value) {
      // 调用编辑接口
      await updateProductBrandFileApi({
        ...form.value,
      })
      ElMessage.success('编辑成功')
    } else {
      // 调用添加接口
      await addProductBrandFlieApi({
        ...form.value,
      })
      ElMessage.success('添加成功')
    }
    router.push('/ozonProduct/mybrandsFile')
  } catch (error) {
    console.error(error)
    ElMessage.error(isEdit.value ? '编辑失败' : '添加失败')
  }
}

// 文件类型选项
const fileTypeOptions = [
  {
    label: '商标注册证',
    value: '商标注册证',
  },
  {
    label: '与官方代表签订的合同',
    value: '与官方代表签订的合同',
  },
  {
    label: '官方代表的信',
    value: '官方代表的信',
  },
  {
    label: '商标权利拥有者的文件',
    value: '商标权利拥有者的文件',
  }
]

// 品牌列表
const breadList = ref<any[]>([])

// 组件挂载时获取品牌列表
onMounted(async () => {
  let res = await getNoBreadListApi({
    storeId: TeamInfo.storeId,
    matchId: TeamInfo.matchId
  })
  // 转换数据格式
  breadList.value = res.map((item: any) => ({
    label: item.name,
    value: item.id
  }))
})
initEditData()


// 处理日期变化
const handleDateChange = (field: 'signParty' | 'endTime') => {
  if (form.value[field]) {
    // 如果日期不为空，且不包含时间部分，则添加默认时间
    if (!form.value[field].includes(' ')) {
      form.value[field] = form.value[field] + ' 00:00:00'
    }
  }
}
</script>

<style scoped lang="less">
.page-container {
  width: 100%;
  background-color: #fff;
  min-height: 100vh;
}

.add-brand-file-page {
  width: 80%;
  margin: 0 auto;
  padding: 24px;

  .breadcrumb {
    margin-bottom: 16px;
    font-size: 14px;
    color: #666;
    display: flex;
    align-items: center;
    gap: 8px;

    .el-link {
      font-size: 14px;
      color: #666;

      &:hover {
        color: #005bff;
      }
    }

    .separator {
      color: #999;
    }

    .current {
      color: #333;
    }
  }

  .header {
    margin-bottom: 24px;
    display: flex;
    justify-content: space-between;
    align-items: center;

    .title {
      font-size: 36px;
      font-weight: 700;
      color: #333;
      margin: 0;
    }

    .header-buttons {
      display: flex;
      gap: 12px;

      .el-button {
        height: 40px;
        padding: 0 20px;
        font-size: 20px;
        font-weight: 600;
        border-radius: 8px;
      }

      .cancel-btn {
        width: 120px;
        height: 56px;
        color: #333;
        border-color: #dcdfe6;
        background-color: #fff;

        &:hover {
          color: #005bff;
          border-color: #005bff;
        }
      }

      .continue-btn {
        width: 250px;
        height: 56px;
        background-color: #005bff;
        border-color: #005bff;

        &:hover {
          background-color: #004acc;
          border-color: #004acc;
        }
      }
    }
  }

  .steps {
    display: flex;
    gap: 32px;
    margin-bottom: 32px;
    border-bottom: 1px solid #e4e7ed;
    padding-bottom: 16px;

    .step {
      display: flex;
      align-items: center;
      gap: 8px;
      color: #666;
      font-size: 14px;
      position: relative;
      padding-bottom: 16px;
      cursor: pointer;

      .step-number {
        width: 24px;
        height: 24px;
        border-radius: 50%;
        background-color: #f5f7fa;
        display: flex;
        align-items: center;
        justify-content: center;
        font-size: 12px;
      }

      &.active {
        color: #005bff;

        .step-number {
          background-color: #005bff;
          color: #fff;
        }

        &::after {
          content: '';
          position: absolute;
          bottom: -1px;
          left: 0;
          width: 100%;
          height: 2px;
          background-color: #005bff;
        }
      }
    }
  }

  .section-header {
    display: flex;
    justify-content: space-between;
    align-items: flex-start;
    margin-bottom: 24px;

    .section-title {
      font-size: 24px;
      font-weight: 600;
      color: #333;
      margin: 0;
    }

    .tip-box {
      padding: 16px 20px;
      background-color: #f4fafe;
      border-radius: 8px;
      color: #666;
      font-size: 14px;
      line-height: 1.5;
      max-width: 300px;

      .brand-link {
        font-size: 14px;
        font-weight: 400;
        margin: 0 4px;

        &:hover {
          color: #004acc;
        }
      }
    }
  }

  .form-content {
    max-width: 800px;

    .form-item {
      margin-bottom: 32px;
      position: relative;

      .select-wrapper,
      .input-wrapper {
        position: relative;
        width: 100%;

        .select-label,
        .input-label {
          position: absolute;
          left: 12px;
          top: 50%;
          transform: translateY(-50%);
          font-size: 16px;
          color: #999;
          transition: all 0.3s ease;
          transform-origin: left top;
          pointer-events: none;
          padding: 0 4px;
          z-index: 1;
          background-color: transparent;

          &.is-active {
            top: 6px;
            transform: scale(0.85);
            color: #005bff;
          }

          .required {
            color: #f56c6c;
            margin-left: 4px;
          }
        }

        :deep(.el-input__wrapper),
        :deep(.el-textarea__inner),
        :deep(.el-select .el-input__wrapper),
        :deep(.el-date-editor.el-input__wrapper) {
          background-color: #fff;
          border: 1px solid #dcdfe6;
          border-radius: 8px;
          padding: 24px 12px 4px;
          min-height: 48px;
          box-shadow: none !important;

          &:hover,
          &.is-focus,
          &.is-active {
            border-color: #005bff;
            box-shadow: 0 0 0 1px #005bff;
          }
        }

        :deep(.el-input__inner) {
          font-size: 14px;
          color: #333;
          padding: 4px 0;
          margin-top: 8px;

          &::placeholder {
            color: transparent;
          }
        }
      }

      .input-tip {
        margin-top: 8px;
        color: #666;
        font-size: 12px;
        line-height: 1.6;
      }
    }

    .date-row {
      display: flex;
      gap: 24px;
      margin-bottom: 32px;

      .date-item {
        width: 388px;
        height: 56px;
        flex: 1;
        min-width: 0;
      }
    }
  }

  .upload-section {
    .upload-area {
      margin: 24px 0;

      .upload-box {
        :deep(.el-upload-dragger) {
          width: 100%;
          height: 200px;
          display: flex;
          align-items: center;
          justify-content: center;
          border: 2px dashed #e4e7ed;
          border-radius: 8px;
          background-color: #f5f7fa;

          &:hover {
            border-color: #005bff;
            background-color: #f0f7ff;
          }
        }
      }
    }

    .upload-content {
      text-align: center;

      .upload-icon {
        font-size: 48px;
        color: #999;
        margin-bottom: 16px;
      }

      .upload-text {
        font-size: 16px;
        color: #333;
        margin-bottom: 8px;
      }

      .upload-tip {
        font-size: 14px;
        color: #999;
      }
    }
  }

  .file-list {
    .file-item {
      display: flex;
      align-items: center;
      justify-content: space-between;
      padding: 12px 16px;
      background-color: #f5f7fa;
      border-radius: 8px;
      margin-bottom: 12px;

      .file-info {
        display: flex;
        align-items: center;
        gap: 12px;

        .file-icon {
          font-size: 24px;
          color: #666;
        }

        .file-name {
          font-size: 14px;
          color: #333;
        }
      }

      .delete-icon {
        font-size: 20px;
        color: #999;
        cursor: pointer;

        &:hover {
          color: #f56c6c;
        }
      }
    }
  }
}

.w-full {
  width: 100%;
}

// 下拉选项样式
:deep(.file-type-popper) {
  .el-select-dropdown__item {
    height: 48px;
    line-height: 48px;
    padding: 0 16px;

    &.selected {
      background-color: #f0f7ff;
      color: #005bff;
      font-weight: 500;
    }

    &:hover {
      background-color: #f5f7fa;
    }

    .file-type-option {
      .option-label {
        color: #333;
        font-size: 14px;
      }
    }
  }
}

.upload-status-tip {
  position: fixed;
  top: 20px;
  right: 20px;
  z-index: 9999;

  .upload-status-content {
    display: flex;
    align-items: center;
    padding: 12px 20px;
    border-radius: 4px;
    color: #fff;
    box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);

    &.uploading {
      background: rgba(0, 0, 0, 0.75);

      .loading {
        animation: rotating 1s linear infinite;
      }
    }

    &.success {
      background: rgba(67, 160, 71, 0.9);
    }

    &.error {
      background: rgba(244, 67, 54, 0.9);
    }

    .status-icon {
      font-size: 20px;
      margin-right: 8px;
    }

    .status-text {
      font-size: 14px;
    }

    .upload-progress {
      width: 60px;
      margin-left: 8px;
      
      :deep(.el-progress-bar__inner) {
        background-color: #fff;
      }
    }
  }
}

@keyframes rotating {
  from {
    transform: rotate(0deg);
  }
  to {
    transform: rotate(360deg);
  }
}
</style>