<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-02-29 17:58:55
 * @FilePath: listCardHeader.vue
 * @Descripttion: 
-->
<template>
  <div class="list-header">
    <el-breadcrumb :separator-icon="ArrowRight" v-if="search">
      <el-breadcrumb-item :to="{ path: '/b2b/RFQMarket' }">消费电子</el-breadcrumb-item>
      <el-breadcrumb-item :to="{ path: '/b2b/RFQMarket' }">手机</el-breadcrumb-item>
      <!-- <el-breadcrumb-item :to="{ path: '/b2b/RFQMarket' }">服饰</el-breadcrumb-item>
      <el-breadcrumb-item :to="{ path: '/b2b/RFQMarket' }">男士服装</el-breadcrumb-item>
      <el-breadcrumb-item :to="{ path: '/b2b/RFQMarket' }">男士服装</el-breadcrumb-item>
      <el-breadcrumb>男士连帽衫和运动衫</el-breadcrumb> -->
    </el-breadcrumb>
    <div class="search-all" v-else>
      <span class="tip">若系统向您推荐的RFQ不准确, </span>
      <el-button type="text" color="#1686cc" @click="handlerNavTo">请前往商机订阅设置</el-button>
    </div>
  </div>
  <slot></slot>
</template>

<script lang="ts" setup>
import { ArrowRight } from '@element-plus/icons-vue'
const router = useRouter()
defineProps({
  search: {
    type: String,
    default: '11'
  }
})

const handlerNavTo = () => {
  router.push('/b2b/subscribe')
}
</script>

<style lang="less" scoped>
.list-header {
  width: 100%;
  height: 40px;
  line-height: 40px;
  box-sizing: border-box;
  padding-left: 20px;
  margin: 16px 0;
  .search-all {
    width: 100%;
    display: flex;
    align-items: center;
    font-size: 14px;
    font-weight: 400;
    .tip {
      padding-right: 19px;
      color: #999;
    }
  }
}
</style>
