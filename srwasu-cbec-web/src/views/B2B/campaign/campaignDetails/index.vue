<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-02-22 19:05:21
 * @FilePath: index.vue
 * @Descripttion: 
-->

<template>
  <div class="campaign-details-box">
    <section class="back"><el-button text size="small" type="text" :icon="ArrowLeft" @click="back">返回推广管理</el-button>
    </section>
    <header class="title">
      <span>{{ formData?.appTilt }}</span>
      <span>
        <input-form v-model:value="formData.appTilt" :row="formData" name="appTilt"  @submit="handlerUpdate" />

      </span>
    </header>
    <div class="tips">
      <div class="tips-item">
        <span class="tips-label">推广状态:</span>
        <span class="tips-value">
          <el-switch v-model="formData.state" @click="handlerUpdate('state', formData.state, {row:formData})" size="small" active-value="1" inactive-value="0" /> 
          <el-tooltip class="box-item" effect="light" placement="bottom">
            <template #content>
              <div style="max-width: 250px">
                自动暂停: 以下情况可能导致自动暂停：账户 异常、计划预算被花完等，恢复正常后会重新
                开启推广
              </div>
            </template>
            <el-icon color="rgb(204, 204, 204)">
              <QuestionFilled />
            </el-icon>
          </el-tooltip>
        </span>
      </div>
      <div class="tips-item">
        <span class="tips-label">今日实时消耗:</span>
        <span class="tips-value">
          ￥0
          <el-tooltip class="box-item" effect="light" placement="bottom">
            <template #content>
              <div style="max-width: 250px">
                “今日已消耗”为当日美国时间0点到当前的 总消耗（含现金，红包，卡券）累计参考值，
                如当前显示金额超出预算金额，请以单日结算 后呈现的数据报告为准。
              </div>
            </template>
            <el-icon color="rgb(204, 204, 204)">
              <QuestionFilled />
            </el-icon>
          </el-tooltip>
        </span>
      </div>
      <div class="tips-item">
        <span class="tips-label"> 每日预算:</span>
        <span class="tips-value">
          ￥{{ formData?.dayBudget }}
          <input-form v-model:value="formData.dayBudget" :row="formData" name="dayBudget"  @submit="handlerUpdate" />
        </span>
      </div>
      <div class="tips-item">
        <span class="tips-label">周预算:</span>
        <span class="tips-value">
          <el-switch v-model="formData.dayBudgetSwitch" @click="handlerUpdate('dayBudgetSwitch', formData.dayBudgetSwitch, {row:formData})" size="small" active-value="1" inactive-value="0" />
          <el-tooltip class="box-item" effect="light" placement="bottom">
            <template #content>
              <div style="max-width: 250px; font-size: 12px">
                周预算功能能够让你动态智能的分配自己的预 算，在一周预算不变的情况下，获取更多的流
                量。举例：例如一周内网站高流量的那几天， 如果你当天的预算不足，系统将自动帮你增加
                日预算的20%，每日最多允许超额扣费20%， 但是每周结算金额不超过日预算*7。周预算的
                默认周期为周六至下周五（美国时间）共7 天。周预算=日预算*7
              </div>
            </template>
            <el-icon color="rgb(204, 204, 204)">
              <QuestionFilled />
            </el-icon>
          </el-tooltip>
        </span>
      </div>
      <div class="tips-item">
        <span class="tips-label">出价:</span>
        <span class="tips-value"> ￥{{ formData?.manualBidding }} </span>
      </div>
      <div class="tips-item">
        <span class="tips-label"> 推广中的产品数:</span>
        <span class="tips-value"> {{ productRef?.total || 0 }} </span>
      </div>
      <div class="tips-item">
        <span class="tips-label"> 屏蔽词数:</span>
        <span class="tips-value"> 0 </span>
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
      <el-tabs v-model="activeName" class="demo-tabs">
        <el-tab-pane label="产品" name="0">
          <product-list ref="productRef" />
        </el-tab-pane>
        <el-tab-pane label="自选关键词" name="1">
          <key-word />
        </el-tab-pane>
      </el-tabs>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { update } from '@/api/B2B/campaign/index'
import { QuestionFilled, ArrowLeft } from '@element-plus/icons-vue'
import keyWord from './components/keyWord.vue'
import productList from './components/productList.vue'
import inputForm from '../components/inputForm.vue'

const router = useRouter()
const formData = ref(objJson('createCampaign'))
const activeName = ref<string>('0')
const productRef = ref()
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
function objJson(name){
  let data = {}
  try{
    data = localStorage.getItem(name) ? JSON.parse(localStorage.getItem(name)) : {}
  }catch{
    data = {}
  }finally{
    return data
  }
 }
// 修改单个状态
const handlerUpdate = async (name, val, record) => {
  let obj = JSON.parse(JSON.stringify(record.row))
  obj[name] = val
  await update([obj])
  record.row[name] = val
  formData.value = record.row
  localStorage.setItem('createCampaign',JSON.stringify(formData.value))
  ElMessage({
    type: 'success',
    message: '保存成功'
  })
}
const back = () => {
  router.go(-1)
}

</script>

<style scoped lang="less">
.campaign-details-box {
  width: 100%;
  box-sizing: border-box;
  padding: 20px;

  .back {
    margin-bottom: 20px;
    cursor: pointer;
    display: inline-block;
  }

  .title {
    font-weight: 700;
    margin-bottom: 20px;
    font-size: 24px;
    display: flex;
    align-items: center;

    >span {
      display: flex;
      align-items: center;

      &:last-of-type {
        padding-left: 15px;
      }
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
        padding-left: 5px;
        display: flex;
        align-items: center;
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
    width: 100%;
    margin-top: 20px;
    background-color: #fff;
    min-height: 550px;
    box-sizing: border-box;
    padding: 20px;
  }
}
</style>
