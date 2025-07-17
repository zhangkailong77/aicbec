<template>
  <main>
    <!-- HeroSection 在页面顶部只显示一次 -->
    <!-- <HeroSection />
    <ToolList v-for="group in toolGroups" :key="group.id" :title="group.title" :update-time="group.updateTime"
      :tools="group.tools" /> -->
  </main>
</template>

<script setup>
// 根据您的需要，决定是否保留 TheHeader
// import HeroSection from '@/components/HeroSection.vue';
// import ToolList from '@/components/ToolList.vue';

// 导入包含多个工具组的数据
// import { toolGroups } from '@/data/tools.js';

// 这里没有 useI18n 或其他与 i18n 相关的逻辑
</script>

<style>
/* 引入全局样式 */
/* @import './assets/main.css'; */
</style>