<!-- src/components/InstitutionForm.vue -->
<template>
  <!-- 应用和 SocialForm 一样的 class -->
  <el-form :model="form" label-width="140px" ref="formRef" :rules="rules" class="custom-form">
    <el-form-item label="院校名称" prop="schoolName">
      <el-input v-model="form.schoolName" placeholder="请输入院校名称"></el-input>
    </el-form-item>
    <el-form-item label="院校负责人姓名" prop="managerName">
      <el-input v-model="form.managerName" placeholder="请输入负责人姓名"></el-input>
    </el-form-item>
    <el-form-item label="院校负责人职务" prop="managerTitle">
      <el-input v-model="form.managerTitle" placeholder="请输入负责人职务"></el-input>
    </el-form-item>
    <el-form-item label="联系电话" prop="contact">
      <el-input v-model="form.contact" placeholder="请输入联系电话"></el-input>
    </el-form-item>
    <el-form-item label="报名表" prop="registrationFile">
       <el-upload action="#" :auto-upload="false" v-model:file-list="form.registrationFile">
        <el-button class="upload-btn">点击上传</el-button>
        <template #tip>
          <div class="el-upload__tip">
            请先 <a href="/报名表模板.xlsx" download="报名表模板.xlsx">下载报名表模板</a>，填写后上传。
          </div>
        </template>
      </el-upload>
    </el-form-item>
    <el-form-item label="参赛知情证明书" prop="consentFile">
      <el-upload action="#" :auto-upload="false" v-model:file-list="form.consentFile" accept="image/png, image/jpeg">
        <el-button class="upload-btn">点击上传</el-button>
        <template #tip><div class="el-upload__tip">请上传加盖二级学院印章的证明书 (jpg/png)。</div></template>
      </el-upload>
    </el-form-item>
    <el-form-item class="submit-form-item">
      <el-button class="submit-btn" @click="onFormSubmit">提交报名</el-button>
    </el-form-item>
  </el-form>
</template>

<script setup>
// --- Script 部分与您提供的完全相同，无需修改 ---
import { reactive, ref } from 'vue'
const emit = defineEmits(['submit'])
const formRef = ref(null)
const form = reactive({ schoolName: '', managerName: '', managerTitle: '', contact: '', registrationFile: [], consentFile: [], })
const rules = { schoolName: [{ required: true, message: '请输入院校名称', trigger: 'blur' }], managerName: [{ required: true, message: '请输入院校负责人姓名', trigger: 'blur' }], managerTitle: [{ required: true, message: '请输入院校负责人职务', trigger: 'blur' }], contact: [{ required: true, message: '请输入联系电话', trigger: 'blur' }], registrationFile: [{ required: true, message: '请上传报名表', trigger: 'change' }], consentFile: [{ required: true, message: '请上传参赛知情证明书', trigger: 'change' }], }
const onFormSubmit = () => { formRef.value.validate((valid) => { if (valid) { emit('submit', form) } else { return false } }) }
</script>

<style scoped lang="scss">
/* --- 核心修改：与 SocialForm 使用完全相同的浅色模式样式 --- */
.custom-form {
  :deep(.el-form-item__label) {
    color: #374151;
  }
  :deep(.el-input__wrapper) {
    background-color: #f9fafb;
    border: 1px solid #d1d5db;
    box-shadow: none;
    border-radius: 8px;
    transition: all 0.2s ease;
    &:hover { border-color: #a5b4fc; }
    &.is-focus { border-color: #4f46e5; box-shadow: 0 0 0 1px #4f46e5; }
  }
  :deep(.el-input__inner) {
    color: #111827;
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