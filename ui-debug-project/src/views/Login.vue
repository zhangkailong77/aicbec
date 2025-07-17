<template>
  <!-- <header class="app-header">
    <div class="header-content">
      <nav class="main-nav">
        <a href="http://localhost:5173/">首页</a>
        <a href="http://localhost:8080/" target="_blank">AI竞赛工具库</a>
        <a href="#">商品库</a>
      </nav>

      <div class="header-right">
        <LanguageSwitcher />
      </div>
    </div>
  </header> -->
  <div class="language-switcher-container">
    <LanguageSwitcher />
  </div>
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

          <!-- START: 新增的三个静态信息卡片 -->
          <div class="info-card-container">

            <!-- 卡片 1: AI 跨电工具库 - 改为链接 -->
            <a 
              href="http://localhost:8080/" 
              target="_blank" 
              rel="noopener noreferrer" 
              class="news-item news-item--static"
            >
              <div class="news-text">
                <p class="news-title">AI 跨电工具库</p>
                <p class="news-message">
                  大赛所提供的AI 竞赛工具
                </p>
              </div>
            </a>

            <!-- 卡片 2: 东盟选品库 - 改为链接 -->
            <a 
              href="http://localhost:8081/" 
              target="_blank" 
              rel="noopener noreferrer" 
              class="news-item news-item--static"
            >
              <div class="news-text">
                <p class="news-title">东盟选品库</p>
                <p class="news-message">
                  东盟选品库
                </p>
              </div>
            </a>

            <!-- 卡片 3: AI 跨电技能培训 - 添加点击事件以打开弹窗 -->
            <div 
              class="news-item news-item--static" 
              @click="openNewsDetail(logoLinkCards[2])"
            >
              <div class="news-text">
                <p class="news-title">AI 跨电技能培训</p>
                <p class="news-message">
                  AI 跨电技能培训
                </p>
              </div>
            </div>

          </div>
          <!-- END: 新增的三个静态信息卡片 -->

          <!-- START: 新增的三个 Logo 链接卡片 (混合功能版) -->
          <!-- <div class="info-card-container">
            <template v-for="card in logoLinkCards" :key="card.id">
              
              <a
                v-if="card.websiteUrl"
                :href="card.websiteUrl"
                class="partner-card"
                target="_blank"
                rel="noopener noreferrer"
              >
                <img :src="card.logo" :alt="card.name" class="partner-logo" />
              </a>

              <div
                v-else
                class="partner-card"
                @click="openNewsDetail(card)"
              >
                <img :src="card.logo" :alt="card.name" class="partner-logo" />
              </div>

            </template>
          </div> -->
          <!-- END: 新增的三个 Logo 链接卡片 -->
          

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
                <div
                  class="news-item"
                  v-for="(item, index) in newsItems"
                  :key="`news-${index}`"
                  @click="openNewsDetail(item)"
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
              <!-- 复制一份完全相同的内容，用于无缝循环 -->
              <div class="marquee-content" aria-hidden="true">
                <div
                  class="news-item"
                  v-for="(item, index) in newsItems"
                  :key="`news-clone-${index}`"
                  @click="openNewsDetail(item)"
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

          <!-- 金融合作投资机构 -->
          <div class="partners-section">
            <div class="partners-title-container">
              <!-- 将标题更新为金融合作投资机构 -->
              <h2 class="partners-title">{{ $t('home.Financial_Cooperation_Investment_Institution') }}</h2>
              <!-- 您可以保留或修改这里的副标题 -->
              <!-- <p class="partners-subtitle">一些描述文字...</p> -->
            </div>
            <div class="partners-grid">
              <a
                v-for="partner in investorPartners"
                :key="partner.id"
                :href="partner.websiteUrl"
                class="partner-card"
                target="_blank"
                rel="noopener noreferrer"
              >
                <img :src="partner.logo" :alt="partner.name" class="partner-logo" />
              </a>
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

  <!-- 添加新闻详情模态框 -->
  <Teleport to="body">
    <Transition name="fade">
      <div v-if="showNewsModal" class="news-modal-overlay" @click="closeNewsModal">
        <div class="news-modal" @click.stop>
          <button class="news-modal-close" @click="closeNewsModal">
            <el-icon><Close /></el-icon>
          </button>
          <div class="news-modal-content" v-if="currentNews">
            <div class="news-modal-badge" :style="{ backgroundColor: currentNews.badgeColor }">
              {{ currentNews.badgeText }}
            </div>
            <div v-html="currentNews.fullContent" class="news-modal-body"></div>
          </div>
        </div>
      </div>
    </Transition>
  </Teleport>
</template>

<script lang="ts" setup>
import { useRoute, useRouter } from 'vue-router'
import { Motion } from 'motion-v'
import { ref, computed, onUnmounted, watch, onMounted } from 'vue'
import { useI18n } from 'vue-i18n'
import {
  ArrowLeft,
  Lock,
  Iphone,
  ArrowLeftBold,
  ArrowRightBold,
  Close,
  ArrowDown as IEpArrowDown,
} from '@element-plus/icons-vue'
const { locale } = useI18n()
import LanguageSwitcher from '../components/LanguageSwitcher.vue'

import zhongjinLogo from '@/assets/金融合作投资机构LOGO/中金资本.png'
import zhongxinLogo from '@/assets/金融合作投资机构LOGO/中信私募基金.png'
import hongguiLogo from '@/assets/金融合作投资机构LOGO/宏桂汇智基金.png'
import nanningLogo from '@/assets/金融合作投资机构LOGO/南宁金投朱槿资本.png'
import hengbangLogo from '@/assets/金融合作投资机构LOGO/恒邦资本.png'
import bailianLogo from '@/assets/金融合作投资机构LOGO/百联挚高.png'
import yongyouLogo from '@/assets/金融合作投资机构LOGO/用友产投.png'
import aijunLogo from '@/assets/金融合作投资机构LOGO/爱骏资本.png'
import dingyuLogo from '@/assets/金融合作投资机构LOGO/厦门鼎煜基金.png'
import xinjiapoLogo from '@/assets/金融合作投资机构LOGO/新加坡庭步苏科技创新投资.png'

// 创建包含所有金融机构信息的数组
const investorPartners = ref([
  { id: 1, name: '中金资本', logo: zhongjinLogo, websiteUrl: 'https://www.cicc.com/' },
  {
    id: 2,
    name: '中信私募基金',
    logo: zhongxinLogo,
    websiteUrl: 'https://www.cs.ecitic.com/newsite/',
  },
  { id: 3, name: '宏桂汇智基金', logo: hongguiLogo },
  { id: 4, name: '南宁金投朱槿资本', logo: nanningLogo },
  { id: 5, name: '恒邦资本', logo: hengbangLogo, websiteUrl: 'https://evscap.com/' },
  { id: 6, name: '百联挚高', logo: bailianLogo, websiteUrl: 'https://www.confitopcapital.cn/' },
  { id: 7, name: '用友产投', logo: yongyouLogo, websiteUrl: 'https://www.yonyou.com/' },
  { id: 8, name: '爱骏资本', logo: aijunLogo },
  { id: 9, name: '厦门鼎煜基金', logo: dingyuLogo },
  {
    id: 10,
    name: '新加坡庭步苏科技创新投资',
    logo: xinjiapoLogo,
    websiteUrl: 'https://www.tembusutech.com.sg/zh',
  },
])

// --- START: 新增的三个 Logo 链接卡片数据 (混合版) ---
const logoLinkCards = ref([
  // 卡片 1: 点击跳转链接
  { 
    id: 'tool-library', 
    name: 'AI竞赛工具库', 
    logo: 'https://images.unsplash.com/photo-1518770660439-4636190af475?q=80&w=870&auto=format&fit=crop', 
    websiteUrl: 'http://localhost:8080/'
  },
  // 卡片 2: 点击跳转链接
  { 
    id: 'expert-list', 
    name: '东盟选品库', 
    logo: 'https://images.unsplash.com/photo-1554415707-6e8cfc93fe23?q=80&w=870&auto=format&fit=crop', 
    websiteUrl: 'http://localhost:8081/'
  },
  // 卡片 3: 点击打开弹窗
{
  id: 'partner-info',
  name: '“AI+跨境电商”创新应用大赛培训方案',
  logo: 'https://images.unsplash.com/photo-1521791136064-7986c2920216?q=80&w=869&auto=format&fit=crop',
  // --- 下面是弹窗所需的内容 ---
  // badgeText: '合作',
  // badgeColor: '#4caf50', // 绿色
  title: '“AI+跨境电商”创新应用大赛培训方案',
  fullContent: `
    <h2>“AI+跨境电商”创新应用大赛培训方案</h2>
    <p class="news-date"></p>
    
    <!-- [新增] 开始：按钮被移动到了这里 -->
    <a 
      href="https://www.your-target-website.com" 
      target="_blank" 
      rel="noopener noreferrer" 
      class="modal-action-button"
    >
      去学习
    </a>
    <!-- [新增] 结束 -->

    <div class="news-content">
      <strong>A培训方案（适用于中国选手，中文版，一共18门课程，每门1小时）</strong>
      <table style="width: 100%; border-collapse: collapse; border: 1px solid #ccc;">
        <thead>
          <tr>
            <th style="border: 1px solid #ccc; padding: 8px; text-align: center;"><b>序列</b></th>
            <th style="border: 1px solid #ccc; padding: 8px; text-align: center;"><b>主题</b></th>
            <th style="border: 1px solid #ccc; padding: 8px; text-align: left;"><b>内容</b></th>
          </tr>
        </thead>
        <tbody>
          <tr>
            <td style="border: 1px solid #ccc; padding: 8px; text-align: center;">1</td>
            <td style="border: 1px solid #ccc; padding: 8px;"><b>跨境电商生态基础与团队建设</b><br>授课专家：卢传胜</td>
            <td style="border: 1px solid #ccc; padding: 8px;">1.跨境电商发展现状与核心特征<br>2.跨境电商与传统外贸对比<br>3.跨境电商业务流程揭秘<br>4.跨境电商团队架构与角色分工<br>5.跨境电商团队协作与管理<br>6.跨境电商文化融合与跨文化管理</td>
          </tr>
          <tr>
            <td style="border: 1px solid #ccc; padding: 8px; text-align: center;">2</td>
            <td style="border: 1px solid #ccc; padding: 8px;"><b>跨境电商品类规划</b><br>授课专家：卢传胜</td>
            <td style="border: 1px solid #ccc; padding: 8px;">1.品类选择逻辑与市场趋势<br>2.选品策略与数据分析<br>3.供应链与成本控制<br>4.品类生命周期管理<br>5.案例分析与工具应用</td>
          </tr>
          <tr>
            <td style="border: 1px solid #ccc; padding: 8px; text-align: center;">3</td>
            <td style="border: 1px solid #ccc; padding: 8px;"><b>跨境电商市场调研与选品</b><br>授课专家：卢传胜</td>
            <td style="border: 1px solid #ccc; padding: 8px;">1.市场调研方法论与工具<br>2.区域市场深度解析<br>3.选品全流程实操<br>4.供应链与合规验证<br>5.案例分析与实战演练</td>
          </tr>
          <tr>
            <td style="border: 1px solid #ccc; padding: 8px; text-align: center;">4</td>
            <td style="border: 1px solid #ccc; padding: 8px;"><b>跨境电商摄影美工与视觉传达</b><br>授课专家：龙登科</td>
            <td style="border: 1px solid #ccc; padding: 8px;">1.视觉营销基础理论<br>2.商品拍摄与后期处理<br>3.主图与详情页设计<br>4.店铺装修与品牌调性<br>5.视频与动态视觉设计<br>6.案例分析与实战演练</td>
          </tr>
          <tr>
            <td style="border: 1px solid #ccc; padding: 8px; text-align: center;">5</td>
            <td style="border: 1px solid #ccc; padding: 8px;"><b>跨境电商商品定价</b><br>授课专家：龙登科</td>
            <td style="border: 1px solid #ccc; padding: 8px;">1.定价模型与成本核算<br>2.竞争导向定价策略<br>3.市场进入与动态定价<br>4.心理定价与促销设计<br>5.案例分析与工具应用</td>
          </tr>
          <tr>
            <td style="border: 1px solid #ccc; padding: 8px; text-align: center;">6</td>
            <td style="border: 1px solid #ccc; padding: 8px;"><b>跨境电商商品发布与管理</b><br>授课专家：龙登科</td>
            <td style="border: 1px solid #ccc; padding: 8px;">1.平台规则与发布流程<br>2.Listing 优化与 A/B 测试<br>3.库存与订单管理<br>4.商品生命周期管理<br>5.数据监控与迭代</td>
          </tr>
          <tr>
            <td style="border: 1px solid #ccc; padding: 8px; text-align: center;">7</td>
            <td style="border: 1px solid #ccc; padding: 8px;"><b>跨境电商营销推广</b><br>授课专家：卢传胜</td>
            <td style="border: 1px solid #ccc; padding: 8px;">1.站内流量获取策略<br>2.站外引流与社媒营销<br>3.内容营销与用户运营<br>4.数据分析与效果优化<br>5.案例分析与实战演练</td>
          </tr>
          <tr>
            <td style="border: 1px solid #ccc; padding: 8px; text-align: center;">8</td>
            <td style="border: 1px solid #ccc; padding: 8px;"><b>跨境电商客户服务与跨文化交际</b><br>授课专家：卢传胜</td>
            <td style="border: 1px solid #ccc; padding: 8px;">1.客户服务体系搭建<br>2.跨文化沟通技巧<br>3.纠纷处理与客户留存<br>4.数据驱动的服务优化<br>5.案例分析与实战演练</td>
          </tr>
          <tr>
            <td style="border: 1px solid #ccc; padding: 8px; text-align: center;">9</td>
            <td style="border: 1px solid #ccc; padding: 8px;"><b>AI辅助跨境电商运营管理</b><br>授课专家：卢传胜</td>
            <td style="border: 1px solid #ccc; padding: 8px;">1.AI 工具认知与基础操作<br>2.市场分析与选品决策<br>3.内容生产与优化<br>4.智能客服与用户运营<br>5.数据分析与风险控制<br>6.案例分析与实战演练</td>
          </tr>
          <tr>
            <td style="border: 1px solid #ccc; padding: 8px; text-align: center;">10</td>
            <td style="border: 1px solid #ccc; padding: 8px;"><b>跨境电子商务出口海关监管</b><br>授课专家：冯冠</td>
            <td style="border: 1px solid #ccc; padding: 8px;">1.跨境电子商务监管服务事项<br>2.跨境电商零售出口海关监管<br>3.跨境电商零售出口监管系统操作指引<br>4.跨境电商零售出口典型案例分析<br>5.出口跨境电商食品农产品检疫要求</td>
          </tr>
          <tr>
            <td style="border: 1px solid #ccc; padding: 8px; text-align: center;">11</td>
            <td style="border: 1px solid #ccc; padding: 8px;"><b>跨境电子商务进口海关与检验检疫</b><br>授课专家：冯冠</td>
            <td style="border: 1px solid #ccc; padding: 8px;">1.中国海关监管与检验检疫<br>2.跨境电商零售进口海关监管<br>3.跨境电商零售进口监管系统操作指引<br>4.跨境电商零售进口典型案例分析</td>
          </tr>
          <tr>
            <td style="border: 1px solid #ccc; padding: 8px; text-align: center;">12</td>
            <td style="border: 1px solid #ccc; padding: 8px;"><b>跨境电商进口食品农产品检验检疫与案例</b><br>授课专家：冯冠</td>
            <td style="border: 1px solid #ccc; padding: 8px;">1.进口跨境电商海关检验检疫<br>2.进口食品农产品产品准入<br>3.进口食品农产品企业注册与备案<br>4.跨境电商海关与检验检疫典型案例分析</td>
          </tr>
          <tr>
            <td style="border: 1px solid #ccc; padding: 8px; text-align: center;">13</td>
            <td style="border: 1px solid #ccc; padding: 8px;"><b>直播电商全球生态与商业逻辑</b><br>授课专家：吕鹏</td>
            <td style="border: 1px solid #ccc; padding: 8px;">1.直播电商的发展现状及核心特征<br>2.直播电商与传统电商的业态差异及消费逻辑迭代<br>3.直播电商主流商业模式解析<br>4.全球主流直播平台对比<br>5.直播电商行业趋势与合规风险规避<br>6.案例分析与实战演练</td>
          </tr>
          <tr>
            <td style="border: 1px solid #ccc; padding: 8px; text-align: center;">14</td>
            <td style="border: 1px solid #ccc; padding: 8px;"><b>跨境直播账号体系搭建与平台规则通识</b><br>授课专家：吕鹏</td>
            <td style="border: 1px solid #ccc; padding: 8px;">1.多平台账号矩阵规划<br>2.账号定位公式：人设×受众×场景<br>3.全球主流直播平台入驻通用要求与流程框架<br>4.直播账号注册、认证、基础设置与权限配置<br>5.直播内容安全与版权通用规范</td>
          </tr>
          <tr>
            <td style="border: 1px solid #ccc; padding: 8px; text-align: center;">15</td>
            <td style="border: 1px solid #ccc; padding: 8px;"><b>跨境直播间基础搭建</b><br>授课专家：黄燕</td>
            <td style="border: 1px solid #ccc; padding: 8px;">1.如何搭建直播间0-1基建<br>2.直播流量提升相关攻略<br>3.直播账号运营进阶<br>4.直播带货选品与品控技巧<br>5.主播间营销活动与玩法</td>
          </tr>
          <tr>
            <td style="border: 1px solid #ccc; padding: 8px; text-align: center;">16</td>
            <td style="border: 1px solid #ccc; padding: 8px;"><b>AI辅助跨境直播及内容生产</b><br>授课专家：黄燕</td>
            <td style="border: 1px solid #ccc; padding: 8px;">1.主流AI工具介绍<br>2.对话与写作类AI辅助<br>3.图像生成与设计类内容提效<br>4.优质AI视频批量生产技巧<br>5.直播短视频内容提示语及脚本优化<br>6.案例分析与AI生成素材实战演练</td>
          </tr>
          <tr>
            <td style="border: 1px solid #ccc; padding: 8px; text-align: center;">17</td>
            <td style="border: 1px solid #ccc; padding: 8px;"><b>爆款短视频运营及营销全攻略</b><br>授课专家：黄燕</td>
            <td style="border: 1px solid #ccc; padding: 8px;">1.短视频创作平台简介及选择<br>2.优质短视频展现及爆发机制<br>3.种草视频与带货视频的区别及需求<br>4.爆款短视频的打造的流程及方法论<br>5.爆款短视频数据化分析及案例拆解<br>6.案例分析与带货短视频内容创作实战演练</td>
          </tr>
          <tr>
            <td style="border: 1px solid #ccc; padding: 8px; text-align: center;">18</td>
            <td style="border: 1px solid #ccc; padding: 8px;"><b>TikTok短视频高质内容生产实践</b><br>授课专家：黄燕</td>
            <td style="border: 1px solid #ccc; padding: 8px;">1.TikTok短视频创作选题及热点引爆<br>2.如何通过数据分析优化短视频<br>3.优质短视频创作及拍剪实操技巧<br>4.AI应用工具结合下的内容创作提升<br>5.短视频+直播营销变现实战策略<br>6.案例分析与TikTok短视频策划及生产实战演练</td>
          </tr>
        </tbody>
      </table>

      <p style="margin-top: 30px; margin-bottom: 15px;">
        <strong>B培训方案（适用于东盟选手，英文版，待翻译，一共18门课程，每门1小时）</strong>
      </p>

      <table style="width: 100%; border-collapse: collapse; border: 1px solid #ccc;">
        <thead>
          <tr>
            <th style="border: 1px solid #ccc; padding: 8px; text-align: center;"><b>序列</b></th>
            <th style="border: 1px solid #ccc; padding: 8px; text-align: center;"><b>主题</b></th>
            <th style="border: 1px solid #ccc; padding: 8px; text-align: left;"><b>内容</b></th>
          </tr>
        </thead>
        <tbody>
          <tr>
            <td style="border: 1px solid #ccc; padding: 8px; text-align: center;">1</td>
            <td style="border: 1px solid #ccc; padding: 8px;"><b>中国电子商务风云二十年：历程、经验与启示</b><br>授课专家：卢传胜</td>
            <td style="border: 1px solid #ccc; padding: 8px;">1.中国电子商务二十年光辉历程回顾<br>2.中国电子商务二十年经验与教训<br>3.中国电子商务二十年启示与展望</td>
          </tr>
          <tr>
            <td style="border: 1px solid #ccc; padding: 8px; text-align: center;">2</td>
            <td style="border: 1px solid #ccc; padding: 8px;"><b>电子商务生态系统演化路径（信息流）</b><br>授课专家：卢传胜</td>
            <td style="border: 1px solid #ccc; padding: 8px;">1.中国电子商务生态系统构成要素图谱<br>2.中国电子商务生态系统形成与发展路线图<br>3.中国电子商务生态系统良性发展对策及经验思考</td>
          </tr>
          <tr>
            <td style="border: 1px solid #ccc; padding: 8px; text-align: center;">3</td>
            <td style="border: 1px solid #ccc; padding: 8px;"><b>电子支付发展（资金流）</b><br>授课专家：卢传胜</td>
            <td style="border: 1px solid #ccc; padding: 8px;">1.中国电子支付兴起与发展<br>2.案例分析：微信支付，不止支付<br>3.案例分析：支付宝，知托付<br>4.东盟本土电子支付行业发展之中国方案</td>
          </tr>
          <tr>
            <td style="border: 1px solid #ccc; padding: 8px; text-align: center;">4</td>
            <td style="border: 1px solid #ccc; padding: 8px;"><b>电子商务物流仓储发展（物流）</b><br>授课专家：龙登科</td>
            <td style="border: 1px solid #ccc; padding: 8px;">1.中国电子商务物流仓储兴起与发展<br>2.案例分析：顺丰速运——懂你所需，不负所托<br>3.案例分析：京东物流——有速度更有温度<br>4.案例分析：四通一达与极兔<br>5.东盟本土电子商务物流仓储建设之中国方案</td>
          </tr>
          <tr>
            <td style="border: 1px solid #ccc; padding: 8px; text-align: center;">5</td>
            <td style="border: 1px solid #ccc; padding: 8px;"><b>东盟商品进入中国的市场洞察与商品定位</b><br>授课专家：龙登科</td>
            <td style="border: 1px solid #ccc; padding: 8px;">1.东盟商品进入中国的渠道<br>2.中国跨境电商进口政策解析<br>3.中国消费者画像与消费趋势解析<br>4.东盟商品竞争力分析<br>5.东盟商品入华标准化流程</td>
          </tr>
          <tr>
            <td style="border: 1px solid #ccc; padding: 8px; text-align: center;">6</td>
            <td style="border: 1px solid #ccc; padding: 8px;"><b>电商新蓝海：走进跨境电子商务</b><br>授课专家：龙登科</td>
            <td style="border: 1px solid #ccc; padding: 8px;">1.全球电子商务发展现状与趋势<br>2.跨境电商定义、起源与核心特征<br>3.跨境电商与传统外贸对比<br>4.跨境电商业务流程揭秘<br>5.跨境电商行业趋势<br>6.案例：跨境电商助力品牌增长实践</td>
          </tr>
          <tr>
            <td style="border: 1px solid #ccc; padding: 8px; text-align: center;">7</td>
            <td style="border: 1px solid #ccc; padding: 8px;"><b>跨境电商市场调研与选品</b><br>(重点以中国市场为例)<br>授课专家：龙登科</td>
            <td style="border: 1px solid #ccc; padding: 8px;">1.市场调研方法论与工具<br>2.区域市场深度解析<br>3.选品全流程实操<br>4.供应链与合规验证<br>5.案例分析与实战演练</td>
          </tr>
          <tr>
            <td style="border: 1px solid #ccc; padding: 8px; text-align: center;">8</td>
            <td style="border: 1px solid #ccc; padding: 8px;"><b>跨境电商销售渠道建立</b><br>(重点以中国市场为例)<br>授课专家：龙登科</td>
            <td style="border: 1px solid #ccc; padding: 8px;">1.主流平台选择与策略<br>2.独立站建设与运营<br>3.社交电商与私域流量<br>4.线下渠道与本土化合作<br>5.全渠道整合与数据协同<br>6.案例分析与风险控制</td>
          </tr>
          <tr>
            <td style="border: 1px solid #ccc; padding: 8px; text-align: center;">9</td>
            <td style="border: 1px solid #ccc; padding: 8px;"><b>跨境电商物流与供应链</b><br>(重点以中国市场为例)<br>授课专家：龙登科</td>
            <td style="border: 1px solid #ccc; padding: 8px;">1.物流模式选择与成本分析<br>2.仓储管理与库存控制<br>3.包装设计与运输安全<br>4.物流与供应链协同<br>5.案例分析与实战演练</td>
          </tr>
          <tr>
            <td style="border: 1px solid #ccc; padding: 8px; text-align: center;">10</td>
            <td style="border: 1px solid #ccc; padding: 8px;"><b>跨境电商营销推广</b><br>(重点以中国市场为例)<br>授课专家：王冠辰</td>
            <td style="border: 1px solid #ccc; padding: 8px;">1.站内流量获取策略<br>2.站外引流与社媒营销<br>3.内容营销与用户运营<br>4.数据分析与效果优化<br>5.案例分析与实战演练</td>
          </tr>
          <tr>
            <td style="border: 1px solid #ccc; padding: 8px; text-align: center;">11</td>
            <td style="border: 1px solid #ccc; padding: 8px;"><b>跨境电商客户服务</b><br>(重点以中国市场为例)<br>授课专家：王冠辰</td>
            <td style="border: 1px solid #ccc; padding: 8px;">1.客户服务体系搭建<br>2.跨文化沟通技巧<br>3.纠纷处理与客户留存<br>4.数据驱动的服务优化<br>5.案例分析与实战演练</td>
          </tr>
          <tr>
            <td style="border: 1px solid #ccc; padding: 8px; text-align: center;">12</td>
            <td style="border: 1px solid #ccc; padding: 8px;"><b>AI 辅助跨境电商运营管理</b><br>(重点以中国市场为例)<br>授课专家：王冠辰</td>
            <td style="border: 1px solid #ccc; padding: 8px;">1.AI 工具认知与基础操作<br>2.市场分析与选品决策<br>3.内容生产与优化<br>4.智能客服与用户运营<br>5.数据分析与风险控制<br>6.案例分析与实战演练</td>
          </tr>
          <tr>
            <td style="border: 1px solid #ccc; padding: 8px; text-align: center;">13</td>
            <td style="border: 1px solid #ccc; padding: 8px;"><b>直播电商全球生态与商业逻辑</b><br>授课专家：莫川川</td>
            <td style="border: 1px solid #ccc; padding: 8px;">1.直播电商的发展现状及核心特征<br>2.直播电商与传统电商的业态差异及消费逻辑迭代<br>3.直播电商主流商业模式解析<br>4.全球主流直播平台对比<br>5.直播电商行业趋势与合规风险规避<br>6.案例分析与实战演练</td>
          </tr>
          <tr>
            <td style="border: 1px solid #ccc; padding: 8px; text-align: center;">14</td>
            <td style="border: 1px solid #ccc; padding: 8px;"><b>跨境直播账号体系搭建与平台规则通识</b><br>授课专家：莫川川</td>
            <td style="border: 1px solid #ccc; padding: 8px;">1.多平台账号矩阵规划<br>2.账号定位公式：人设×受众×场景<br>3.全球主流直播平台入驻通用要求与流程框架<br>4.直播账号注册、认证、基础设置与权限配置<br>5.直播内容安全与版权通用规范<br>6.直播内容安全与版权通用规范<br>7.直播内容安全与版权通用规范</td>
          </tr>
          <tr>
            <td style="border: 1px solid #ccc; padding: 8px; text-align: center;">15</td>
            <td style="border: 1px solid #ccc; padding: 8px;"><b>跨境直播间基础搭建</b><br>授课专家：莫川川</td>
            <td style="border: 1px solid #ccc; padding: 8px;">1.如何搭建直播间0-1基建<br>2.直播流量提升相关攻略<br>3.直播账号运营进阶<br>4.直播带货选品与品控技巧</td>
          </tr>
          <tr>
            <td style="border: 1px solid #ccc; padding: 8px; text-align: center;">16</td>
            <td style="border: 1px solid #ccc; padding: 8px;"><b>AI 辅助跨境直播及内容生产</b><br>授课专家：莫川川</td>
            <td style="border: 1px solid #ccc; padding: 8px;">1.主流AI工具介绍<br>2.对话与写作类 AI 辅助<br>3.图像生成与设计类内容提效<br>4.优质 AI 视频批量生产技巧<br>5.直播短视频内容提示语及脚本优化<br>6.案例分析与 AI 生成素材实战演练</td>
          </tr>
          <tr>
            <td style="border: 1px solid #ccc; padding: 8px; text-align: center;">17</td>
            <td style="border: 1px solid #ccc; padding: 8px;"><b>爆款短视频运营及营销全攻略</b><br>授课专家：莫川川</td>
            <td style="border: 1px solid #ccc; padding: 8px;">1.短视频创作平台简介及选择<br>2.优质短视频展现及爆发机制<br>3.种草视频与带货视频的区别及需求<br>4.爆款短视频的打造的流程及方法论<br>5.爆款短视频数据化分析及案例拆解<br>6.案例分析与带货短视频内容创作实战演练</td>
          </tr>
          <tr>
            <td style="border: 1px solid #ccc; padding: 8px; text-align: center;">18</td>
            <td style="border: 1px solid #ccc; padding: 8px;"><b>TikTok 短视频高质内容生产实践</b><br>授课专家：莫川川</td>
            <td style="border: 1px solid #ccc; padding: 8px;">1.TikTok 短视频创作选题及热点引爆<br>2.如何通过数据分析优化短视频<br>3.优质短视频创作及拍剪实操技巧<br>4.AI 应用工具结合下的内容创作提升<br>5.短视频+直播营销变现实战策略<br>6.案例分析与 TikTok 短视频策划及生产实战演练</td>
          </tr>
        </tbody>
      </table>

      <p style="margin-top: 30px; margin-bottom: 15px;">
        <strong>授课专家简介：</strong>
      </p>
      <strong>卢传胜</strong>
      <p>深圳市跨境电子商务协会教育研究院院长，中国国际电子商务中心特聘专家，商务部“丝路电商”能力建设云上大讲堂授课专家，阿里巴巴集团官方讲师，浙江大学国际商务硕士生课程主讲人，泰国清迈大学客座教授，中国国际大学生创新大赛产业命题赛道等多项全国性赛事命题兼评审专家，阿里巴巴集团等企业培训课程资源设计与开发负责人。主编跨境电子商务畅销书6部，其中《跨境电子商务英语》（第2版）入选首批“十四五”职业教育国家级规划教材。近年来，专注于人工智能与教育技术融合的研究与实践，擅长借助AI工具开发各类教学资源，承担“职教出海”国际化鲁班工坊教学资源开发项目、跨境电商客户服务多语言智慧客服系统等项目开发工作。</p>
      <strong>莫川川</strong>
      <p>广州番禺职业技术学院副教授，中国国际电子商务中心-国家专业技术人员继续教育基地特聘专家。理论和实操经验丰富，授课精彩引人入胜。通过商务部“丝路电商”云上大讲堂课程为38个国家9000名商务人士培训电商。培养超过5000名熟悉跨境电商运营与实践操作本科及中高职教师。多次参与各级地方政府组织举办的跨境电商专题分享，解决跨境电商企业面临问题。编写中国连锁经营协会CCFA组织直播指南。获得广东省教学成果奖二等奖和广东省职业院校教学能力比赛一等奖。主编十四五规划教材《跨境电商基础与实务》销量超过10万册。</p>
      <strong>冯冠</strong>
      <p>优合集团优顶特研究院副院长，检验检疫与食品安全领域专家，商务部“丝路电商”云上大讲堂特邀授课专家，中国出入境检验检疫协会进出口食品标准化技术委员会专家，美国食品安全预防性控制联盟（FSPCA）人类食品预防性控制法规官方培训讲师，亚洲开发银行跨境贸易领域注册专家，亚洲食品工业协会（新加坡）高级顾问。曾在原检验检疫系统和海关工作16年，先后赴蒙古、智利、丹麦、墨西哥等国家开展食品安全监管体系评估，担任美国、欧盟、日本、韩国等官方动物源性食品监管审核迎检专家。先后参与《食品安全法实施条例》《进出口食品安全管理办法》等法律法规制修订工作，已出版《美国<FDA食品安全现代化法>及配套法规汇编》《丹麦鸡蛋生产业务准则》《非传统食品安全及应对策略》《撬动食品安全管理—ISO 22000：2018运用指南》等食品专业著作，参与制定网购保税模式跨境电子商务进口食品安全官方监管有关制度并形成诸多研究成果。</p>
      <strong>黄燕</strong>
      <p>博学行易(杭州)教育科技有限公司CEO，中国国际电子商务中心特聘专家，上海交通大学、扬州大学、中山大学特聘电商讲师，小红书“种草训练营”官方讲师，阿里数字乡村电商学院认证讲师，美团“乡村振兴电商带头人培训计划”特聘讲师，快手乡村振兴新媒体职业技能培训特聘讲师。2023年开始深入研究“AI+BI助力数智化运营与转型”相关内容，重点深耕AI在全域领域的应用，品牌搭建与电商赋能。现已利用AIGA工具、Deep sick、BI系统等落地用户搭建、选品、供应链优化等动作，实现精准营销与全面提效。在抖音、小红书、今日头条、微博等渠道，目前旗下IP全网累计粉丝数超过1亿，累计视频总播放量超过80亿，覆盖美食，旅游，时尚，美妆，生活等多个垂直领域；孵化千万级别百万级别主播数十个，十万粉丝网红260余个。策划落地包括爱敬、晨光、海天、老凤祥等20余家TOP品牌的内容种草和爆款打造。服务品牌包括伊利、蒙牛、斯凯奇、可口可乐、皮尔法伯、银泰百货、金刚传媒等。擅长领域为内容全域策划；AI+BI数智化转型；直播、短视频智能营销；品牌生活服务电商运营；AI爆款内容生产；达人实训孵化等。</p>
      <strong>龙登科</strong>
      <p>欧达家居(ODA HOME)深圳副总经理，深圳市跨境电子商务协会教育研究院副院长，深圳职业技术大学跨境电子商务专业特聘导师，获颁PMP美国项目管理专业人员资格证书。2010年涉足跨境电商行业，2012年敦煌网安防行业TOP5，2015年Wish单店月最高80万美元，2017年亚马逊团队单月最高百万美元，2023年Tiktok全店实现千万美元销售额。熟悉跨境电商平台亚马逊、美客多、Lazada、Wish等主流平台运营，深入洞察南美、北非、东南亚等细分市场。先后负责企业人力、运营、培训等板块，业务团队分布武汉、深圳、郑州等地。近年来布局中山灯具供应链，2024年企业全年销售额超2亿元人民币。</p>
      <strong>吕鹏</strong>
      <p>广东省跨境电子商务协会副秘书长，8年跨境电商行业经验，AI跨境电商应用专家，国际劳工组织SIYB创业培训讲师，国家三级创业咨询师，香港尚凯斯科技有限公司跨境运营总监，广州大洋教育股份有限公司课程总监，中国国际电子商务中心特邀专家，广东省多家公司跨境电商公司产品开发顾问，灯饰行业大卖家，已连续多年受邀为广东省国培省培授课。在运用人工智能辅助商务数据分析跨境电商运营决策、课题申报、论文发表、教材写作方面有丰富的实战经验。曾操盘欧洲美国家居类目多个爆款年销售额6000万美金。</p>
      <strong>王冠辰</strong>
      <p>广州番禺职业技术学院跨境电商专业教师，具备7年讲授跨境电商专业课程经验，主要课程讲授方向为跨境电商B2C、B2B运营，跨境电商客户开发与维护，跨境电商全网营销、品牌出海、跨境电商短视频直播等。主要研究方向为品牌出海、跨境电商校企合作人才培养，并发表若干研究论文。曾为非洲留学生进行跨境电商平台运营的双语教学，为马来西亚亚视学员进行品牌营销培训。个人运营公众号、短视频与直播账号，用于人才心智培养与心理疗愈。常年负责全国跨境电子商务技能竞赛校赛组织、选拔，以及决赛的指导工作，指导队伍连续两年获得特等奖。第四届全国高校混合式教学设计创新大赛荣获设计之星奖等多项赛事荣誉。</p>
    </div>
  `
}
])
// --- END: 新增的三个 Logo 链接卡片数据 ---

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
  window.location.href = 'http://localhost:6002/login?redirect=/index&locale=' + locale.value
}

const handleStart = () => {
  if (!isInRacePeriod.value) {
    window.alert(t('home.not_in_race_period'))
    return
  }
  // loginType.value = 'start'
  // showLoginForm.value = true
  window.location.href = 'http://localhost:6002/login?redirect=/index&locale=' + locale.value
}

const handleJudgeLogin = () => {
  // loginType.value = 'judge'
  // showLoginForm.value = true
  window.location.href = 'http://localhost:6002/login?redirect=/index&locale=' + locale.value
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

// --- START: 新闻数据和弹窗逻辑 ---
const newsItems = [
  {
    badgeText: '公告',
    badgeColor: '#1976d2',
    title: '大赛报名开始通知',
    message: '2025面向RCEP"AI+跨境电商"创新应用大赛报名已正式开始，欢迎各高校师生踊跃参与！',
    fullContent: `
      <h2>2025面向RCEP"AI+跨境电商"创新应用大赛报名开始</h2>
      <p class="news-date">发布日期：2025年5月15日</p>
      <div class="news-content">
        <p>我们很高兴地宣布，2025面向RCEP"AI+跨境电商"创新应用大赛报名通道现已正式开启！本次大赛旨在促进AI技术在跨境电商领域的创新应用，为高校学生提供展示才华的平台。</p>
        <p>本次大赛面向全国高校在校学生，参赛者可以组队参加，每队人数不超过5人。参赛作品应围绕AI技术在跨境电商中的应用展开，包括但不限于以下方向：</p>
        <ul>
          <li>智能客服与用户体验优化</li>
          <li>跨境物流与供应链智能化</li>
          <li>多语言内容生成与本地化</li>
          <li>跨境支付与风控系统</li>
          <li>智能营销与精准推荐</li>
        </ul>
        <p>报名截止日期为2025年6月30日，请各位有意参赛的同学尽早组队并提交报名材料。</p>
        <p>更多详情请访问大赛官网或关注我们的官方社交媒体账号获取最新信息。</p>
      </div>
    `,
  },
  {
    badgeText: '新闻',
    badgeColor: '#4caf50',
    title: '大赛启动仪式成功举办',
    message: '2025面向RCEP"AI+跨境电商"创新应用大赛启动仪式于广西南宁成功举办，多家媒体报道。',
    fullContent: `
      <h2>2025面向RCEP"AI+跨境电商"创新应用大赛启动仪式成功举办</h2>
      <p class="news-date">发布日期：2025年5月20日</p>
      <div class="news-content">
        <p>5月18日，2025面向RCEP"AI+跨境电商"创新应用大赛启动仪式在广西南宁成功举办。来自政府部门、高校、企业的代表以及媒体记者共200余人参加了此次活动。</p>
        <p>启动仪式上，组委会详细介绍了本次大赛的背景、目标、赛制和奖励机制。多位行业专家就AI技术在跨境电商中的应用前景进行了精彩的主题演讲，为参赛者提供了宝贵的指导。</p>
        <p>本次大赛得到了多家知名企业的支持，他们将为参赛团队提供技术指导和资源支持。同时，获奖团队将有机会获得实习和就业机会。</p>
        <p>启动仪式受到了广泛关注，多家媒体对此进行了报道，引发了社会各界的热烈讨论。</p>
        <p>大赛组委会表示，希望通过此次比赛，促进AI技术在跨境电商领域的创新应用，培养更多具有国际视野和创新能力的人才。</p>
      </div>
    `,
  },
  {
    badgeText: '通知',
    badgeColor: '#ff9800',
    title: '参赛指南发布',
    message: '大赛组委会已发布详细参赛指南，请各参赛队伍认真阅读，按要求准备参赛材料。',
    fullContent: `
      <h2>2025面向RCEP"AI+跨境电商"创新应用大赛参赛指南</h2>
      <p class="news-date">发布日期：2025年5月25日</p>
      <div class="news-content">
        <p>为帮助参赛团队更好地准备比赛，大赛组委会特发布以下参赛指南：</p>
        <h3>一、参赛资格</h3>
        <p>全国高校在校学生均可报名参赛，可跨校组队，每队人数不超过5人，每队需有1名指导教师。</p>
        <h3>二、比赛流程</h3>
        <p>比赛分为初赛和决赛两个阶段。初赛采用作品提交的形式，决赛采用现场答辩的形式。</p>
        <h3>三、作品要求</h3>
        <p>参赛作品应围绕AI技术在跨境电商中的应用展开，作品形式可以是软件、应用程序、解决方案等。作品应具有创新性、实用性和可行性。</p>
        <h3>四、评分标准</h3>
        <p>作品将从创新性、技术难度、实用价值、完成度和展示效果五个方面进行评分。</p>
        <h3>五、提交材料</h3>
        <p>参赛团队需提交项目计划书、技术方案、演示视频和源代码等材料。</p>
        <p>详细的参赛指南可在大赛官网下载，如有疑问，请通过官方邮箱或电话联系组委会。</p>
      </div>
    `,
  },
  {
    badgeText: '活动',
    badgeColor: '#9c27b0',
    title: '赛前培训安排',
    message: '大赛将于下周举办线上赛前培训，内容包括AI技术在跨境电商中的应用，请参赛选手关注通知。',
    fullContent: `
      <h2>2025面向RCEP"AI+跨境电商"创新应用大赛赛前培训安排</h2>
      <p class="news-date">发布日期：2025年6月1日</p>
      <div class="news-content">
        <p>为帮助参赛选手更好地准备比赛，大赛组委会将于下周举办一系列线上培训活动。具体安排如下：</p>
        <h3>培训时间</h3>
        <p>2025年6月8日至6月12日，每天晚上19:00-21:00</p>
        <h3>培训内容</h3>
        <ul>
          <li>
          <img src="https://img.freepik.com/free-photo/3d-view-adorable-pet-cat_23-2150499168.jpg?semt=ais_hybrid&w=740" alt="培训内容示例图片">
          </li>
          <li>6月8日：AI技术在跨境电商中的应用概述</li>
          <li>6月9日：自然语言处理在跨境电商中的应用</li>
          <li>6月10日：计算机视觉在跨境电商中的应用</li>
          <li>6月11日：推荐系统在跨境电商中的应用</li>
          <li>6月12日：项目展示与答辩技巧</li>
        </ul>
        <h3>培训方式</h3>
        <p>培训将通过Zoom平台进行，链接将在培训前一天发送至报名邮箱。</p>
        <h3>培训讲师</h3>
        <p>培训讲师均为行业内知名专家和学者，他们将分享最新的技术趋势和实践经验。</p>
        <p>参赛选手可根据自己的兴趣和需求选择参加相应的培训课程。培训视频将录制并上传至大赛官网，供后续查看。</p>
      </div>
    `,
  },
  {
    badgeText: '公告',
    badgeColor: '#d32f2f',
    title: '评审专家名单公布',
    message: '大赛评审专家名单已公布，包括多位跨境电商和AI领域的知名专家学者。',
    fullContent: `
      <h2>2025面向RCEP"AI+跨境电商"创新应用大赛评审专家名单公布</h2>
      <p class="news-date">发布日期：2025年6月10日</p>
      <div class="news-content">
        <p>大赛组委会正式公布本次比赛的评审专家名单。本次大赛邀请了来自高校、企业和研究机构的多位专家担任评委，他们在跨境电商和AI领域拥有丰富的经验和深厚的学术背景。</p>
        <h3>评审专家名单（按姓氏拼音排序）</h3>
        <ul>
          <li>陈明教授 - 北京大学计算机科学与技术学院</li>
          <li>高云博士 - 阿里巴巴国际站技术总监</li>
          <li>李强教授 - 清华大学人工智能研究院</li>
          <li>刘芳博士 - 中国科学院计算技术研究所</li>
          <li>王伟教授 - 复旦大学信息科学与工程学院</li>
          <li>张华博士 - 腾讯AI Lab首席研究员</li>
          <li>赵明教授 - 上海交通大学电子信息与电气工程学院</li>
        </ul>
        <p>评审专家将根据参赛作品的创新性、技术难度、实用价值、完成度和展示效果等方面进行综合评分。</p>
        <p>大赛组委会表示，本次评审团队阵容强大，将确保比赛的公平、公正和专业性，为参赛选手提供权威、专业的评价和指导。</p>
      </div>
    `,
  },
]

// 添加新闻详情模态框相关状态
const showNewsModal = ref(false)
const currentNews = ref<(typeof newsItems)[0] | null>(null)

// 打开新闻详情模态框
const openNewsDetail = (news: (typeof newsItems)[0]) => {
  currentNews.value = news
  showNewsModal.value = true
}

// 关闭新闻详情模态框
const closeNewsModal = () => {
  showNewsModal.value = false
}

// 监听键盘事件的函数
const handleKeydown = (e: KeyboardEvent) => {
  if (e.key === 'Escape' && showNewsModal.value) {
    closeNewsModal()
  }
}
// --- END: 新闻数据和弹窗逻辑 ---

// --- START: 生命周期钩子 ---
onMounted(() => {
  const container = marqueeWrapper.value?.parentElement
  if (container) {
    container.addEventListener('mouseenter', pauseMarquee)
    container.addEventListener('mouseleave', resumeMarquee)
  }
  initializeCarousel()
  window.addEventListener('keydown', handleKeydown) // 添加键盘监听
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
  window.removeEventListener('keydown', handleKeydown) // 移除键盘监听
})
// --- END: 生命周期钩子 ---

const countryList = [
  { value: 'CN', label: '中国 (China)', dialCode: '+86' },
  { value: 'BN', label: '文莱 (Brunei)', dialCode: '+673' },
  { value: 'KH', label: '柬埔寨 (Cambodia)', dialCode: '+855' },
  { value: 'ID', label: '印度尼西亚 (Indonesia)', dialCode: '+62' },
  { value: 'LA', label: '老挝 (Laos)', dialCode: '+856' },
  { value: 'MY', label: '马来西亚 (Malaysia)', dialCode: '+60' },
  { value: 'MM', label: '缅甸 (Myanmar)', dialCode: '+95' },
  { value: 'PH', label: '菲律宾 (Philippines)', dialCode: '+63' },
  { value: 'SG', label: '新加坡 (Singapore)', dialCode: '+65' },
  { value: 'TH', label: '泰国 (Thailand)', dialCode: '+66' },
  { value: 'VN', label: '越南 (Vietnam)', dialCode: '+84' },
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
  gap: 3.5rem; // 调整主标题和按钮之间的间距
  overflow: visible;
}

.title-container {
  text-align: center;
  margin-top: 20px;  //主标题与顶部的间距

  h1 {
    margin: 0;
    font-size: 3.25rem;
    font-weight: 700;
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


/* 1. 新增信息卡片容器的样式 */
.info-card-container {
  display: flex;
  justify-content: center;
  gap: 100px; /* 与 .partners-grid 的 gap 保持一致 */
  width: 100%;
  /* 调整宽度以更好地适应三个卡片: (卡片宽度 + gap) * 3 */
  /* 这里我们给一个大致的宽度，flexbox 会自动处理 */
  max-width: 1600px; 
  margin: 4rem auto 0;
  padding: 0 1.5rem;
  box-sizing: border-box;
  margin-top: 10rem;
}

/* --- START: 调整顶部三张卡片的大小 --- */

.info-card-container .partner-card {
  /* 
    在这里设置您想要的尺寸。
    您可以根据需要自由修改下面的宽度和高度值。
  */
  width: 300px;  /* 设置卡片宽度 */
  height: 200px; /* 设置卡片高度 */
}

/* --- END: 调整顶部三张卡片的大小 --- */

/* 2. 移除静态卡片的交互效果 */
.news-item--static {
  cursor: default; /* 鼠标指针变为默认样式 */
}

.news-item--static:hover {
  transform: none; /* 移除鼠标悬浮时的上移效果 */
  /* 让盒阴影与默认状态保持一致 */
  box-shadow: 0 4px 15px rgba(0, 0, 0, 0.05); 
}

.news-item--static:hover .news-title {
  color: #333; /* 确保标题在悬浮时颜色不变 */
}


/* --- START: 新闻轮播样式 --- */
.marquee-container {
  position: relative;
  width: 100%;
  max-width: 1500px;
  margin: 2rem auto;
  padding: 0 50px;
  box-sizing: border-box;
  margin-top: 10rem; // 调整按钮和新闻部分之间的间距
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

/* --- START: 优化后的新闻详情模态框样式 --- */

// 弹窗背景遮罩层
.news-modal-overlay {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background-color: rgba(0, 0, 0, 0.6); // 加深背景，突出主体
  display: flex;
  justify-content: center;
  align-items: center;
  z-index: 1000;
  backdrop-filter: blur(8px); // 增加背景模糊效果，更有质感
  -webkit-backdrop-filter: blur(8px);
}

// 弹窗主体
.news-modal {
  position: relative;
  width: 90%;
  max-width: 800px;
  max-height: 85vh;

  // 核心样式修改：
  background: linear-gradient(135deg, #ffffff 0%, #f7f8fa 100%); // 使用微妙的渐变背景
  border-radius: 20px; // 边角更圆润
  border: 1px solid rgba(255, 255, 255, 0.5); // 添加一个细微的亮边
  box-shadow: 0 25px 50px -12px rgba(0, 0, 0, 0.35); // 更柔和、更深邃的阴影

  display: flex;
  flex-direction: column;
  overflow: hidden;

  // 使用自定义动画
  animation: modal-enter 0.5s cubic-bezier(0.16, 1, 0.3, 1);
}

// 自定义入场动画 (带有回弹效果)
@keyframes modal-enter {
  from {
    opacity: 0;
    transform: translateY(40px) scale(0.95);
  }
  to {
    opacity: 1;
    transform: translateY(0) scale(1);
  }
}

// 关闭按钮
.news-modal-close {
  position: absolute;
  top: 20px;
  right: 20px;
  width: 40px;
  height: 40px;
  border-radius: 50%;
  background-color: rgba(0, 0, 0, 0.05);
  border: none;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  z-index: 10;
  transition: all 0.25s ease;

  &:hover {
    background-color: rgba(0, 0, 0, 0.1);
    transform: scale(1.1) rotate(90deg); // 增加旋转的微交互
  }

  .el-icon {
    font-size: 22px;
    color: #333;
  }
}

// 弹窗内容区
.news-modal-content {
  padding: 48px;
  overflow-y: auto;
  height: 100%;

  // 美化滚动条
  &::-webkit-scrollbar {
    width: 8px;
  }
  &::-webkit-scrollbar-track {
    background: transparent;
  }
  &::-webkit-scrollbar-thumb {
    background-color: rgba(0, 0, 0, 0.2);
    border-radius: 4px;
    border: 2px solid transparent;
    background-clip: content-box;
  }
  &::-webkit-scrollbar-thumb:hover {
    background-color: rgba(0, 0, 0, 0.3);
  }
}

// 弹窗内容徽章
.news-modal-badge {
  display: inline-block;
  color: white;
  padding: 0.35rem 0.75rem;
  border-radius: 4px;
  font-size: 0.85rem;
  font-weight: bold;
  margin-bottom: 1.5rem;
}

// 弹窗内容主体 (通过 v-html 注入)
.news-modal-body {
  color: #333;

  :deep(h2) {
    font-size: 2rem;
    font-weight: 700;
    margin-top: 0;
    margin-bottom: 0.5rem;
    line-height: 1.3;
  }

  :deep(.news-date) {
    color: #666;
    font-size: 0.9rem;
    margin-bottom: 2.5rem;
  }

  /* [新增] 开始：为弹窗内的操作按钮添加样式 */
  :deep(.modal-action-button) {
    display: inline-block;
    background-color: #1976d2; /* 沿用现有主题色 */
    color: #fff;
    padding: 12px 28px;
    font-size: 1rem;
    font-weight: 500;
    text-decoration: none;
    border-radius: 8px;
    cursor: pointer;
    transition: all 0.3s ease;
    
    /* [新增] 设置按钮与下方主要内容的间距 */
    margin-bottom: 2.5rem;
  }

  :deep(.modal-action-button:hover) {
    background-color: #1565c0; /* 鼠标悬停时加深颜色 */
    transform: translateY(-2px);
    box-shadow: 0 4px 15px rgba(0, 0, 0, 0.1);
  }
  /* [新增] 结束 */

  :deep(.news-content) {
    font-size: 1.05rem;
    line-height: 1.8;

    h3 {
      font-size: 1.4rem;
      font-weight: 700;
      margin-top: 2rem;
      margin-bottom: 1rem;
      color: #1976d2;
    }

    p,
    ul {
      margin-bottom: 1.25rem;
    }

    ul {
      padding-left: 1.5rem;

      li {
        margin-bottom: 0.5rem;
      }
    }
  }
}

// 过渡效果 (用于 Teleport)
.fade-enter-active,
.fade-leave-active {
  transition: opacity 0.3s ease;
}
.fade-enter-from,
.fade-leave-to {
  opacity: 0;
}

/* --- 移动端响应式适配 --- */

/* --- END: 优化后的新闻详情模态框样式 --- */

/* =================================
   金融合作投资机构 Logo 墙样式 (更新版)
   ================================= */

.partners-section {
  width: 100%;
  padding: 60px 20px;
  background-color: #ffffff;
  margin-top: 40px;
  margin-bottom: 40px;
}

.partners-title-container {
  text-align: center;
  margin-bottom: 48px;
}

.partners-title {
  font-size: 32px;
  font-weight: 600;
  color: #1a202c;
  margin-bottom: 12px;
}

.partners-subtitle {
  font-size: 16px;
  color: #718096;
  max-width: 500px;
  margin: 0 auto;
}

.partners-grid {
  display: grid;
  grid-template-columns: repeat(5, 1fr);
  gap: 24px;
  max-width: 1280px;
  margin: 0 auto;
}

.partner-card {
  background-color: #ffffff;
  border: 1px solid #e2e8f0;
  border-radius: 12px;
  /* 【修改点 ①】 减小内边距，让logo有更多空间 */
  padding: 0;
  height: 120px;
  display: flex;
  overflow: hidden;
  justify-content: center;
  align-items: center;
  height: 120px;
  transition: transform 0.3s ease, box-shadow 0.3s ease, border-color 0.3s ease;
}

.partner-card:hover {
  transform: translateY(-8px);
  box-shadow: 0 10px 25px -5px rgba(0, 0, 0, 0.1), 0 8px 10px -6px rgba(0, 0, 0, 0.1);
  border-color: #cbd5e0;
}

.partner-logo {
  max-width: 100%;
  max-height: 100%;
  object-fit: cover; /* 保持 contain 以免logo变形 */
  /* 【修改点 ②】 移除了 filter: grayscale(100%) 和 opacity: 0.7 */
  /* 现在logo默认就是彩色的 */
}

/* 之前用于恢复彩色的hover效果现在不再需要，可以删除或留空 */
/* .partner-card:hover .partner-logo { } */

/* =================================
   响应式布局调整 (保持不变)
   ================================= */

@media (max-width: 1920px) {
  .partners-grid {
    grid-template-columns: repeat(5, 1fr);
  }

  .title-container h1 {
    font-size: 2.5rem; /* 减小字体大小 */
  }
}

@media (max-width: 992px) {
  .partners-grid {
    grid-template-columns: repeat(3, 1fr);
  }
  .partners-title {
    font-size: 28px;
  }
}

@media (max-width: 768px) {
  .partners-grid {
    grid-template-columns: repeat(2, 1fr);
  }

  .news-modal {
    width: 100%;
    max-height: 100%;
    height: 100%;
    border-radius: 0;
    border: none;
    box-shadow: none;
  }

  .news-modal-content {
    padding: 40px 24px;
  }

  .news-modal-close {
    top: 15px;
    right: 15px;
  }
}

@media (max-width: 390px) {
  .content-wrapper {
    padding: 5rem 1rem 1rem; // 值分别代表: 上、左右、下
    gap: 5rem;          /* 减小标题和按钮之间的间距 */
  }

  .language-switcher-container {
    /* 
     * 1. 调整与顶部的距离
     * 例如，从默认的 15px 减小到 10px，让它更贴近顶部。
     */
    top: 15px;

    /* 
     * 2. 调整与屏幕右侧边缘的距离
     * 例如，从默认的 100px 大幅减小到 15px，以适应窄屏幕。
     */
    right: 60px;

    /* 
     * 3. 调整与右侧管理员图标的距离
     * 例如，从默认的 16px 减小到 8px，让它们更紧凑。
     */
    gap: 8px;
  }

  .title-container .nowrap-title {
    /* 
     * 将 white-space 属性重置为 normal，这是默认值。
     * 'normal' 允许浏览器根据容器宽度自由换行。
     */
    white-space: normal;
  }

  .title-container h1 {
    font-size: 1.45rem; /* 将字体大小缩小到 1.5rem */
    line-height: 1.5;
  }

  .action-buttons {
    flex-direction: column; /* 将横向排列改为垂直排列 */
    gap: 1.2rem;            /* 调整按钮之间的垂直间距 */
    width: 100%;            /* 让容器占满宽度 */
  }

  .tooltip-wrapper {
    width: 100%; /* 让包裹容器也占100%的宽度 */
    display: flex; /* 使用flex让内部的按钮可以撑满它 */
    justify-content: center;
  }

  .solid-btn {
    width: 100%;             /* 让每个按钮都差不多宽，更整齐 */
    padding: 8px 14px;   /* 可以适当减小按钮的内边距 */
    font-size: 1rem;        /* 减小按钮文字大小 */
  }

  /* --- 新闻轮播区域 --- */
  .marquee-container {
    margin-top: 5rem;     /* 大幅减小与按钮的间距 */
    padding: 0 10px;      /* 减小左右内边距，让新闻卡片更大 */
  }

  .news-item {
    width: 280px;         /* 减小新闻卡片的宽度，以适应屏幕 */
    padding: 1rem;        /* 减小卡片内边距 */
  }

  .carousel-btn {
    display: none;
  }

  .info-item {
    /* 
     * 覆盖父元素 .info-column 的 white-space: nowrap;
     * 'normal' 是默认值，允许文本根据需要自由换行。
     */
    white-space: normal;
  }

  /* --- 底部信息栏 --- */
  .info-container {
    flex-direction: column; /* 将三列布局改为单列垂直布局 */
    gap: 2rem;              /* 调整组与组之间的间距 */
    align-items: center;    /* 让内容居中对齐 */
    text-align: center;     /* 文本居中 */
  }

  .info-title {
    /* 
     * 为小屏幕设置一个更合适的字体大小。
     * 例如，14px 或 0.9rem。
     */
    font-size: 20px;
  }

  /* 2. 单独为英文文本设置更小的字体 */
  .info-item .en-text {
    /* 
     * 设置一个适合小屏幕的字体大小。
     * 12px 或 0.75rem 是一个常用的值，您可以根据视觉效果微调。
     */
    font-size: 12px;
  }

  .info-column {
    gap: 1.5rem;          /* 减小组内的间距 */
  }

  
}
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

/* --- START: 语言切换器样式 --- */
/* .language-switcher-container {
  position: fixed;
  top: 15px;
  right: 100px;
  z-index: 100;
  display: flex;
  align-items: center;
  gap: 16px;
} */
/* --- END: 语言切换器样式 --- */

/* --- START: 分辨率适配 --- */
/* @media screen and (width: 1920px) {
  html {
    zoom: 0.8;
  }
} */
</style>