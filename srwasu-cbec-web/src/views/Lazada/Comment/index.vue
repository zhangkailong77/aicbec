<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-04-23 16:13:36
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-25 15:54:36
 * @FilePath: index.vue
 * @Descripttion: 
-->
<template>
  <div class="lazada-comment">
    <header class="breadcrumb">
      <el-breadcrumb :separator-icon="ArrowRight">
        <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
        <el-breadcrumb-item>订单</el-breadcrumb-item>
        <el-breadcrumb-item>评论</el-breadcrumb-item>
      </el-breadcrumb>
    </header>
    <h3 class="title">评价管理</h3>
    <section class="card-item manger">
      <header class="title">
        <span class="text">效果总览</span>
      </header>
      <main class="item-box">
        <div class="item">
          <p class="title">待评价</p>
          <div class="number">
            <span>99</span>
          </div>
          <div class="desc">
            <p>今天新增: 0</p>
            <p>今天到期: 0</p>
          </div>
        </div>
        <div class="item">
          <p class="title">待回复的评论</p>
          <div class="number">
            <span class="m-r-6px">107</span>
            <el-button color="#1a71ff">快捷回复</el-button>
          </div>
          <div class="desc">
            <p>今天新增: 0</p>
            <p>今天到期: 0</p>
          </div>
        </div>
        <div class="item">
          <p class="title"> 有评价商品覆盖率 </p>
          <div class="number">
            <span>100.0%</span>
          </div>

          <div class="desc2">
            <p>目标<span class="pate">92.0%</span> </p>
            <el-progress :stroke-width="8" :show-text="false" color="#41a716" :percentage="100" />
          </div>
        </div>
        <div class="item">
          <p class="title"> 卖家评价好评率 </p>
          <div class="number">
            <span>97.0%</span>
          </div>

          <div class="desc2">
            <p>目标<span class="pate">97.0%</span> </p>
            <el-progress :stroke-width="8" :show-text="false" color="#41a716" :percentage="97" />
          </div>
        </div>
      </main>
    </section>
    <section class="card-item tools">
      <header class="title">
        <span class="text">工具</span>
        <p class="sub-title">有用的工具可以帮助您管理和增加您的店铺的评论。</p>
      </header>
      <main class="item-box">
        <div class="item" v-for="(item, index) in toolslist" :key="index">
          <div class="new-icon" v-if="item?.new">新</div>
          <div class="header">
            <div
              class="icon-img"
              :style="`background-image: url(${item.icon});
            background-position: center;
            background-repeat: no-repeat;`"
            >
            </div>
            <span class="text">{{ item.title }}</span>
          </div>
          <div class="desc">{{ item.desc }}</div>
        </div>
      </main>
    </section>
    <header class="tabs">
      <el-tabs v-model="activeName" class="demo-tabs">
        <el-tab-pane
          :label="item.label"
          :name="item.value"
          v-for="item in tablist"
          :key="item.value"
        />
      </el-tabs>
    </header>
    <section class="card-item search-box">
      <el-form label-position="left" label-width="auto" :model="formData">
        <el-form-item label="状态" prop="status">
         <div class="status-rest">
          <el-radio-group v-model="formData.status" size="large" @change="handlerChange">
            <el-radio-button
              :label="item.value"
              v-for="item in statusList"
              :key="item.value"
              @click="handlerClick(item, 'status')"
            >
              {{ item.label }}
            </el-radio-button>
          </el-radio-group>
          <el-button :disabled="!disableRest()" @click="handlerRest">重置</el-button>
         </div>
        </el-form-item>
        <el-form-item label="内容" prop="content">
          <el-radio-group v-model="formData.content" size="large" @change="handlerChange">
            <el-radio-button
              :label="item.value"
              v-for="item in contentList"
              :key="item.value"
              @click="handlerClick(item, 'content')"
            >
              {{ item.label }}
            </el-radio-button>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="整体评分" prop="rate">
          <el-radio-group v-model="formData.rate" size="large" @change="handlerChange">
            <el-radio-button
              :label="item.value"
              v-for="item in rateList"
              :key="item.value"
              @click="handlerClick(item, 'rate')"
            >
              {{ item.label }}
            </el-radio-button>
          </el-radio-group>
        </el-form-item>
        <el-form-item>
          <div class="input-form">
            <div class="input-form-item">
              <el-select v-model="formData.quality" placeholder="产品质量" size="large">
                <el-option
                  v-for="item in options"
                  :key="item.value"
                  :label="item.label"
                  :value="item.value"
                />
              </el-select>
            </div>
            <div class="input-form-item">
              <el-select v-model="formData.delivery" placeholder="配送服务" size="large">
                <el-option
                  v-for="item in options"
                  :key="item.value"
                  :label="item.label"
                  :value="item.value"
                />
              </el-select>
            </div>
            <div class="input-form-item">
              <el-select v-model="formData.seller" placeholder="Seller Service" size="large">
                <el-option
                  v-for="item in options"
                  :key="item.value"
                  :label="item.label"
                  :value="item.value"
                />
              </el-select>
            </div>
            <div class="input-form-item">
              <el-input v-model="formData.productId" placeholder="Product ID" size="large">
                <template #append>
                  <el-button :icon="Search" />
                </template>
              </el-input>
            </div>
            <div class="input-form-item">
              <el-input v-model="formData.orderId" placeholder="Order ID" size="large">
                <template #append>
                  <el-button :icon="Search" />
                </template>
              </el-input>
            </div>
          </div>
        </el-form-item>
        <el-form-item v-if="showFold">
          <div class="input-form">
            <div class="input-form-item">
              <el-input v-model="formData.buyer" placeholder="Buyer Name" size="large">
                <template #append>
                  <el-button :icon="Search" />
                </template>
              </el-input>
            </div>
            <div class="input-form-item">
              <el-date-picker
                size="large"
                v-model="formData.time"
                type="daterange"
                start-placeholder="起始日期"
                end-placeholder="结束日期"
              />
            </div>
          </div>
        </el-form-item>
      </el-form>
      <div class="fold">
        <el-link :underline="false" @click="showFold = !showFold" type="primary">
          <span>Show {{ showFold ? 'Less' : 'More' }}</span>
          <el-icon class="el-icon--right">
            <ArrowUp v-if="showFold" />
            <ArrowDown v-else />
          </el-icon>
        </el-link>
      </div>
    </section>
    <section class="card-item table-box">
      <tableView />
    </section>
  </div>
</template>

<script setup lang="ts">
import tableView from './components/tableView.vue'
import { toolslist, tablist, statusList, rateList, contentList,options } from './common.js'
import { ArrowRight, ArrowDown, Search, ArrowUp } from '@element-plus/icons-vue'
const formData = reactive({
  status: '',
  content: '',
  rate: '',
  quality: '',
  delivery: '',
  seller: '',
  productId: '',
  orderId: '',
  buyer: '',
  time: ''
})
const activeName = ref('0')
const selectField = ref('')
const showFold = ref(true)

// computed
const disableRest = computed(()=> {
  return () => {
    let arr:string[] = []
    for(let key in formData){
      arr.push(formData[key])
    }
    return arr.some(itc => itc)
  }
})
//  function
const handlerClick = (record, field) => {
  if (formData[field] == record.value) {
    selectField.value = field
    formData[field] = ''
  } else {
    selectField.value = ''
  }
}
const handlerChange = () => {
  if (selectField.value) {
    formData[selectField.value] = ''
  }
}
const handlerRest = () =>{
  for(let key in formData){
    formData[key] = ''
    }
}
</script>

<style lang="scss" scoped>
$ct1: rgb(0 0 0 / 65%);

* {
  box-sizing: border-box;
}

p {
  padding: 0;
  margin: 0;
}

.lazada-comment {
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

  .card-item {
    min-width: 100px;
    padding: 12px 20px 16px;
    margin-bottom: 16px;
    overflow: hidden;
    background: #fff;
    border: 0 solid transparent;
    border-radius: 18px;
    box-shadow: 0 1px 12px 1px rgb(132 152 208 / 7%);

    > .title {
      margin-bottom: 20px;

      .text {
        font-size: 20px;
        font-style: normal;
        font-weight: 700;
        line-height: 23px;
        color: #2e3346;
      }

      .sub-title {
        margin-top: 8px;
        margin-bottom: 16px;
        font-family: Roboto;
        font-size: 14px;
        font-style: normal;
        font-weight: 400;
        line-height: 16px;
        color: #595f6d;
      }
    }
  }

  .manger {
    .item-box {
      display: flex;
      width: 100%;
      gap: 16px;

      .item {
        display: flex;
        width: calc(100% - 32px);
        min-height: 160px;
        padding: 12px;
        background: #f5f8fd;
        border-radius: 8px;
        flex-direction: column;
        justify-content: space-around;

        .title {
          font-family: Roboto;
          font-size: 16px;
          font-style: normal;
          font-weight: 500;
          line-height: 20px;
          color: #111;
          cursor: pointer;
        }

        .number {
          font-size: 40px;
          font-style: normal;
          font-weight: 700;
          line-height: 47px;
          color: #1a71ff;
        }

        .desc {
          font-size: 14px;
          color: #000000a6;
        }

        .desc2 {
          margin-top: 4px;
          font-size: 0.8em;
          color: #666;

          p {
            padding: 5px 0;
          }

          .pate {
            margin-left: 4px;
            font-weight: 700;
          }
        }
      }
    }
  }

  .tools {
    .item-box {
      display: flex;
      flex-wrap: wrap;
      width: 100%;
      gap: 16px;

      .item {
        position: relative;
        width: calc(25% - 32px);
        min-height: 85px;
        padding: 12px;
        background: #f5f8fd;
        border-radius: 8px;

        .new-icon {
          position: absolute;
          top: 0;
          right: 0;
          z-index: 2;
          width: 39px;
          height: 18px;
          padding: 2px 6px;
          font-size: 12px;
          font-style: normal;
          font-weight: 400;
          line-height: 14px;
          color: #fff;
          background-color: #e72b00;
          border-top-right-radius: 8px;
          border-bottom-left-radius: 8px;
        }

        .header {
          display: flex;
          margin-bottom: 0.4em;
          font-size: 1.2em;
          align-items: center;

          .icon-img {
            width: 24px;
            height: 24px;
          }

          .text {
            margin-left: 4px;
            font-family: Roboto;
            font-size: 14px;
            font-style: normal;
            font-weight: 500;
            line-height: 16px;
            color: #2e3346;
          }
        }

        .desc {
          display: -webkit-box;
          overflow: hidden;
          font-size: 12px;
          font-style: normal;
          font-weight: 400;
          line-height: 14px;
          color: #858b9c;
          text-overflow: ellipsis;
          -webkit-box-orient: vertical;
          -webkit-line-clamp: 2;
        }
      }
    }
  }

  .tabs {
    height: 44px;
    padding: 0;
    margin-bottom: 16px;
    font-size: 14px;
    line-height: 42px;

    :deep(.el-tabs__nav-wrap::after) {
      background-color: transparent;
    }

    :deep(.el-tabs__item) {
      font-size: 14px;
      color: #000000a6;
    }

    :deep(.el-tabs__item.is-active) {
      font-weight: 700;
      color: #1a71ff;
    }

    :deep(.el-tabs__active-bar) {
      background-color: #1a71ff;
    }

    :deep(.el-tabs__item:hover) {
      color: #1a71ff;
    }
  }

  .search-box {
    .status-rest{
      display: flex;
      width: 100%;
      justify-content: space-between;
      align-items: center;

      :deep(.el-button) {
        height: 32px;
        padding: 0 12px;
        font-size: 14px;
        background: #fff;
        border-color: #c4c6cf;
        border-style: solid;
        border-width: 1px;
        border-radius: 8px;
      }
    }

    :deep(.el-radio-group) {
      gap: 16px;
    }

    :deep(.el-radio-button) {
      color: #5e667d;
      background-color: #f2f3f7;
      border: 1px solid #f2f3f7;
      border-radius: 8px;
    }

    :deep(.el-radio-button__inner) {
      color: #5e667d;
      background-color: #f2f3f7;
      border: 1px solid #f2f3f7;
      border-radius: 8px;
    }

    :deep(.is-active .el-radio-button__inner) {
      color: #fff;
      background-color: #1a71ff;
      border-color: #1a71ff;
    }

    :deep(.el-form-item__label) {
      color: #111;
    }

    .input-form {
      display: flex;
      width: 100%;
      gap: 16px;

      .input-form-item {
        width: calc(20% - 16px);

        :deep(.el-input),:deep(.el-select){
          width: 100%;
        }
      }
    }

    .fold {
      display: flex;
      margin-top: 8px;
      justify-content: center;
    }
  }
}
</style>
