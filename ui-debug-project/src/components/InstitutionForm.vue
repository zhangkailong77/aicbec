<template>
  <!-- 主容器 -->
  <div class="google-style-container">
    <el-form :model="form" ref="formRef" :rules="rules" class="google-style-form">
      <!-- 1. 基本信息 -->
      <div class="form-header">
        <h2 class="form-subtitle">{{ t('formInstitution.base_info') }}</h2>
      </div>
      <div class="form-content">
        <div class="form-row">
          <div class="row-label">{{ t('formInstitution.school_name') }}</div>
          <div class="row-control">
            <el-form-item prop="schoolName" class="inline-form-item">
              <el-input
                v-model="form.schoolName"
                :placeholder="t('formInstitution.required_school_name')"
              />
            </el-form-item>
          </div>
        </div>
        <div class="form-row">
          <div class="row-label">{{ t('formInstitution.team_name') }}</div>
          <div class="row-control">
            <el-form-item prop="teamName" class="inline-form-item">
              <el-input
                v-model="form.teamName"
                :placeholder="t('formInstitution.required_team_name')"
              />
            </el-form-item>
          </div>
        </div>
      </div>

      <!-- 2. 队长信息 -->
      <div class="form-header">
        <h2 class="form-subtitle">{{ t('formInstitution.captain_info') }}</h2>
      </div>
      <div class="form-content">
        <div class="form-row">
          <div class="row-label">{{ t('formInstitution.country') }}</div>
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
          <div class="row-label">{{ t('formInstitution.captain_name') }}</div>
          <div class="row-control">
            <el-form-item prop="captainName" class="inline-form-item">
              <el-input
                v-model="form.captainName"
                :placeholder="t('formInstitution.required_captain_name')"
              />
            </el-form-item>
          </div>
        </div>
        <div class="form-row">
          <div class="row-label">{{ t('formInstitution.captain_contact') }}</div>
          <div class="row-control">
            <el-form-item prop="captainPhone" class="inline-form-item">
              <el-input
                v-model="form.captainPhone"
                :placeholder="t('formInstitution.required_captain_contact')"
              >
                <template #prepend
                  ><span>{{ selectedCountryDialCode }}</span></template
                >
              </el-input>
            </el-form-item>
            <div class="el-upload__tip" style="margin-top: 4px">
              {{ t('formInstitution.team_notice') }}
            </div>
          </div>
        </div>
        <div class="form-row">
          <div class="row-label">{{ t('formInstitution.captain_email') }}</div>
          <div class="row-control">
            <el-form-item prop="captainEmail" class="inline-form-item">
              <el-input
                v-model="form.captainEmail"
                :placeholder="t('formInstitution.required_captain_email')"
              />
            </el-form-item>
          </div>
        </div>
      </div>

      <!-- 3. 队员信息 -->
      <div class="form-header">
        <h2 class="form-subtitle">{{ t('formInstitution.member_info') }}</h2>
      </div>
      <div class="form-content">
        <div class="form-row" style="background-color: #f8f9fa">
          <div class="row-label"></div>
          <div class="row-control multi-col-row">
            <div class="col-header">{{ t('formInstitution.member_name') }}</div>
            <div class="col-header">{{ t('formInstitution.member_country') }}</div>
            <div class="col-header">{{ t('formInstitution.member_school') }}</div>
          </div>
        </div>
        <template v-for="(member, index) in form.members" :key="index">
          <div class="form-row">
            <div class="row-label">
              {{ t('formInstitution.member_order') }}{{ index + 1
              }}<span v-if="index < 2" class="required-asterisk"> *</span>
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
                class="inline-form-item col"
              >
                <el-select-v2
                  v-model="member.nationality"
                  :options="countryOptions"
                  :placeholder="t('formInstitution.member_country')"
                  filterable
                />
              </el-form-item>
              <el-form-item
                :prop="'members.' + index + '.school'"
                :rules="rules.memberSchool"
                class="inline-form-item col"
              >
                <el-input
                  v-model="member.school"
                  :placeholder="t('formInstitution.member_school')"
                />
              </el-form-item>
            </div>
          </div>
        </template>

        <!-- ----------- START: 新增的下载链接 ----------- -->
        <div class="form-row">
          <!-- 空的label，用于对齐 -->
          <div class="row-label">{{ t('formSocial.cansai_template') }}</div>
          <div class="row-control">
            <a
              href="https://cbec2025.oss-cn-beijing.aliyuncs.com/院校赛道参赛报名表.xlsx"
              download
              target="_blank"
              rel="noopener noreferrer"
              style="color: #409eff; text-decoration: underline; font-size: 16px"
            >
              {{ t('formSocial.download_template') }}
            </a>
          </div>
        </div>
        <!-- ----------- END: 新增的下载链接 ----------- -->

        <!-- 文件上传区域 (保留并移至此) -->
        <div class="form-row file-row-restyle">
          <div class="row-label">{{ t('formInstitution.registration_pdf') }}</div>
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
                <p class="upload-sub-text">{{ t('formInstitution.file_type') }}</p>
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
            <div class="el-upload__tip" v-html="t('formInstitution.registration_pdf_tip')"></div>
          </div>
        </div>
      </div>

      <!-- 4. 指导老师信息 -->
      <div class="form-header">
        <h2 class="form-subtitle">{{ t('formInstitution.manager_info') }}</h2>
      </div>
      <div class="form-content">
        <template v-for="(advisor, index) in form.advisors" :key="'advisor-' + index">
          <div class="form-row">
            <div class="row-label">
              {{ t('formInstitution.manager_order') }}{{ index + 1
              }}<span v-if="index < 1" class="required-asterisk"> *</span>
            </div>
            <div class="row-control multi-col-row advisor-row">
              <el-form-item
                :prop="'advisors.' + index + '.name'"
                :rules="rules.advisorName"
                class="inline-form-item col"
              >
                <el-input v-model="advisor.name" :placeholder="t('formInstitution.member_name')" />
              </el-form-item>
              <el-form-item
                :prop="'advisors.' + index + '.phone'"
                :rules="rules.advisorPhone"
                class="inline-form-item col"
              >
                <el-input
                  v-model="advisor.phone"
                  :placeholder="t('formInstitution.manager_contact')"
                />
              </el-form-item>
              <el-form-item
                :prop="'advisors.' + index + '.department'"
                :rules="rules.advisorDepartment"
                class="inline-form-item col"
              >
                <el-input
                  v-model="advisor.department"
                  :placeholder="t('formInstitution.manager_school')"
                />
              </el-form-item>
              <el-form-item
                :prop="'advisors.' + index + '.title'"
                :rules="rules.advisorTitle"
                class="inline-form-item col"
              >
                <el-input
                  v-model="advisor.title"
                  :placeholder="t('formInstitution.manager_title')"
                />
              </el-form-item>
            </div>
          </div>
        </template>
      </div>

      <!-- 表单脚部 -->
      <div class="form-footer">
        <p class="form-tip">{{ t('register.form_footer_notice') }}</p>
        <el-button class="submit-btn-google" @click="onFormSubmit" :loading="submitting">{{
          t('formSocial.submit_btn')
        }}</el-button>
      </div>
    </el-form>

    <!-- 弹窗部分 (保留) -->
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
      :modal-append-to-body="true"
      :center="true"
      :lock-scroll="true"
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
import { getCountryList, createSchoolTeam } from '@/api/modules/race'
import { ElMessage } from 'element-plus'
import { Document, UploadFilled } from '@element-plus/icons-vue'
import axios from 'axios'

const { t } = useI18n()
const formRef = ref(null)
const pdfFileInput = ref(null)

const uploadDialogVisible = ref(false)
const uploadProgress = ref(0)
const uploadFileName = ref('')

const confirmDialogVisible = ref(false)
const submitting = ref(false)

// 国家列表逻辑 (复用于队长和队员)
const countryList = ref([])
const countryOptions = ref([])
const getCountryListFunc = async () => {
  try {
    const res = await getCountryList()
    countryList.value = res.data
    countryOptions.value = countryList.value.map((item) => ({
      label: `${item.countryNameZh} (${item.countryNameEn})`,
      value: item.countryCode,
      dialCode: item.dialCode,
    }))
  } catch (error) {
    console.error('Failed to get country list:', error)
  }
}
getCountryListFunc()

// 全新的表单数据结构
const form = reactive({
  schoolName: '',
  teamName: '',
  registrationPdfPath: '',
  registrationPdfName: '',
  country: 'CN',
  captainName: '',
  captainPhone: '',
  captainEmail: '',
  members: Array(4)
    .fill(null)
    .map(() => ({ name: '', nationality: '', school: '' })),
  advisors: Array(2)
    .fill(null)
    .map(() => ({ name: '', phone: '', department: '', title: '' })),
})

const selectedCountryDialCode = computed(() => {
  const selected = countryOptions.value.find((c) => c.value === form.country)
  return selected ? selected.dialCode : '+'
})

// 动态生成校验规则
const generateRequiredRule = (message) => [{ required: true, message, trigger: 'blur' }]

const rules = reactive({
  schoolName: generateRequiredRule(t('formInstitution.required_school_name')),
  teamName: generateRequiredRule(t('formInstitution.required_team_name')),
  country: [{ required: true, message: '请选择国家/地区', trigger: 'change' }],
  captainName: generateRequiredRule(t('formInstitution.required_captain_name')),
  captainPhone: generateRequiredRule(t('formInstitution.required_captain_contact')),
  captainEmail: [
    ...generateRequiredRule(t('formInstitution.required_captain_email')),
    {
      type: 'email',
      message: t('formInstitution.required_right_email'),
      trigger: ['blur', 'change'],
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
  // 队员和老师的规则在模板中动态应用
  memberName: [
    {
      validator: (rule, value, callback) => {
        const prop = rule.field // e.g., 'members.0.name'
        const index = parseInt(prop.split('.')[1])
        if (index < 2 && !value) {
          callback(new Error(t('formInstitution.required_member_name_index', { index: index + 1 })))
        } else {
          callback()
        }
      },
      trigger: 'blur',
    },
  ],
  memberSchool: [
    {
      validator: (rule, value, callback) => {
        const prop = rule.field
        const index = parseInt(prop.split('.')[1])
        if (index < 2 && !value) {
          callback(
            new Error(t('formInstitution.required_member_school_index', { index: index + 1 }))
          )
        } else {
          callback()
        }
      },
      trigger: 'blur',
    },
  ],
  advisorName: [
    {
      validator: (r, v, c) =>
        r.field.startsWith('advisors.0') && !v
          ? c(new Error(t('formInstitution.required_manager_name')))
          : c(),
      trigger: 'blur',
    },
  ],
  advisorPhone: [
    {
      validator: (r, v, c) =>
        r.field.startsWith('advisors.0') && !v
          ? c(new Error(t('formInstitution.required_contact')))
          : c(),
      trigger: 'blur',
    },
  ],
  advisorDepartment: [
    {
      validator: (r, v, c) =>
        r.field.startsWith('advisors.0') && !v
          ? c(new Error(t('formInstitution.required_manager_school')))
          : c(),
      trigger: 'blur',
    },
  ],
  advisorTitle: [
    {
      validator: (r, v, c) =>
        r.field.startsWith('advisors.0') && !v
          ? c(new Error(t('formInstitution.required_manager_title')))
          : c(),
      trigger: 'blur',
    },
  ],
})

// 文件上传相关函数 (保留)
const triggerFileInput = (type) => {
  if (type === 'pdf') pdfFileInput.value.click()
}

const handleFileSelect = async (event, type) => {
  const file = event.target.files[0]
  if (!file) return
  const isPdf = file.name.endsWith('.pdf')
  const isSizeOk = file.size <= 10 * 1024 * 1024

  if (!isPdf) return ElMessage.error('请选择 PDF 文件 (.pdf)')
  if (!isSizeOk) return ElMessage.error('文件大小不能超过 10MB')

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
    // const filePath = 'https://www.baidu.com'
    form.registrationPdfPath = filePath
    form.registrationPdfName = file.name
    formRef.value.validateField('registrationPdf')
    ElMessage.success('文件上传成功')
  } catch (error) {
    console.error('Upload error:', error)
    ElMessage.error('文件上传失败')
    throw error
  } finally {
    setTimeout(() => {
      uploadDialogVisible.value = false
    }, 1000)
  }
}

const removeFile = (type) => {
  if (type === 'pdf') {
    form.registrationPdfPath = ''
    form.registrationPdfName = ''
    if (pdfFileInput.value) pdfFileInput.value.value = ''
    formRef.value.validateField('registrationPdf')
  }
}

// 表单提交逻辑 (保留)
const onFormSubmit = () => {
  formRef.value.validate((valid) => {
    if (valid) {
      // 滚动到页面最顶部 - 使用多种方法确保成功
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
    // 过滤掉选填且未填写的队员和老师
    const finalForm = JSON.parse(JSON.stringify(form))
    finalForm.members = finalForm.members.filter((m) => m.name && m.school)
    finalForm.advisors = finalForm.advisors.filter((a) => a.name)

    // 构建接口参数，将数组数据转换为单独字段
    const data = {
      // 基本信息
      schoolName: finalForm.schoolName,
      teamName: finalForm.teamName,

      // 队长信息
      leaderName: finalForm.captainName,
      leaderCountry: finalForm.country,
      leaderPhone: finalForm.captainPhone,
      leaderEmail: finalForm.captainEmail,

      // 队员信息 - 最多4个队员
      memberName1: finalForm.members[0]?.name || '',
      memberCountry1: finalForm.members[0]?.nationality || '',
      memberSchool1: finalForm.members[0]?.school || '',

      memberName2: finalForm.members[1]?.name || '',
      memberCountry2: finalForm.members[1]?.nationality || '',
      memberSchool2: finalForm.members[1]?.school || '',

      memberName3: finalForm.members[2]?.name || '',
      memberCountry3: finalForm.members[2]?.nationality || '',
      memberSchool3: finalForm.members[2]?.school || '',

      memberName4: finalForm.members[3]?.name || '',
      memberCountry4: finalForm.members[3]?.nationality || '',
      memberSchool4: finalForm.members[3]?.school || '',

      // 指导老师信息 - 最多2个老师
      teacherName1: finalForm.advisors[0]?.name || '',
      teacherPhone1: finalForm.advisors[0]?.phone || '',
      teacherCollege1: finalForm.advisors[0]?.department || '',
      teacherOffice1: finalForm.advisors[0]?.title || '',

      teacherName2: finalForm.advisors[1]?.name || '',
      teacherPhone2: finalForm.advisors[1]?.phone || '',
      teacherCollege2: finalForm.advisors[1]?.department || '',
      teacherOffice2: finalForm.advisors[1]?.title || '',

      // 证明材料
      certificateUrl: finalForm.registrationPdfPath,
    }

    await createSchoolTeam(data)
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

// 重置表单以适应新结构
const resetForm = () => {
  formRef.value.resetFields()
  Object.assign(form, {
    schoolName: '',
    teamName: '',
    registrationPdfPath: '',
    registrationPdfName: '',
    country: 'CN',
    captainName: '',
    captainPhone: '',
    captainEmail: '',
    members: Array(4)
      .fill(null)
      .map(() => ({ name: '', nationality: '', school: '' })),
    advisors: Array(2)
      .fill(null)
      .map(() => ({ name: '', phone: '', department: '', title: '' })),
  })
  if (pdfFileInput.value) pdfFileInput.value.value = ''
}
</script>

<style scoped lang="scss">

.el-upload__tip :deep(.highlight-tip) {
  font-weight: bold;
  color: red;
}
// --- 您的所有原始样式都保留在此 ---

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
  &:not(:first-of-type) {
    border-top: 1px solid #dadce0;
    margin-top: 8px;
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
  padding-bottom: 8px;
  &:last-of-type .form-row:last-child {
    border-bottom: none;
  }
}
.el-dialog {
  height: 600px;
}
// 表单行
.form-row {
  display: flex;
  align-items: center;
  min-height: 64px;
  padding: 0 24px;
  border-bottom: 1px solid #e8eaed;
  transition: background-color 0.2s ease-in-out;
  &:last-child {
    /* border-bottom: none; */
  }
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

// **--- 新增样式 ---**
/* --- 请用此代码块替换原有的 .multi-col-row 和 .advisor-row 样式 --- */

/* 用于多列表单行的容器 (队员和老师) */
.multi-col-row {
  display: flex;
  align-items: center;
  gap: 20px; /* 列之间的间距 */
  width: 100%;
}

/* 队员信息行的列宽分配 */
.multi-col-row .col-header:nth-child(1), /* 姓名(表头) */
.multi-col-row .col:nth-child(1),       /* 姓名(输入框) */
.multi-col-row .col-header:nth-child(2), /* 国籍(表头) */
.multi-col-row .col:nth-child(2) {
  /* 国籍(输入框) */
  flex: 1; /* 分配1份空间 */
  min-width: 0;
}

.multi-col-row .col-header:nth-child(3), /* 学校名称(表头) */
.multi-col-row .col:nth-child(3) {
  /* 学校名称(输入框) */
  flex: 2; /* 分配2份空间，宽度是其他的两倍 */
  min-width: 0;
}

.col-header {
  font-size: 14px;
  color: #202124;
  font-weight: 500;
}

/* 指导老师信息行的列宽分配 (四列平分) */
.advisor-row {
  gap: 16px;
}

.advisor-row .col {
  flex: 1;
  min-width: 0;
}
// **--- 新增样式结束 ---**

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
  white-space: pre-line;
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
  justify-content: space-between;
  align-items: center;
  padding: 24px;
  background-color: #f8f9fa;
  border-top: 1px solid #e8eaed;
  .form-tip {
    font-size: 13px;
    color: #5f6368;
    margin: 0;
  }
  .submit-btn-google {
    background-color: #242222;
    color: white;
    font-weight: 600;
    border: none;
    border-radius: 999px;
    padding: 20px 32px;
    font-size: 16px;
    cursor: pointer;
    letter-spacing: 1px;
    transition: all 0.3s ease-in-out;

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
      background-color: #8f6168;
      box-shadow: none;
      transform: none;
    }
  }
}

// 弹窗样式
.upload-progress,
.confirm-content,
.dialog-footer {
}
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

/* --- 新增样式：用于标记必填项的红色星号 --- */
.required-asterisk {
  color: #d93025; /* 这是Google风格表单中常用的红色 */
  font-weight: bold;
  margin-left: 2px;
}

/* --- START: 390px 小屏幕适配 --- */
@media (max-width: 390px) {
  // 调整主容器和表头
  .google-style-container {
    margin: 0;
    border: none;
    border-radius: 0;
  }
  .form-header {
    padding: 20px 16px; // 减小内边距
  }
  .form-header .form-subtitle {
    font-size: 18px; // 减小标题字体
  }

  // 基础表单行改为垂直堆叠
  .form-row {
    flex-direction: column;
    align-items: flex-start;
    padding: 16px;
    gap: 8px;
  }
  .form-row .row-label {
    width: auto;
    padding-right: 0;
    font-size: 13px;
  }

  // --- 核心修改：处理多列表单 ---

  // 隐藏桌面端的多列表头
  .multi-col-row .col-header {
    display: none;
  }

  // 将多列容器本身也改为垂直堆叠
  .multi-col-row {
    flex-direction: column;
    align-items: stretch; // 让内部项全宽
    gap: 16px; // 增加垂直间距
  }

  // 让每个输入框都占据全部宽度
  .multi-col-row .col {
    flex: 1 1 100%; // 确保占满宽度
  }

  // --- 文件上传和脚部适配（与SocialForm类似） ---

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

  .form-footer {
    flex-direction: column;
    gap: 16px;
    padding: 24px 16px;
  }
  .form-footer .form-tip {
    text-align: center;
    font-size: 12px;
  }
  .submit-btn-google {
    width: 100%;
    padding: 18px 24px;
    font-size: 16px;
  }

  // 弹窗适配
  :deep(.el-dialog) {
    width: 90vw !important;
  }
}
/* --- END: 390px 小屏幕适配 --- */

/* --- 弹窗样式 --- */
/* 使用Element Plus内置的center和modal-append-to-body属性 */

/* 确保页面可以正常滚动 */
html,
body {
  scroll-behavior: smooth;
  overflow-x: hidden;
}

/* 确保表单容器不会阻止滚动 */
.google-style-container {
  position: relative;
  z-index: 1;
}
</style>