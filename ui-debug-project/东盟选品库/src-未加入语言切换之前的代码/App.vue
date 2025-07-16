<template>
  <!-- 如果您保留了 Header，它会在这里 -->
  <!-- <TheHeader /> -->

  <main>
    <!-- HeroSection 在页面顶部只显示一次 -->
    <HeroSection />

    <!-- 
      使用 v-for 循环 toolGroups 数组。
      数组中的每个 group 对象都会生成一个 ToolList 组件。
      这里的 :title="group.title" 直接传递的是一个字符串。
    -->
    <ToolList v-for="group in toolGroups" :key="group.id" :title="group.title" :update-time="group.updateTime"
      :tools="group.tools" />
  </main>
</template>

<script setup>
// 根据您的需要，决定是否保留 TheHeader
// import TheHeader from './components/TheHeader.vue'; 
import HeroSection from './components/HeroSection.vue';
import ToolList from './components/ToolList.vue';

// 导入包含多个工具组的数据
import { toolGroups } from './data/tools.js';

// 这里没有 useI18n 或其他与 i18n 相关的逻辑
</script>

<style>
/* 引入全局样式 */
@import './assets/main.css';

/* 这里没有 language-switcher 的样式 */
</style>