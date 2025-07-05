<!-- src/App.vue -->
<template>
  <!-- 使用 :radialGradient="false" 来关闭蒙版效果 -->
  <AuroraBackground :radialGradient="true">
    <router-view />
  </AuroraBackground>
  
  <div class="bottom">闽ICP备2023022185号 版权所有@颜值立方</div>
</template>

<script setup>
import AuroraBackground from './components/AuroraBackground.vue';
</script>

<style lang="scss">
body {
  margin: 0;
  padding: 0;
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
</style>