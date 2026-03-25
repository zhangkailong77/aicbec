<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-04-16 17:07:02
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-17 12:30:49
 * @FilePath: index.vue
 * @Descripttion: 
-->
<template>
  <div class="shipping-box-index">
    <hedaer class="tip">
      <p class="title">Shipping Options</p>
      <p class="desc">Manage shipping providers, delivery options and invoice generation.</p>
    </hedaer>
    <main class="card-box">
      <p class="tips">
        <el-icon color="#E6A23C" size="16px">
          <WarnTriangleFilled />
        </el-icon>
        <span class="text"
          >In accordance with TikTok Shop policy, insurance and signature services are required for
          packages with a value of 250 USD or more.</span
        >
      </p>
      <header class="sub-title">
        <p class="title">Shipped via platform</p>
        <p class="desc"
          >Fulfill your orders using TikTok Shop's selected provider. Orders will automatically be
          given tracking numbers when shipments are arranged.</p
        >
      </header>
      <section class="demo-collapse">
        <el-card shadow="never" v-for="(item, index) in list" :key="index" :class="{active:!item.open}">
          <template #header>
            <div class="card-header">
              <span class="title">{{ item.title }}</span>
              <el-icon @click="handlerClick(item)">
                <ArrowUp v-if="item.open" />
                <ArrowDown v-else />
              </el-icon>
            </div>
          </template>
          <section class="card-item" v-if="item.open">
            <p class="desc" v-if="item.desc">{{ item.desc }}</p>
            <div style="max-height: 596px; overflow-y: scroll">
              <section class="item-box" v-for="(its, j) in item.list" :key="j">
                <header class="nav">
                  <div class="img">
                    <img :src="its.url" />
                  </div>
                  <span class="name">{{ its.title }}</span>
                </header>
                <main class="content">
                  <div class="text-item" v-for="(itv, i) in its.list" :key="i">
                    <span class="label"> {{ itv.label }}</span>
                    :
                    <span class="value">{{ itv.value }} </span>
                  </div>
                </main>
              </section>
            </div>
          </section>
        </el-card>
      </section>
    </main>
  </div>
</template>

<script setup lang="ts">
import { WarnTriangleFilled, ArrowDown, ArrowUp } from '@element-plus/icons-vue'
import { textlist } from './common'
const list = ref(textlist)


const handlerClick = (item) => {
  item.open =!item.open
}
</script>

<style lang="scss" scoped>
* {
  box-sizing: border-box;
}

p {
  padding: 0;
  margin: 0;
}

.shipping-box-index {
  width: 1038px;
  margin: 0 auto;

  .tip {
    .title {
      font-size: 28px;
      font-weight: 500;
      line-height: 36px;
      color: rgb(0 0 0 / 92%);
    }

    .desc {
      font-size: 14px;
      font-weight: 400;
      line-height: 20px;
      color: rgb(0 0 0 / 65%);
    }
  }

  .card-box {
    width: 100%;
    padding: 24px;
    margin-top: 16px;
    background-color: #fff;
    border-radius: 8px;

    :deep(.el-card){
      margin-bottom: 12px;
    }

    :deep(.active .el-card__body){
      display: none;
    }

    .tips {
      display: flex;
      padding: 8px 16px;
      margin-bottom: 8px;
      font-size: 12px;
      color: rgb(0 0 0 / 92%);
      background-color: rgb(225 159 11 / 15%);
      border-radius: 8px;
      align-items: center;
    }

    .text {
      display: inline-flex;
      margin-left: 16px;
      font-size: 12px;
      align-items: center;
    }
  }

  .sub-title {
    .title {
      font-size: 20px;
      font-weight: 500;
      line-height: 28px;
      color: rgb(0 0 0 / 92%);
      vertical-align: middle;
    }

    .desc {
      margin-bottom: 16px;
      font-size: 14px;
      font-weight: 400;
      line-height: 20px;
      color: rgb(0 0 0 / 65%);
    }
  }

  .demo-collapse {
    .card-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
    }

    .card-item {
      .desc {
        margin-bottom: 8px;
        font-size: 12px;
        font-weight: 400;
        line-height: 18px;
        color: rgb(0 0 0 / 65%);
      }

      .item-box {
        .nav {
          display: flex;
          align-items: center;
          margin-bottom: 8px;

          .img {
            width: 24px;
            height: 24px;
            margin-right: 4px;
            overflow: hidden;
            border: 1px solid rgb(0 0 0 / 14%);
            border-radius: 4px;

            img {
              width: 100%;
              height: 100%;
              object-fit: contain;
            }
          }

          .name {
            font-size: 14px;
            font-weight: 400;
            line-height: 20px;
            color: rgb(0 0 0 / 92%);
          }
        }

        .content {
          margin-bottom: 16px;

          .text-item {
            display: flex;
            align-items: center;
            margin-bottom: 8px;

            .label {
              font-size: 14px;
              font-weight: 400;
              line-height: 20px;
              color: rgb(0 0 0 / 65%);
            }

            .value {
              font-size: 14px;
              font-weight: 400;
              line-height: 20px;
              color: rgb(0 0 0 / 92%);
            }
          }
        }
      }
    }
  }
}
</style>
