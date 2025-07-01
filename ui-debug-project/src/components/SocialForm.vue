<!-- src/components/SocialForm.vue -->
<template>
  <el-form :model="form" label-width="140px" ref="formRef" :rules="rules" class="custom-form">
    <el-form-item label="企业名称" prop="companyName">
      <el-input v-model="form.companyName" placeholder="请输入企业名称"></el-input>
    </el-form-item>
    <el-form-item label="项目名称" prop="projectName">
      <el-input v-model="form.projectName" placeholder="请输入项目名称"></el-input>
    </el-form-item>
    <el-form-item label="服务领域" prop="serviceField">
      <el-input v-model="form.serviceField" placeholder="请输入服务领域"></el-input>
    </el-form-item>
    <el-form-item label="项目负责人" prop="projectManager">
      <el-input v-model="form.projectManager" placeholder="请输入项目负责人"></el-input>
    </el-form-item>
    <el-form-item label="联系方式(手机号)" prop="contact">
      <el-input v-model="form.contact" placeholder="将作为登录账号，请务必填写正确"></el-input>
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
    <el-form-item label="企业授权证明书" prop="authFile">
      <el-upload action="#" :auto-upload="false" v-model:file-list="form.authFile" accept="image/png, image/jpeg">
        <el-button class="upload-btn">点击上传</el-button>
        <template #tip><div class="el-upload__tip">只能上传 jpg/png 文件。</div></template>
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
const form = reactive({ companyName: '', projectName: '', serviceField: '', projectManager: '', contact: '', registrationFile: [], authFile: [], })
const rules = { companyName: [{ required: true, message: '请输入企业名称', trigger: 'blur' }], projectName: [{ required: true, message: '请输入项目名称', trigger: 'blur' }], serviceField: [{ required: true, message: '请输入服务领域', trigger: 'blur' }], projectManager: [{ required: true, message: '请输入项目负责人', trigger: 'blur' }], contact: [{ required: true, message: '请输入联系方式', trigger: 'blur' }], registrationFile: [{ required: true, message: '请上传报名表', trigger: 'change' }], authFile: [{ required: true, message: '请上传企业授权证明书', trigger: 'change' }], }
const onFormSubmit = () => { formRef.value.validate((valid) => { if (valid) { emit('submit', form) } else { return false } }) }
</script>

<style scoped lang="scss">
/* --- 核心修改：样式全面切换为浅色模式 --- */
.custom-form {
  :deep(.el-form-item__label) {
    color: #374151; /* 深灰色标签 */
  }

  :deep(.el-input__wrapper) {
    background-color: #f9fafb; /* 非常浅的灰色背景 */
    border: 1px solid #d1d5db; /* 浅灰色边框 */
    box-shadow: none;
    border-radius: 8px;
    transition: all 0.2s ease;
    &:hover {
      border-color: #a5b4fc; /* 悬浮时边框变色 */
    }
    &.is-focus {
      border-color: #4f46e5; /* 聚焦时边框高亮 */
      box-shadow: 0 0 0 1px #4f46e5;
    }
  }

  :deep(.el-input__inner) {
    color: #111827; /* 深灰色输入文字 */
  }

  .upload-btn {
    background-color: #409eff; /* 蓝色实体按钮 */
    border-color: #409eff;
    color: #fff; /* 白色文字 */
    &:hover {
      background-color: #66b1ff;
      border-color: #66b1ff;
    }
  }
  
  .submit-btn {
    height: 40px;
    font-size: 16px;
    background-color: #10b981; /* 绿色实体按钮 */
    border-color: #10b981;
    color: #fff; /* 白色文字 */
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
    color: #6b7280; /* 中灰色提示文字 */
    a { 
      color: #409eff; /* 蓝色链接 */
      text-decoration: none;
      &:hover {
        text-decoration: underline;
      }
    }
  }
}
</style>