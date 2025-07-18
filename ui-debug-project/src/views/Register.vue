<!-- src/views/Register.vue -->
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
                <button class="back-btn" @click="goBackToHome">
                  ‹ {{ $t('register.back_to_home') }}
                </button>
                <h1 class="title">{{ $t('register.select_track_title') }}</h1>
              </div>
              <div class="button-group">
                <button class="track-card-btn" @click="selectTrack('social')">
                  <span class="btn-title">{{ $t('register.social_track_title') }}</span>
                  <!-- <span class="btn-desc">{{ $t('register.social_track_desc') }}</span> -->
                </button>
                <button class="track-card-btn" @click="selectTrack('institution')">
                  <span class="btn-title">{{ $t('register.institution_track_title') }}</span>
                  <!-- <span class="btn-desc">{{ $t('register.institution_track_desc') }}</span> -->
                </button>
              </div>
            </div>

            <!-- 阶段二：填写表单 -->
            <div v-else class="form-section">
              <div class="custom-page-header">
                <button class="back-btn" @click="goBack">
                  ‹ {{ $t('register.back_to_select') }}
                </button>
                <h2 class="header-title">
                  {{
                    selectedTrack === 'social'
                      ? $t('register.social_form_title')
                      : $t('register.institution_form_title')
                  }}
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
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessageBox, ElMessage } from 'element-plus'
import SocialForm from '../components/SocialForm.vue'
import InstitutionForm from '../components/InstitutionForm.vue'
import { Motion } from 'motion-v'
import { useI18n } from 'vue-i18n' // 1. 引入 useI18n

const { t } = useI18n() // 2. 获取 t 函数
const router = useRouter()
const selectedTrack = ref(null)
const selectTrack = (track) => {
  selectedTrack.value = track
}
const goBack = () => {
  selectedTrack.value = null
}
const goBackToHome = () => {
  router.push('/')
}
const handleSubmit = (formData) => {
  ElMessageBox.confirm(
    t('register.submit_confirm_content'), // 内容
    t('register.submit_confirm_title'), // 标题
    {
      confirmButtonText: t('register.submit_confirm_ok'),
      cancelButtonText: t('register.submit_confirm_cancel'),
      type: 'warning',
      appendTo: document.body,
    }
  )
    .then(() => {
      const isDuplicate = checkDuplicatePhone(formData.contact)
      if (isDuplicate) {
        ElMessage.error(t('register.duplicate_phone'))
      } else {
        ElMessage.success(t('register.submit_success'))
        goBack()
      }
    })
    .catch(() => {
      ElMessage.info(t('register.submit_cancel'))
    })
}
const checkDuplicatePhone = (phone) => {
  return phone === '13800138000'
}
</script>

<style scoped lang="scss">
/* --- 核心修改：所有样式全面重写为浅色实体风格 --- */

.el-dialog {
  margin: 100% auto 50px !important;
}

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
  max-width: 1100px;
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

.track-selection,
.form-section {
  color: #111827; /* 文字颜色改为深灰色 */
}

.selection-header,
.custom-page-header {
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
  white-space: nowrap; /* <--- 新增此行，防止文本换行 */
}

// .button-group {
//   display: flex;
//   justify-content: center;
//   gap: 40px;
//   margin-top: 4rem;
// }

.button-group {
  display: flex;
  flex-direction: column; /* 1. 将主轴方向改为垂直 */
  align-items: center;   /* 2. 在交叉轴（现在是水平方向）上居中 */
  gap: 25px;             /* 3. (建议) 适当减小垂直间距 */
  margin-top: 4rem;
}

.track-card-btn {
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  width: 800px;
  height: 100px;
  background-color: #f9fafb;
  border: 1px solid #e5e7eb;
  border-radius: 12px;
  cursor: pointer;
  transition: all 0.3s ease;
  color: #111827;
  box-shadow: 0 4px 6px -1px rgb(0 0 0 / 0.1), 0 2px 4px -2px rgb(0 0 0 / 0.1);

  .btn-title {
    font-size: 22px;
    font-weight: 600;
  }
  .btn-desc {
    font-size: 14px;
    margin-top: 8px;
    color: #6b7280;
  }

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
  white-space: nowrap; /* <--- 新增此行，防止文本换行 */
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

/* --- START: 390px 小屏幕适配 --- */
@media (max-width: 390px) {
  // 调整主容器的顶部间距
  .register-container {
    padding-top: 2rem;
  }

  // 让白色面板全屏化，移除多余的边距和装饰
  .panel {
    width: 100%;
    min-height: 100vh;
    padding: 24px 16px; // 调整内边距
    border-radius: 0;
    border: none;
    box-shadow: none;
  }

  // 调整头部标题
  .title {
    font-size: 1.75rem; // 减小标题字体大小
  }
  .header-title {
    font-size: 1.5rem; // 减小表单页标题字体大小
  }

  // --- 核心修改：让按钮组垂直排列 ---

  .button-group {
    flex-direction: column; // 改为垂直布局
    gap: 16px; // 调整垂直间距
    margin-top: 3rem; // 调整与标题的间距
  }

  // 让每个按钮占满宽度
  .track-card-btn {
    width: 100%;
    height: 120px; // 可以适当减小高度
  }
  .track-card-btn .btn-title {
    font-size: 18px; // 减小按钮内文字大小
  }
}
/* --- END: 390px 小屏幕适配 --- */
</style>