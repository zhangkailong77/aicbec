<template>
  <div class="register-container">
    <Motion
      :initial="{ opacity: 0, y: 40, filter: 'blur(8px)' }"
      :animate="{ opacity: 1, y: 0, filter: 'blur(0px)' }"
      :transition="{
        delay: 0.2,
        duration: 0.8,
        ease: 'easeOut',
      }"
      class="motion-wrapper"
    >
      <div class="panel" :class="{ 'is-form-mode': selectedTrack }">
        <transition name="fade" mode="out-in">
          <div :key="selectedTrack" class="view-container">
            <!-- 阶段一：选择赛道 -->
            <div v-if="!selectedTrack" class="track-selection">
              <div class="selection-header">
                <button class="back-btn" @click="goBackToHome">‹ 返回首页</button>
                <h1 class="title">选择报名赛道</h1>
              </div>
              <div class="button-group">
                <button class="track-card-btn" @click="selectTrack('social')">
                  <span class="btn-title">社会赛道</span>
                  <span class="btn-desc">面向企业及社会团队</span>
                </button>
                <button class="track-card-btn" @click="selectTrack('institution')">
                  <span class="btn-title">院校赛道</span>
                  <span class="btn-desc">面向全国高等院校学生</span>
                </button>
              </div>
            </div>

            <!-- 阶段二：填写表单 -->
            <div v-else class="form-section">
              <div class="custom-page-header">
                <button class="back-btn" @click="goBack">‹ 返回</button>
                <h2 class="header-title">
                  {{ selectedTrack === 'social' ? '社会赛道报名表' : '院校赛道报名表' }}
                </h2>
              </div>
              
              <SocialForm v-if="selectedTrack === 'social'" @submit="handleSubmit" />
              <InstitutionForm v-if="selectedTrack === 'institution'" @submit="handleSubmit" />
            </div>
          </div>
        </transition>

      </div>
    </Motion>
  </div>
</template>

<script setup>
// --- Script 部分与您提供的完全相同，无需修改 ---
import { ref } from 'vue';
import { useRouter } from 'vue-router';
import { ElMessageBox, ElMessage } from 'element-plus';
import SocialForm from '../components/SocialForm.vue';
import InstitutionForm from '../components/InstitutionForm.vue';
import { Motion } from "motion-v";

const router = useRouter();
const selectedTrack = ref(null);
const selectTrack = (track) => { selectedTrack.value = track; };
const goBack = () => { selectedTrack.value = null; };
const goBackToHome = () => { router.push('/'); };
const handleSubmit = (formData) => {
  ElMessageBox.confirm('您确定要提交报名信息吗？提交后不可修改。','确认提交',{confirmButtonText: '确定',cancelButtonText: '取消',type: 'warning',})
  .then(() => {
    const isDuplicate = checkDuplicatePhone(formData.contact);
    if (isDuplicate) { ElMessage.error('该手机号已报名，请勿重复提交！');} 
    else { ElMessage.success('报名成功！'); goBack(); }
  }).catch(() => { ElMessage.info('已取消提交'); });
};
const checkDuplicatePhone = (phone) => { return phone === '13800138000'; };
</script>

<style scoped lang="scss">
/* --- 核心修改：所有样式全面重写为浅色实体风格 --- */

.fade-enter-active,
.fade-leave-active {
  transition: opacity 0.3s ease;
}
.fade-enter-from,
.fade-leave-to {
  opacity: 0;
}

.motion-wrapper {
  width: 100%;
  max-width: 900px;
}

.register-container {
  width: 100%;
  min-height: 100vh;
  display: flex;
  justify-content: center;
  align-items: flex-start; /* 改为顶部对齐 */
  padding-top: 5rem; /* 增加顶部内边距 */
  box-sizing: border-box;
  /* 移除背景图，使用 App.vue 的动态背景 */
}

/* 将 .glass-panel 重命名为 .panel，并修改样式 */
.panel {
  width: 100%;
  background-color: #ffffff; /* 实体白色背景 */
  border: 1px solid #e5e7eb; /* 浅灰色边框 */
  border-radius: 16px;
  padding: 40px;
  box-shadow: 0 10px 25px -5px rgb(0 0 0 / 0.1), 0 8px 10px -6px rgb(0 0 0 / 0.1);
}

.track-selection, .form-section {
  color: #111827; /* 文字颜色改为深灰色 */
}

.selection-header, .custom-page-header {
  display: flex;
  align-items: center;
  position: relative;
  margin-bottom: 2.5rem; /* 调整间距 */
  height: 2.5rem;
}

.title {
  text-align: center;
  font-size: 2.25rem;
  font-weight: 700;
  color: #111827;
  position: absolute;
  left: 50%;
  transform: translateX(-50%);
  margin: 0;
  text-shadow: none; /* 移除阴影 */
}

.button-group {
  display: flex;
  justify-content: center;
  gap: 40px;
  margin-top: 4rem; /* 增加与标题的间距 */
}

.track-card-btn {
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  width: 280px;
  height: 150px;
  background-color: #f9fafb;
  border: 1px solid #e5e7eb;
  border-radius: 12px;
  cursor: pointer;
  transition: all 0.3s ease;
  color: #111827;
  box-shadow: 0 4px 6px -1px rgb(0 0 0 / 0.1), 0 2px 4px -2px rgb(0 0 0 / 0.1);

  .btn-title { font-size: 22px; font-weight: 600; }
  .btn-desc { font-size: 14px; margin-top: 8px; color: #6b7280; }

  &:hover {
    transform: translateY(-5px);
    border-color: #007aff;
    box-shadow: 0 10px 15px -3px rgb(0 0 0 / 0.1), 0 4px 6px -4px rgb(0 0 0 / 0.1);
  }
}

.header-title {
  position: absolute;
  left: 50%;
  transform: translateX(-50%);
  margin: 0;
  font-size: 24px;
  font-weight: 600;
  color: #111827;
}

.back-btn {
  background: none;
  border: 1px solid #e0e0e0;
  border-radius: 999px;
  padding: 8px 16px;
  color: #333;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.2s ease;
  &:hover {
    background-color: #f5f5f5;
    border-color: #ccc;
  }
}

/* 核心修改：返回首页按钮的位置 */
.selection-header .back-btn {
  /* 之前是 margin-left: auto; 将其移除 */
}

/* 覆盖 Element Plus 表单的样式，使其适应浅色模式 */
:deep(.el-form-item__label) {
  color: #374151;
}
:deep(.el-input__wrapper) {
  background-color: #fff;
  border-radius: 8px;
  border: 1px solid #d1d5db;
  box-shadow: 0 1px 2px 0 rgb(0 0 0 / 0.05);
  &:hover {
    border-color: #a5b4fc;
  }
  &.is-focus {
    border-color: #4f46e5;
    box-shadow: 0 0 0 1px #4f46e5;
  }
}
:deep(.el-input__inner) {
  color: #111827;
}
:deep(.el-upload__tip) {
  color: #6b7280;
}
</style>