<!--
 * @Description: 
 * @Author: zuoben
 * @Date: 2024-01-10 11:00:47
 * @LastEditTime: 2024-02-21 17:15:08
 * @LastEditors: zuoben 1214237256@qq.com
 * @Reference: 
-->
<template>
  <div class="main-content">
    <img :src="webImg" alt="" />
    <div>
      <el-button @click="list">Manage listings</el-button>
      <el-button type="primary" @click="addProduct">Add product</el-button>
    </div>
  </div>
</template>

<script lang="ts" setup>
import webImg from '@/assets/imgs/tiktok/1708506044584.jpg'

defineOptions({ name: 'Success' })

const { push } = useRouter()

const addProduct = () => {
  push({
    path: "/addProduct"
  })
}

const list = () => {
  push({
    path: "/products/index"
  })
}
</script>

<style scoped lang="less">
.main-content {
  height: 90vh;
  width: 100vw;
  display: flex;
  align-items: center;
  justify-content: center;
  background-color: #f2f2f2;
  position: absolute;
  left: 0;
  top: 0;
  flex-direction: column;

  img {
    width: 25vw;
  }
}
</style>
