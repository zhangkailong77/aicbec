<template>
  <el-form
    :model="form"
    label-position="top"
    label-width="140px"
    ref="formRef"
    :rules="rules"
    class="custom-form"
  >
    <el-form-item prop="country">
      <template #label>
        <span style="white-space: nowrap">{{ t('formSocial.country') }}</span>
      </template>
      <el-select-v2
        v-model="form.country"
        :options="countryOptions"
        :placeholder="t('formSocial.required_country')"
        filterable
        style="width: 100%"
      />
    </el-form-item>

    <el-form-item prop="companyName">
      <template #label>
        <span style="white-space: nowrap">{{ t('formSocial.company_name') }}</span>
      </template>
      <el-input
        v-model="form.companyName"
        :placeholder="t('formSocial.required_company_name')"
      ></el-input>
    </el-form-item>

    <el-form-item prop="projectName">
      <template #label>
        <span style="white-space: nowrap">{{ t('formSocial.project_name') }}</span>
      </template>
      <el-input
        v-model="form.projectName"
        :placeholder="t('formSocial.required_project_name')"
      ></el-input>
    </el-form-item>

    <!-- <el-form-item prop="serviceField">
      <template #label>
        <span style="white-space: nowrap;">{{ t('formSocial.service_field') }}</span>
      </template>
      <el-input v-model="form.serviceField" :placeholder="t('formSocial.required_service_field')"></el-input>
    </el-form-item> -->

    <el-form-item prop="projectManager">
      <template #label>
        <span style="white-space: nowrap">{{ t('formSocial.project_manager') }}</span>
      </template>
      <el-input
        v-model="form.projectManager"
        :placeholder="t('formSocial.required_project_manager')"
      ></el-input>
    </el-form-item>

    <el-form-item prop="contact">
      <template #label>
        <span style="white-space: nowrap">{{ t('formSocial.contact') }}</span>
      </template>
      <el-input v-model="form.contact" :placeholder="t('formSocial.required_contact')">
        <template #prepend>
          <span>{{ selectedCountryDialCode }}</span>
        </template>
      </el-input>
    </el-form-item>

    <el-form-item prop="registrationFile">
      <template #label>
        <span style="white-space: nowrap">{{ t('formSocial.registration_file') }}</span>
      </template>
      <div class="file-upload-container">
        <div v-if="!form.registrationFilePath" class="upload-area">
          <el-button class="upload-btn" @click="triggerFileInput('registration')">
            {{ t('formSocial.upload_btn') }}
          </el-button>
          <input
            ref="registrationFileInput"
            type="file"
            accept=".xlsx"
            style="display: none"
            @change="handleFileSelect($event, 'registration')"
          />
          <div class="el-upload__tip" v-html="t('formSocial.registration_file_tip')"></div>
        </div>
        <div v-else class="file-info">
          <div class="file-item">
            <el-icon class="file-icon"><Document /></el-icon>
            <span class="file-name">{{ form.registrationFileName }}</span>
            <el-button
              type="danger"
              size="small"
              @click="removeFile('registration')"
              class="remove-btn"
              >删除</el-button
            >
          </div>
        </div>
      </div>
    </el-form-item>

    <el-form-item prop="registrationPdf">
      <template #label>
        <span style="white-space: nowrap">{{ t('formSocial.registration_pdf') }}</span>
      </template>
      <div class="file-upload-container">
        <div v-if="!form.registrationPdfPath" class="upload-area">
          <el-button class="upload-btn" @click="triggerFileInput('pdf')">
            {{ t('formSocial.upload_btn') }}
          </el-button>
          <input
            ref="pdfFileInput"
            type="file"
            accept=".pdf"
            style="display: none"
            @change="handleFileSelect($event, 'pdf')"
          />
          <div class="el-upload__tip">{{ t('formSocial.registration_pdf_tip') }}</div>
        </div>
        <div v-else class="file-info">
          <div class="file-item">
            <el-icon class="file-icon"><Document /></el-icon>
            <span class="file-name">{{ form.registrationPdfName }}</span>
            <el-button type="danger" size="small" @click="removeFile('pdf')" class="remove-btn"
              >删除</el-button
            >
          </div>
        </div>
      </div>
    </el-form-item>

    <el-dialog
      v-model="uploadDialogVisible"
      title="文件上传中"
      width="400px"
      :close-on-click-modal="false"
      :close-on-press-escape="false"
      :show-close="false"
    >
      <div class="upload-progress">
        <el-progress
          :percentage="uploadProgress"
          :status="uploadProgress === 100 ? 'success' : ''"
        />
        <p class="upload-text">{{ uploadFileName }}</p>
      </div>
    </el-dialog>

    <!-- 确认提交弹窗 -->
    <el-dialog
      v-model="confirmDialogVisible"
      title="确认提交"
      width="400px"
      :close-on-click-modal="false"
    >
      <div class="confirm-content">
        <p>确认要提交此报名信息吗？</p>
      </div>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="confirmDialogVisible = false">取消</el-button>
          <el-button type="primary" @click="confirmSubmit" :loading="submitting">
            确认提交
          </el-button>
        </span>
      </template>
    </el-dialog>

    <el-form-item class="submit-form-item">
      <el-button class="submit-btn" @click="onFormSubmit">{{
        t('formSocial.submit_btn')
      }}</el-button>
    </el-form-item>
  </el-form>
</template>

<script setup>
import { reactive, ref, computed } from 'vue'
import { useI18n } from 'vue-i18n'
import axios from 'axios'
import { getCountryList, createSocialTeam } from '@/api/modules/race'
import { ElMessage } from 'element-plus'
import { Document } from '@element-plus/icons-vue'

const { t } = useI18n()
const emit = defineEmits(['submit'])
const formRef = ref(null)
const registrationFileInput = ref(null)
const pdfFileInput = ref(null)

// 国家列表
const countryList = ref([])
const countryOptions = ref([])
const getCountryListFunc = async () => {
  const res = await getCountryList()
  countryList.value = res.data
  countryOptions.value = countryList.value.map((item) => ({
    label: item.countryNameZh + '(' + item.countryNameEn + ')',
    value: item.countryCode,
    dialCode: item.dialCode,
  }))
}
getCountryListFunc()

const form = reactive({
  country: 'CN',
  companyName: '',
  projectName: '',
  serviceField: '',
  projectManager: '',
  contact: '',
  registrationFilePath: '',
  registrationFileName: '',
  registrationPdfPath: '',
  registrationPdfName: '',
})

const selectedCountryDialCode = computed(() => {
  const selected = countryOptions.value.find((c) => c.value === form.country)
  return selected ? selected.dialCode : '+'
})

// 上传相关状态
const uploadDialogVisible = ref(false)
const uploadProgress = ref(0)
const uploadFileName = ref('')

// 确认提交相关状态
const confirmDialogVisible = ref(false)
const submitting = ref(false)

// 文件选择与上传
const triggerFileInput = (type) => {
  if (type === 'registration') registrationFileInput.value.click()
  else if (type === 'pdf') pdfFileInput.value.click()
}
const handleFileSelect = async (event, type) => {
  const file = event.target.files[0]
  if (!file) return
  if (type === 'registration' && !file.name.endsWith('.xlsx')) {
    ElMessage.error('请选择 Excel 文件 (.xlsx)')
    return
  }
  if (type === 'pdf' && !file.name.endsWith('.pdf')) {
    ElMessage.error('请选择 PDF 文件 (.pdf)')
    return
  }
  const maxSize = 10 * 1024 * 1024
  if (file.size > maxSize) {
    ElMessage.error('文件大小不能超过 10MB')
    return
  }
  try {
    await uploadFile(file, type)
  } catch (error) {
    ElMessage.error('文件上传失败')
  }
}
const uploadFile = async (file, type) => {
  const uploadUrl = import.meta.env.VITE_UPLOAD_URL
  const formData = new FormData()
  formData.append('file', file)
  uploadDialogVisible.value = true
  uploadProgress.value = 0
  uploadFileName.value = file.name
  try {
    const res = await axios.post(uploadUrl, formData, {
      headers: { 'Content-Type': 'multipart/form-data' },
      onUploadProgress: (e) => {
        if (e.total > 0) uploadProgress.value = Math.round((e.loaded * 100) / e.total)
      },
    })
    const filePath = res.data.data || res.data.filePath || res.data.url
    // // 测试
    // const filePath = 'https://www.baidu.com'
    if (type === 'registration') {
      form.registrationFilePath = filePath
      form.registrationFileName = file.name
      formRef.value.validateField('registrationFile')
    } else if (type === 'pdf') {
      form.registrationPdfPath = filePath
      form.registrationPdfName = file.name
      formRef.value.validateField('registrationPdf')
    }
    ElMessage.success('文件上传成功')
  } catch (error) {
    ElMessage.error('文件上传失败')
    throw error
  } finally {
    setTimeout(() => {
      uploadDialogVisible.value = false
      uploadProgress.value = 0
    }, 1000)
  }
}
const removeFile = (type) => {
  if (type === 'registration') {
    form.registrationFilePath = ''
    form.registrationFileName = ''
    registrationFileInput.value.value = ''
    formRef.value.validateField('registrationFile')
  } else if (type === 'pdf') {
    form.registrationPdfPath = ''
    form.registrationPdfName = ''
    pdfFileInput.value.value = ''
    formRef.value.validateField('registrationPdf')
  }
}

// 表单校验
const rules = {
  country: [{ required: true, message: t('formSocial.required_country'), trigger: 'change' }],
  companyName: [
    { required: true, message: t('formSocial.required_company_name'), trigger: 'blur' },
  ],
  projectName: [
    { required: true, message: t('formSocial.required_project_name'), trigger: 'blur' },
  ],
  projectManager: [
    { required: true, message: t('formSocial.required_project_manager'), trigger: 'blur' },
  ],
  contact: [{ required: true, message: t('formSocial.required_contact'), trigger: 'blur' }],
  registrationFile: [
    {
      required: true,
      validator: (rule, value, callback) => {
        if (!form.registrationFilePath)
          callback(new Error(t('formSocial.required_registration_file')))
        else callback()
      },
      trigger: 'change',
    },
  ],
  registrationPdf: [
    {
      required: true,
      validator: (rule, value, callback) => {
        if (!form.registrationPdfPath)
          callback(new Error(t('formSocial.required_registration_pdf')))
        else callback()
      },
      trigger: 'change',
    },
  ],
}

const onFormSubmit = () => {
  formRef.value.validate(async (valid) => {
    if (valid) {
      // 显示确认弹窗
      confirmDialogVisible.value = true
    } else {
      return false
    }
  })
}

// 确认提交
const confirmSubmit = async () => {
  submitting.value = true
  try {
    const data = {
      companyName: form.companyName,
      country: form.country,
      projectName: form.projectName,
      projectLeader: form.projectManager,
      phone: form.contact,
      registrationFormUrl: form.registrationFilePath,
      certificateUrl: form.registrationPdfPath,
    }

    await createSocialTeam(data)

    // 提交成功后清空表单
    resetForm()

    // 关闭确认弹窗
    confirmDialogVisible.value = false

    ElMessage.success('报名信息提交成功')
    // emit('submit', { ...form, fullPhoneNumber })
  } catch (error) {
    console.error('Submit error:', error)
    ElMessage.error('提交失败')
  } finally {
    submitting.value = false
  }
}

// 重置表单
const resetForm = () => {
  // 重置表单数据
  form.country = 'CN'
  form.companyName = ''
  form.projectName = ''
  form.serviceField = ''
  form.projectManager = ''
  form.contact = ''
  form.registrationFilePath = ''
  form.registrationFileName = ''
  form.registrationPdfPath = ''
  form.registrationPdfName = ''

  // 清空文件输入框
  if (registrationFileInput.value) {
    registrationFileInput.value.value = ''
  }
  if (pdfFileInput.value) {
    pdfFileInput.value.value = ''
  }

  // 重置表单验证状态
  formRef.value.resetFields()
}
</script>

<style scoped lang="scss">
.custom-form {
  max-width: 800px;
  margin: 0 auto;
  :deep(.el-form-item) {
    margin-bottom: 24px;
  }
  :deep(.el-form-item__label) {
    color: #374151;
    font-size: 14px;
    font-weight: 500;
    line-height: 2;
  }

  /* 输入框和选择框统一样式 */
  :deep(.el-input__wrapper),
  :deep(.el-select-v2__wrapper),
  :deep(.el-select-v2 .el-select-v2__wrapper) {
    height: 48px !important;
    min-height: 48px !important;
    padding: 0 16px !important;
    background-color: #f9fafb !important;
    border: 1px solid #d1d5db !important;
    box-shadow: none !important;
    border-radius: 8px !important;
    transition: all 0.2s ease;
    display: flex;
    align-items: center;
    box-sizing: border-box;
    &:hover {
      border-color: #a5b4fc !important;
    }
    &.is-focus {
      border-color: #4f46e5 !important;
      box-shadow: 0 0 0 1px #4f46e5 !important;
    }
  }

  :deep(.el-input__inner) {
    color: #111827;
    font-size: 16px;
    line-height: 48px !important;
    height: 48px !important;
    padding: 0 !important;
    &::placeholder {
      color: #9ca3af;
    }
  }

  /* select v2 内部输入框高度 */
  :deep(.el-select-v2__input-wrapper) {
    height: 48px !important;
    display: flex;
    align-items: center;
  }
  :deep(.el-select-v2__placeholder),
  :deep(.el-select-v2__wrapper .el-select-v2__input-wrapper) {
    font-size: 16px;
    color: #111827;
    line-height: 48px !important;
    height: 48px !important;
    display: flex;
    align-items: center;
  }
  :deep(.el-select-v2__placeholder.is-transparent) {
    color: #9ca3af !important;
  }

  /* prepend 插槽样式 */
  :deep(.el-input-group__prepend) {
    background-color: #f9fafb;
    color: #374151;
    border: 1px solid #d1d5db;
    border-right: none;
    padding: 0 15px;
    box-shadow: none !important;
    border-radius: 8px 0 0 8px;
    font-size: 16px;
    height: 48px !important;
    display: flex;
    align-items: center;
  }
  :deep(.el-input-group--prepend .el-input__wrapper) {
    border-top-left-radius: 0;
    border-bottom-left-radius: 0;
  }

  .upload-btn {
    background-color: #409eff;
    border-color: #409eff;
    color: #fff;
    width: 120px;
    &:hover {
      background-color: #66b1ff;
      border-color: #66b1ff;
    }
  }
  .submit-btn {
    height: 40px;
    font-size: 16px;
    background-color: #10b981;
    border-color: #10b981;
    color: #fff;
    &:hover {
      background-color: #059669;
      border-color: #059669;
    }
  }
  .submit-form-item {
    margin-bottom: 0;
    :deep(.el-form-item__content) {
      justify-content: flex-end;
    }
  }
  :deep(.el-upload__tip) {
    color: #6b7280;
    a {
      color: #409eff;
      text-decoration: none;
      &:hover {
        text-decoration: underline;
      }
    }
  }
}

.file-upload-container {
  .upload-area {
    display: flex;
    flex-direction: column;
    gap: 8px;
  }

  .file-info {
    .file-item {
      display: flex;
      align-items: center;
      gap: 12px;
      padding: 12px;
      background-color: #f9fafb;
      border: 1px solid #d1d5db;
      border-radius: 8px;

      .file-icon {
        color: #409eff;
        font-size: 20px;
      }

      .file-name {
        flex: 1;
        color: #374151;
        font-size: 14px;
        word-break: break-all;
      }

      .remove-btn {
        flex-shrink: 0;
      }
    }
  }
}

.confirm-content {
  p {
    margin-bottom: 16px;
    color: #374151;
    font-size: 14px;
    text-align: center;
  }
}

.dialog-footer {
  display: flex;
  justify-content: flex-end;
  gap: 12px;
}
</style>