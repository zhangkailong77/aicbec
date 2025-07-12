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
            <button class="carousel-btn carousel-btn-left" @click="handleSlide('left')">
              <el-icon>
                <ArrowLeftBold />
              </el-icon>
            </button>

            <div class="marquee-wrapper" ref="marqueeWrapper">
              <div class="marquee-content">
                <!-- 现有的新闻项 -->
                <div class="news-item" v-for="(item, index) in newsItems" :key="`news-${index}`">
                  <div class="news-badge" :style="{ backgroundColor: item.badgeColor }">
                    {{ item.badgeText }}
                  </div>
                  <div class="news-text">
                    <p class="news-title">{{ item.title }}</p>
                    <p class="news-message">{{ item.message }}</p>
                  </div>
                </div>
              </div>
              <!-- 复制一份完全相同的内容，用于无缝循环 -->
              <div class="marquee-content" aria-hidden="true">
                <div
                  class="news-item"
                  v-for="(item, index) in newsItems"
                  :key="`news-clone-${index}`"
                >
                  <div class="news-badge" :style="{ backgroundColor: item.badgeColor }">
                    {{ item.badgeText }}
                  </div>
                  <div class="news-text">
                    <p class="news-title">{{ item.title }}</p>
                    <p class="news-message">{{ item.message }}</p>
                  </div>
                </div>
              </div>
            </div>

            <button class="carousel-btn carousel-btn-right" @click="handleSlide('right')">
              <el-icon>
                <ArrowRightBold />
              </el-icon>
            </button>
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
                <div class="phone-input-container">
                  <el-dropdown
                    trigger="click"
                    @command="handleCountrySelect"
                    class="country-dropdown"
                    popper-class="country-dropdown-menu"
                  >
                    <div class="country-code-selector">
                      <span>{{ loginForm.countryCode }}</span>
                      <el-icon class="el-icon--right">
                        <IEpArrowDown />
                      </el-icon>
                    </div>

                    <template #dropdown>
                      <el-dropdown-menu>
                        <el-dropdown-item
                          v-for="country in countryList"
                          :key="country.value"
                          :command="country"
                        >
                          <div class="country-dropdown-item">
                            <span class="country-name">{{ country.label }}</span>
                            <span class="country-code">{{ country.dialCode }}</span>
                          </div>
                        </el-dropdown-item>
                      </el-dropdown-menu>
                    </template>
                  </el-dropdown>

                  <el-input
                    v-model="loginForm.phone"
                    :placeholder="$t('login.phonePlaceholder')"
                    size="large"
                    :prefix-icon="Iphone"
                    @focus="handleInputFocus"
                    @blur="handleInputBlur"
                    class="phone-input"
                  >
                  </el-input>
                </div>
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
                  {{ $t('login.loginButton') }}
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
import { ElForm, ElFormItem, ElInput, ElButton, ElCard, ElIcon } from 'element-plus'
import {
  ArrowLeft,
  Lock,
  Iphone,
  ArrowLeftBold,
  ArrowRightBold,
  ArrowDown as IEpArrowDown,
} from '@element-plus/icons-vue'

const { t } = useI18n()
const router = useRouter()
const route = useRoute()

const showLoginForm = ref(false)
const loginType = ref('')

const loginForm = ref({
  countryCode: '+86', // 默认选中中国区号
  phone: '',
  password: '',
})

const isLoading = ref(false)
const activeInput = ref('')

watch(
  () => route.query.login,
  (newValue) => {
    if (newValue) {
      loginType.value = newValue as string
      showLoginForm.value = true
    }
  },
  { immediate: true }
)

const startTime = new Date('2025-07-15T08:00:00')
const endTime = new Date('2025-07-31T18:00:00')
const now = ref(new Date())

const isInRacePeriod = computed(() => now.value >= startTime && now.value <= endTime)

const tooltipText = computed(() => {
  // 使用标准格式：年-月-日 小时:分钟
  const formatDate = (date) => {
    const year = date.getFullYear()
    const month = date.getMonth() + 1
    const day = date.getDate()
    const hours = date.getHours()
    const minutes = date.getMinutes().toString().padStart(2, '0')
    const ampm = hours >= 12 ? 'PM' : 'AM'
    const hour12 = hours % 12 || 12

    return `${year}-${month}-${day} ${hour12}:${minutes} ${ampm}`
  }

  const startStr = formatDate(startTime)
  const endStr = formatDate(endTime)

  return t('home.start_tooltip', { start: startStr, end: endStr })
})

const practiceTooltip = computed(() => t('home.practice_tooltip'))

const handleRegister = () => {
  router.push('/register')
}

const handlePractice = () => {
  // loginType.value = 'practice'
  // showLoginForm.value = true
  window.location.href = 'http://192.168.88.57:2025/login?redirect=/index'
}

const handleStart = () => {
  if (!isInRacePeriod.value) {
    window.alert(t('home.not_in_race_period'))
    return
  }
  // loginType.value = 'start'
  // showLoginForm.value = true
  window.location.href = 'http://192.168.88.57:2025/login?redirect=/index'
}

const handleJudgeLogin = () => {
  // loginType.value = 'judge'
  // showLoginForm.value = true
  window.location.href = 'http://192.168.88.57:2025/login?redirect=/index'
}

const goBack = () => {
  showLoginForm.value = false
  if (route.query.login) {
    router.replace({ query: {} })
  }
}

const handleInputFocus = (e) => {
  activeInput.value = e.target.name
}

const handleInputBlur = () => {
  activeInput.value = ''
}

const submitLogin = () => {
  if (!loginForm.value.phone || !loginForm.value.password) {
    return
  }

  isLoading.value = true
  // 组合完整的电话号码，移除可能的重复加号
  const phoneNumber = loginForm.value.phone.startsWith('+')
    ? loginForm.value.phone
    : loginForm.value.phone
  const fullPhoneNumber = `${loginForm.value.countryCode}${phoneNumber}`

  console.log(`Login attempt for ${loginType.value}`, { ...loginForm.value, fullPhoneNumber })

  setTimeout(() => {
    isLoading.value = false
    alert(`Simulating login for ${loginType.value} with phone: ${fullPhoneNumber}`)
  }, 1500)
}

const timer = setInterval(() => {
  now.value = new Date()
}, 60 * 1000)

// --- START: 轮播逻辑 ---

const marqueeWrapper = ref<HTMLElement | null>(null)
let resumeTimer: number | null = null

const pauseMarquee = () => {
  if (marqueeWrapper.value) {
    const contents = marqueeWrapper.value.querySelectorAll('.marquee-content')
    contents.forEach((el) => ((el as HTMLElement).style.animationPlayState = 'paused'))
  }
}

const resumeMarquee = () => {
  if (marqueeWrapper.value) {
    const contents = marqueeWrapper.value.querySelectorAll('.marquee-content')
    contents.forEach((el) => ((el as HTMLElement).style.animationPlayState = 'running'))
  }
}

const handleSlide = (direction: 'left' | 'right') => {
  if (!marqueeWrapper.value) return
  pauseMarquee()
  if (resumeTimer) {
    clearTimeout(resumeTimer)
  }

  const firstItem = marqueeWrapper.value.querySelector('.news-item') as HTMLElement
  if (!firstItem) return
  const itemStyle = window.getComputedStyle(firstItem)
  const itemMarginRight = parseFloat(itemStyle.marginRight)
  const itemWidth = firstItem.offsetWidth + itemMarginRight

  const totalItems = newsItems.length
  const currentScroll = marqueeWrapper.value.scrollLeft

  let currentIndex = Math.round(currentScroll / itemWidth)
  let targetIndex = direction === 'left' ? currentIndex - 1 : currentIndex + 1

  if (targetIndex < 0) {
    targetIndex = totalItems - 1
    marqueeWrapper.value.scrollLeft = itemWidth * (totalItems + targetIndex)
    setTimeout(() => {
      marqueeWrapper.value.scrollTo({
        left: itemWidth * targetIndex,
        behavior: 'smooth',
      })
    }, 10)
  } else if (targetIndex >= totalItems) {
    targetIndex = 0
    marqueeWrapper.value.scrollTo({
      left: targetIndex * itemWidth,
      behavior: 'smooth',
    })
  } else {
    marqueeWrapper.value.scrollTo({
      left: targetIndex * itemWidth,
      behavior: 'smooth',
    })
  }

  resumeTimer = window.setTimeout(() => {
    resumeMarquee()
  }, 1000) // Pause for 5 seconds after manual slide
}

const initializeCarousel = () => {
  if (!marqueeWrapper.value) return
  marqueeWrapper.value.scrollLeft = 0
  resumeMarquee()
}

onMounted(() => {
  const container = marqueeWrapper.value?.parentElement
  if (container) {
    container.addEventListener('mouseenter', pauseMarquee)
    container.addEventListener('mouseleave', resumeMarquee)
  }
  initializeCarousel()
})

onUnmounted(() => {
  clearInterval(timer)
  const container = marqueeWrapper.value?.parentElement
  if (container) {
    container.removeEventListener('mouseenter', pauseMarquee)
    container.removeEventListener('mouseleave', resumeMarquee)
  }
  if (resumeTimer) {
    clearTimeout(resumeTimer)
  }
})

const newsItems = [
  {
    badgeText: '公告',
    badgeColor: '#1976d2',
    title: '大赛报名开始通知',
    message: '2025面向RCEP"AI+跨境电商"创新应用大赛报名已正式开始，欢迎各高校师生踊跃参与！',
  },
  {
    badgeText: '新闻',
    badgeColor: '#4caf50',
    title: '大赛启动仪式成功举办',
    message: '2025面向RCEP"AI+跨境电商"创新应用大赛启动仪式于广西南宁成功举办，多家媒体报道。',
  },
  {
    badgeText: '通知',
    badgeColor: '#ff9800',
    title: '参赛指南发布',
    message: '大赛组委会已发布详细参赛指南，请各参赛队伍认真阅读，按要求准备参赛材料。',
  },
  {
    badgeText: '活动',
    badgeColor: '#9c27b0',
    title: '赛前培训安排',
    message: '大赛将于下周举办线上赛前培训，内容包括AI技术在跨境电商中的应用，请参赛选手关注通知。',
  },
  {
    badgeText: '公告',
    badgeColor: '#d32f2f',
    title: '评审专家名单公布',
    message: '大赛评审专家名单已公布，包括多位跨境电商和AI领域的知名专家学者。',
  },
]
// --- END: 轮播逻辑 ---

// 添加国家代码列表
const countryList = [
  { value: 'CN', label: '中国 (China)', dialCode: '+86' },
  { value: 'TH', label: '泰国 (Thailand)', dialCode: '+66' },
  { value: 'VN', label: '越南 (Vietnam)', dialCode: '+84' },
  { value: 'MY', label: '马来西亚 (Malaysia)', dialCode: '+60' },
]

// 选择国家代码
const handleCountrySelect = (country) => {
  loginForm.value.countryCode = country.dialCode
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
  overflow: visible;
}

/* --- END: 布局和基础样式 --- */

/* --- START: 新闻轮播样式 --- */
.marquee-container {
  position: relative;
  width: 100%;
  max-width: 1500px;
  margin: 2rem auto;
  padding: 0 50px;
  box-sizing: border-box;
}

.marquee-wrapper {
  display: flex;
  overflow-x: hidden;
  width: 100%;
}

.marquee-content {
  display: flex;
  animation: marquee 40s linear infinite;
  flex-shrink: 0;
}

.marquee-container:hover .marquee-content {
  animation-play-state: paused;
}

@keyframes marquee {
  0% {
    transform: translateX(0);
  }

  100% {
    transform: translateX(-100%);
  }
}

.news-item {
  display: flex;
  flex-shrink: 0;
  align-items: flex-start;
  background-color: rgba(255, 255, 255, 0.4);
  border-radius: 16px;
  padding: 1.5rem;
  margin-right: 1.5rem;
  width: 350px;
  height: 160px;
  border: 1px solid rgba(255, 255, 255, 0.2);
  box-shadow: 0 4px 15px rgba(0, 0, 0, 0.05);
  transition: transform 0.3s ease, box-shadow 0.3s ease;
  cursor: pointer;
}

.news-item:hover {
  transform: translateY(-8px);
  box-shadow: 0 10px 25px rgba(0, 0, 0, 0.1);
}

.news-item:hover .news-title {
  color: #1976d2;
}

.news-badge {
  color: white;
  padding: 0.25rem 0.5rem;
  border-radius: 4px;
  font-size: 0.75rem;
  font-weight: bold;
  margin-right: 0.75rem;
  white-space: nowrap;
  transition: background-color 0.3s ease;
}

.news-item:hover .news-badge {
  opacity: 0.9;
}

.news-text {
  flex: 1;
  display: flex;
  flex-direction: column;
  justify-content: flex-start;
  height: 100%;
}

.news-title {
  font-weight: 600;
  margin: 0 0 0.75rem 0;
  font-size: 1.1rem;
  color: #333;
}

.news-message {
  margin: 0;
  font-size: 0.95rem;
  color: #555;
  line-height: 1.6;
}

.carousel-btn {
  position: absolute;
  top: 50%;
  transform: translateY(-50%);
  width: 44px;
  height: 44px;
  border-radius: 50%;
  background-color: rgba(255, 255, 255, 0.8);
  border: 1px solid rgba(0, 0, 0, 0.05);
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  z-index: 10;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  color: #333;

  /* MODIFIED: Make buttons transparent by default */
  opacity: 0;
  pointer-events: none;

  transition: all 0.3s ease;
}

/* MODIFIED: Show buttons on container hover */
.marquee-container:hover .carousel-btn {
  opacity: 1;
  pointer-events: auto;
}

/* MODIFIED: Hover effect for the button itself (when visible) */
.carousel-btn:hover {
  background-color: #fff;
  transform: translateY(-50%) scale(1.1);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
}

.carousel-btn-left {
  left: 0;
}

.carousel-btn-right {
  right: 0;
}

.carousel-btn .el-icon {
  font-size: 22px;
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
  color: #000000;
  padding: 0.5rem 1rem;
  margin-left: -1rem;
  border-radius: 8px;
  transition: all 0.2s ease;

  &:hover {
    background-color: rgba(0, 0, 0, 0.08);
    color: #333333;
  }

  &:active {
    background-color: rgba(0, 0, 0, 0.15);
  }

  .el-icon {
    margin-right: 4px;
    font-size: 1.1rem;
  }
}

.spacer {
  width: 80px;
}

.login-form-body {
  margin-top: 1.5rem;
}

.submit-btn {
  width: 100%;
  height: 56px;
  font-size: 1.15rem;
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
  width: 500px;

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
  background-color: rgba(255, 255, 255, 0.5);
  box-shadow: 0 2px 6px rgba(0, 0, 0, 0.05) !important;
  border-radius: 12px;
  transition: all 0.3s ease;
  padding: 0.25rem 1rem;
  height: 56px;
  border: 1px solid rgba(0, 0, 0, 0.08);
}

:deep(.el-input__wrapper.is-focus) {
  background-color: rgba(255, 255, 255, 0.7);
  border-color: rgba(0, 0, 0, 0.15);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.08) !important;
  transform: translateY(-2px);
}

:deep(.el-input__inner) {
  color: #1d1d1f;
  font-size: 1.05rem;
}

:deep(.el-input__icon) {
  font-size: 1.3rem;
  color: #444;
}

:deep(.el-form-item) {
  margin-bottom: 1.8rem;
}

/* 添加电话输入框相关样式 */
.phone-input-container {
  display: flex;
  align-items: center;
  background-color: rgba(255, 255, 255, 0.5);
  border-radius: 12px;
  border: 1px solid rgba(0, 0, 0, 0.08);
  box-shadow: 0 2px 6px rgba(0, 0, 0, 0.05);
  transition: all 0.3s ease;
  overflow: hidden;
  width: 100%;
  /* 确保容器占满整个宽度 */

  &:hover {
    background-color: rgba(255, 255, 255, 0.6);
  }

  &:focus-within {
    background-color: rgba(255, 255, 255, 0.7);
    border-color: rgba(0, 0, 0, 0.15);
    box-shadow: 0 5px 15px rgba(0, 0, 0, 0.08);
    transform: translateY(-2px);
  }
}

.country-dropdown {
  height: 100%;
}

.country-code-selector {
  display: flex;
  align-items: center;
  padding: 0 12px;
  height: 56px;
  min-width: 70px;
  max-width: 70px;
  /* 限制最大宽度，确保不会占用太多空间 */
  font-size: 1.05rem;
  color: #1d1d1f;
  cursor: pointer;
  border-right: 1px solid rgba(0, 0, 0, 0.08);
  transition: background-color 0.2s;

  &:hover {
    background-color: rgba(0, 0, 0, 0.03);
  }

  .el-icon--right {
    margin-left: 4px;
    font-size: 12px;
    opacity: 0.6;
  }
}

.phone-input {
  flex: 1;
  width: calc(100% - 70px);
  /* 减去国家代码选择器的宽度 */

  :deep(.el-input__wrapper) {
    box-shadow: none !important;
    border: none;
    background-color: transparent;
    width: 100%;

    &.is-focus {
      box-shadow: none !important;
      transform: none;
    }
  }
}

/* 确保表单项宽度一致 */
:deep(.el-form-item) {
  width: 100%;
}

:deep(.el-input) {
  width: 100%;
}

/* 国家下拉菜单样式 */
.country-dropdown-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  width: 100%;
  padding: 4px 0;
}

.country-name {
  font-size: 14px;
  color: #1d1d1f;
}

.country-code {
  font-size: 14px;
  color: #666;
  font-weight: 500;
  margin-left: 12px;
}

/* --- END: 其他和动画样式 --- */
</style>

<style>
/* 全局样式，确保下拉菜单样式正确 */
.country-dropdown-menu {
  min-width: 200px !important;
  border-radius: 12px !important;
  overflow: hidden !important;
  padding: 8px !important;
  background: rgba(255, 255, 255, 0.95) !important;
  backdrop-filter: blur(10px) !important;
  -webkit-backdrop-filter: blur(10px) !important;
  border: 1px solid rgba(255, 255, 255, 0.3) !important;
  box-shadow: 0 8px 32px 0 rgba(0, 0, 0, 0.1) !important;
}

.country-dropdown-menu .el-dropdown-menu__item {
  border-radius: 8px !important;
  padding: 10px 16px !important;
  transition: all 0.2s ease !important;
}

.country-dropdown-menu .el-dropdown-menu__item:hover {
  background-color: rgba(0, 0, 0, 0.03) !important;
}
</style>
