<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-04-23 16:18:59
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-25 15:54:27
 * @FilePath: lazflash.vue
 * @Descripttion: 
-->
<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-04-23 16:18:59
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-24 15:21:35
 * @FilePath: lazflash.vue
 * @Descripttion: 
-->
<template>
  <div class="lazada-lazflash">
    <header class="breadcrumb">
      <el-breadcrumb :separator-icon="ArrowRight">
        <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
        <el-breadcrumb-item>LazFlash</el-breadcrumb-item>
      </el-breadcrumb>
    </header>
    <h3 class="title">LazFlash</h3>
    <section class="tip">
      <div class="tip-left">
        <el-icon :size="20">
          <InfoFilled />
        </el-icon>
        <span class="text"> 感谢您使用新页面。请在这里分享您的反馈。 </span>
        <span class="link">发送反馈</span>
      </div>
      <span class="tip-right">
        <el-icon :size="20">
          <Close />
        </el-icon>
      </span>
    </section>
    <main class="content">
      <header class="nav">
        <a
          class="tab-item"
          @click="handlerActive(item)"
          :class="{ active: active == item.id }"
          :href="`#${item.id}`"
          v-for="item in tablist"
          :key="item.id"
          >{{ item.text }}</a
        >
      </header>

      <section id="lazflsh" class="channel-card">
        <header class="header">
          <p class="left"
            ><span class="title"> LazFlash </span>
            <el-link :underline="false" type="primary">
              <el-space>
                <el-icon class="el-icon--right" :size="16">
                  <QuestionFilled />
                </el-icon>
                了解详情
              </el-space>
            </el-link>
          </p>
          <el-link :underline="false" type="primary">
            查看所有列表
            <el-icon class="el-icon--right" :size="16">
              <ArrowRightBold />
            </el-icon>
          </el-link>
        </header>
        <section class="main">
          <h4 class="sub-title">特别邀请</h4>
          <lazflashTable />
          <lazflashDate :datalist="datalist" />
        </section>
      </section>
      <section id="lazsubsidy" class="channel-card">
        <header class="header">
          <p class="left"
            ><span class="title"> LazSubsidy </span>
            <el-link :underline="false" type="primary">
              <el-space>
                <el-icon class="el-icon--right" :size="16">
                  <QuestionFilled />
                </el-icon>
                了解详情
              </el-space>
            </el-link>
          </p>
          <el-link :underline="false" type="primary">
            查看所有列表
            <el-icon class="el-icon--right" :size="16">
              <ArrowRightBold />
            </el-icon>
          </el-link>
        </header>
        <section class="main">
          <lazflashDate />
        </section>
      </section>
    </main>
  </div>
</template>

<script setup lang="ts">
import lazflashDate from './components/lazflashDate.vue'

import lazflashTable from './components/lazflashTable.vue'
import {
  ArrowRight,
  InfoFilled,
  Close,
  QuestionFilled,
  ArrowRightBold
} from '@element-plus/icons-vue'
const active = ref('lazflsh')
const tablist = [
  {
    id: 'lazflsh',
    text: 'LazFlash'
  },
  {
    id: 'lazsubsidy',
    text: 'LazSubsidy'
  }
]
const datalist = [
  {
    title: '[LazFlash Sales: May 5, 2024] - Flash Sales - Top Item Campaign',
    time: '04-24 23:59',
    status: '未报名'
  },
  {
    title: '[LazFlash Sales: May 5, 2024] - Flash Sales - Top Item Campaign',
    time: '04-24 23:59',
    status: '未报名'
  }
]
const handlerActive = (record) => {
  active.value = record.id
}
</script>

<style lang="scss" scoped>
$ct1: rgb(0 0 0 / 65%);
$ct2: #1a71ff;
$ct3: #4f5669;

* {
  box-sizing: border-box;
}

p {
  padding: 0;
  margin: 0;
}

.lazada-lazflash {
  width: 100%;
  height: 100%;
  padding: 12px 24px;
  margin: 0 auto;

  .breadcrumb {
    margin-bottom: 16px;
  }

  > .title {
    position: relative;
    display: flex;
    margin-right: 4px;
    font-size: 24px;
    font-weight: 600;
    color: $ct1;
    align-items: center;
  }

  .tip {
    display: flex;
    padding: 12px 20px 12px 28px;
    margin-bottom: 16px;
    font-size: 14px;
    background-color: #e2efff;
    border-color: #e2efff;
    border-style: solid;
    border-radius: 8px;
    box-shadow: none;
    justify-content: space-between;
    align-items: center;

    .tip-left {
      display: flex;
      color: $ct3;
      align-items: center;

      .text {
        padding-left: 8px;
      }

      .link {
        color: $ct2;
        cursor: pointer;
      }
    }
  }

  .channel-card {
    min-width: 100px;
    padding: 20px;
    margin-top: 20px;
    overflow: hidden;
    background: #fff;
    border: 0 solid transparent;
    border-radius: 18px;
    box-shadow: 0 1px 12px 1px rgb(132 152 208 / 7%);

    .header {
      display: flex;
      align-items: center;
      justify-content: space-between;
      font-size: 16px;

      .left {
        display: flex;
        align-items: center;

        .title {
          font-weight: 600;
          color: $ct1;
        }
      }

      :deep(.el-link) {
        font-size: 16px;
      }
    }

    .main {
      margin-top: 16px;
    }
  }

  .content {
    .nav {
      min-width: 100px;
      padding: 0 10px;
      overflow: hidden;
      background: #fff;
      border: 0 solid transparent;
      border-radius: 18px;
      box-shadow: 0 1px 12px 1px rgb(132 152 208 / 7%);

      .tab-item {
        position: relative;
        display: inline-block;
        padding: 12px 16px;
        font-size: 16px;
        color: $ct3;
        text-decoration: none;
        background-color: transparent;

        &::before {
          position: absolute;
          bottom: 0;
          left: 50%;
          content: '';
          transform: translateX(-50%);
          transition: all 0.3s ease;
        }
      }

      .active {
        font-weight: 500;
        color: #1a71ff;
        background-color: transparent;

        &::before {
          width: calc(100% - 24px);
          border-bottom: 2px solid #1a71ff;
          border-bottom-width: 4px;
          border-radius: 2px;
        }
      }
    }

    #lazflsh {
      .main {
        margin-bottom: 0.5em;
        font-size: 20px;
        font-weight: 600;
        color: $ct1;
      }
    }

    #lazsubsidy {
    }
  }
}
</style>
