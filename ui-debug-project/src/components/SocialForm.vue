<template>
  <el-form :model="form" label-position="top" label-width="140px" ref="formRef" :rules="rules" class="custom-form">
    <el-form-item prop="country">
      <template #label>
        <span style="white-space: nowrap;">{{ t('formSocial.country') }}</span>
      </template>
      <el-select-v2
        v-model="form.country"
        :options="countryOptions"
        :placeholder="t('formSocial.required_country')"
        filterable
        style="width: 100%;"
      />
    </el-form-item>

    <el-form-item prop="companyName">
      <template #label>
        <span style="white-space: nowrap;">{{ t('formSocial.company_name') }}</span>
      </template>
      <el-input v-model="form.companyName" :placeholder="t('formSocial.required_company_name')"></el-input>
    </el-form-item>

    <el-form-item prop="projectName">
      <template #label>
        <span style="white-space: nowrap;">{{ t('formSocial.project_name') }}</span>
      </template>
      <el-input v-model="form.projectName" :placeholder="t('formSocial.required_project_name')"></el-input>
    </el-form-item>

    <!-- <el-form-item prop="serviceField">
      <template #label>
        <span style="white-space: nowrap;">{{ t('formSocial.service_field') }}</span>
      </template>
      <el-input v-model="form.serviceField" :placeholder="t('formSocial.required_service_field')"></el-input>
    </el-form-item> -->

    <el-form-item prop="projectManager">
      <template #label>
        <span style="white-space: nowrap;">{{ t('formSocial.project_manager') }}</span>
      </template>
      <el-input v-model="form.projectManager" :placeholder="t('formSocial.required_project_manager')"></el-input>
    </el-form-item>
    
    <el-form-item prop="contact">
      <template #label>
        <span style="white-space: nowrap;">{{ t('formSocial.contact') }}</span>
      </template>
      <el-input v-model="form.contact" :placeholder="t('formSocial.required_contact')">
        <template #prepend>
          <span>{{ selectedCountryDialCode }}</span>
        </template>
      </el-input>
    </el-form-item>

    <el-form-item prop="registrationFile">
      <template #label>
        <span style="white-space: nowrap;">{{ t('formSocial.registration_file') }}</span>
      </template>
      <el-upload
        action="#"
        :auto-upload="false"
        v-model:file-list="form.registrationFile"
        accept=".xlsx"
      >
        <el-button class="upload-btn">{{ t('formSocial.upload_btn') }}</el-button>
        <template #tip>
          <div class="el-upload__tip" v-html="t('formSocial.registration_file_tip')"></div>
        </template>
      </el-upload>
    </el-form-item>

    <el-form-item prop="registrationPdf">
      <template #label>
        <span style="white-space: nowrap;">{{ t('formSocial.registration_pdf') }}</span>
      </template>
      <el-upload
        action="#"
        :auto-upload="false"
        v-model:file-list="form.registrationPdf"
        accept=".pdf"
      >
        <el-button class="upload-btn">{{ t('formSocial.upload_btn') }}</el-button>
        <template #tip>
          <div class="el-upload__tip">{{ t('formSocial.registration_pdf_tip') }}</div>
        </template>
      </el-upload>
    </el-form-item>

    <el-form-item class="submit-form-item">
      <el-button class="submit-btn" @click="onFormSubmit">{{ t('formSocial.submit_btn') }}</el-button>
    </el-form-item>
  </el-form>
</template>

<script setup>
import { reactive, ref, computed } from 'vue'
import { useI18n } from 'vue-i18n'

const { t, locale } = useI18n()
const emit = defineEmits(['submit'])
const formRef = ref(null)
const countryList = [
  { value: 'CN', label: '中国 (China)', dialCode: '+86' },
  { value: 'TH', label: '泰国 (Thailand)', dialCode: '+66' },
  { value: 'VN', label: '越南 (Vietnam)', dialCode: '+84' },
  { value: 'MY', label: '马来西亚 (Malaysia)', dialCode: '+60' },
];
const countryOptions = ref(countryList);
const form = reactive({
  country: 'CN',
  companyName: '',
  projectName: '',
  serviceField: '',
  projectManager: '',
  contact: '',
  registrationFile: [],
  registrationPdf: [],
})
const selectedCountryDialCode = computed(() => {
  const selected = countryList.find(c => c.value === form.country);
  return selected ? selected.dialCode : '+';
});
const rules = {
  country: [{ required: true, message: t('formSocial.required_country'), trigger: 'change' }],
  companyName: [{ required: true, message: t('formSocial.required_company_name'), trigger: 'blur' }],
  projectName: [{ required: true, message: t('formSocial.required_project_name'), trigger: 'blur' }],
  serviceField: [{ required: true, message: t('formSocial.required_service_field'), trigger: 'blur' }],
  projectManager: [{ required: true, message: t('formSocial.required_project_manager'), trigger: 'blur' }],
  contact: [{ required: true, message: t('formSocial.required_contact'), trigger: 'blur' }],
  registrationFile: [{ required: true, message: t('formSocial.required_registration_file'), trigger: 'change' }],
  registrationPdf: [{ required: true, message: t('formSocial.required_registration_pdf'), trigger: 'change' }],
}
const onFormSubmit = () => {
  formRef.value.validate((valid) => {
    if (valid) {
      const fullPhoneNumber = `${selectedCountryDialCode.value}${form.contact}`;
      emit('submit', { ...form, fullPhoneNumber });
    } else {
      return false;
    }
  });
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
    &:hover { border-color: #a5b4fc !important; }
    &.is-focus { border-color: #4f46e5 !important; box-shadow: 0 0 0 1px #4f46e5 !important; }
  }

  :deep(.el-input__inner) {
    color: #111827;
    font-size: 16px;
    line-height: 48px !important;
    height: 48px !important;
    padding: 0 !important;
    &::placeholder { color: #9ca3af; }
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
    &:hover { background-color: #66b1ff; border-color: #66b1ff; }
  }
  .submit-btn {
    height: 40px;
    font-size: 16px;
    background-color: #10b981;
    border-color: #10b981;
    color: #fff;
    &:hover { background-color: #059669; border-color: #059669; }
  }
  .submit-form-item {
    margin-bottom: 0;
    :deep(.el-form-item__content) { justify-content: flex-end; }
  }
  :deep(.el-upload__tip) {
    color: #6b7280;
    a {
      color: #409eff;
      text-decoration: none;
      &:hover { text-decoration: underline; }
    }
  }
}
</style>