<!--
 * @Author: lijiangdong
 * @Date: 2024-02-26 15:17:46
 * @LastEditTime: 2024-03-13 16:08:32
 * @LastEditors: lijiangdong
 * @FilePath: \srwasu-cbec-web\src\views\contestant\notices\index.vue
 * @Description: 新闻通知详情
-->

<template>
  <div class="page">
    <el-breadcrumb :separator-icon="ArrowRight">
      <el-breadcrumb-item>首页</el-breadcrumb-item>
      <el-breadcrumb-item>新闻通知</el-breadcrumb-item>
    </el-breadcrumb>

    <div class="page-item mt-20px">
      <div class="notices-title">
        <h2 style="padding: 0 140px;">{{ noticesObj.name }}</h2>
        <div>日期: {{ noticesObj.createTime }}</div>

        <span class="right-btn-re" @click="toIndex">返回</span>
      </div>
      <div class="notices-content">
        <div class="html-c" v-html="noticesObj.content"></div>
      </div>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ArrowRight } from '@element-plus/icons-vue'
import { get, FormFace as noticesFormFace } from '@/api/race/notices/index'
import { useRouter } from "vue-router";
const router = useRouter();

import { ref } from "vue"

const noticesObj = ref<noticesFormFace>({
  name: '',
  createTime: '',
  content: '',
  imgs: ''
})
const getNotice = async () => {
  console.log(router.currentRoute.value)
  const res = await get({ id: Number(router.currentRoute.value.query.id) })
  noticesObj.value = res
  if (noticesObj.value.createTime) {
    noticesObj.value.createTime = noticesObj.value.createTime.slice(0, 16)
  }
}

const toIndex = () => {
  router.go(-1)
}

onMounted(() => {
  getNotice()
})

</script>

<style lang="scss" scoped>
.page {
  width: 100%;
  height: 100%;
  min-width: 1200px;
  padding: 20px;
  padding-bottom: 90px;
  background-color: #F4F5F7;
  box-sizing: border-box;
}

.page-item {
  position: relative;
  padding: 20px;
  overflow: hidden;
  background-color: #fff;
  border-radius: 12px;
  box-sizing: border-box;

  .notices-title {
    position: relative;
    display: flex;
    padding-bottom: 24px;
    align-items: center;
    justify-content: center;
    flex-direction: column;

    .right-btn-re {
      position: absolute;
      top: 40%;
      right: 20px;
      display: inline-block;
      width: 88px;
      height: 36px;
      margin-right: 15px;
      font-size: 14px;
      font-weight: 400;
      line-height: 36px;
      color: #2742AC;
      text-align: center;
      cursor: pointer;
      border: 1px solid #2742AC;
      border-radius: 4px;
      transform: translateY(-50%);
      box-sizing: border-box;
    }
  }

  .notices-content {
    padding-top: 30px;
    border-top: 1px solid #D8D8D8;

    .html-c {
      width: 1200px;
      margin: 0 auto;

      img {
        max-width: 1200px;
      }
    }
  }
}
</style>

<style>
img {
  max-width: 1100px !important;
}
</style>