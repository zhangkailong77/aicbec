<!--
 * @Author: zuoben 1214237256@qq.com
 * @Date: 2024-01-20 09:55:20
 * @LastEditors: zuoben 1214237256@qq.com
 * @LastEditTime: 2024-01-20 11:34:18
 * @FilePath: \srwasu-cbec-web\src\views\AliExpress\DataCenter\dataRealTime.vue
 * @Description: 数据概览
-->

<template>
  <div>
    <el-card class="box-card">
      <div class="title-cls">实时排名</div>
      <el-divider />
      <p>您的店铺</p>
      <p>主营二级行业</p>
      <div class="main-content main-content2">
        <div class="charts-box" style="width: 140px; height: auto">
          <el-progress type="circle" :percentage="25" :strokeWidth="18" color="#6da974" />
        </div>
        <div class="text-box">
          实时支付：<span class="do-cls">$9240.19</span> ，已超过
          <span class="do-cls">38.26％</span> 同行卖家
        </div>
      </div>
    </el-card>
    <el-card class="box-card" style="margin-top: 30px">
      <div class="titleItem">
        <div class="title-cls">实时概况</div>
        <div class="title-cls">
          回放日期：
          <el-date-picker
            v-model="playbackDate"
            type="month"
            placeholder="选择月份"
            style="margin-right: 30px; width: 150px"
            size="large"
          />
          <el-button type="danger">搜索</el-button>
        </div>
      </div>
      <el-divider />
      <div class="main-content">
        <el-radio-group v-model="radio1" class="ml-6">
          <div class="redioItem">
            <el-radio label="1" size="large">店铺浏览量</el-radio>
            <div class="text1">我的：557</div>
            <div class="text2">最高：1036</div>
          </div>
          <div class="redioItem">
            <el-radio label="2" size="large">店铺访客数</el-radio>
            <div class="text1">我的：557</div>
            <div class="text2">最高：1036</div>
          </div>
          <div class="redioItem">
            <el-radio label="3" size="large">下单订单数</el-radio>
            <div class="text1">我的：557</div>
            <div class="text2">最高：1036</div>
          </div>
          <div class="redioItem">
            <el-radio label="4" size="large">支付订单数</el-radio>
            <div class="text1">我的：557</div>
            <div class="text2">最高：1036</div>
          </div>
          <div class="redioItem">
            <el-radio label="5" size="large">支付金额</el-radio>
            <div class="text1">我的：557</div>
            <div class="text2">最高：1036</div>
          </div>
          <div class="redioItem">
            <el-radio label="6" size="large">下单卖家数</el-radio>
            <div class="text1">我的：557</div>
            <div class="text2">最高：1036</div>
          </div>
          <div class="redioItem">
            <el-radio label="7" size="large">支付买家数</el-radio>
            <div class="text1">我的：557</div>
            <div class="text2">最高：1036</div>
          </div>
          <div class="redioItem">
            <el-radio label="8" size="large">浏览-下单转化率</el-radio>
            <div class="text1">我的：557</div>
            <div class="text2">最高：1036</div>
          </div>
          <div class="redioItem">
            <el-radio label="9" size="large">加购物车人数</el-radio>
            <div class="text1">我的：557</div>
            <div class="text2">最高：1036</div>
          </div>
          <div class="redioItem">
            <el-radio label="10" size="large">加收藏夹人数</el-radio>
            <div class="text1">我的：557</div>
            <div class="text2">最高：1036</div>
          </div>
        </el-radio-group>
      </div>

      <div class="echarts-box">
        <el-row :gutter="20" justify="space-between">
          <el-col :lg="24" :md="24" :sm="24" :xl="24" :xs="24">
            <el-card class="mb-20px" shadow="hover">
              <el-skeleton :loading="loading" animated>
                <Echart :height="300" :options="barOptionsData" />
              </el-skeleton>
            </el-card>
          </el-col>
        </el-row>
      </div>
    </el-card>
  </div>
</template>

<script lang="ts" setup>
import { ref, reactive } from 'vue'
import { set } from 'lodash-es'
import { EChartsOption } from 'echarts'
import { barOptions, lineOptions, pieOptions } from './echarts-data'

defineOptions({ name: 'AccountInfo' })

const radio1 = ref()
const { t } = useI18n()
const loading = ref(true)
// const { getPrefixCls } = useDesign()
// const prefixCls = getPrefixCls('panel')
const pieOptionsData = reactive<EChartsOption>(pieOptions) as EChartsOption

const  playbackDate = ref()

let totalState = reactive<AnalysisTotalTypes>({
  users: 0,
  messages: 0,
  moneys: 0,
  shoppings: 0
})

const getCount = async () => {
  const data = {
    users: 102400,
    messages: 81212,
    moneys: 9280,
    shoppings: 13600
  }
  totalState = Object.assign(totalState, data)
}
// 用户来源
const getUserAccessSource = async () => {
  const data = [
    { value: 335, name: 'analysis.directAccess' },
    { value: 310, name: 'analysis.mailMarketing' },
    { value: 234, name: 'analysis.allianceAdvertising' },
    { value: 135, name: 'analysis.videoAdvertising' },
    { value: 1548, name: 'analysis.searchEngines' }
  ]
  set(
    pieOptionsData,
    'legend.data',
    data.map((v) => t(v.name))
  )
  set(pieOptionsData, 'series.data', data)
}
const barOptionsData = reactive<EChartsOption>(barOptions) as EChartsOption

// 周活跃量
const getWeeklyUserActivity = async () => {
  const data = [
    { value: 13253, name: 'analysis.monday' },
    { value: 34235, name: 'analysis.tuesday' },
    { value: 26321, name: 'analysis.wednesday' },
    { value: 12340, name: 'analysis.thursday' },
    { value: 24643, name: 'analysis.friday' },
    { value: 1322, name: 'analysis.saturday' },
    { value: 1324, name: 'analysis.sunday' }
  ]
  set(
    barOptionsData,
    'xAxis.data',
    data.map((v) => t(v.name))
  )
  set(barOptionsData, 'series', [
    {
      name: t('analysis.activeQuantity'),
      data: data.map((v) => v.value),
      type: 'bar'
    }
  ])
}

const lineOptionsData = reactive<EChartsOption>(lineOptions) as EChartsOption

// 每月销售总额
const getMonthlySales = async () => {
  const data = [
    { estimate: 100, actual: 120, name: 'analysis.january' },
    { estimate: 120, actual: 82, name: 'analysis.february' },
    { estimate: 161, actual: 91, name: 'analysis.march' },
    { estimate: 134, actual: 154, name: 'analysis.april' },
    { estimate: 105, actual: 162, name: 'analysis.may' },
    { estimate: 160, actual: 140, name: 'analysis.june' },
    { estimate: 165, actual: 145, name: 'analysis.july' },
    { estimate: 114, actual: 250, name: 'analysis.august' },
    { estimate: 163, actual: 134, name: 'analysis.september' },
    { estimate: 185, actual: 56, name: 'analysis.october' },
    { estimate: 118, actual: 99, name: 'analysis.november' },
    { estimate: 123, actual: 123, name: 'analysis.december' }
  ]
  set(
    lineOptionsData,
    'xAxis.data',
    data.map((v) => t(v.name))
  )
  set(lineOptionsData, 'series', [
    {
      name: t('analysis.estimate'),
      smooth: true,
      type: 'line',
      data: data.map((v) => v.estimate),
      animationDuration: 2800,
      animationEasing: 'cubicInOut'
    },
    {
      name: t('analysis.actual'),
      smooth: true,
      type: 'line',
      itemStyle: {},
      data: data.map((v) => v.actual),
      animationDuration: 2800,
      animationEasing: 'quadraticOut'
    }
  ])
}

const getAllApi = async () => {
  await Promise.all([getCount(), getUserAccessSource(), getWeeklyUserActivity(), getMonthlySales()])
  loading.value = false
}

getAllApi()
</script>

<style scoped lang="less">
.wrap {
  background: #fff;
}
.main-content {
  padding-left: 60px;
  padding-bottom: 20px;
  font-size: 14px;
  color: #363636;
  .main-content-line {
    margin-bottom: 20px;
    font-weight: 700;
    font-size: 14px;
    display: flex;
    > div:nth-child(1) {
      width: 120px;
      text-align: right;
      min-width: 96px;
    }
  }
}
.title-cls {
  color: #000;
  font-weight: bold;
  margin-bottom: 20px;
  padding: 0px 10px;
}
.main-content2 {
  display: flex;
  align-items: center;
  justify-content: center;
}
.text-box {
  margin-left: 15px;
  font-size: 22px;
  font-weight: 700;
  color: #333;
}
.do-cls {
  color: #4297b2;
  font-size: 28px;
}
.redioItem {
  width: 20%;
}
.text1 {
  font-size: 12px;
  color: #000;
}
.text2 {
  color: #eb6119;
  font-size: 12px;
}
.titleItem {
  display: flex;
  justify-content: space-between;
}
</style>
