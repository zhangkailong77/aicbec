<template>
  <div class="bar">
    <div class="left-title">{{ title }}</div>
    <div class="right-value">{{ value }}</div>
  </div>
</template>

<script setup lang="ts">
import { defineProps } from 'vue'
defineProps({
  title: {
    type: String,
    default: '标题',
  },
  value: {
    type: String,
    default: '0',
  },
})
</script>

<style scoped lang="less">
div {
  box-sizing: border-box;
}

.bar {
  display: flex;
  justify-content: space-between;
  padding: 8px 24px;
  border-radius: 16px;
  height: 100%;

  background-color: rgb(245, 247, 250);

  .left-title {
    font-weight: 400;
    font-size: 15px;
    line-height: 24px;
    color: rgba(0, 17, 34, 0.95);
  }

  .right-value {
    font-size: 13px;
    font-weight: 600;
    line-height: 20px;
    min-width: 24px;
    height: 24px;
    margin-left: 16px;
    color: rgb(84, 99, 120);
    background-color: rgba(97, 131, 162, 0.16);
    cursor: pointer;
    border-radius: 12px;
    padding: 0 12px;
  }
}
</style>