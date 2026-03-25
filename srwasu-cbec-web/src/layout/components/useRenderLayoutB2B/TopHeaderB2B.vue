<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-08 17:50:04
 * @LastEditTime: 2024-03-03 10:37:07
 * @LastEditors: maxing m1785110838@163.com
 * @Reference: 
-->
<template>
  <div class="top-header-cls">
    <div class="top-header-menu-cls">
      <div class="top-header-logo">
        <img src="@/assets/imgs/b2b/logo.png" style="cursor: pointer" @click="handlerNavTo" />
        <span class="top-line"></span>
        <span class="top-header-title">My Alibaba</span>
      </div>
    </div>
    <el-button class="top-btn" @click="handlerBack">完成</el-button>
    <UserInfo />
  </div>
</template>

<script lang="ts" setup>
import { UserInfo } from '@/layout/components/UserInfo'
defineOptions({ name: 'TopHeader' })
const router = useRouter()
// function
const handlerNavTo = () => {
}
const handlerBack =()=> {
  const url = localStorage.getItem('gourl')
  if(url){
    localStorage.removeItem('gourl')
    router.replace({name:url})
  }else{
    router.replace('/index')
  }
}
</script>

<style scoped lang="less">
.top-header-cls {
  background: #fff;
  color: #000;
  width: 100%;
  height: 68px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 20px;
  position: relative;

  .top-btn{
    position: absolute;
    top: 50%;
    transform: translateY(-50%);
    right: 170px;
    background-color: rgb(255, 96, 0);
    color: #fff;
  }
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
