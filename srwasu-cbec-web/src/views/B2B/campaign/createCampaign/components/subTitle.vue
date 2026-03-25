<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-01-27 09:24:20
 * @FilePath: subTitle.vue
 * @Descripttion: 
-->
<template>
  <div class="sub-box">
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
.sub-box {
  // width: 100%;
  .title {
    box-sizing: border-box;
    padding-bottom: 12px;
    font-size: 14px;
  }
  .content {
    display: flex;
    width: 100%;
    .sub-item {
      box-sizing: border-box;
      // height: 284px;
      width: 370px;
      padding: 32px 24px 26px;
      margin-right: 20px;
      margin-bottom: 20px;
      background: #fff;
      box-shadow: 0 4px 8px 0 rgb(0 0 0/6%);
      border-radius: 10px;
      border: 2px solid #e9e9e9;
      cursor: pointer;
    }
    .active {
      border: 2px solid #1046f5;
      position: relative;
      box-shadow: 0 8px 12px 0 rgb(16 71 245/14%);
      &::before {
        content: '';
        display: block;
        position: absolute;
        right: -2px;
        top: -2px;
        width: 40px;
        height: 40px;
        background: url('@/assets/imgs/b2b/dui.png') no-repeat 100% 0/100% 100%;
      }
    }
  }
}
</style>
