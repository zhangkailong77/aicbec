<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-30 17:38:02
 * @FilePath: LayoutHeader.vue
 * @Descripttion: 
-->

<template>
  <div class="layout-header-top">
    <div class="top-header-cls">
      <div class="top-header-menu-cls">
        <div class="top-header-logo">
          <img src="@/assets/imgs/b2b/logo.png" style="cursor: pointer" @click="handlerNavTo" />
          <span class="top-line"></span>
          <span class="top-header-title">My Alibaba</span>
        </div>
      </div>
      <UserInfo />
    </div>
    <div class="layout-header-main" :style="maxHeight ? `max-height: calc(100vh - 70px)` : 'height:auto'">
      <slot></slot>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { UserInfo } from '@/layout/components/UserInfo'
defineProps({
  maxHeight: {
    type: Boolean,
    default: true
  }
})
// function
const handlerNavTo = () => {
}
</script>

<style scoped lang="less">
.layout-header-top {
  width: 100vw;
}
.layout-header-main {
  padding-left: 0;
  padding-top: 70px;
  overflow-y: scroll !important;
}
.top-header-cls {
  box-sizing: border-box;
  background-color: #fff;
  box-shadow: 0 1px 16px 0 rgba(0, 0, 0, 0.16);
  position: fixed;
  top: 0;
  left: 0;
  z-index: 1000;
  background: #fff;
  color: #000;
  width: 100%;
  height: 68px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 20px;
  .top-header-menu-cls {
    display: flex;
  }
}
.top-header-logo {
  color: #000;
  display: flex;
  align-items: center;
  font-size: 18px;
  font-weight: bold;
  margin-right: 100px;
  > img {
    height: 40px;
    margin-right: 10px;
  }
  .top-line {
    margin: 20px 15px;
    background: #ccc;
    width: 1.5px;
    height: 20px;
  }
  .top-header-title {
    font-size: 24px;
    font-weight: 400;
  }
}
:deep(.el-menu--horizontal.el-menu) {
  font-weight: 700;
}
:deep(.el-menu--horizontal) {
  height: 50px;
}
:deep(.el-menu--horizontal.el-menu) {
  border-bottom: none;
}
:deep(.el-menu--horizontal .el-menu-item:not(.is-disabled):hover) {
  background: rgba(0, 0, 0, 0);
  color: #000;
}
:deep(.el-menu--horizontal .el-menu-item:not(.is-disabled):focus) {
  background: rgba(0, 0, 0, 0);
}
:deep(.el-menu--horizontal > .el-menu-item.is-active) {
  font-weight: bold;
}
:deep(.items-center > span:nth-child(2)) {
  color: #000 !important;
}
:deep(.el-menu--horizontal > .el-menu-item) {
  padding: 0;
  margin: 0 var(--el-menu-base-level-padding);
  border-bottom-width: 3px;
}
</style>
