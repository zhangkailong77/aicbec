<!--
 * @Author: DaiJiaMing 852863600@qq.com
 * @Date: 2024-04-17 16:49:40
 * @LastEditors: DaiJiaMing 852863600@qq.com
 * @LastEditTime: 2024-04-19 12:06:48
 * @FilePath: index.vue
 * @Descripttion: 
-->

<template>
  <div class="view-wrap">
    <div class="color-b font-b m-b-20" style="font-size: 28px">Account Settings</div>

    <el-card shadow="never">
      <div class="set-wrap">
        <div class="set-item hover-pointer" @click="goPage('/account/settings/qualification?type=Seller')">
          <div class="item-icon">
            <img src="@/assets/imgs/tiktok/card.png" style="width: 30px;height: 30px;" />
          </div>
          <div class="m-l-10">
            <div class="font-20 color-b font-b m-b-5">Qualification Center</div>
            <div class="font-12 color-c font-b-500">Edit and manage qualifications, and manage brands.</div>
          </div>
        </div>
        <div class="set-item hover-pointer" @click="goPage('/account/settings/warehouse')">
          <div class="item-icon">
            <img src="@/assets/imgs/tiktok/home.png" style="width: 30px;height: 30px;" />
          </div>
          <div class="m-l-10">
            <div class="font-20 color-b font-b m-b-5">Warehouse Settings</div>
            <div class="font-12 color-c font-b-500">Configure your warehouse, inventory storage, and shipping preferences.</div>
          </div>
        </div>
      </div>
    </el-card>

  </div>
</template>

<script lang="ts" setup>
import { ref, reactive, onMounted } from 'vue'

import { useRouter, useRoute } from 'vue-router';
const $router = useRouter()
const $route = useRoute()

const goPage = (url: string) => {
  $router.push(url)
}

</script>

<style scoped lang="scss">
@import url('@/views/TikTok/tiktok.scss');

.set-wrap {
  display: flex;
  flex-wrap: wrap;
  place-content: start space-between;

  .set-item {
    display: flex;
    width: 45%;
    padding: 20px 20px 30px;
    margin-bottom: 20px;
    background-color: ref;
    border: 1px solid #ccc;
    border-radius: 5px;
    align-items: center;

    .item-icon {
      padding: 5px;
      background-color: #e6f1f1;
      border-radius: 10px;
    }
  }
}
</style>
