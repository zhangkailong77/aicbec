<template>
  <img src="../assets/new_bg.png" alt="" class="bg-image" />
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

    <!-- 竞赛规则弹窗 -->
    <!-- <div class="rules-link-container">
      <a href="#" @click.prevent="showCompetitionRules" class="rules-link">
        {{ t('home.race_rules') }}
      </a>
    </div> -->
    <!-- 直接点击下载 -->
    <!-- START: 将原有的按钮容器替换为这个新版本 -->
    <div class="top-buttons-container">
      <el-dropdown 
        @command="handleDownloadManual" 
        trigger="click"
        popper-class="custom-dropdown-width"
      >
        <el-button class="outline-btn with-icon"> <!-- 给带图标的按钮也加个类，方便管理 -->
          {{ t('home.downloda_race_rules') }}
          <el-icon class="el-icon--right"><arrow-down /></el-icon>
        </el-button>

        <template #dropdown>
          <el-dropdown-menu>
            <el-dropdown-item command="zh">中文版</el-dropdown-item>
            <el-dropdown-item command="en">English Version</el-dropdown-item>
          </el-dropdown-menu>
        </template>
      </el-dropdown>

      <button class="outline-btn" @click="showContactInfo">
        {{ t('home.lianxifangshi') }}
      </button>
    </div>

    <!-- Container for transitioning content -->
    <div class="dynamic-content">
      <Transition name="fade-slide-down">
        <div v-if="!showLoginForm" class="initial-view">
          <div class="action-buttons">
            <!-- START: 修改后的竞赛报名按钮 -->
            <div class="register-button-wrapper">
              <button
                class="solid-btn"
                :class="{ 'register-active': isRegistrationActive }"
                @click="handleRegister"
              >
                {{ $t('home.btn_register') }}
              </button>
              <p v-if="isRegistrationActive" class="register-status-text">
                {{ t('home.ing') }}
              </p>
            </div>
            <!-- END: 修改结束 -->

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
          <!-- <div class="info-card-container">
            <a
              href="http://47.121.115.48:2027/"
              target="_blank"
              rel="noopener noreferrer"
              class="news-item news-item--static"
            >
              <div class="news-text">
                <p class="news-title">AI 跨电工具库</p>
                <p class="news-message">大赛所提供的AI 竞赛工具</p>
              </div>
            </a>

            <a
              href="http://47.121.115.48:2028/"
              target="_blank"
              rel="noopener noreferrer"
              class="news-item news-item--static"
            >
              <div class="news-text">
                <p class="news-title">东盟选品库</p>
                <p class="news-message">东盟选品库</p>
              </div>
            </a>

            <div class="news-item news-item--static" @click="openNewsDetail(logoLinkCards[2])">
              <div class="news-text">
                <p class="news-title">AI 跨电技能培训</p>
                <p class="news-message">AI 跨电技能培训</p>
              </div>
            </div>
          </div> -->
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

              <div v-else class="partner-card" @click="openNewsDetail(card)">
                <img :src="card.logo" :alt="card.name" class="partner-logo" />
              </div>
            </template>
          </div> -->
          <!-- END: 新增的三个 Logo 链接卡片 -->

          <!-- START: 修改后的代码 -->
          <div class="info-card-container">
            <!-- 
              关键改动 1:
              v-for 循环现在作用于一个包装用的 div 上 (card-item-wrapper)。
              这个 div 将同时包含图片卡片和下方的文字。
            -->
            <div v-for="card in logoLinkCards" :key="card.id" class="card-item-wrapper">
              <!-- 卡片本身 (链接或div)，结构保持不变 -->
              <a
                v-if="card.websiteUrl"
                :href="card.websiteUrl"
                class="partner-card"
                target="_blank"
                rel="noopener noreferrer"
              >
                <img :src="card.logo" :alt="card.name" class="partner-logo" />
              </a>
              <div v-else class="partner-card" @click="openNewsDetail(card)">
                <img :src="card.logo" :alt="card.name" class="partner-logo" />
              </div>

              <!-- 
                关键改动 2:
                文字现在位于卡片元素的外部，但在包装盒 (card-item-wrapper) 的内部。
              -->
              <p class="card-name">{{ card.name }}</p>
            </div>
          </div>
          <!-- END: 修改后的代码 -->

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

          <div class="news-list-section">
            <!-- 模块左侧标题 -->
            <div class="news-list-header">
              <div class="header-content">
                <div class="header-title">
                  <el-icon><Document /></el-icon>
                  <span>{{ t('home.news_notice') }}</span>
                </div>
                <p class="header-subtitle">
                  {{ t('home.news_tips') }}
                </p>
                <!-- <a href="#" class="header-more-link">查看全部 ></a> -->
              </div>
            </div>

            <!-- 模块右侧列表 -->
            <div class="news-list-content">
              <ul>
                <li v-for="item in newsList" :key="item.id">
                  <!-- START: 修改下面的 <a> 标签 -->
                  <a href="#" @click.prevent="openNewsDetail(item)">
                    <!-- END: 修改结束 -->
                    <span class="news-title-text">{{ item.region }}{{ item.title }}</span>
                    <span class="news-date">{{ item.date }}</span>
                  </a>
                </li>
              </ul>
            </div>
          </div>

          <!-- 金融合作投资机构 -->
          <div class="partners-section">
            <div class="partners-title-container">
              <!-- 将标题更新为金融合作投资机构 -->
              <h2 class="partners-title">
                {{ $t('home.Financial_Cooperation_Investment_Institution') }}
              </h2>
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

          <div class="info-container--single-column">
            <div class="info-group--centered">
              <h2 class="info-title--centered">{{ $t('info.host_title') }}</h2>
              <div class="info-item-list--centered">
                <div class="info-item">
                  <p class="zh-text">广西壮族自治区商务厅</p>
                  <p class="en-text">Department of Commerce of GuangxiZhuang Autonomous Region</p>
                </div>
                <div class="info-item">
                  <p class="zh-text">广西壮族自治区教育厅</p>
                  <p class="en-text">Department of Education of Guangxi Zhuang Autonomous Region</p>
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
                    The Big Data Development Bureau of Guangxi Zhuang Autonomous Region
                  </p>
                </div>
                <div class="info-item">
                  <p class="zh-text">南宁市人民政府</p>
                  <p class="en-text">Nanning Municipal People's Government</p>
                </div>
                <div class="info-item">
                  <p class="zh-text">崇左市人民政府</p>
                  <p class="en-text">Chongzuo Municipal People's Government</p>
                </div>
                <div class="info-item">
                  <p class="zh-text">中国国际电子商务中心</p>
                  <p class="en-text">CHINA INTERNATIONAL ELECTRONIC COMMERCE CENTER</p>
                </div>
                <div class="info-item">
                  <p class="zh-text">全国电子商务职业教育教学指导委员会</p>
                  <p class="en-text">
                    National E-Commerce Vocational Education Teaching Instruction Committee
                  </p>
                </div>
              </div>
            </div>

            <div class="info-group--centered">
              <h2 class="info-title--centered">{{ $t('info.organizer_title') }}</h2>
              <div class="info-item-list--centered">
                <div class="info-item">
                  <p class="zh-text">广西旅游发展集团</p>
                </div>
                <div class="info-item">
                  <p class="zh-text">广西国际商务职业技术学院</p>
                </div>
                <div class="info-item">
                  <p class="zh-text">颜值立方（厦门）产教融合科技集团有限责任公司</p>
                </div>
              </div>
            </div>

            <div class="info-group--centered">
              <h2 class="info-title--centered">{{ $t('info.co_organizer_title') }}</h2>
              <div class="info-item-list--centered">
                <div class="info-item">
                  <p class="zh-text">国际仓储与物流联盟 (IFWL)</p>
                </div>
                <div class="info-item">
                  <p class="zh-text">全球电商教育发展联盟</p>
                </div>
                <div class="info-item">
                  <p class="zh-text">中国—东盟跨境主播孵化基地</p>
                </div>
                <div class="info-item">
                  <p class="zh-text">全国电子商务数字教育发展联盟</p>
                </div>
                <div class="info-item">
                  <p class="zh-text">全国跨境电子商务产教融合共同体</p>
                </div>
                <div class="info-item">
                  <p class="zh-text">广西南一智能科技有限公司</p>
                </div>
                <div class="info-item">
                  <p class="zh-text">嘉驰英才（上海）信息科技有限公司</p>
                </div>
              </div>
            </div>

            <!-- <div class="info-group--centered">
              <h2 class="info-title--centered">{{ $t('info.support_unit_title') }}</h2>
              <div class="info-item-list--centered">
                <div class="info-item">
                  <p class="zh-text">阿里巴巴国际站</p>
                </div>
                <div class="info-item">
                  <p class="zh-text">京东云</p>
                </div>
                <div class="info-item">
                  <p class="zh-text">Shopee</p>
                </div>
              </div>
            </div> -->

            <!-- <div class="info-group--centered">
              <h2 class="info-title--centered">{{ $t('info.support_media_title') }}</h2>
              <div class="info-item-list--centered">
                <div class="info-item">
                  <p class="zh-text">中央及广西壮族自治区主流媒体</p>
                </div>
                <div class="info-item">
                  <p class="zh-text">网络媒体、商业媒体及其海外渠道等</p>
                </div>
              </div>
            </div> -->

            <div class="info-group--centered">
              <h2 class="info-title--centered">{{ t('home.Financial_Institution') }}</h2>
              <div class="info-item-list--centered">
                <div class="info-item">
                  <p class="zh-text">中金资本运营有限公司</p>
                </div>
                <div class="info-item">
                  <p class="zh-text">中信私募基金管理有限公司</p>
                </div>
                <div class="info-item">
                  <p class="zh-text">招商银行股份有限公司南宁分行</p>
                </div>
                <div class="info-item">
                  <p class="zh-text">广西宏桂汇智基金管理有限公司</p>
                </div>
                <div class="info-item">
                  <p class="zh-text">南宁朱槿资本运营集团有限责任公司</p>
                </div>
                <div class="info-item">
                  <p class="zh-text">深圳前海恒邦股权投资有限公司</p>
                </div>
                <div class="info-item">
                  <p class="zh-text">江苏百联挚高创业投资管理有限公司</p>
                </div>
                <div class="info-item">
                  <p class="zh-text">上海用友产业投资管理有限公司</p>
                </div>
                <div class="info-item">
                  <p class="zh-text">江苏爱骏创业投资管理有限公司</p>
                </div>
                <div class="info-item">
                  <p class="zh-text">厦门我想鼎煜股权投资管理有限公司</p>
                </div>
                <div class="info-item">
                  <p class="zh-text">新加坡庭步苏科技创新公司</p>
                </div>
                <div class="info-item">
                  <p class="zh-text">钧山私募股权基金</p>
                </div>
                <div class="info-item">
                  <p class="zh-text">共青城元生投资管理有限公司</p>
                </div>
                <div class="info-item">
                  <p class="zh-text">广西青蓝投资有限公司</p>
                </div>
              </div>
            </div>
          </div>

          <!-- START: 在这里添加新的页脚模块 -->
          <footer class="app-footer">
            <div class="footer-content">
              <!-- 页脚左侧：Logo 和信息 -->
              <div class="footer-left">
                <!-- <img :src="footerLogo" alt="Logo" class="footer-logo" /> -->
                <div class="footer-info">
                  <!-- <p class="copyright">版权所有：xxxxxxxxxxxxxxxxxxx</p> -->
                  <div class="legals">
                    <span>闽ICP备2025107495号-1</span>
                    <!-- <a href="#" class="police-badge">
                      <img :src="policeIcon" alt="京公网安备" />
                      <span>京公网安备xxxxxxxxxx号</span>
                    </a> -->
                    <span>院校赛道官方QQ群：1036717366</span>
                    <span>社会赛道官方QQ群：946010645</span>
                  </div>
                  <span>邮 箱：contact@aicbec.cn</span>
                </div>
              </div>

              <!-- 页脚右侧：二维码 -->
              <div class="footer-right">
                <div class="qr-code-item">
                  <img :src="qrCodeDachuang" alt="大创网官方微信平台" />
                  <p>社会赛道官方群</p>
                </div>
                <div class="qr-code-item">
                  <img :src="qrCodeCompetition" alt="大赛官方微信号" />
                  <p>院校赛道官方群</p>
                </div>
              </div>
            </div>
          </footer>
          <!-- END: 页脚模块结束 -->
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
  Document,
  ArrowDown as IEpArrowDown,
} from '@element-plus/icons-vue'
const { locale } = useI18n()
import LanguageSwitcher from '../components/LanguageSwitcher.vue'

// START: 在这里添加页脚所需的图片导入
// import footerLogo from '@/assets/报名网站二维码.png';
// import policeIcon from '@/assets/报名网站二维码.png';
import qrCodeDachuang from '@/assets/社会赛道二维码.png'
import qrCodeCompetition from '@/assets/院校赛道二维码.png'

import axios from 'axios'

const { t } = useI18n()
const isRegistrationActive = ref(true) // 或者根据您的竞赛日期逻辑来计算

const manualDownloads = {
  zh: {
    url: 'https://cbec2025.oss-cn-beijing.aliyuncs.com/2025面向东盟AI跨境电商创新应用大赛参赛手册_中文.pdf',
    filename: '2025面向东盟AI+跨境电商创新应用大赛参赛手册_中文.pdf'
  },
  en: {
    url: 'https://cbec2025.oss-cn-beijing.aliyuncs.com/2025_ASEAN_AI_CBEC_Innovation_Competition_Manual_English.pdf',
    filename: '2025_ASEAN_AI_CBEC_Innovation_Competition_Manual_English.pdf' // 给英文版一个合适的英文文件名
  }
};

// 下拉菜单命令的处理器
const handleDownloadManual = (command: 'zh' | 'en') => {
  const downloadInfo = manualDownloads[command];
  if (!downloadInfo) return;

  // 使用程序化方式触发下载，这是最可靠的方法
  const link = document.createElement('a');
  link.href = downloadInfo.url;
  link.setAttribute('download', downloadInfo.filename);
  document.body.appendChild(link);
  link.click();
  document.body.removeChild(link);
};

// 创建包含所有金融机构信息的数组
const investorPartners = ref([
  {
    id: 1,
    name: '中金资本',
    logo: 'https://cbec2025.oss-cn-beijing.aliyuncs.com/中金资本.png',
    websiteUrl: 'https://www.cicc.com/',
  },
  {
    id: 2,
    name: '中信私募基金',
    logo: 'https://cbec2025.oss-cn-beijing.aliyuncs.com/中中信私募基金.png',
    websiteUrl: 'https://www.cs.ecitic.com/newsite/',
  },
  {
    id: 3,
    name: '招商银行',
    logo: 'https://cbec2025.oss-cn-beijing.aliyuncs.com/招商银行.png',
    websiteUrl: 'https://branch.cmbchina.com/0771.htm',
  },
  {
    id: 4,
    name: '宏桂汇智基金',
    logo: 'https://cbec2025.oss-cn-beijing.aliyuncs.com/宏桂汇智基金.png',
  },
  {
    id: 5,
    name: '南宁金投朱槿资本',
    logo: 'https://cbec2025.oss-cn-beijing.aliyuncs.com/南宁金投朱槿资本.png',
  },
  {
    id: 6,
    name: '恒邦资本',
    logo: 'https://cbec2025.oss-cn-beijing.aliyuncs.com/恒邦资本.png',
    websiteUrl: 'https://evscap.com/',
  },
  {
    id: 7,
    name: '百联挚高',
    logo: 'https://cbec2025.oss-cn-beijing.aliyuncs.com/百联挚高.png',
    websiteUrl: 'https://www.confitopcapital.cn/',
  },
  {
    id: 8,
    name: '用友产投',
    logo: 'https://cbec2025.oss-cn-beijing.aliyuncs.com/用友产投.png',
    websiteUrl: 'https://www.yonyou.com/',
  },
  { id: 9, name: '爱骏资本', logo: 'https://cbec2025.oss-cn-beijing.aliyuncs.com/爱骏资本.png' },
  {
    id: 10,
    name: '厦门鼎煜基金',
    logo: 'https://cbec2025.oss-cn-beijing.aliyuncs.com/厦门鼎煜基金.png',
  },
  {
    id: 11,
    name: '新加坡庭步苏科技创新投资',
    logo: 'https://cbec2025.oss-cn-beijing.aliyuncs.com/新加坡庭步苏科技创新投资.png',
    websiteUrl: 'https://www.tembusutech.com.sg/zh',
  },
  {
    id: 12,
    name: '钧山私募股权基金',
    logo: 'https://cbec2025.oss-cn-beijing.aliyuncs.com/钧山私募股权基金.png',
    websiteUrl: 'http://www.peakvest.cn/',
  },
  {
    id: 13,
    name: '共青城元生',
    logo: 'https://cbec2025.oss-cn-beijing.aliyuncs.com/共青城元生.png',
  },
  {
    id: 14,
    name: '青蓝投资',
    logo: 'https://cbec2025.oss-cn-beijing.aliyuncs.com/青蓝投资.png',
  },
])

// --- START: 新增的三个 Logo 链接卡片数据 (混合版) ---
const logoLinkCards = computed(() => [
  // 卡片 1: 点击跳转链接
  {
    id: 'tool-library',
    name: t('home.AI_Toolkit'),
    logo: 'https://cbec2025.oss-cn-beijing.aliyuncs.com/AI竞赛工具库.png',
    websiteUrl: 'https://aicbec.cn:2027/',
  },
  // 卡片 2: 点击跳转链接
  {
    id: 'expert-list',
    name: t('home.DONGMENG_PRODUCT'),
    logo: 'https://cbec2025.oss-cn-beijing.aliyuncs.com/东盟选品库.png',
    websiteUrl: 'https://aicbec.cn:2028/',
  },
  // 卡片 3: 点击打开弹窗
  {
    id: 'partner-info',
    name: t('home.AI_SKILL_TRAINING'),
    logo: 'https://cbec2025.oss-cn-beijing.aliyuncs.com/AI技能培训.png',
    // --- 下面是弹窗所需的内容 ---
    // badgeText: '合作',
    // badgeColor: '#4caf50', // 绿色
    title: '"AI+跨境电商"创新应用大赛培训方案',
    fullContent: `
    <h2>"AI+跨境电商"创新应用大赛培训方案</h2>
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
      <p>深圳市跨境电子商务协会教育研究院院长，中国国际电子商务中心特聘专家，商务部"丝路电商"能力建设云上大讲堂授课专家，阿里巴巴集团官方讲师，浙江大学国际商务硕士生课程主讲人，泰国清迈大学客座教授，中国国际大学生创新大赛产业命题赛道等多项全国性赛事命题兼评审专家，阿里巴巴集团等企业培训课程资源设计与开发负责人。主编跨境电子商务畅销书6部，其中《跨境电子商务英语》（第2版）入选首批"十四五"职业教育国家级规划教材。近年来，专注于人工智能与教育技术融合的研究与实践，擅长借助AI工具开发各类教学资源，承担"职教出海"国际化鲁班工坊教学资源开发项目、跨境电商客户服务多语言智慧客服系统等项目开发工作。</p>
      <strong>莫川川</strong>
      <p>广州番禺职业技术学院副教授，中国国际电子商务中心-国家专业技术人员继续教育基地特聘专家。理论和实操经验丰富，授课精彩引人入胜。通过商务部"丝路电商"云上大讲堂课程为38个国家9000名商务人士培训电商。培养超过5000名熟悉跨境电商运营与实践操作本科及中高职教师。多次参与各级地方政府组织举办的跨境电商专题分享，解决跨境电商企业面临问题。编写中国连锁经营协会CCFA组织直播指南。获得广东省教学成果奖二等奖和广东省职业院校教学能力比赛一等奖。主编十四五规划教材《跨境电商基础与实务》销量超过10万册。</p>
      <strong>冯冠</strong>
      <p>优合集团优顶特研究院副院长，检验检疫与食品安全领域专家，商务部"丝路电商"云上大讲堂特邀授课专家，中国出入境检验检疫协会进出口食品标准化技术委员会专家，美国食品安全预防性控制联盟（FSPCA）人类食品预防性控制法规官方培训讲师，亚洲开发银行跨境贸易领域注册专家，亚洲食品工业协会（新加坡）高级顾问。曾在原检验检疫系统和海关工作16年，先后赴蒙古、智利、丹麦、墨西哥等国家开展食品安全监管体系评估，担任美国、欧盟、日本、韩国等官方动物源性食品监管审核迎检专家。先后参与《食品安全法实施条例》《进出口食品安全管理办法》等法律法规制修订工作，已出版《美国<FDA食品安全现代化法>及配套法规汇编》《丹麦鸡蛋生产业务准则》《非传统食品安全及应对策略》《撬动食品安全管理—ISO 22000：2018运用指南》等食品专业著作，参与制定网购保税模式跨境电子商务进口食品安全官方监管有关制度并形成诸多研究成果。</p>
      <strong>黄燕</strong>
      <p>博学行易(杭州)教育科技有限公司CEO，中国国际电子商务中心特聘专家，上海交通大学、扬州大学、中山大学特聘电商讲师，小红书"种草训练营"官方讲师，阿里数字乡村电商学院认证讲师，美团"乡村振兴电商带头人培训计划"特聘讲师，快手乡村振兴新媒体职业技能培训特聘讲师。2023年开始深入研究"AI+BI助力数智化运营与转型"相关内容，重点深耕AI在全域领域的应用，品牌搭建与电商赋能。现已利用AIGA工具、Deep sick、BI系统等落地用户搭建、选品、供应链优化等动作，实现精准营销与全面提效。在抖音、小红书、今日头条、微博等渠道，目前旗下IP全网累计粉丝数超过1亿，累计视频总播放量超过80亿，覆盖美食，旅游，时尚，美妆，生活等多个垂直领域；孵化千万级别百万级别主播数十个，十万粉丝网红260余个。策划落地包括爱敬、晨光、海天、老凤祥等20余家TOP品牌的内容种草和爆款打造。服务品牌包括伊利、蒙牛、斯凯奇、可口可乐、皮尔法伯、银泰百货、金刚传媒等。擅长领域为内容全域策划；AI+BI数智化转型；直播、短视频智能营销；品牌生活服务电商运营；AI爆款内容生产；达人实训孵化等。</p>
      <strong>龙登科</strong>
      <p>欧达家居(ODA HOME)深圳副总经理，深圳市跨境电子商务协会教育研究院副院长，深圳职业技术大学跨境电子商务专业特聘导师，获颁PMP美国项目管理专业人员资格证书。2010年涉足跨境电商行业，2012年敦煌网安防行业TOP5，2015年Wish单店月最高80万美元，2017年亚马逊团队单月最高百万美元，2023年Tiktok全店实现千万美元销售额。熟悉跨境电商平台亚马逊、美客多、Lazada、Wish等主流平台运营，深入洞察南美、北非、东南亚等细分市场。先后负责企业人力、运营、培训等板块，业务团队分布武汉、深圳、郑州等地。近年来布局中山灯具供应链，2024年企业全年销售额超2亿元人民币。</p>
      <strong>吕鹏</strong>
      <p>广东省跨境电子商务协会副秘书长，8年跨境电商行业经验，AI跨境电商应用专家，国际劳工组织SIYB创业培训讲师，国家三级创业咨询师，香港尚凯斯科技有限公司跨境运营总监，广州大洋教育股份有限公司课程总监，中国国际电子商务中心特邀专家，广东省多家公司跨境电商公司产品开发顾问，灯饰行业大卖家，已连续多年受邀为广东省国培省培授课。在运用人工智能辅助商务数据分析跨境电商运营决策、课题申报、论文发表、教材写作方面有丰富的实战经验。曾操盘欧洲美国家居类目多个爆款年销售额6000万美金。</p>
      <strong>王冠辰</strong>
      <p>广州番禺职业技术学院跨境电商专业教师，具备7年讲授跨境电商专业课程经验，主要课程讲授方向为跨境电商B2C、B2B运营，跨境电商客户开发与维护，跨境电商全网营销、品牌出海、跨境电商短视频直播等。主要研究方向为品牌出海、跨境电商校企合作人才培养，并发表若干研究论文。曾为非洲留学生进行跨境电商平台运营的双语教学，为马来西亚亚视学员进行品牌营销培训。个人运营公众号、短视频与直播账号，用于人才心智培养与心理疗愈。常年负责全国跨境电子商务技能竞赛校赛组织、选拔，以及决赛的指导工作，指导队伍连续两年获得特等奖。第四届全国高校混合式教学设计创新大赛荣获设计之星奖等多项赛事荣誉。</p>
    </div>
  `,
  },
])
// --- END: 新增的三个 Logo 链接卡片数据 ---

const competitionRulesContent = ref({
  // badgeText: '规则',
  // badgeColor: '#909399',
  title: '2025面向东盟“AI+跨境电商”创新应用大赛竞赛规则',
  fullContent: `
    <h2>大赛竞赛规则详情</h2>
    <p class="news-date">最后更新：2025年7月1日</p>
    <a 
        href="https://cbec2025.oss-cn-beijing.aliyuncs.com/"AI+跨境电商"创新应用大赛规则附件.rar" 
        download=""AI+跨境电商"创新应用大赛规则附件.rar"
        class="modal-download-button"
      >
        <svg xmlns="http://www.w3.org/2000/svg" width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M21 15v4a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-4"></path><polyline points="7 10 12 15 17 10"></polyline><line x1="12" y1="15" x2="12" y2="3"></line></svg>
        <span>下载竞赛规则附件</span>
      </a>
    <div class="news-content">
      <h3>一、总则</h3>
      <p>为保障“2025面向东盟‘AI+跨境电商’创新应用大赛”的顺利进行，确保比赛的公平、公正、公开原则，特制定本规则。所有参赛者在报名时均需同意并承诺遵守本规则。</p>
      <h3>二、参赛资格</h3>
      <ul>
        <li>参赛对象为全球高校在校学生。</li>
        <li>参赛者可以个人或团队形式参与，每个团队人数不超过5人（含队长），每人只能参加一个团队。</li>
        <li>每个团队需指定1-2名指导老师。</li>
      </ul>
      <h3>三、作品要求</h3>
      <ul>
        <li>作品必须紧扣“AI+跨境电商”主题，具有创新性和实用性。</li>
        <li>作品内容必须符合相关法律法规，不得包含违法、不良信息。</li>
        <li>参赛作品必须为原创，不得抄袭、剽窃他人成果，一经发现将立即取消参赛资格。</li>
      </ul>
      <h3>四、赛程安排</h3>
      <p><b>报名阶段：</b>即日起 - 2025年X月X日</p>
      <p><b>初赛阶段：</b>2025年X月X日 - 2025年Y月Y日 (作品提交)</p>
      <p><b>决赛阶段：</b>2025年Z月Z日 (线上/线下答辩)</p>
      <h3>五、评审标准</h3>
      <p>评审将从以下几个维度进行：</p>
      <ol>
        <li><b>创新性 (30%)：</b>理念、模式或技术应用的独特性和前瞻性。</li>
        <li><b>商业价值 (30%)：</b>作品的市场潜力、盈利模式和应用前景。</li>
        <li><b>技术实现 (25%)：</b>AI技术的应用深度、技术架构的合理性。</li>
        <li><b>完成度 (15%)：</b>作品功能的完整性、用户体验和演示效果。</li>
      </ol>
      <h3>六、其他</h3>
      <p>大赛组委会保留对本规则的最终解释权。</p>
    </div>
  `,
})

// 2. 创建一个新方法来显示规则弹窗
const showCompetitionRules = () => {
  // 复用现有的 openNewsDetail 方法，传入规则内容
  openNewsDetail(competitionRulesContent.value)
}

const contactInfoContent = ref({
  title: '联系方式 / Contact Us',
  fullContent: `
    <div class="contact-modal-content">
      <!-- 联系人及电话 -->
      <div class="contact-group">
        <h3>(一) 联系人及电话 / Contacts & Phone</h3>
        <div class="contact-item">
          <p class="zh-text">苏老师 +86 18459195146 (院校赛道)</p>
          <p class="en-text">Teacher Su: +86 18459195146 (University/College Track)</p>
        </div>
        <div class="contact-item">
          <p class="zh-text">徐老师 +86 19942716396 (院校赛道)</p>
          <p class="en-text">Teacher Xu: +86 19942716396 (University/College Track)</p>
        </div>
        <div class="contact-item">
          <p class="zh-text">张老师 +86 13950194765 (社会赛道)</p>
          <p class="en-text">Teacher Zhang: +86 13950194765 (Public/Social Track)</p>
        </div>
        <div class="contact-item">
          <p class="zh-text">陆老师 +86 18950921187 (社会赛道)</p>
          <p class="en-text">Teacher Lu: +86 18950921187 (Public/Social Track)</p>
        </div>
      </div>

      <!-- 邮箱 -->
      <div class="contact-group">
        <h3>(二) 邮 箱 / E-mail</h3>
        <div class="contact-item">
          <p class="zh-text">contact@aicbec.cn</p>
        </div>
      </div>

      <!-- 官方QQ群 -->
      <div class="contact-group">
        <h3>(三) 官方 QQ 群 / Official QQ Group</h3>
        <div class="contact-item">
          <p class="zh-text">院校赛道官方 QQ 群：1036717366</p>
          <p class="en-text">University/College Track Official QQ Group: 1036717366</p>
        </div>
        <div class="contact-item">
          <p class="zh-text">社会赛道官方 QQ 群：946010645</p>
          <p class="en-text">Public/Social Track Official QQ Group: 946010645</p>
        </div>
      </div>
    </div>
  `,
})

// 2. 创建一个新方法来显示联系方式弹窗
const showContactInfo = () => {
  // 复用您项目中已有的 openNewsDetail 方法，传入新的内容对象
  openNewsDetail(contactInfoContent.value)
}

// END: 新增代码结束

// const newsList = ref([
//   {
//     id: 1,
//     date: '2025-07-19',
//     title: '敬请期待...',
//     fullContent: `
//       <h2>敬请期待</h2>
//     `,
//   },
// ])

// --- START: 请用此代码块替换您写死的 newsList ---

// 1. 将 newsList 初始化为空数组，等待网络请求填充
const newsList = ref([])

// 2. 添加一个加载状态，用于在数据返回前显示提示
const isLoadingNews = ref(true)

// 3. 创建一个异步函数，从您的 OSS 链接获取数据
const fetchNewsList = async () => {
  // ‼️ 请务必将这里的 URL 替换为您自己真实的 OSS 文件链接
  const newsUrl = 'https://cbec2025.oss-cn-beijing.aliyuncs.com/news.json'

  try {
    const response = await axios.get(newsUrl)

    // 检查返回的数据是否是我们期望的数组格式
    if (response.data && Array.isArray(response.data)) {
      newsList.value = response.data
    } else {
      // 如果格式不正确，进行错误处理
      console.error('从 OSS 获取的新闻数据格式不正确:', response.data)
      newsList.value = [{ id: -1, title: '新闻数据加载异常', date: '' }]
    }
  } catch (error) {
    // 如果网络请求失败 (例如 CORS 问题或链接错误)
    console.error('从 OSS 获取新闻列表失败:', error)
    newsList.value = [{ id: -1, title: '网络错误，请稍后重试', date: '' }]
  } finally {
    // 无论成功与否，都结束加载状态
    isLoadingNews.value = false
  }
}

// 4. 使用 onMounted 生命周期钩子，在组件加载后自动执行数据获取函数
onMounted(() => {
  fetchNewsList()
})

// --- END: 动态获取新闻的逻辑结束 ---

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

const startTime = new Date('2025-08-15T09:00:00')
const endTime = new Date('2025-08-15T17:00:00')
const now = ref(new Date())

const isInRacePeriod = computed(() => now.value >= startTime && now.value <= endTime)

const tooltipText = computed(() => {
  // 修改后的 formatDate 函数，使用 24 小时制
  const formatDate = (date) => {
    const year = date.getFullYear()
    // 使用 padStart(2, '0') 确保月份和日期是两位数 (例如 07, 09)
    const month = (date.getMonth() + 1).toString().padStart(2, '0')
    const day = date.getDate().toString().padStart(2, '0')

    // getHours() 本身就是 24 小时制 (0-23)，直接使用
    // 同时使用 padStart 确保小时也是两位数 (例如 09:05)
    const hours = date.getHours().toString().padStart(2, '0')
    const minutes = date.getMinutes().toString().padStart(2, '0')

    // 拼接成 "年-月-日 小时:分钟" 的 24 小时制格式
    return `${year}-${month}-${day} ${hours}:${minutes}`
  }

  const startStr = formatDate(startTime)
  const endStr = formatDate(endTime)

  return t('home.start_tooltip', { start: startStr, end: endStr })
})

const practiceTooltip = computed(() => t('home.practice_tooltip'))

const handleRegister = () => {
  router.push('/register')
}

// 跳转地址
const redirectUrl = 'https://aicbec.cn:2025/login?redirect=/index&locale='

const handlePractice = () => {
  // loginType.value = 'practice'
  // showLoginForm.value = true
  window.location.href = redirectUrl + locale.value
}

const handleStart = () => {
  if (!isInRacePeriod.value) {
    window.alert(t('home.not_in_race_period'))
    return
  }
  // loginType.value = 'start'
  // showLoginForm.value = true
  window.location.href = redirectUrl + locale.value
}

const handleJudgeLogin = () => {
  // loginType.value = 'judge'
  // showLoginForm.value = true
  window.location.href = redirectUrl + locale.value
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
    badgeText: '通知',
    badgeColor: '#1976d2',
    title: '赛道设置和参赛对象',
    message: '大赛设置院校赛道和社会赛道两个赛道...',
    fullContent: `
      <h2>大赛设置院校赛道和社会赛道两个赛道。</h2>
      <p class="news-date">发布日期：2025年7月19日</p>
      <div class="news-content">
        <h3>（一）院校赛道</h3>
        <p>1.参赛对象为中国或东盟成员国职业教育或高等教育的全日制在籍学生（包括中职、高职、本科、研究生等），在中国及东盟成员国高校交流学习的外籍学生也可参赛。</p>
        <p>2.以团队形式报名参赛，鼓励国内外院校跨国界、跨学科、跨学段联合组队参赛。每个团队应由3-5名成员组成，并指定1-2名指导教师。</p>
        <p>3.指导教师应为中国或东盟成员国高等院校的正式教职员工。指导教师主要负责提供必要的培训和指导，但不得直接参与任何竞赛环节。</p>
        <h3>（二）社会赛道</h3>
        <p>1.参赛成员须在中国或东盟成员国的企业、院校、机构、组织中合法从业，或以自由职业、创业、项目合作等形式在中国或者东盟成员国开展相关工作或业务活动。<p>
        <p>2.以企业、机构或团队形式报名参赛，鼓励跨国界、跨领域联合组队参赛。每个团队由2-5名成员组成。<p>
        <p>3.参赛个人及所在企业、机构、组织近三年内无重大违法违规记录；未被列入政府监管黑名单或失信被执行人名单。<p>
        <p>4.所提交项目须拥有清晰的知识产权归属，无权属纠纷。<p>
        <p>5.参赛项目聚焦于利用人工智能技术解决跨境电商领域的实际问题，不接受涉及国家安全、军民两用、违法数据采集、高风险AI模型训练、生物安全、环境破坏等可能引发争议或法律风险的内容。<p>
      </div>
    `,
  },
  {
    badgeText: '说明',
    badgeColor: '#4caf50',
    title: '选拔赛说明',
    message: '选拔赛采取线上比赛的形式，参赛团队需在当天通过赛事指定平台完成AI跨境视觉设计...',
    fullContent: `
      <h2>选拔赛说明</h2>
      <p class="news-date">发布日期：2025年7月19日</p>
      <div class="news-content">
        <h3>（一）院校赛道</h3>
        <p>选拔赛采取线上比赛的形式，参赛团队需在当天通过赛事指定平台完成AI跨境视觉设计、AI跨境短视频合成和跨境电商平台操作三个模块任务。</p>
        <p>（1）AI跨境视觉设计。参赛团队需在组委会提供的东盟商品库中，运用AI工具进行创作与优化，生成符合目标市场需求的商品宣传图片。</p>
        <p>（2）AI跨境短视频合成。从商品库中选择商品录制直播带货视频，并利用AI技术生成数字人完成东盟语言翻译、语音合成、口型同步及字幕添加等任务。</p>
        <p>（3）跨境电商平台操作。在赛事平台上，依据任务书及资料包，在亚马逊和Shopee的虚拟仿真环境中完成一系列操作任务。</p>
        <h3>（二）社会赛道</h3>
        <p>选拔赛采取线上比赛的形式，参赛团队围绕AI技术赋能跨境电商的方向，自主选择或设计一个具体应用场景，完成商业计划书并可开发具有核心AI功能的演示产品用于展示和测试。<p>
        <h3>（二）其他</h3>
        <p>各参赛团队须在选拔赛规定时间上传参赛承诺书，未提交组委会有权取消其参赛资格,参赛承诺书详见附件1《参赛承诺书》。<p>
        <p>选拔赛参赛要求详见附件2《选拔赛任务书》。<p>
      </div>
    `,
  },
  {
    badgeText: '说明',
    badgeColor: '#4caf50',
    title: '决赛说明',
    message: '大赛组委会已发布详细参赛指南，请各参赛队伍认真阅读，按要求准备参赛材料。',
    fullContent: `
      <h2>决赛说明</h2>
      <p class="news-date">发布日期：2025年7月19日</p>
      <div class="news-content">
        <h3 class="rules-section-title">院校赛道</h3>
        <p>决赛采取线下比赛的形式，参赛团队需完成电商实战和路演展示两个任务。</p>
        <ol>
            <li>
                <strong>电商实战（2025年8月29日）</strong><br>
                依托组委会提供的直播间和东盟商品库，参赛团队须于当日通过抖音平台完成直播带货任务。参赛团队应自备抖音账号，该账号须归属于团队成员之一（含指导老师），并符合平台对直播带货的相关要求。组委会将安排网红产业导师对进入决赛的团队进行直播带货指导与带教。评审团将根据直播期间的实际成交金额（GMV）作为主要评分依据。
            </li>
            <li>
                <strong>路演展示（2025年8月30日）</strong><br>
                参赛团队须围绕前期比赛过程中所应用的AI技术在跨境电商中的实际效果进行展示与讲解，评审团将从技术应用的深度和效果以及路演表现进行评分。每个参赛团队需在8分钟内完成所有内容的展示，并预留5分钟进行现场答辩。
            </li>
        </ol>

        <!-- 章节二：社会赛道 -->
        <h3 class="rules-section-title">社会赛道</h3>
        <p>决赛采取路演展示的形式，于<strong>2025年8月24日</strong>举行。参赛团队须在赛场现场规定时间内，采用PPT、视频、Demo等方式展示方案的技术亮点、应用场景、商业价值等核心内容，并现场解答评审团的提问。每个参赛团队需在8分钟内完成所有内容的展示，并预留5分钟进行现场答辩。</p>

        <!-- 章节三：其他 -->
        <h3 class="rules-section-title">其他</h3>
        <p>东盟国家参赛成员应尽早完成签证申请及相关入境准备工作，以确保顺利到场参赛。</p>
        <p>决赛地点为广西南宁，决赛具体安排见入围通知文件。</p>
      </div>
    `,
  },
  {
    badgeText: '通知',
    badgeColor: '#9c27b0',
    title: '争议处理办法',
    message: '参赛队对有失公正的评判、工作人员的违规行为等均可提出申诉。',
    fullContent: `
      <h2>争议处理办法</h2>
      <p class="news-date">发布日期：2025年7月19日</p>
      <div class="news-content">
        <h3>（一）申诉</h3>
        <ul>
            <li>1. 参赛队对有失公正的评判、工作人员的违规行为等均可提出申诉。</li>
            <li>2. 选拔赛申诉应在竞赛成绩公布后24小时内提出，决赛申诉应在竞赛成绩公布后1小时内提出，超过时效将不予受理。</li>
            <li>3. 申诉须以实名方式书面提出，并提供完整信息，包括团队全称、负责人姓名及有效联系方式，同时应附详尽说明材料，包括但不限于事实陈述、证据资料及相关佐证材料。事实依据不充分、仅凭主观臆断的申诉将不予受理。申诉报告须由申诉的参赛选手签名后将所有材料通过电子邮件发送至申诉专用邮箱：<b>dispute_resolution@aicbec.cn</b>，邮件标题请注明：“申诉+赛道名称+团队名称”。</li>
            <li>4. 组委会收到申诉报告后，应根据申诉事由组织团队进行审查并书面通知申诉方，告知申诉处理结果。</li>
            <li>5. 申诉人不得无故拒不接受处理结果，不允许采取过激行为刁难、攻击工作人员，否则视为放弃申诉。申诉人不满意处理结果的，可由参赛队伍以签名形式书面申请向仲裁评审工作组提出复议申请。</li>
            <li>6. 对于涉及知识产权归属、作品原创性、技术剽窃等侵权行为的争议，组委会有权要求涉事团队提供原始创作资料进行核查。一经查实存在违规行为，组委会将依据相关规定取消该团队参赛资格，并保留依法追究相关责任的权利。</li>
        </ul>

        <h3>（二）仲裁</h3>
        <ul>
            <li>1. 仲裁评审工作组负责受理大赛中出现的申诉复议并进行仲裁，以保证竞赛顺利进行和竞赛结果公平、公正。</li>
            <li>2. 对于符合受理条件的复议，仲裁评审工作组将正式立案并启动仲裁程序，并于5个工作日内组织专项评议，出具处理意见。必要时，可邀请第三方专业机构、法律人士或行业专家参与评议与评审，确保裁决的专业性与权威性。</li>
            <li>3. 仲裁评审工作组的裁决为最终裁决，不接受重复申诉或另行提起仲裁申请。参赛队不得因申诉或对仲裁处理意见不服而停止比赛或滋事，否则按弃权处理。</li>
        </ul>
      </div>
    `,
  },
  {
    badgeText: '公告',
    badgeColor: '#d32f2f',
    title: '晋级比例与奖项设置',
    message:
      '选拔赛前20名参赛团队晋级决赛，若出现晋级团队主动放弃决赛资格或因不可抗力无法参赛的情况...',
    fullContent: `
      <h2>晋级比例与奖项设置</h2>
      <p class="news-date">发布日期：2025年7月19日</p>
      <div class="news-content">
        <h3>一、晋级比例</h3>
        <p>选拔赛前20名参赛团队晋级决赛，若出现晋级团队主动放弃决赛资格或因不可抗力无法参赛的情况，组委会将依据选拔赛成绩依次递补后续排名团队，递补名额不超过实际空缺数量。</p >
        <p>在社会赛道中，每位导师可根据参赛团队的整体表现或某一方面的突出表现，单独推荐一支团队进入二次投票环节，得票最高的团队将获得直通决赛资格，且该资格不占用原定的20个晋级名额。如直通决赛的团队已位列选拔赛前20名，则不再进行递补。</p >
        <p>所有赛项的评分细则及相关说明详见附件3《竞赛评分规则》。</p >

        <h3>二、奖项设置</h3>

        <h4>（一）选拔赛奖</h4>
        <p>依据选拔赛总成绩按照10%、20%和30%的比例计算，分别决出一、二、三等奖，其余为优秀奖，颁发电子获奖证书。</p >

        <h4>（二）决赛奖</h4>
        <p>依据决赛总成绩降序排名，决出冠军、亚军、季军各1名，颁发获奖证书、奖杯及奖金。晋级决赛其他未获奖团队为优胜奖，颁发获奖证书、奖杯。</p >

        <h4>（三）特色奖</h4>
        <p>大赛设多项特色奖。特色奖评选结果不影响选拔赛奖和决赛奖的评定，可与其他奖项兼得。</p >
        <p><strong>院校赛道</strong>设置：</p >
        <ul>
            <li>最佳AI原创开发奖、最佳视觉设计奖、最佳媒体营销奖 各1名，颁发获奖证书、奖牌及奖金。</li>
        </ul>
        <p><strong>社会赛道</strong>设置：</p >
        <ul>
            <li>最佳AI技术创新奖、最具商业价值奖、广西最具潜力奖、东盟未来独角兽奖、丝路电商合作奖 各1名，颁发获奖证书、奖牌及奖金。</li>
        </ul>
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

:root {
  --button-width: 220px; /* 你可以根据需要调整这个宽度值 */
}

/* --- START: 为新闻弹窗内文章样式新增的代码 --- */

/* 我们从您弹窗的主体 .news-modal-body 开始，确保 :deep() 生效 */

.news-modal-body :deep(.news-article-container) {
  padding: 0 8px; /* 给文章左右留一点边距 */
  line-height: 1.8;
  color: #333;
}

.news-modal-body :deep(.news-article-title) {
  font-size: 24px;
  font-weight: 600;
  margin: 16px 0;
  line-height: 1.5;
  color: #222;
}

.news-modal-body :deep(.news-article-meta) {
  font-size: 13px;
  color: #888;
  border-bottom: 1px solid #f0f0f0;
  padding-bottom: 16px;
  margin-bottom: 24px;
}

.news-modal-body :deep(.news-article-meta span) {
  margin-right: 12px;
}

.news-modal-body :deep(.news-article-banner),
.news-modal-body :deep(.news-article-image) {
  display: block;
  max-width: 100%;
  margin: 24px auto; /* 让图片上下有间距并居中 */
  border-radius: 4px;
}

.news-modal-body :deep(.news-article-original-title-section) {
  background-color: #f7f7f7;
  border-left: 3px solid #1976d2;
  padding: 16px;
  margin-bottom: 24px;
}

.news-modal-body :deep(.original-title-label) {
  font-size: 14px;
  color: #555;
  margin: 0 0 8px 0;
}

.news-modal-body :deep(.original-title-link) {
  font-size: 16px;
  font-weight: 500;
  color: #1976d2;
  margin: 4px 0;
}

.news-modal-body :deep(.news-article-body) {
  font-size: 16px;
  text-indent: 2em; /* 首行缩进两个字符，符合中文阅读习惯 */
  margin-bottom: 24px;
}

.news-modal-body :deep(.news-image-figure) {
  margin: 24px auto; /* 保持和普通图片一样的垂直间距并居中 */
  padding: 0;
  max-width: 100%;
}

/* 为 <figcaption> (图片说明) 设置样式 */
.news-modal-body :deep(.news-image-caption) {
  margin-top: 8px; /* 与上方的图片拉开一点距离 */
  // text-align: center;
  font-size: 13px; /* 字体比正文小 */
  color: #888; /* 使用灰色文字，不抢眼 */
  line-height: 1.6; /* 设置合适的行高 */
}

/* --- END: 新增代码结束 --- */

.card-item-wrapper {
  display: flex;
  flex-direction: column; /* 垂直排列 */
  align-items: center; /* 水平居中 */
}

.card-name {
  margin-top: 1.25rem; /* 1.25rem = 20px, 文字与卡片的间距 */
  font-size: 1.125rem; /* 1.125rem = 18px */
  font-weight: 700;
  background: linear-gradient(45deg, #2032cf, #76469c, #6834c9);

  /* 2. 关键：将背景裁剪成文字的形状 */
  -webkit-background-clip: text;
  background-clip: text;

  /* 3. 关键：将文字颜色设为透明，以显示下方的渐变背景 */
  -webkit-text-fill-color: transparent;
  color: transparent;
  text-align: center;
}

.outline-btn {
  height: auto !important;
  display: inline-flex !important;
  align-items: center !important;
  justify-content: center !important;
  line-height: 1.5; /* 一个标准的行高 */
  
  /* 基础布局和尺寸 - 请确保这些值和你的 .solid-btn 一致！ */
  display: inline-block;
  padding: 12px 28px; /* 根据你的 solid-btn 调整 */
  border-radius: 50px; /* 根据你的 solid-btn 调整，使其形状一致 */
  font-size: 16px; /* 根据你的 solid-btn 调整 */
  font-weight: 500;
  text-align: center !important;
  text-decoration: none; /* 去除链接下划线 */
  cursor: pointer;
  transition: all 0.3s ease; /* 平滑的过渡效果 */

  /* 核心样式：白色背景、紫色边框、紫色文字 */
  background-color: #ffffff; /* 或者 transparent，如果背景不是纯白 */
  border: 2px solid #5a4fcf; /* 一个漂亮的紫色边框 */
  color: #5a4fcf; /* 紫色文字 */

  :deep(span) {
    line-height: 1.5; /* <-- 赋予一个标准的行高，防止继承错误的行高 */
  }
}

.outline-btn.with-icon {
  /* 假设图标宽度和间距大约是24px，为了让文字居中，
     我们将左边padding增加，右边padding减少同样的值 */
  padding-left: 24px; 
  padding-right: 0;
}

/* 
 * 鼠标悬浮时的交互效果
 * 当鼠标放上去时，它会变成和旁边按钮一样的实心紫色样式，交互体验统一
 */
.outline-btn:hover {
  background-color: #5a4fcf; /* 背景变为紫色 */
  color: #ffffff; /* 文字变为白色 */
  transform: translateY(-2px); /* 轻微上浮效果，和 solid-btn 保持一致 */
  box-shadow: 0 4px 15px rgba(90, 79, 207, 0.3); /* 添加阴影提升效果 */
}

/* ... 在 style 标签内添加 ... */

/* =================================
   页脚 (App Footer) 样式
   ================================= */
.app-footer {
  width: 2560px;
  background-color: #333; // 深灰色背景
  color: #a9a9a9; // 浅灰色文字
  padding: 2.5rem 0;
  font-size: 14px;
}

.footer-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
  max-width: 1500px; // 与您页面其他部分保持一致
  margin: 0 auto;
  padding: 0 2rem; // 左右留出边距
}

/* 页脚左侧 */
.footer-left {
  display: flex;
  align-items: center;
  gap: 1.5rem; // Logo 和信息的间距
}

.footer-logo {
  width: 70px;
  height: 70px;
  flex-shrink: 0;
}

.footer-info {
  display: flex;
  flex-direction: column;
  gap: 0.75rem; // 信息行之间的间距

  .footer-nav {
    display: flex;
    align-items: center;
    gap: 0.75rem;

    a {
      color: #e0e0e0;
      text-decoration: none;
      transition: color 0.3s;

      &:hover {
        color: #fff;
      }
    }

    span {
      color: #666; // 分隔符颜色
    }
  }

  .copyright {
    margin: 0;
  }

  .legals {
    display: flex;
    align-items: center;
    gap: 1rem;

    .police-badge {
      display: inline-flex;
      align-items: center;
      gap: 0.3rem;
      color: #a9a9a9;
      text-decoration: none;

      &:hover {
        color: #fff;
      }

      img {
        width: 16px;
        height: 16px;
      }
    }
  }
}

/* 页脚右侧 */
.footer-right {
  display: flex;
  align-items: center;
  gap: 2rem;
}

.qr-code-item {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 0.5rem;

  img {
    width: 100px;
    height: 100px;
    background-color: #fff; // 如果二维码是透明背景，则加个白色底
    padding: 4px;
    border-radius: 4px;
  }

  p {
    margin: 0;
    font-size: 12px;
  }
}

/* --- START: 2. 在这里添加单位内容布局 --- */
.info-container--single-column {
  width: 100%;
  max-width: 1600px; /* 可以根据需要调整最大宽度 */
  margin: 2rem auto; /* 上下边距和自动水平居中 */
  display: flex;
  flex-direction: column;
  gap: 2rem; /* 每个单位组之间的垂直间距 */
  justify-items: start;
}

.info-item {
  text-align: left; /* <-- 关键：覆盖父元素的居中对齐，让文本左对齐 */
}

.info-group--centered {
  text-align: center; /* 让组内的所有内容居中 */
}

.info-title--centered {
  font-size: 30px; /* 标题字体，参考“金融合作机构”的标题 */
  font-weight: 600;
  background: linear-gradient(45deg, #2032cf, #76469c, #6834c9);

  /* 2. 关键：将背景裁剪成文字的形状 */
  -webkit-background-clip: text;
  background-clip: text;

  /* 3. 关键：将文字颜色设为透明，以显示下方的渐变背景 */
  -webkit-text-fill-color: transparent;
  color: transparent;
  margin-bottom: 1.5rem; /* 标题和下方列表的间距 */
}

.info-item-list--centered {
  /* 1. 核心修改：使用 CSS Grid 布局 */
  display: grid;
  grid-template-columns: repeat(3, 1fr); /* 创建一个三列等宽的网格 */

  /* 2. 设置网格项目之间的间隙 */
  gap: 1rem 5rem; /* 垂直间距为 1rem, 水平间距为 2rem */

  /* 3. 继承父元素的字体和颜色设置，无需重复定义 */
  font-size: 16px;
  line-height: 1.8;
  color: #4a5568;
  justify-items: start;
}
/* --- END: 新增样式结束 --- */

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

/* 背景图片样式 */
.bg-image {
  width: 100%;
  height: 600px;
  display: block;
  margin-bottom: 20px;
  position: relative;
}

.title-container {
  text-align: center;
  margin-top: 20px; //主标题与顶部的间距

  h1 {
    margin: 0;
    font-size: 3.25rem;
    font-weight: 800;
    line-height: 1.3;
    letter-spacing: 2px;

    background: linear-gradient(45deg, #2032cf, #76469c, #6834c9);

    /* 2. 关键：将背景裁剪成文字的形状 */
    -webkit-background-clip: text;
    background-clip: text;

    /* 3. 关键：将文字颜色设为透明，以显示下方的渐变背景 */
    -webkit-text-fill-color: transparent;
    color: transparent;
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

/* 1. 顶部两个按钮的容器样式 */
.top-buttons-container {
  display: flex;
  justify-content: center;
  align-items: center;
  gap: 1.5rem; /* 两个按钮之间的间距 */
  margin-top: -1rem;
  // margin-bottom: 2rem;
}

.news-modal-body :deep(.contact-modal-content) {
  color: #333;
  text-align: left;
  margin: 0.5rem 0 1.2rem 0.5rem; /* 增加了底部间距，让每个条目更清晰 */
}

.news-modal-body :deep(.contact-item p) {
  margin: 0;
  line-height: 1.5;
}

.news-modal-body :deep(.contact-item .zh-text) {
  font-size: 1rem;
  font-weight: 500;
  color: #333; /* 主要颜色，深一些 */
}

/* 
 * 定义英文文本（次要文本）的样式，使其更小、更浅，
 * 形成视觉上的主次关系。
*/
.news-modal-body :deep(.contact-item .en-text) {
  font-size: 0.875rem; /* 字体比中文小一点 */
  color: #6c757d; /* 颜色更浅一些（灰色） */
  margin-top: 4px; /* 与上方的中文文本拉开一点点间距 */
}

.news-modal-body :deep(.contact-item a) {
  color: #1976d2;
  text-decoration: none;
}

.news-modal-body :deep(.contact-item a:hover) {
  text-decoration: underline;
}

.news-modal-body :deep(.contact-group) {
  margin-bottom: 1.5rem;
}

.news-modal-body :deep(.contact-group:last-child) {
  margin-bottom: 0;
}

.news-modal-body :deep(.contact-group h3) {
  font-size: 1.1rem;
  font-weight: 700;
  border-bottom: 1px solid #eee;
  padding-bottom: 0.5rem;
  margin-bottom: 1rem;
}

.news-modal-body :deep(.contact-item) {
  margin: 0.5rem 0 0.5rem 0.5rem;
  font-size: 1rem;
  line-height: 1.6;
}

.news-modal-body :deep(.contact-item a) {
  color: #1976d2;
  text-decoration: none;
}

.news-modal-body :deep(.contact-item a:hover) {
  text-decoration: underline;
}

/* START: 竞赛规则样式 */
.rules-link-container {
  /* 
    使用负 margin-top 来抵消父容器 .content-wrapper 的部分 gap，
    使链接更靠近主标题，视觉上更协调。
  */
  margin-top: -1rem;
  margin-bottom: 0rem; /* 在链接和下方按钮之间创建一些间距 */
  text-align: center;
}

.rules-link {
  color: #1976d2; /* 使用一个清晰可辨的链接颜色 */
  text-decoration: none;
  font-size: 1rem; /* 16px */
  font-weight: 500;
  padding: 8px 16px;
  border-radius: 8px;
  transition: all 0.3s ease;

  &:hover {
    color: #1565c0; /* 鼠标悬停时颜色加深 */
    background-color: rgba(25, 118, 210, 0.05); /* 添加一个非常淡的背景色 */
    text-decoration: underline;
  }
}
/* END: 竞赛规则样式 */

/* START: 竞赛规则里的下载按钮 */
:deep(.modal-download-button) {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  gap: 0.5rem; /* 8px, 图标和文字的间距 */
  margin-top: 0rem; /* 与上方内容的间距 */
  padding: 12px 28px;
  background-color: #1976d2; /* 使用主题蓝色 */
  color: #fff;
  font-size: 1rem;
  font-weight: 500;
  text-decoration: none;
  border: none;
  border-radius: 8px;
  cursor: pointer;
  transition: all 0.3s ease;
}

:deep(.modal-download-button:hover) {
  background-color: #1565c0; /* 鼠标悬浮时颜色加深 */
  transform: translateY(-2px);
  box-shadow: 0 4px 15px rgba(0, 0, 0, 0.15);
}

:deep(.modal-download-button svg) {
  /* 确保 SVG 图标颜色正确 */
  stroke: #fff;
}
/* END: 添加新代码结束 */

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
  width: 300px; /* 设置卡片宽度 */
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
/* 为报名按钮添加的样式 */
.register-button-wrapper {
  position: relative;
  padding: 0 35px; /* 上下为0, 左右各35px。请根据需要调整此值。 */
  /* 增加一些底部外边距，为下方的“正在进行中”文字预留空间 */
  // margin-bottom: 25px;
}

.action-buttons {
  display: flex;
  // gap: 40px;
  align-items: center;
}

.action-buttons > * + * {
  margin-left: 25px; /* 您可以微调这个值，以达到您想要的普通间距 */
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
  font-weight: 550;

  background: linear-gradient(135deg, #4d5dec 0%, #6f42c1 100%);
  box-shadow: 0 4px 6px rgba(50, 50, 93, 0.11), 0 1px 3px rgba(0, 0, 0, 0.08);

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

/* 报名活动期间，按钮变大的样式 */
.solid-btn.register-active {
  /* 通过 transform 放大按钮，视觉效果更平滑 */
  transform: scale(1.15);
  transition: transform 0.3s ease;
}

.register-button-wrapper .solid-btn {
  background: linear-gradient(135deg, #c90858 0%, #a22bd1 100%);
}

.solid-btn.register-active {
  /* 保持放大效果 */
  transform: scale(1.3);

  /* 
    应用我们刚刚创建的 'glow' 动画:
    - 2.5s: 动画完整循环一次需要2.5秒
    - ease-in-out: 动画速度曲线，两头慢中间快，效果更自然
    - infinite: 无限循环播放
  */
  animation: glow 2.5s ease-in-out infinite;

  /* 
    因为动画会持续改变 box-shadow，
    所以这里的 transition 不再是必需的了。
  */
}

/* START: 为按钮添加的呼吸光晕动画 */
@keyframes glow {
  0% {
    /* 动画开始时，光晕比较收敛 */
    /* 将颜色替换为 rgba(201, 8, 88, ...) 和 rgba(162, 43, 209, ...) */
    box-shadow: 0 0 8px rgba(201, 8, 88, 0.5), 0 0 12px rgba(162, 43, 209, 0.4);
  }
  50% {
    /* 动画进行到一半时，光晕扩散到最大 */
    box-shadow: 0 0 20px rgba(201, 8, 88, 0.8), 0 0 30px rgba(162, 43, 209, 0.6);
  }
  100% {
    /* 动画结束时，光晕恢复到初始状态 */
    box-shadow: 0 0 8px rgba(201, 8, 88, 0.5), 0 0 12px rgba(162, 43, 209, 0.4);
  }
}
/* END: 光晕动画结束 */

/* “正在进行中”文字的样式 */
.register-status-text {
  position: absolute;
  bottom: -35px; /* 将文字定位到按钮的下方 */
  left: 50%;
  transform: translateX(-50%); /* 水平居中 */
  margin: 0;
  padding: 0;
  font-size: 15px;
  font-weight: 600;
  background: linear-gradient(135deg, #d41ea7 0%, #6f42c1 100%);

  /* 2. 将背景的渲染区域裁剪成文字的形状 */
  -webkit-background-clip: text; /* 兼容 WebKit 内核的浏览器 (如 Chrome, Safari) */
  background-clip: text;

  /* 3. 将文字颜色设置为透明，这样背景的渐变色才能透过文字显示出来 */
  color: transparent;
  white-space: nowrap; /* 防止文字换行 */
  animation: fadeIn 0.5s ease; /* 添加一个简单的淡入动画 */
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

.info-item .zh-text {
  font-size: 16px;
  font-family: 'Microsoft YaHei', 'PingFang SC', Arial, sans-serif;
  // white-space: nowrap;
}

.info-item .en-text {
  font-size: 12px;
  font-family: 'Arial', 'Helvetica Neue', Helvetica, sans-serif;
  // white-space: nowrap;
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
  font-weight: 800;
  background: linear-gradient(45deg, #2032cf, #76469c, #6834c9);

  /* 2. 关键：将背景裁剪成文字的形状 */
  -webkit-background-clip: text;
  background-clip: text;

  /* 3. 关键：将文字颜色设为透明，以显示下方的渐变背景 */
  -webkit-text-fill-color: transparent;
  color: transparent;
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

.language-switcher-container {
  margin-top: 15px;
}

/* ... 在 style 标签内添加 ... */

/* =================================
   新闻通知列表模块样式
   ================================= */
.news-list-section {
  display: flex;
  width: 100%;
  max-width: 1500px;
  margin: 4rem auto; // 与其他模块的间距
  background-color: #f9fafb; // 使用一个非常淡的背景色
  border-radius: 20px;
  border: 1px solid #e5e7eb;
  overflow: hidden;
  box-shadow: 0 8px 25px rgba(0, 0, 0, 0.05);
  min-height: 380px; // 固定最小高度
}

/* 模块左侧标题区 */
.news-list-header {
  flex: 0 0 30%; // 固定宽度占比 30%
  background: linear-gradient(135deg, #6a11cb 20%, #2575fc 80%);
  color: #fff;
  padding: 3rem;
  display: flex;
  flex-direction: column;
  justify-content: center;
}

.news-list-header .header-content {
  .header-title {
    display: flex;
    align-items: center;
    gap: 0.75rem;
    font-size: 2rem; // 32px
    font-weight: 700;
  }
  .header-title .el-icon {
    font-size: 2.2rem;
  }
  .header-subtitle {
    font-size: 1rem; // 16px
    margin-top: 1rem;
    line-height: 1.6;
    color: rgba(255, 255, 255, 0.8);
    white-space: nowrap;
    overflow: hidden;
    text-overflow: ellipsis;
  }
  .header-more-link {
    display: inline-block;
    margin-top: 2rem;
    color: #fff;
    text-decoration: none;
    font-weight: 500;
    padding: 0.5rem 0;
    position: relative;
    transition: all 0.3s;

    &::after {
      content: '';
      position: absolute;
      bottom: 0;
      left: 0;
      width: 50%;
      height: 2px;
      background-color: #fff;
      transition: width 0.3s ease;
    }

    &:hover::after {
      width: 100%;
    }
  }
}

/* 模块右侧列表区 */
.news-list-content {
  flex: 1; // 占据剩余空间
  padding: 2rem;
  max-height: 380px; // 与容器最小高度一致
  overflow-y: auto; // 内容超出时显示滚动条

  // 美化滚动条
  &::-webkit-scrollbar {
    width: 6px;
  }
  &::-webkit-scrollbar-track {
    background: transparent;
  }
  &::-webkit-scrollbar-thumb {
    background-color: #d1d5db;
    border-radius: 3px;
  }
  &::-webkit-scrollbar-thumb:hover {
    background-color: #9ca3af;
  }

  ul {
    list-style: none;
    padding: 0;
    margin: 0;
  }

  li a {
    display: flex;
    justify-content: space-between;
    align-items: center;
    padding: 1rem 0.5rem;
    color: #374151;
    text-decoration: none;
    border-bottom: 1px solid #e5e7eb;
    transition: background-color 0.2s ease;

    &:hover {
      background-color: #f3f4f6;
      color: #111827;
    }
  }

  li:last-child a {
    border-bottom: none; // 最后一个列表项无下边框
  }

  .news-title-text {
    flex: 1;
    white-space: nowrap;
    overflow: hidden;
    text-overflow: ellipsis; // 标题过长时显示省略号
    padding-right: 1.5rem;
  }

  .news-date {
    flex-shrink: 0; // 防止日期被压缩
    color: #6b7280;
    font-family: monospace; // 让日期数字等宽，更整齐
  }
}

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
    gap: 5rem; /* 减小标题和按钮之间的间距 */
  }

  /* 1. 让包裹大按钮的容器也占满宽度 */
  .register-button-wrapper {
    width: 100%;
    /* 
     * 为下方的 "正在进行中" 文字创造额外的空间，
     * 防止它与下面的按钮重叠。
     * 您可以调整这个值，确保它看起来舒适。
     */
    margin-bottom: 1.5rem;
  }

  .action-buttons > * + * {
    margin-left: 0; /* 关键: 将桌面端的水平外边距重置为0 */
    margin-top: 1.2rem; /* 恢复之前用 gap 实现的垂直间距 */
  }

  /* 
    2. 重置“竞赛报名”按钮包裹容器的水平内边距
  */
  .register-button-wrapper {
    padding-left: 0; /* 关键: 重置左内边距 */
    padding-right: 0; /* 关键: 重置右内边距 */
  }

  /* 2. 在小屏幕上，不再通过 transform 放大按钮，只保留光晕 */
  .solid-btn.register-active {
    /* 
     * 关键一步：重置 transform 属性。
     * 因为按钮已经是 width: 100%，再放大就会导致布局错乱。
     * 'none' 会移除所有变换效果（如此处的 scale）。
     */
    transform: none;
  }

  /* 3. 同样，在悬停时也移除缩放效果 */
  .solid-btn.register-active:hover {
    transform: none;
    /* 
       * 我们可以保留一个更强的光晕作为悬停反馈，
       * 这在移动设备上虽然不常用，但在桌面浏览器缩窄到此尺寸时依然有效。
      */
    box-shadow: 0 0 25px rgba(77, 93, 236, 0.9), 0 0 40px rgba(111, 66, 193, 0.7);
  }

  .language-switcher-container {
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
    gap: 1.2rem; /* 调整按钮之间的垂直间距 */
    width: 100%; /* 让容器占满宽度 */
  }

  .tooltip-wrapper {
    width: 100%; /* 让包裹容器也占100%的宽度 */
    display: flex; /* 使用flex让内部的按钮可以撑满它 */
    justify-content: center;
  }

  .solid-btn {
    width: 100%; /* 让每个按钮都差不多宽，更整齐 */
    padding: 8px 14px; /* 可以适当减小按钮的内边距 */
    font-size: 1rem; /* 减小按钮文字大小 */
  }

  /* --- 新闻轮播区域 --- */
  .marquee-container {
    margin-top: 5rem; /* 大幅减小与按钮的间距 */
    padding: 0 10px; /* 减小左右内边距，让新闻卡片更大 */
  }

  .news-item {
    width: 280px; /* 减小新闻卡片的宽度，以适应屏幕 */
    padding: 1rem; /* 减小卡片内边距 */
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
    gap: 2rem; /* 调整组与组之间的间距 */
    align-items: center; /* 让内容居中对齐 */
    text-align: center; /* 文本居中 */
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
    gap: 1.5rem; /* 减小组内的间距 */
  }

  /* --- START: 顶部下载/联系按钮的适配 --- */

  .top-buttons-container {
    /* 1. 将主轴方向从默认的横向 (row) 改为纵向 (column) */
    flex-direction: column;

    /* 2. 调整垂直布局下的按钮间距，可以比横向时小一些 */
    gap: 1rem;

    /* 3. 让容器占满可用宽度，以便内部按钮可以撑开 */
    width: 100%;

    /* 4. 给左右两边留出一些边距，避免按钮紧贴屏幕边缘 */
    padding: 0 1rem;
  }

  /* 如果按钮本身没有占满宽度，可以额外添加以下规则 */
  /* 通常 outline-btn 样式可能需要调整 */
  .top-buttons-container .outline-btn {
    width: 100%; /* 让按钮宽度撑满其父容器 */
  }

  /* --- END: 适配结束 --- */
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