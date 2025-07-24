<template>
  <!-- 主容器，采用新的样式类 -->
  <div class="google-style-container">
    <el-form :model="form" ref="formRef" :rules="rules" class="google-style-form">
      <!-- 1. 基本信息 -->
      <div class="form-header">
        <h2 class="form-subtitle">{{ t('formSocial.base_info') }}</h2>
      </div>
      <div class="form-content">
        <div class="form-row">
          <div class="row-label">{{ t('formSocial.company_name') }}</div>
          <div class="row-control">
            <el-form-item prop="companyName" class="inline-form-item">
              <el-input
                v-model="form.companyName"
                :placeholder="t('formSocial.required_company_name')"
              />
            </el-form-item>
          </div>
        </div>
        <div class="form-row">
          <div class="row-label">{{ t('formSocial.project_name') }}</div>
          <div class="row-control">
            <el-form-item prop="projectName" class="inline-form-item">
              <el-input
                v-model="form.projectName"
                :placeholder="t('formSocial.required_project_name')"
              />
            </el-form-item>
          </div>
        </div>
      </div>

      <!-- 2. 负责人信息 -->
      <div class="form-header">
        <h2 class="form-subtitle">{{ t('formSocial.manager_info') }}</h2>
      </div>
      <div class="form-content">
        <div class="form-row">
          <div class="row-label">{{ t('formSocial.country') }}</div>
          <div class="row-control">
            <el-form-item prop="country" class="inline-form-item">
              <el-select-v2
                v-model="form.country"
                :options="countryOptions"
                placeholder="请选择国家/地区"
                filterable
              />
            </el-form-item>
          </div>
        </div>
        <div class="form-row">
          <div class="row-label">{{ t('formSocial.project_manager') }}</div>
          <div class="row-control">
            <el-form-item prop="leaderName" class="inline-form-item">
              <el-input
                v-model="form.leaderName"
                :placeholder="t('formSocial.required_project_manager')"
              />
            </el-form-item>
          </div>
        </div>
        <div class="form-row">
          <div class="row-label">{{ t('formSocial.contact') }}</div>
          <div class="row-control">
            <el-form-item prop="contact" class="inline-form-item">
              <el-input v-model="form.contact" :placeholder="t('formSocial.required_contact')">
                <template #prepend
                  ><span>{{ selectedCountryDialCode }}</span></template
                >
              </el-input>
            </el-form-item>
          </div>
        </div>
        <div class="form-row">
          <div class="row-label">{{ t('formSocial.email') }}</div>
          <div class="row-control">
            <el-form-item prop="email" class="inline-form-item">
              <el-input v-model="form.email" :placeholder="t('formSocial.required_email')" />
            </el-form-item>
          </div>
        </div>
      </div>

      <!-- 3. 队员信息 -->
      <div class="form-header">
        <h2 class="form-subtitle">{{ t('formSocial.member_info') }}</h2>
      </div>
      <div class="form-content">
        <!-- 表头，与院校赛道样式一致 -->
        <div class="form-row" style="background-color: #f8f9fa">
          <div class="row-label"></div>
          <div class="row-control multi-col-row">
            <div class="col-header">{{ t('formInstitution.member_name') }}</div>
            <div class="col-header">{{ t('formInstitution.member_country') }}</div>
          </div>
        </div>
        <!-- 队员列表 -->
        <template v-for="(member, index) in form.members" :key="index">
          <div class="form-row">
            <div class="row-label">
              {{ t('formInstitution.member_order') }} {{ index + 1 }}
              <span v-if="index === 0" class="required-asterisk"> *</span>
              <span v-else></span>
            </div>
            <div class="row-control multi-col-row">
              <el-form-item
                :prop="'members.' + index + '.name'"
                :rules="rules.memberName"
                class="inline-form-item col"
              >
                <el-input v-model="member.name" :placeholder="t('formInstitution.member_name')" />
              </el-form-item>
              <el-form-item
                :prop="'members.' + index + '.nationality'"
                :rules="rules.memberNationality"
                class="inline-form-item col"
              >
                <el-select-v2
                  v-model="member.nationality"
                  :options="countryOptions"
                  :placeholder="t('formInstitution.member_country')"
                  filterable
                  clearable
                />
              </el-form-item>
            </div>
          </div>
        </template>
      </div>

      <div class="form-content">
        <div class="form-row">
          <div class="row-label">{{ t('formSocial.cansai_template') }}</div>
          <div class="row-control">
            <a
              href="https://cbec2025.oss-cn-beijing.aliyuncs.com/社会赛道参赛报名表.xlsx"
              download
              target="_blank"
              rel="noopener noreferrer"
              style="color: #409eff; text-decoration: underline; font-size: 16px"
            >
              {{ t('formSocial.download_template') }}
            </a>
          </div>
        </div>
      </div>

      <div class="form-row file-row-restyle">
        <div class="row-label">{{ t('formSocial.registration_pdf') }}</div>
        <div class="row-control">
          <el-form-item prop="registrationPdf" class="inline-form-item">
            <div
              v-if="!form.registrationPdfPath"
              class="drag-drop-area"
              @click="triggerFileInput('pdf')"
            >
              <el-icon class="upload-icon-restyle"><UploadFilled /></el-icon>
              <p class="upload-main-text">
                <span class="upload-click-link">{{ t('formSocial.upload_btn') }}</span>
              </p>
              <p class="upload-sub-text">{{ t('formSocial.file_type') }}</p>
            </div>
            <div v-else class="file-info-display">
              <el-icon class="file-icon"><Document /></el-icon>
              <span class="file-name">{{ form.registrationPdfName }}</span>
              <el-button link type="danger" @click="removeFile('pdf')" class="remove-link"
                >移除</el-button
              >
            </div>
            <input
              ref="pdfFileInput"
              type="file"
              accept=".pdf"
              style="display: none"
              @change="handleFileSelect($event, 'pdf')"
            />
          </el-form-item>
          <div class="el-upload__tip" v-html="t('formSocial.registration_pdf_tip')"></div>
        </div>
      </div>

      <!-- 3. 表单脚部 -->
      <div class="form-footer">
        <!-- 将提示信息和按钮放在同一行，并用样式控制它们的对齐 -->
        <p class="form-tip">{{ t('register.form_footer_notice') }}</p>
        <el-button class="submit-btn-google" @click="onFormSubmit" :loading="submitting">{{
          t('formSocial.submit_btn')
        }}</el-button>
      </div>
    </el-form>

    <!-- 弹窗部分 -->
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
    <el-dialog
      v-model="confirmDialogVisible"
      :title="t('register.submit_confirm_title')"
      width="400px"
      :close-on-click-modal="false"
    >
      <div class="confirm-content">
        <p>{{ t('register.submit_confirm_content') }}</p>
      </div>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="confirmDialogVisible = false">{{
            t('register.submit_confirm_cancel')
          }}</el-button>
          <el-button type="primary" @click="confirmSubmit" :loading="submitting">{{
            t('register.submit_confirm_title')
          }}</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { reactive, ref, computed } from 'vue'
import { useI18n } from 'vue-i18n'
import axios from 'axios'
import { getCountryList, createSocialTeam } from '@/api/modules/race'
import { ElMessage } from 'element-plus'
import { Document, UploadFilled } from '@element-plus/icons-vue'

const { t } = useI18n()
const emit = defineEmits(['submit'])
const formRef = ref(null)
// const registrationFileInput = ref(null)
const pdfFileInput = ref(null)

const countryList = ref([])
const countryOptions = ref([])
const getCountryListFunc = async () => {
  try {
    const res = await getCountryList()
    countryList.value = res.data
    countryOptions.value = countryList.value.map((item) => ({
      label: item.countryNameZh + '(' + item.countryNameEn + ')',
      value: item.countryCode,
      dialCode: item.dialCode,
    }))
  } catch (error) {
    console.error('Failed to get country list:', error)
  }
}
getCountryListFunc()

const form = reactive({
  companyName: '',
  projectName: '',
  country: 'CN',
  leaderName: '', // 使用 leaderName
  contact: '',
  email: '',
  registrationPdfPath: '',
  registrationPdfName: '',
  members: Array(4)
    .fill(null)
    .map(() => ({ name: '', nationality: '' })), // 队员信息，与院校赛道结构一致
})

const selectedCountryDialCode = computed(() => {
  const selected = countryOptions.value.find((c) => c.value === form.country)
  return selected ? selected.dialCode : '+'
})

const uploadDialogVisible = ref(false)
const uploadProgress = ref(0)
const uploadFileName = ref('')

const confirmDialogVisible = ref(false)
const submitting = ref(false)

const triggerFileInput = (type) => {
  // if (type === 'registration') registrationFileInput.value.click();
  if (type === 'pdf') pdfFileInput.value.click()
}

const handleFileSelect = async (event, type) => {
  const file = event.target.files[0]
  if (!file) return

  // const isXlsx = file.name.endsWith('.xlsx');
  const isPdf = file.name.endsWith('.pdf')
  const isSizeOk = file.size <= 10 * 1024 * 1024

  // if (type === 'registration' && !isXlsx) return ElMessage.error('请选择 Excel 文件 (.xlsx)');
  if (type === 'pdf' && !isPdf) return ElMessage.error('请选择 PDF 文件 (.pdf)')
  if (!isSizeOk) return ElMessage.error(t('formSocial.file_type'))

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
    if (type === 'pdf') {
      form.registrationPdfPath = filePath
      form.registrationPdfName = file.name
      formRef.value.validateField('registrationPdf')
    }
    ElMessage.success('文件上传成功')
  } catch (error) {
    console.error('Upload error:', error)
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
  // if (type === 'registration') {
  //   form.registrationFilePath = '';
  //   form.registrationFileName = '';
  //   if (registrationFileInput.value) registrationFileInput.value.value = '';
  //   formRef.value.validateField('registrationFile');
  // } else
  if (type === 'pdf') {
    form.registrationPdfPath = ''
    form.registrationPdfName = ''
    if (pdfFileInput.value) pdfFileInput.value.value = ''
    formRef.value.validateField('registrationPdf')
  }
}

const rules = reactive({
  companyName: [
    { required: true, message: t('formSocial.required_company_name'), trigger: 'blur' },
  ],
  projectName: [
    { required: true, message: t('formSocial.required_project_name'), trigger: 'blur' },
  ],
  country: [{ required: true, message: '请选择国家/地区', trigger: 'change' }],
  leaderName: [
    { required: true, message: t('formSocial.required_project_manager'), trigger: 'blur' },
  ],
  contact: [{ required: true, message: t('formSocial.required_contact'), trigger: 'blur' }],
  email: [
    { required: true, message: t('formSocial.required_email'), trigger: 'blur' },
    {
      type: 'email',
      message: t('formInstitution.required_right_email'),
      trigger: ['blur', 'change'],
    },
  ],
  // 队员1姓名为必填（动态校验）
  memberName: [
    {
      validator: (rule, value, callback) => {
        const index = parseInt(rule.field.split('.')[1])
        if (index === 0 && !value) {
          callback(new Error(t('formSocial.required_member_name_index')))
        } else {
          callback()
        }
      },
      trigger: 'blur',
    },
  ],
  // 队员1国籍为必填（动态校验）
  memberNationality: [
    {
      validator: (rule, value, callback) => {
        const index = parseInt(rule.field.split('.')[1])
        if (index === 0 && !value) {
          callback(new Error(t('formSocial.required_member_country')))
        } else {
          callback()
        }
      },
      trigger: 'change',
    },
  ],
  registrationPdf: [
    {
      required: true,
      validator: (rule, value, callback) =>
        form.registrationPdfPath
          ? callback()
          : callback(new Error(t('formInstitution.required_registration_pdf'))),
      trigger: 'change',
    },
  ],
})

const onFormSubmit = () => {
  formRef.value.validate((valid) => {
    if (valid) {
      try {
        // 方法1: 使用 scrollIntoView 滚动到 html 元素
        const htmlElement = document.documentElement
        htmlElement.scrollIntoView({ behavior: 'smooth', block: 'start' })

        // 方法2: 备用方案 - 直接设置 scrollTop
        setTimeout(() => {
          document.documentElement.scrollTop = 0
          document.body.scrollTop = 0
        }, 100)

        // 方法3: 如果上面都不行，使用 window.scrollTo
        setTimeout(() => {
          window.scrollTo({ top: 0, behavior: 'smooth' })
        }, 200)
      } catch (error) {
        console.error('Scroll error:', error)
        // 最后的备用方案
        window.scrollTo(0, 0)
      }

      setTimeout(() => {
        // 显示确认弹窗
        confirmDialogVisible.value = true
      }, 500)
    } else {
      ElMessage.error(t('register.required_form_notice'))
    }
  })
}

const confirmSubmit = async () => {
  submitting.value = true
  try {
    const data = {
      companyName: form.companyName,
      projectName: form.projectName,
      projectLeader: form.leaderName, // 使用 leaderName
      phone: form.contact,
      email: form.email,
      country: form.country,
      certificateUrl: form.registrationPdfPath,
      members: form.members
        .filter((m) => m.name && m.nationality)
        .map((m) => ({ name: m.name, country: m.nationality })),
    }
    await createSocialTeam(data)
    resetForm()
    confirmDialogVisible.value = false
    ElMessage.success(t('register.submit_success'))
  } catch (error) {
    console.error('Submit error:', error)
    ElMessage.error(t('register.submit_fail'))
  } finally {
    submitting.value = false
  }
}

const resetForm = () => {
  formRef.value.resetFields()
  Object.assign(form, {
    companyName: '',
    projectName: '',
    country: 'CN',
    leaderName: '',
    contact: '',
    email: '',
    registrationPdfPath: '',
    registrationPdfName: '',
    members: Array(4)
      .fill(null)
      .map(() => ({ name: '', nationality: '' })),
  })
  if (pdfFileInput.value) pdfFileInput.value.value = ''
}
</script>

<style scoped lang="scss">
// 主容器
.google-style-container {
  max-width: 960px;
  margin: 40px auto;
  background-color: #fff;
  border: 1px solid #dadce0;
  border-radius: 8px;
  overflow: hidden;
}

// 表单头部
.form-header {
  padding: 24px;
  border-bottom: 1px solid #dadce0;
  .form-title {
    font-size: 22px;
    font-weight: 500;
    color: #202124;
    margin: 0 0 8px 0;
  }
  .form-subtitle {
    font-size: 20px;
    font-weight: 600;
    color: #5f6368;
    margin: 0;
  }
}

// 表单内容区
.form-content {
  padding: 8px 0;
}

// 表单行
.form-row {
  display: flex;
  align-items: center;
  min-height: 64px;
  padding: 0 24px;
  border-bottom: 1px solid #e8eaed;
  transition: background-color 0.2s ease-in-out;
  &:hover {
    background-color: #f8f9fa;
  }
  .row-label {
    width: 160px;
    flex-shrink: 0;
    font-size: 14px;
    color: #5f6368;
    padding-right: 16px;
  }
  .row-control {
    flex-grow: 1;
    font-size: 15px;
    color: #202124;
  }
}

/* 多列布局核心样式，从院校赛道迁移 */
.multi-col-row {
  display: flex;
  align-items: center;
  gap: 20px;
  width: 100%;
}
.multi-col-row .col-header {
  font-size: 14px;
  color: #202124;
  font-weight: 500;
  flex: 1;
}
.multi-col-row .col {
  flex: 1;
  min-width: 0;
}

.required-asterisk {
  color: #d93025;
  font-weight: bold;
  margin-left: 2px;
}

// 隐藏 el-form-item 默认布局
.inline-form-item {
  width: 100%;
  margin-bottom: 0 !important;
  :deep(.el-form-item__label-wrap) {
    display: none;
  }
  :deep(.el-form-item__content) {
    display: block;
  }
}

// 输入框和选择框透明化
:deep(.el-input__wrapper),
:deep(.el-select-v2 .el-select-v2__wrapper) {
  background-color: transparent !important;
  box-shadow: none !important;
  border: none !important;
  padding: 0 !important;
  border-radius: 0 !important;
  border-bottom: 1px solid transparent !important;
  transition: border-color 0.3s ease;
}
:deep(.el-input__inner) {
  height: 40px !important;
  line-height: 40px !important;
}
:deep(.el-input-group__prepend) {
  background-color: transparent !important;
  box-shadow: none !important;
  border: none !important;
  color: #5f6368;
  padding: 0 10px 0 0;
}

// 激活时的下划线
:deep(.el-input__wrapper.is-focus),
:deep(.el-select-v2 .el-select-v2__wrapper.is-focused) {
  border-bottom: 2px solid #1a73e8 !important;
}

// 文件上传行样式
.file-row-restyle {
  align-items: flex-start;
  padding-top: 20px;
  padding-bottom: 20px;
  .row-label {
    padding-top: 8px;
  }
}

// 全新的拖拽上传区域样式
.drag-drop-area {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  width: 100%;
  min-height: 140px;
  border: 2px dashed #d9d9d9;
  border-radius: 6px;
  background-color: #fafafa;
  cursor: pointer;
  transition: border-color 0.3s ease;
  padding: 20px;
  box-sizing: border-box;
  &:hover {
    border-color: #1a73e8;
  }
  .upload-icon-restyle {
    font-size: 42px;
    color: #8c939d;
    margin-bottom: 16px;
  }
  .upload-main-text {
    font-size: 15px;
    color: #606266;
    margin: 0;
    .upload-click-link {
      color: #1a73e8;
      font-weight: 500;
    }
  }
  .upload-sub-text {
    font-size: 12px;
    color: #909399;
    margin-top: 8px;
  }
}

// 上传后文件信息显示
.file-info-display {
  display: flex;
  align-items: center;
  height: 40px;
  .file-icon {
    color: #5f6368;
    margin-right: 8px;
  }
  .file-name {
    flex: 1;
    overflow: hidden;
    text-overflow: ellipsis;
    white-space: nowrap;
  }
  .remove-link {
    margin-left: auto;
    font-size: 13px;
    flex-shrink: 0;
  }
}

// 附件提示
.el-upload__tip {
  white-space: pre-line; /*  这个属性是关键！ */
  line-height: 1.6;
  font-size: 12px;
  color: #5f6368;
  margin-top: 8px;
  line-height: 1.4;
  :deep(a) {
    color: #1a73e8;
    text-decoration: none;
    &:hover {
      text-decoration: underline;
    }
  }
}

// 表单验证错误提示
:deep(.el-form-item__error) {
  padding-top: 2px;
  font-size: 12px;
  position: static;
}

// 表单脚部
.form-footer {
  display: flex;
  justify-content: space-between; // *** 核心修改：让两端对齐 ***
  align-items: center;
  padding: 24px;
  background-color: #f8f9fa;
  border-top: 1px solid #e8eaed;

  // 控制提示文字的样式
  .form-tip {
    font-size: 13px;
    color: #5f6368;
    margin: 0; // 确保没有多余的外边距
  }
}

// 全新的黑色提交按钮样式
.submit-btn-google {
  background-color: #242222;
  color: white; // 基础状态文字颜色
  font-weight: 600;
  border: none;
  border-radius: 999px;
  padding: 20px 32px;
  font-size: 16px;
  cursor: pointer;
  letter-spacing: 1px;
  transition: all 0.3s ease-in-out;

  // *** 核心修正：使用 :deep() 提高样式优先级 ***
  :deep(span) {
    color: white !important; // 确保任何状态下文字都是白色
  }

  &:hover {
    background-color: #464445;
    transform: translateY(-2px);
    box-shadow: 0 4px 15px rgba(0, 0, 0, 0.1);
  }

  &:active {
    transform: translateY(0);
    box-shadow: 0 1px 5px rgba(0, 0, 0, 0.1);
  }

  &.is-loading {
    background-color: #8f8f8f;
    box-shadow: none;
    transform: none;
  }
}

// 弹窗样式
.upload-progress {
  text-align: center;
}
.upload-text {
  margin-top: 16px;
  color: #6b7280;
  font-size: 14px;
}
.confirm-content p {
  margin-bottom: 16px;
  color: #374151;
  font-size: 14px;
  text-align: center;
}
.dialog-footer {
  display: flex;
  justify-content: flex-end;
  gap: 12px;
}

/* --- START: 390px 小屏幕适配 --- */
@media (max-width: 390px) {
  // 让主容器全宽显示，移除边框和外边距
  .google-style-container {
    margin: 0;
    border: none;
    border-radius: 0;
  }

  // 核心：将表单的行布局从“横向”改为“纵向堆叠”
  .form-row {
    flex-direction: column; // 垂直堆叠
    align-items: flex-start; // 元素左对齐
    padding: 16px; // 统一调整内边距
    gap: 8px; // 在标签和输入框之间增加一点间隙
  }

  // 调整行内标签的样式
  .form-row .row-label {
    width: auto; // 移除固定宽度
    padding-right: 0; // 移除右侧内边距
    font-size: 13px; // 可以适当减小字体大小
  }

  // 调整文件上传区域的大小
  .drag-drop-area {
    min-height: 120px;
    padding: 15px;
  }
  .drag-drop-area .upload-icon-restyle {
    font-size: 36px;
    margin-bottom: 8px;
  }
  .drag-drop-area .upload-main-text,
  .drag-drop-area .upload-sub-text {
    font-size: 14px;
    text-align: center;
  }

  // 调整表单脚部布局
  .form-footer {
    flex-direction: column; // 同样改为垂直堆叠
    gap: 16px; // 增加元素间的垂直间距
    padding: 24px 16px; // 调整内边距
  }

  // 让提示文本居中
  .form-footer .form-tip {
    text-align: center;
    font-size: 12px;
  }

  // 让提交按钮全宽，更适合移动端点击
  .submit-btn-google {
    width: 100%;
    padding: 18px 24px;
    font-size: 16px;
  }

  // 适配弹窗宽度，防止超出屏幕
  :deep(.el-dialog) {
    width: 90vw !important;
  }
}
/* --- END: 390px 小屏幕适配 --- */
</style>