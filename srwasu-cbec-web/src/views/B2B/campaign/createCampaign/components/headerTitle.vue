<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-01-27 09:23:24
 * @FilePath: headerTitle.vue
 * @Descripttion: 
-->
<template>
  <div class="header-box">
    <header class="title">
      <slot name="title">{{ title }}</slot>
    </header>
    <main class="content">
      <slot></slot>
    </main>
  </div>
</template>

<script setup lang="ts">
defineProps({
  title: {
    type: String,
    default: ''
  }
})
</script>

<style lang="less">
div {
  box-sizing: border-box;
}
.header-box {
  width: 100%;
  .title {
    box-sizing: border-box;
    padding-bottom: 12px;
    font-size: 14px;
  }
  .content {
    width: 100%;
    box-sizing: border-box;
    padding: 20px;
    margin-bottom: 30px;
    background: #fff;
    border-radius: 6px;
  }
}
</style>
