<script setup>
import { computed } from 'vue'
import { useI18n } from 'vue-i18n'
import { RouterView } from 'vue-router' // 移除 RouterLink 导入
import AuroraBackground from './components/AuroraBackground.vue'
// import LanguageSwitcher from './components/LanguageSwitcher.vue';
import { User } from '@element-plus/icons-vue'

const { t } = useI18n()
const { locale } = useI18n()
const adminTooltipText = computed(() => t('home.admin_tooltip'))

// 添加重定向函数
const handleAdminRedirect = () => {
  window.location.href = 'http://localhost:6002/login?redirect=/index&locale=' + locale.value
}
</script>

<template>
  <AuroraBackground :radialGradient="true">
    <div class="global-ui-container">
      <!-- 语言切换器 -->
      <!-- <LanguageSwitcher /> -->

      <!-- MODIFIED: Changed to button with click handler for redirect -->
      <button @click="handleAdminRedirect" class="admin-entry-btn" :data-tooltip="adminTooltipText">
        <el-icon><User /></el-icon>
      </button>
    </div>

    <router-view />
  </AuroraBackground>

  <!-- <div class="bottom">闽ICP备2023022185号 版权所有@颜值立方</div> -->
</template>

<style lang="scss">
/* 全局样式，确保只有一个滚动条 */
html,
body {
  margin: 0;
  padding: 0;
  height: 100%;
  overflow-x: hidden; /* 防止水平溢出 */
}

/* 移除html的强制滚动条，让它自然显示 */
html {
  overflow-y: auto;
}

/* 自定义滚动条样式，使其更美观 */
::-webkit-scrollbar {
  width: 10px; /* 滚动条宽度 */
}

::-webkit-scrollbar-track {
  background: rgba(0, 0, 0, 0.05); /* 滚动条轨道背景 */
  border-radius: 10px;
}

::-webkit-scrollbar-thumb {
  background: rgba(0, 0, 0, 0.2); /* 滚动条滑块颜色 */
  border-radius: 10px;
  transition: background 0.3s;
}

::-webkit-scrollbar-thumb:hover {
  background: rgba(0, 0, 0, 0.3); /* 悬停时的颜色 */
}

.global-ui-container {
  // position: fixed;
  // top: 24px;
  // right: 24px;
  // z-index: 100;
  // display: flex;
  // align-items: center;
  // gap: 16px;
  width: 100%; /* 让它占满父容器宽度 */
  display: flex;
  justify-content: flex-end; /* 让内部元素靠右对齐 */
  align-items: center;
  gap: 16px;
  padding: 0px 20px 0px 20px; /* 添加一些内边距 (上 右 下 左) */
  margin-bottom: 0; 
  // box-sizing: border-box; /* 确保 padding 不会增加总宽度 */
}

.admin-entry-btn {
  position: fixed; 
  display: flex;
  align-items: center;
  justify-content: center;
  width: 40px;
  height: 40px;
  margin-bottom: 350px; 

  
  background-color: rgba(0, 0, 0, 0.8);
  color: #fff;
  border-radius: 50%;
  text-decoration: none;

  transition: all 0.3s ease;
  // box-shadow: 0 4px 12px rgba(0,0,0,0.1);

  .el-icon {
    font-size: 20px;
  }

  &:hover {
    background-color: #000;
    transform: scale(1.1);
    box-shadow: 0 6px 16px rgba(0, 0, 0, 0.15);
  }
}

.admin-entry-btn[data-tooltip]::after {
  content: attr(data-tooltip);
  position: absolute;
  opacity: 0;
  pointer-events: none;
  transition: opacity 0.3s ease;

  top: calc(100% + 12px);
  right: 0; /* 保持右对齐 */

  width: auto;
  white-space: nowrap;
  padding: 8px 16px;
  font-size: 14px;
  color: #fff;
  text-align: center;
  z-index: 10;

  background: rgba(40, 40, 40, 0.35);
  border-radius: 8px;
  backdrop-filter: blur(8px) saturate(180%);
  -webkit-backdrop-filter: blur(8px) saturate(180%);
  border: 1px solid rgba(255, 255, 255, 0.18);
  box-shadow: 0 4px 32px 0 rgba(0, 0, 0, 0.15);
}

.admin-entry-btn[data-tooltip]:hover::after {
  opacity: 1;
}

.bottom {
  position: fixed;
  bottom: 20px;
  left: 0;
  right: 0;
  z-index: 10;
  width: 100%;
  font-size: 15px;
  color: #1d1d1f;
  text-shadow: 0 1px 2px rgba(255, 255, 255, 0.2);
  text-align: center;
  pointer-events: none;
}

@media (max-width: 1920px) {
  /* 调整整个顶部UI容器的间距 */
  .global-ui-container {
    /* 在1920px的屏幕上，可以设置一个舒适的顶部和右侧间距 */
    padding-top: 24px;
    padding-right: 20px; /* 让它离右边缘远一点，显得更大气 */

    // justify-content: center;
    
    /* 设置一个合适的图标间距 */
    gap: 20px; 
  }

  /* 设置管理员图标本身的尺寸 */
  .admin-entry-btn {
    position: fixed;
    /* 
     * 在这个分辨率下，可以设置一个标准桌面尺寸。
     * 44x44px 是一个常见的点击目标尺寸。
     */
    width: 44px;
    height: 44px;
    margin: 0;
    margin-bottom: 40px; 

    /* 联动调整内部图标的大小 */
    .el-icon {
      font-size: 22px; 
    }
  }
}

/* --- START: 390px 小屏幕适配 --- */
@media (max-width: 390px) {
  
  /* 调整整个顶部UI容器的位置和间距 */
  .global-ui-container {
    /* 保持 flex 布局和垂直居中 */
    display: flex;
    align-items: center;
    
    /* 移除 justify-content，我们将用 margin 来控制 */
    
    padding: 15px 10px 0 15px;
    gap: 10px;
  }

  /* 核心：调整管理员图标的样式 */
  .admin-entry-btn {
    width: 30px;
    height: 30px;
    margin-bottom: -20px; 

    /* ▼▼▼ 这是最关键的一行代码 ▼▼▼ */
    // margin-left: auto; /* 让它自动占据所有左侧的剩余空间 */

    /* 防止它被压缩 */
    flex-shrink: 0; 
    
    .el-icon {
      font-size: 18px;
    }
  }
}
/* --- END: 390px 小屏幕适配 --- */
</style>


