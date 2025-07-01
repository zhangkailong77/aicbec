<template>
  <Motion
    :initial="{ opacity: 0, y: 40, filter: 'blur(8px)' }"
    :animate="{ opacity: 1, y: 0, filter: 'blur(0px)' }"
    :transition="{
      delay: 0.3,
      duration: 0.8,
      ease: 'easeOut',
    }"
    class="content-wrapper"
  >
    <!-- 标题 -->
    <div class="title-container">
      <h1>2025 面向 RCEP“AI+跨境电商”</h1>
      <h1>创新应用大赛</h1>
    </div>

    <!-- 按钮 -->
    <div class="action-buttons">
      <button class="solid-btn" @click="handleRegister">竞赛报名</button>
      <button class="solid-btn" @click="handlePractice">竞赛练习</button>
      
      <!-- “开始赛程”按钮及其Tooltip容器 -->
      <div class="tooltip-wrapper">
        <button
          class="solid-btn"
          :disabled="!isInRacePeriod"
          :class="{ 'btn-disabled': !isInRacePeriod }"
          @click="handleStart"
          :data-tooltip="tooltipText"
        >开始赛程</button>
      </div>
      
      <button class="solid-btn" @click="handleJudgeLogin">评委入口</button>
    </div>

    <!-- 底部信息 -->
    <div class="info-container">
      <div class="info-column">
        <div>
          <p class="info-title">主办单位:</p>
          <p>
            广西壮族自治区商务厅<br>
            广西壮族自治区教育厅<br>
            广西壮族自治区科技厅<br>
            广西壮族自治区大数据发展局<br>
            中国国际电子商务中心<br>
            全国电子商务职业教育教学指导委员会
          </p>
        </div>
        <div class="mt-4">
          <p class="info-title">承办单位:</p>
          <p>广西国际商务职业技术学院</p>
        </div>
        <div class="mt-4">
          <p class="info-title">协办单位:</p>
          <p>
            国际仓储与物流联盟 (IFWL)<br>
            中国—东盟跨境主播孵化基地<br>
            全国电子商务数字教育发展联盟<br>
            全国跨境电商行业产教融合共同体<br>
            广西启迪创新跨境电子商务有限公司
          </p>
        </div>
      </div>
      <div class="info-column">
        <div>
          <p class="info-title">支持单位:</p>
          <p>
            阿里巴巴国际站<br>
            敦煌网<br>
            Shopee<br>
            TikTok
          </p>
        </div>
        <div class="mt-4">
          <p class="info-title">支持媒体:</p>
          <p>
            中央及广西壮族自治区主流媒体<br>
            网络媒体及商业媒体
          </p>
        </div>
      </div>
    </div>
  </Motion>
</template>

<script lang="ts" setup>
import { useRouter } from 'vue-router';
import { Motion } from "motion-v";
import { ref, computed } from 'vue';

const router = useRouter();

// 赛程时间段（请根据实际修改）
const startTime = new Date('2025-07-01T08:00:00');
const endTime = new Date('2025-07-10T18:00:00');
const now = ref(new Date());

// 是否在赛程时间段
const isInRacePeriod = computed(() => {
  return now.value >= startTime && now.value <= endTime;
});

// 动态生成Tooltip提示文本
const tooltipText = computed(() => {
  const startStr = startTime.toLocaleString('zh-CN', { month: 'long', day: 'numeric', hour: '2-digit', minute: '2-digit' });
  const endStr = endTime.toLocaleString('zh-CN', { month: 'long', day: 'numeric', hour: '2-digit', minute: '2-digit' });
  return `赛程未开始\n开放时间：${startStr} - ${endStr}`;
});


const handleRegister = () => { router.push('/register'); };

const handlePractice = () => {
  console.log('点击了 [竞赛练习] 按钮');
  window.alert('竞赛练习功能即将开放，敬请期待！');
};

const handleStart = () => {
  if (!isInRacePeriod.value) {
    window.alert('当前未在赛程时间内');
    return;
  }
  console.log('点击了 [开始赛程] 按钮');
};

const handleJudgeLogin = () => { console.log('点击了 [评委入口] 按钮'); };

// 定时更新时间，确保页面长时间打开时状态自动刷新
setInterval(() => {
  now.value = new Date();
}, 60 * 1000);
</script>

<style lang="scss" scoped>
.content-wrapper {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  width: 100%;
  max-width: 1200px;
  padding: 2rem;
  box-sizing: border-box;
  color: #1d1d1f;
  gap: 2.5rem;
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
}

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

/* Tooltip 相关的样式 */
.tooltip-wrapper {
  position: relative;
  display: inline-block;
}

.btn-disabled:hover::after {
  content: attr(data-tooltip);
  position: absolute;
  bottom: 110%;
  left: 50%;
  transform: translateX(-50%);
  width: 320px;

  background: rgba(40, 40, 40, 0.35);      // 半透明深色背景
  color: #fff;
  padding: 12px 18px;
  border-radius: 12px;
  font-size: 15px;
  white-space: pre-line;
  text-align: center;
  z-index: 10;

  /* 玻璃效果 */
  backdrop-filter: blur(8px) saturate(180%);
  -webkit-backdrop-filter: blur(8px) saturate(180%);
  border: 1px solid rgba(255,255,255,0.18);

  box-shadow: 0 4px 32px 0 rgba(0,0,0,0.15);

  opacity: 1;
  transition: opacity 0.3s ease;
  pointer-events: none;
}

.solid-btn::after {
  content: '';
  opacity: 0;
  /* 确保伪元素默认不占空间 */
  position: absolute; 
}


.info-container {
  display: flex;
  justify-content: center;
  width: 100%;
  max-width: 1100px;
  align-items: flex-start;
  font-size: 13px;
  letter-spacing: 1px;
  gap: 80px;
  line-height: 1.7;
  margin-top: 40px;
}

.info-column {
  flex: 1 1 0;
  min-width: 260px;             // 每列最小宽度
  max-width: 300px;             // 每列最大宽度
}

.info-title {
  font-weight: 600;
  margin-bottom: 4px;
}

.mt-4 {
  margin-top: 2rem;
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
</style>