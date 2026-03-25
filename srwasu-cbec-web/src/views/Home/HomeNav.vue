<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-05 13:49:51
 * @LastEditTime: 2024-02-05 10:22:28
 * @LastEditors: zuoben 1214237256@qq.com
 * @Reference: 
-->
<template>
  <div class="home-nav-wrap">
    <div class="home-nav-cls">
      <p>实训平台</p>
      <p>Training Platform</p>
    </div>
    <div class="home-content-cls">
      <el-row :gutter="80">
        <el-col :span="12" v-for="item in menuList" :key="item.id" style="margin-top: 60px">
          <div class="home-nav-content">
            <img v-lazy="item.img" alt="" @click="navTo(item)" />
            <div style="padding: 10px 16px">
              <div class="home-nav-title"> {{ item.title }} </div>
              <div class="home-nav-item">
                <div class="home-grid-item">
                  <img v-lazy="userSvg" alt="" />
                  <div>
                    <span>3200</span>
                    <span>实训用户</span>
                  </div>
                </div>
                <div class="home-grid-item">
                  <img v-lazy="bookSvg" alt="" />
                  <div>
                    <span>30</span>
                    <span>实训任务</span>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </el-col>
      </el-row>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ref } from 'vue'

import b2bImg from '@/assets/imgs/home/b2b.png'
import expressImg from '@/assets/imgs/home/express.png'
import amazonImg from '@/assets/imgs/home/amazon.png'
import tiktokImg from '@/assets/imgs/home/tiktok.png'

import userSvg from '@/assets/imgs/home/user.svg'
import bookSvg from '@/assets/imgs/home/book.svg'
import router from '@/router'

defineOptions({ name: 'HomeNav' })

const menuList = ref([
  {
    id: 1,
    title: 'B2B国际站模拟仿真实训平台',
    img: b2bImg,
    url: '/b2b'
  },
  {
    id: 2,
    title: '速卖通模拟仿真实训平台',
    img: expressImg,
    url: '/smtAccount'
  },
  {
    id: 3,
    title: '亚马逊模拟仿真实训平台',
    img: amazonImg,
    url: '/amazon'
  },
  {
    id: 4,
    title: 'TikTok',
    img: tiktokImg,
    url: '/homepage'
  }
])

const navTo = (item) => {
  return item?.url && router.push(item?.url)
}
</script>

<style scoped lang="less">
.home-nav-wrap {
  // background: #fff;
}
.home-nav-cls {
  text-align: center;
  padding: 20px 0 0;
  > p:nth-child(1) {
    font-size: 32px;
    font-weight: 700;
    margin-bottom: 0;
  }
  > p:nth-child(2) {
    font-size: 16px;
    color: #999;
    margin: 10px 0 0;
  }
}
.home-content-cls {
  width: 1200px;
  margin: auto;
  padding: 0 0 80px;
}
.home-nav-content {
  background: #fff;
  cursor: pointer;
  > img {
    width: 100%;
    height: 230px;
  }
  .home-nav-title {
    font-size: 22px;
    color: #333;
    font-weight: bold;
    padding: 10px 0;
  }
  .home-nav-item {
    padding: 20px 0 0px;
    display: flex;
    justify-content: space-between;
  }
  .home-grid-item {
    flex: 1;
    display: flex;
    justify-content: flex-start;
    align-items: center;
    > img {
      width: 40px;
      height: 40px;
      margin: 10px;
    }
    > div {
      display: flex;
      flex-direction: column;
      justify-content: center;
      align-items: flex-start;
      > span:nth-child(1) {
        font-size: 18px;
      }
      > span:nth-child(2) {
        color: #666;
        font-weight: 500;
        font-size: 14px;
      }
    }
  }
}
</style>
