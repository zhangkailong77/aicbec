<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-03-04 17:32:27
 * @FilePath: Index.vue
 * @Descripttion: 
-->

<template>
  <div class="campaign-box">
    <div class="tip">
      <span class="tip-icon">
        <img src="@/assets/imgs/b2b/lingdang.png" />
      </span>
      <span class="text">
        温馨提醒：如果您的直通车帐户在充值前已欠费，推广状态为“开启”的计划将在充值后继续正常推广，可能产生消耗
      </span>
      <el-button type="text" size="small">立即查看</el-button>
    </div>
    <header class="title"> 常规营销 </header>
    <el-tabs v-model="activeName" class="demo-tabs" addable>
      <template #addIcon>
        <div class="add-icon-date">
          <el-date-picker
v-model="time" @change="handlerChange" type="datetimerange" :shortcuts="shortcuts"
            range-separator="至" start-placeholder="开始日期" end-placeholder="结束日期" />
        </div>
      </template>
      <el-tab-pane label="定向推广" name="first">
        <div style="width: 100%; min-height: 248px">
          <img src="@/assets/imgs/b2b/tuiguang.png" style="height: 100%" />
        </div>
      </el-tab-pane>
    </el-tabs>
    <div class="tips">
      <div class="tips-item" v-for="(item, index) in tipsList" :key="index">
        <span class="tips-label">{{ item.label }}:</span>
        <span class="tips-value">
          {{ item.value }}
          <el-tooltip class="box-item" effect="light" placement="bottom">

            <template #content>
              <div style="max-width: 250px">{{ item.title }}</div>
            </template>
            <el-icon color="rgb(204, 204, 204)">
              <QuestionFilled />
            </el-icon>
          </el-tooltip>
        </span>
      </div>
    </div>
    <div class="select-card">
      <div class="select-card-box">
        <div class="select-card-item" v-for="(item, index) in selectCardList" :key="index">
          <span class="select-card-title">{{ item.label }}</span>
          <span class="select-card-value">{{ item.value }}</span>
        </div>
      </div>
    </div>
    <div class="table-card">
      <table-list  ref="tableRef" @updata-time="updataTime" />
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ref } from 'vue'
import { QuestionFilled } from '@element-plus/icons-vue'
import tableList from './components/tableList.vue'
import dayjs from 'dayjs';
const shortcuts = [
  {
    text: '最近一周',
    value: () => {
      const end = new Date()
      const start = new Date()
      start.setTime(start.getTime() - 3600 * 1000 * 24 * 7)
      return [start, end]
    }
  },
  {
    text: '最近一月',
    value: () => {
      const end = new Date()
      const start = new Date()
      start.setTime(start.getTime() - 3600 * 1000 * 24 * 30)
      return [start, end]
    }
  },
  {
    text: '最近三月',
    value: () => {
      const end = new Date()
      const start = new Date()
      start.setTime(start.getTime() - 3600 * 1000 * 24 * 90)
      return [start, end]
    }
  }
]
const tableRef = ref()
const tipsList: { label: string; value: string; title: string }[] = [
  {
    label: '今日实时消耗',
    value: '￥0.00',
    title:
      '“今日已消耗”为当日美国时间0点到当前的消耗累计参考值，如当前显示金额超出预算金额，请以单日结算后呈现的数据报告为准。'
  },
  {
    label: '推广中总预算',
    value: '23243.00',
    title: '状态为启动中的计划每日总预算，为实时数据'
  },
  {
    label: '推广中计划数',
    value: '5',
    title: '推广状态为启动的计划总数，为实时数据'
  }
]
const selectCardList: { label: string; value: string }[] = [
  {
    label: '曝光量',
    value: '0'
  },
  {
    label: '点击量',
    value: '0'
  },
  {
    label: '点击率',
    value: '0.00%'
  },
  {
    label: '总花费',
    value: '0.00'
  },
  {
    label: '平均点击花费',
    value: '0.00'
  },
  {
    label: '平均推广时长',
    value: '0.00h'
  }
]
const activeName = ref<string>('first')
const time = ref([...shortcuts[2].value()])
const updataTime = (val) => {
  time.value[1] = val
  nextTick(()=>{
    tableRef.value.updataData(time.value)
  })
  
}
const handlerChange = () => {
  nextTick(()=>{
    tableRef.value.updataData(time.value)
  })
}
</script>

<style scoped lang="less">
.campaign-box {
  width: 100%;
  box-sizing: border-box;
  padding: 20px;

  .tip {
    box-sizing: border-box;
    width: 100%;
    display: flex;
    align-items: center;
    height: 40px;
    background: rgba(0, 127, 252, 0.09);
    border-radius: 8px;
    font-size: 12px;
    padding: 10px 14px;
    margin-bottom: 20px;

    .tip-icon {
      display: inline-block;
      width: 18px;
      height: 18px;
      margin-right: 12px;

      img {
        width: 100%;
      }
    }
  }

  .title {
    font-weight: 700;
    margin-bottom: 20px;
    font-size: 24px;
  }

  :deep(.el-tabs__new-tab) {
    width: 0;
    height: 0;
    position: relative;

    .add-icon-date {
      z-index: 99;
      position: absolute;
      right: 30px;
      top: -15px;
    }
  }

  .tips {
    display: flex;
    padding: 20px 0 15px;

    .tips-item {
      display: flex;
      align-items: center;
      color: #999;
      font-size: 12px;
      margin-right: 19px;

      .tips-value {
        color: #333;
        font-size: 16px;
      }
    }
  }

  .select-card {
    width: 100%;
    height: 62px;
    background: rgb(218, 226, 237);
    box-sizing: border-box;
    padding-left: 10px;
    border-radius: 4px;

    .select-card-box {
      background: #fff;
      width: 100%;
      height: 100%;
      box-sizing: border-box;
      padding: 10px;
      display: flex;
      justify-content: space-around;

      .select-card-item {
        display: flex;
        flex-direction: column;
        justify-content: center;

        .select-card-title {
          color: #999;
          display: inline-block;
          vertical-align: top;
          font-size: 12px;
        }

        .select-card-value {
          font-weight: 700;
          font-size: 20px;
        }
      }
    }
  }

  .table-card {
    margin-top: 20px;
  }
}
</style>
