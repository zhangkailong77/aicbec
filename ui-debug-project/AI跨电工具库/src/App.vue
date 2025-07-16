<template>
  <div class="app-container">
    <header class="app-header">
      <LanguageSwitcher class="language-switcher-container" />
    </header>

    <HeroSection />
    <ToolList :toolGroups="toolGroups" />
  </div>
</template>

<script setup>
import HeroSection from './components/HeroSection.vue'
import ToolList from './components/ToolList.vue'
import LanguageSwitcher from './components/LanguageSwitcher.vue'

// 导入包含多个工具组的数据
import { toolGroups } from './data/tools.js'
</script>

<style>
/* 引入全局样式 */
@import './assets/main.css';

/* 添加 App 容器样式 */
.app-container {
  max-width: 2000px;
  margin: 0 auto;
  padding: 0 20px;
}

/* 添加头部样式 */
.app-header {
  display: flex;
  justify-content: center;
  padding: 20px 0;
}

/* 语言切换器容器样式 */
/* .language-switcher-container {
  margin-left: auto;
} */
</style>
