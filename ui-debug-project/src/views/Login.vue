<template>
  <Motion
    :initial="{ opacity: 0, y: 40, filter: 'blur(8px)' }"
    :animate="{ opacity: 1, y: 0, filter: 'blur(0px)' }"
    :transition="{ delay: 0.3, duration: 0.8, ease: 'easeOut' }"
    class="content-wrapper"
  >
    <!-- 标题 (保持不变，始终显示) -->
    <div class="title-container">
      <h1 class="nowrap-title">{{ $t('home.title_1') }}</h1>
      <h1>{{ $t('home.title_2') }}</h1>
    </div>

    <!-- Container for transitioning content -->
    <div class="dynamic-content">
      <!-- Transition for the initial view (buttons and info) -->
      <Transition name="fade-slide-down">
        <div v-if="!showLoginForm" class="initial-view">
          <!-- 按钮 -->
          <div class="action-buttons">
            <button class="solid-btn" @click="handleRegister">{{ $t('home.btn_register') }}</button>
            <div class="tooltip-wrapper">
              <button class="solid-btn" @click="handlePractice" :data-tooltip="practiceTooltip">
                {{ $t('home.btn_practice') }}
              </button>
            </div>
            <div class="tooltip-wrapper">
              <button
                class="solid-btn"
                :disabled="!isInRacePeriod"
                :class="{ 'btn-disabled': !isInRacePeriod }"
                @click="handleStart"
                :data-tooltip="tooltipText"
              >
                {{ $t('home.btn_start') }}
              </button>
            </div>
            <button class="solid-btn" @click="handleJudgeLogin">{{ $t('home.btn_judge') }}</button>
          </div>

          <!-- 新闻轮播 -->
          <div class="marquee-container">
            <div class="marquee-wrapper">
              <div class="marquee-content">
                <div class="news-item">
                  <div class="news-badge">公告</div>
                  <div class="news-text">
                    <p class="news-title">大赛报名开始通知</p>
                    <p class="news-message">
                      2025面向RCEP"AI+跨境电商"创新应用大赛报名已正式开始，欢迎各高校师生踊跃参与！
                    </p>
                  </div>
                </div>
                <div class="news-item">
                  <div class="news-badge">新闻</div>
                  <div class="news-text">
                    <p class="news-title">大赛启动仪式成功举办</p>
                    <p class="news-message">
                      2025面向RCEP"AI+跨境电商"创新应用大赛启动仪式于广西南宁成功举办，多家媒体报道。
                    </p>
                  </div>
                </div>
                <div class="news-item">
                  <div class="news-badge">通知</div>
                  <div class="news-text">
                    <p class="news-title">参赛指南发布</p>
                    <p class="news-message">
                      大赛组委会已发布详细参赛指南，请各参赛队伍认真阅读，按要求准备参赛材料。
                    </p>
                  </div>
                </div>
                <div class="news-item">
                  <div class="news-badge">活动</div>
                  <div class="news-text">
                    <p class="news-title">赛前培训安排</p>
                    <p class="news-message">
                      大赛将于下周举办线上赛前培训，内容包括AI技术在跨境电商中的应用，请参赛选手关注通知。
                    </p>
                  </div>
                </div>
                <div class="news-item">
                  <div class="news-badge">公告</div>
                  <div class="news-text">
                    <p class="news-title">评审专家名单公布</p>
                    <p class="news-message">
                      大赛评审专家名单已公布，包括多位跨境电商和AI领域的知名专家学者。
                    </p>
                  </div>
                </div>
              </div>
              <!-- 复制一份完全相同的内容，用于无缝循环 -->
              <div class="marquee-content" aria-hidden="true">
                <div class="news-item">
                  <div class="news-badge">公告</div>
                  <div class="news-text">
                    <p class="news-title">大赛报名开始通知</p>
                    <p class="news-message">
                      2025面向RCEP"AI+跨境电商"创新应用大赛报名已正式开始，欢迎各高校师生踊跃参与！
                    </p>
                  </div>
                </div>
                <div class="news-item">
                  <div class="news-badge">新闻</div>
                  <div class="news-text">
                    <p class="news-title">大赛启动仪式成功举办</p>
                    <p class="news-message">
                      2025面向RCEP"AI+跨境电商"创新应用大赛启动仪式于广西南宁成功举办，多家媒体报道。
                    </p>
                  </div>
                </div>
                <div class="news-item">
                  <div class="news-badge">通知</div>
                  <div class="news-text">
                    <p class="news-title">参赛指南发布</p>
                    <p class="news-message">
                      大赛组委会已发布详细参赛指南，请各参赛队伍认真阅读，按要求准备参赛材料。
                    </p>
                  </div>
                </div>
                <div class="news-item">
                  <div class="news-badge">活动</div>
                  <div class="news-text">
                    <p class="news-title">赛前培训安排</p>
                    <p class="news-message">
                      大赛将于下周举办线上赛前培训，内容包括AI技术在跨境电商中的应用，请参赛选手关注通知。
                    </p>
                  </div>
                </div>
                <div class="news-item">
                  <div class="news-badge">公告</div>
                  <div class="news-text">
                    <p class="news-title">评审专家名单公布</p>
                    <p class="news-message">
                      大赛评审专家名单已公布，包括多位跨境电商和AI领域的知名专家学者。
                    </p>
                  </div>
                </div>
              </div>
            </div>
          </div>

          <!-- info-container -->
          <div class="info-container">
            <!-- 第一列 -->
            <div class="info-column">
              <div class="info-group">
                <p class="info-title">{{ $t('info.host_title') }}</p>
                <div class="info-item-list">
                  <div class="info-item">
                    <p class="zh-text">广西壮族自治区商务厅</p>
                    <p class="en-text">
                      Department of Commerce of Guangxi Zhuang Autonomous Region
                    </p>
                  </div>
                  <div class="info-item">
                    <p class="zh-text">广西壮族自治区教育厅</p>
                    <p class="en-text">
                      Department of Education of Guangxi Zhuang Autonomous Region
                    </p>
                  </div>
                  <div class="info-item">
                    <p class="zh-text">广西壮族自治区科技厅</p>
                    <p class="en-text">
                      Department of Science and Technology of Guangxi Zhuang Autonomous Region
                    </p>
                  </div>
                  <div class="info-item">
                    <p class="zh-text">广西壮族自治区大数据发展局</p>
                    <p class="en-text">
                      Guangxi Zhuang Autonomous Region Big Data Development Bureau
                    </p>
                  </div>
                  <div class="info-item">
                    <p class="zh-text">中国国际电子商务中心</p>
                    <p class="en-text">China International Electronic Commerce Center</p>
                  </div>
                  <div class="info-item">
                    <p class="zh-text">全国电子商务职业教育教学指导委员会</p>
                    <p class="en-text">
                      National E-commerce Vocational Education Teaching Guidance Committee
                    </p>
                  </div>
                </div>
              </div>
            </div>

            <!-- 第二列 -->
            <div class="info-column">
              <div class="info-group">
                <p class="info-title">{{ $t('info.organizer_title') }}</p>
                <div class="info-item-list">
                  <div class="info-item">
                    <p class="zh-text">广西国际商务职业技术学院等</p>
                    <p class="en-text">
                      Guangxi International Business Vocational Technical College, etc.
                    </p>
                  </div>
                </div>
              </div>
              <div class="info-group">
                <p class="info-title">{{ $t('info.co_organizer_title') }}</p>
                <div class="info-item-list">
                  <div class="info-item">
                    <p class="zh-text">国际仓储与物流联盟 (IFWL)</p>
                    <p class="en-text">
                      International Federation of Warehousing and Logistics (IFWL)
                    </p>
                  </div>
                  <div class="info-item">
                    <p class="zh-text">中国—东盟跨境主播孵化基地</p>
                    <p class="en-text">China-ASEAN Cross-border Livestreamer Incubation Base</p>
                  </div>
                  <div class="info-item">
                    <p class="zh-text">全国电子商务数字教育发展联盟</p>
                    <p class="en-text">
                      National E-commerce Digital Education Development Alliance
                    </p>
                  </div>
                  <div class="info-item">
                    <p class="zh-text">全国跨境电商行业产教融合共同体</p>
                    <p class="en-text">
                      National Cross-border E-commerce Industry-Education Integration Community
                    </p>
                  </div>
                  <div class="info-item">
                    <p class="zh-text">广西启迪创新跨境电子商务有限公司等</p>
                    <p class="en-text">
                      Guangxi Tus-Innovation Cross-border E-commerce Co., Ltd., etc.
                    </p>
                  </div>
                </div>
              </div>
            </div>

            <!-- 第三列 -->
            <div class="info-column">
              <div class="info-group">
                <p class="info-title">{{ $t('info.support_unit_title') }}</p>
                <div class="info-item-list">
                  <div class="info-item">
                    <p class="zh-text">阿里巴巴国际站、敦煌网、Shopee、TikTok等</p>
                    <p class="en-text">Alibaba International、DHgate、Shopee、TikTok, etc.</p>
                  </div>
                </div>
              </div>
              <div class="info-group">
                <p class="info-title">{{ $t('info.support_media_title') }}</p>
                <div class="info-item-list">
                  <div class="info-item">
                    <p class="zh-text">中央及广西壮族自治区主流媒体</p>
                    <p class="en-text">
                      Central and Guangxi Zhuang Autonomous Region mainstream media
                    </p>
                  </div>
                  <div class="info-item">
                    <p class="zh-text">网络媒体及商业媒体等。</p>
                    <p class="en-text">Online media and business media, etc.</p>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </Transition>

      <!-- Transition for the login form -->
      <Transition name="fade-slide-up">
        <div v-if="showLoginForm" class="login-form-wrapper">
          <el-card class="login-card">
            <template #header>
              <div class="login-card-header">
                <el-button :icon="ArrowLeft" @click="goBack" class="back-button" text>
                  {{ $t('login.back') }}
                </el-button>
                <span class="login-title-text">{{ $t('login.title') }}</span>
                <div class="spacer"></div>
              </div>
            </template>
            <el-form :model="loginForm" @submit.prevent="submitLogin" class="login-form-body">
              <el-form-item>
                <el-input
                  v-model="loginForm.phone"
                  :placeholder="$t('login.phonePlaceholder')"
                  size="large"
                  :prefix-icon="Iphone"
                  @focus="handleInputFocus"
                  @blur="handleInputBlur"
                >
                </el-input>
              </el-form-item>
              <el-form-item>
                <el-input
                  v-model="loginForm.password"
                  type="password"
                  show-password
                  :placeholder="$t('login.passwordPlaceholder')"
                  size="large"
                  :prefix-icon="Lock"
                  @focus="handleInputFocus"
                  @blur="handleInputBlur"
                >
                </el-input>
              </el-form-item>
              <el-form-item>
                <el-button
                  type="primary"
                  @click="submitLogin"
                  class="submit-btn"
                  :loading="isLoading"
                >
                  {{ isLoading ? $t('login.loggingIn') : $t('login.loginButton') }}
                </el-button>
              </el-form-item>
            </el-form>
          </el-card>
        </div>
      </Transition>
    </div>
  </Motion>
</template>

<script lang="ts" setup>
import { useRoute, useRouter } from 'vue-router'
import { Motion } from 'motion-v'
import { ref, computed, onUnmounted, watch, onMounted } from 'vue'
import { useI18n } from 'vue-i18n'
import { ElForm, ElFormItem, ElInput, ElButton, ElCard } from 'element-plus'
import { ArrowLeft, Lock, Iphone } from '@element-plus/icons-vue'

const { t } = useI18n()
const router = useRouter()
const route = useRoute()

const showLoginForm = ref(false)
const loginType = ref('')

// 将 username 改为 phone 以匹配新UI
const loginForm = ref({
  phone: '',
  password: '',
})

// 监听路由查询参数
watch(
  () => route.query.login,
  (newValue) => {
    if (newValue === 'admin') {
      loginType.value = 'admin'
      showLoginForm.value = true
    }
  },
  { immediate: true }
)

// --- 赛程和按钮处理函数 ---
const startTime = new Date('2025-07-15T08:00:00')
const endTime = new Date('2025-07-31T18:00:00')
const now = ref(new Date())

const isInRacePeriod = computed(() => now.value >= startTime && now.value <= endTime)

const tooltipText = computed(() => {
  const startStr = startTime.toLocaleString('zh-CN', {
    month: 'long',
    day: 'numeric',
    hour: '2-digit',
    minute: '2-digit',
  })
  const endStr = endTime.toLocaleString('zh-CN', {
    month: 'long',
    day: 'numeric',
    hour: '2-digit',
    minute: '2-digit',
  })
  return t('home.start_tooltip', { start: startStr, end: endStr })
})

const practiceTooltip = computed(() => t('home.practice_tooltip'))

const handleRegister = () => {
  router.push('/register')
}

const handlePractice = () => {
  loginType.value = 'practice'
  showLoginForm.value = true
}

const handleStart = () => {
  if (!isInRacePeriod.value) {
    window.alert(t('home.not_in_race_period'))
    return
  }
  loginType.value = 'start'
  showLoginForm.value = true
}

const handleJudgeLogin = () => {
  loginType.value = 'judge'
  showLoginForm.value = true
}

const goBack = () => {
  showLoginForm.value = false
  if (route.query.login) {
    router.replace({ query: {} })
  }
}

const isLoading = ref(false)
const activeInput = ref('')

const handleInputFocus = (e) => {
  activeInput.value = e.target.name
}

const handleInputBlur = () => {
  activeInput.value = ''
}

const submitLogin = () => {
  if (!loginForm.value.phone || !loginForm.value.password) {
    // 可以添加表单验证
    return
  }

  isLoading.value = true
  console.log(`Login attempt for ${loginType.value}`, loginForm.value)

  // 模拟登录请求
  setTimeout(() => {
    isLoading.value = false
    // 这里添加实际登录逻辑
    alert(`Simulating login for ${loginType.value} with phone: ${loginForm.value.phone}`)
  }, 1500)
}

const timer = setInterval(() => {
  now.value = new Date()
}, 60 * 1000)

// 添加轮播暂停/恢复功能
onMounted(() => {
  const marqueeContainer = document.querySelector('.marquee-container')
  if (marqueeContainer) {
    marqueeContainer.addEventListener('mouseenter', pauseMarquee)
    marqueeContainer.addEventListener('mouseleave', resumeMarquee)
  }
})

onUnmounted(() => {
  clearInterval(timer)
  const marqueeContainer = document.querySelector('.marquee-container')
  if (marqueeContainer) {
    marqueeContainer.removeEventListener('mouseenter', pauseMarquee)
    marqueeContainer.removeEventListener('mouseleave', resumeMarquee)
  }
})

const pauseMarquee = () => {
  const marqueeContent = document.querySelectorAll('.marquee-content')
  marqueeContent.forEach((el) => {
    el.style.animationPlayState = 'paused'
  })
}

const resumeMarquee = () => {
  const marqueeContent = document.querySelectorAll('.marquee-content')
  marqueeContent.forEach((el) => {
    el.style.animationPlayState = 'running'
  })
}
</script>

<style lang="scss" scoped>
/* --- START: 布局和基础样式 --- */
.content-wrapper {
  display: flex;
  flex-direction: column;
  align-items: center;
  width: 100%;
  max-width: 1200px;
  padding: 2rem;
  box-sizing: border-box;
  color: #1d1d1f;
  gap: 2.5rem;
  /* 确保不会创建新的滚动上下文 */
  overflow: visible;
}

.title-container {
  text-align: center;
  h1 {
    margin: 0;
    font-size: 3.25rem;
    font-weight: 600;
    line-height: 1.3;
    letter-spacing: 2px;
  }
  .nowrap-title {
    white-space: nowrap;
  }
}

.dynamic-content {
  position: relative;
  width: 100%;
  min-height: 550px;
  /* 确保不会创建新的滚动上下文 */
  overflow: visible;
}

.initial-view,
.login-form-wrapper {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  display: flex;
  flex-direction: column;
  align-items: center;
  /* 确保不会创建新的滚动上下文 */
  overflow: visible;
}
/* --- END: 布局和基础样式 --- */

/* --- START: 新闻轮播样式 --- */
.marquee-container {
  width: 100%;
  overflow: hidden; /* 这个保留，因为它是控制轮播效果的 */
  margin: 2rem 0;
  border-radius: 16px;
  background-color: rgba(255, 255, 255, 0.2);
  backdrop-filter: blur(10px);
  -webkit-backdrop-filter: blur(10px);
  border: 1px solid rgba(255, 255, 255, 0.3);
  padding: 2rem 0;
  box-sizing: border-box;
}

.marquee-wrapper {
  display: flex;
  position: relative;
  width: max-content;
}

.marquee-content {
  display: flex;
  animation: marquee 30s linear infinite;
  padding-left: 1rem;
}

@keyframes marquee {
  0% {
    transform: translateX(0);
  }
  100% {
    transform: translateX(-100%);
  }
}

/* 确保第二个轮播内容与第一个完全相同，实现无缝循环 */
.marquee-wrapper {
  &:hover .marquee-content {
    animation-play-state: paused;
  }
}

.news-item {
  display: flex;
  align-items: flex-start;
  background-color: rgba(255, 255, 255, 0.3);
  border-radius: 12px;
  padding: 1.5rem; /* 增加内边距 */
  margin-right: 1rem;
  min-width: 300px;
  max-width: 400px;
  min-height: 150px; /* 显著增加最小高度 */
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.05);
}

.news-badge {
  background-color: #1976d2;
  color: white;
  padding: 0.25rem 0.5rem;
  border-radius: 4px;
  font-size: 0.75rem;
  font-weight: bold;
  margin-right: 0.75rem;
  white-space: nowrap;
}

.news-text {
  flex: 1;
  display: flex;
  flex-direction: column;
  justify-content: space-between;
  height: 100%;
}

.news-title {
  font-weight: 600;
  margin: 0 0 0.75rem 0; /* 增加标题下方间距 */
  font-size: 1.1rem; /* 增加字体大小 */
  color: #333;
}

.news-message {
  margin: 0;
  font-size: 0.95rem; /* 增加字体大小 */
  color: #555;
  line-height: 1.6; /* 增加行高 */
}

/* 为不同类型的通知设置不同的颜色 */
.news-item:nth-child(1) .news-badge {
  background-color: #1976d2; /* 蓝色 - 公告 */
}

.news-item:nth-child(2) .news-badge {
  background-color: #2e7d32; /* 绿色 - 新闻 */
}

.news-item:nth-child(3) .news-badge {
  background-color: #ed6c02; /* 橙色 - 通知 */
}

.news-item:nth-child(4) .news-badge {
  background-color: #9c27b0; /* 紫色 - 活动 */
}

.news-item:nth-child(5) .news-badge {
  background-color: #d32f2f; /* 红色 - 公告 */
}
/* --- END: 新闻轮播样式 --- */

/* --- START: 登录框美化样式 --- */
.login-card {
  width: 100%;
  max-width: 450px;
  background-color: rgba(255, 255, 255, 0.3);
  border: 1px solid rgba(255, 255, 255, 0.4);
  backdrop-filter: blur(16px) saturate(180%);
  -webkit-backdrop-filter: blur(16px) saturate(180%);
  border-radius: 20px;
  box-shadow: 0 10px 40px rgba(0, 0, 0, 0.15);
  --el-card-padding: 2rem;
  transition: transform 0.3s, box-shadow 0.3s;

  &:hover {
    transform: translateY(-5px);
    box-shadow: 0 15px 50px rgba(0, 0, 0, 0.2);
  }
}

.login-card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  color: #1d1d1f;
  position: relative;
  padding: 0 0 1rem 0;
  border-bottom: 1px solid rgba(0, 0, 0, 0.05);
}

.login-title-text {
  font-size: 1.5rem;
  font-weight: 600;
  position: absolute;
  left: 50%;
  transform: translateX(-50%);
  text-align: center;
}

.back-button {
  font-size: 1rem;
  font-weight: 500;
  color: #000000; /* 改为黑色 */
  padding: 0.5rem 1rem;
  margin-left: -1rem;
  border-radius: 8px;
  transition: all 0.2s ease;

  &:hover {
    background-color: rgba(0, 0, 0, 0.08); /* 更改悬停背景色 */
    color: #333333; /* 悬停时稍微变浅 */
  }

  &:active {
    background-color: rgba(0, 0, 0, 0.15); /* 点击时背景色 */
  }

  .el-icon {
    margin-right: 4px;
    font-size: 1.1rem;
  }
}

.spacer {
  width: 80px; /* 增加宽度，确保标题居中 */
}

.login-form-body {
  margin-top: 1.5rem;
}

.submit-btn {
  width: 100%;
  height: 56px; /* 增加高度 */
  font-size: 1.15rem; /* 增加字体大小 */
  font-weight: 500;
  letter-spacing: 2px;
  background-color: #000;
  border-color: #000;
  border-radius: 12px;
  transition: all 0.3s ease;

  &:hover {
    background-color: #333;
    border-color: #333;
    transform: translateY(-3px);
    box-shadow: 0 8px 15px rgba(0, 0, 0, 0.2);
  }

  &:active {
    transform: translateY(-1px);
  }
}
/* --- END: 登录框美化样式 --- */

/* --- START: 其他和动画样式 --- */
.action-buttons {
  display: flex;
  gap: 40px;
  align-items: center;
}

.solid-btn {
  padding: 12px 32px;
  font-size: 18px;
  background-color: #000;
  color: #fff;
  border: none;
  border-radius: 9999px;
  cursor: pointer;
  transition: all 0.3s ease;
  white-space: nowrap;

  &:hover {
    background-color: #333;
    transform: scale(1.05);
  }
  &:disabled,
  &.btn-disabled {
    background-color: #ccc !important;
    color: #888 !important;
    cursor: not-allowed;
    transform: none;
  }
}

.tooltip-wrapper {
  position: relative;
  display: inline-block;
}

.btn-disabled:hover::after,
.solid-btn[data-tooltip]:hover::after {
  content: attr(data-tooltip);
  position: absolute;
  bottom: 110%;
  left: 50%;
  transform: translateX(-50%);
  width: 350px;

  background: rgba(40, 40, 40, 0.35);
  color: #fff;
  padding: 12px 18px;
  border-radius: 12px;
  font-size: 15px;
  white-space: pre-line;
  text-align: center;
  z-index: 10;

  backdrop-filter: blur(8px) saturate(180%);
  -webkit-backdrop-filter: blur(8px) saturate(180%);
  border: 1px solid rgba(255, 255, 255, 0.18);

  box-shadow: 0 4px 32px 0 rgba(0, 0, 0, 0.15);

  opacity: 1;
  transition: opacity 0.3s ease;
  pointer-events: none;
}

.solid-btn::after {
  content: '';
  opacity: 0;
  position: absolute;
}

.info-container {
  display: flex;
  justify-content: center;
  width: 100%;
  max-width: 1100px;
  align-items: flex-start;
  font-size: 15px;
  letter-spacing: 1px;
  gap: 80px;
  line-height: 1.7;
  margin-top: 40px;
}

.info-column {
  flex: 0 0 auto;
  white-space: nowrap;
  display: flex;
  flex-direction: column;
  gap: 2rem;
}

.info-title {
  font-weight: 600;
  margin-bottom: 4px;
}

.info-item-list {
  display: flex;
  flex-direction: column;
  gap: 1rem;
}

.info-item .zh-text {
  font-size: 15px;
  font-family: 'Microsoft YaHei', 'PingFang SC', Arial, sans-serif;
}
.info-item .en-text {
  font-size: 12px;
  font-family: 'Arial', 'Helvetica Neue', Helvetica, sans-serif;
}

@media (max-height: 850px) {
  .content-wrapper {
    gap: 1.5rem;
    padding: 1rem;
  }
  .title-container h1 {
    font-size: 2.5rem;
  }
  .info-container {
    font-size: 12px;
    line-height: 1.6;
  }
}

/* Transition Styles */
.fade-slide-down-leave-active,
.fade-slide-up-leave-active {
  transition: opacity 0.4s ease-out, transform 0.4s ease-out;
}
.fade-slide-down-enter-active,
.fade-slide-up-enter-active {
  transition: opacity 0.4s ease-in 0.2s, transform 0.4s ease-in 0.2s;
}
.fade-slide-down-leave-to,
.fade-slide-up-enter-from {
  opacity: 0;
  transform: translateY(30px);
}
.fade-slide-up-leave-to,
.fade-slide-down-enter-from {
  opacity: 0;
  transform: translateY(-30px);
}

/* Element Plus 深度样式覆盖 */
:deep(.el-card__header) {
  border-bottom: 1px solid rgba(0, 0, 0, 0.1);
}
:deep(.el-input__wrapper) {
  background-color: rgba(255, 255, 255, 0.5); /* 增加背景不透明度 */
  box-shadow: 0 2px 6px rgba(0, 0, 0, 0.05) !important; /* 添加默认阴影 */
  border-radius: 12px;
  transition: all 0.3s ease;
  padding: 0.25rem 1rem;
  height: 56px; /* 增加高度 */
  border: 1px solid rgba(0, 0, 0, 0.08); /* 添加默认边框 */
}

:deep(.el-input__wrapper.is-focus) {
  background-color: rgba(255, 255, 255, 0.7);
  border-color: rgba(0, 0, 0, 0.15);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.08) !important;
  transform: translateY(-2px);
}

:deep(.el-input__inner) {
  color: #1d1d1f;
  font-size: 1.05rem; /* 增加字体大小 */
}

:deep(.el-input__icon) {
  font-size: 1.3rem; /* 增加图标大小 */
  color: #444;
}

:deep(.el-form-item) {
  margin-bottom: 1.8rem; /* 增加表单项间距 */
}
/* --- END: 其他和动画样式 --- */
</style>

















