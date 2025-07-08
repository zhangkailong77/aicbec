<template>
  <el-form :model="form" label-position="top" label-width="140px" ref="formRef" :rules="rules" class="custom-form">
    <el-form-item prop="country">
      <template #label>
        <span style="white-space: nowrap;">{{ t('formInstitution.country') }}</span>
      </template>
      <el-select-v2
        v-model="form.country"
        :options="countryOptions"
        :placeholder="t('formInstitution.required_country')"
        filterable
        style="width: 100%;"
      />
    </el-form-item>

    <el-form-item prop="schoolName">
      <template #label>
        <span style="white-space: nowrap;">{{ t('formInstitution.school_name') }}</span>
      </template>
      <el-input v-model="form.schoolName" :placeholder="t('formInstitution.required_school_name')"></el-input>
    </el-form-item>
    <el-form-item prop="managerName">
      <template #label>
        <span style="white-space: nowrap;">{{ t('formInstitution.manager_name') }}</span>
      </template>
      <el-input v-model="form.managerName" :placeholder="t('formInstitution.required_manager_name')"></el-input>
    </el-form-item>
    <el-form-item prop="managerTitle">
      <template #label>
        <span style="white-space: nowrap;">{{ t('formInstitution.manager_title') }}</span>
      </template>
      <el-input v-model="form.managerTitle" :placeholder="t('formInstitution.required_manager_title')"></el-input>
    </el-form-item>
    
    <el-form-item prop="contact">
      <template #label>
        <span style="white-space: nowrap;">{{ t('formInstitution.contact') }}</span>
      </template>
      <el-input v-model="form.contact" :placeholder="t('formInstitution.required_contact')">
        <template #prepend>
          <span>{{ selectedCountryDialCode }}</span>
        </template>
      </el-input>
    </el-form-item>

    <el-form-item prop="registrationFile">
      <template #label>
        <span style="white-space: nowrap;">{{ t('formInstitution.registration_file') }}</span>
      </template>
      <el-upload
        action="#"
        :auto-upload="false"
        v-model:file-list="form.registrationFile"
        accept=".xlsx"
      >
        <el-button class="upload-btn">{{ t('formInstitution.upload_btn') }}</el-button>
        <template #tip>
          <div class="el-upload__tip" v-html="t('formInstitution.registration_file_tip_school')"></div>
        </template>
      </el-upload>
    </el-form-item>
    <el-form-item prop="registrationPdf">
      <template #label>
        <span style="white-space: nowrap;">{{ t('formInstitution.registration_pdf') }}</span>
      </template>
      <el-upload
        action="#"
        :auto-upload="false"
        v-model:file-list="form.registrationPdf"
        accept=".pdf"
      >
        <el-button class="upload-btn">{{ t('formInstitution.upload_btn') }}</el-button>
        <template #tip>
          <div class="el-upload__tip">{{ t('formInstitution.registration_pdf_tip') }}</div>
        </template>
      </el-upload>
    </el-form-item>
    <el-form-item class="submit-form-item">
      <el-button class="submit-btn" @click="onFormSubmit">{{ t('formInstitution.submit_btn') }}</el-button>
    </el-form-item>
  </el-form>
</template>

<script setup>
import { reactive, ref, computed } from 'vue'
import { useI18n } from 'vue-i18n'

const { t } = useI18n()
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
  schoolName: '',
  managerName: '',
  managerTitle: '',
  contact: '',
  registrationFile: [],
  registrationPdf: [],
})

const selectedCountryDialCode = computed(() => {
  const selected = countryList.find(c => c.value === form.country);
  return selected ? selected.dialCode : '+';
});

const rules = {
  country: [{ required: true, message: t('formInstitution.required_country'), trigger: 'change' }],
  schoolName: [{ required: true, message: t('formInstitution.required_school_name'), trigger: 'blur' }],
  managerName: [{ required: true, message: t('formInstitution.required_manager_name'), trigger: 'blur' }],
  managerTitle: [{ required: true, message: t('formInstitution.required_manager_title'), trigger: 'blur' }],
  contact: [{ required: true, message: t('formInstitution.required_contact'), trigger: 'blur' }],
  registrationFile: [{ required: true, message: t('formInstitution.required_registration_file'), trigger: 'change' }],
  registrationPdf: [{ required: true, message: t('formInstitution.required_registration_pdf'), trigger: 'change' }],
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

  :deep(.el-input__wrapper), 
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

  :deep(.el-select-v2__placeholder), 
  :deep(.el-select-v2__wrapper .el-select-v2__input-wrapper) {
    font-size: 16px;
    color: #111827;
    line-height: 46px;
  }
  :deep(.el-select-v2__placeholder.is-transparent) {
    color: #9ca3af !important;
  }
  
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
    :deep(.el-form-item__content) {
      justify-content: flex-end; 
    }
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