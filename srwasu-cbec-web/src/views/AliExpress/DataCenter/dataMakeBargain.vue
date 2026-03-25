<!--
 * @Author: zuoben 1214237256@qq.com
 * @Date: 2024-01-20 09:55:20
 * @LastEditors: zuoben 1214237256@qq.com
 * @LastEditTime: 2024-01-20 14:56:20
 * @FilePath: \srwasu-cbec-web\src\views\AliExpress\DataCenter\dataRealTime.vue
 * @Description: 成交分析
-->

<template>
  <div>
    <el-card class="box-card">
      <div class="title-cls">商铺排名</div>
      <el-divider />
      <p>主营二级行业</p>
      <div class="textBox">
        支付金额超过同行同层级
        <span class="num">35%</span>
      </div>
      <el-row class="tmain">
        <el-col :span="5">第一层级</el-col>
        <el-col :span="5">第二层级</el-col>
        <el-col :span="5">第三层级</el-col>
        <el-col :span="5">第四层级</el-col>
        <el-col :span="4">第五层级</el-col>
      </el-row>
      <div class="main-content main-content2">
        <el-slider v-model="value" :marks="marks" />
      </div>
    </el-card>
    <el-card class="box-card" style="margin-top: 30px">
      <div class="titleItem">
        <div class="title-cls">成交概况</div>
        <div class="title-cls">
          回放日期：
          <el-date-picker
            v-model="value2"
            type="month"
            placeholder="选择月份"
            style="margin-right: 30px; width: 150px"
            size="large"
          />
          <el-button type="danger">搜索</el-button>
        </div>
      </div>
      <el-divider />
      <el-row :gutter="20" justify="space-between">
        <el-col :span="24">
          <el-card class="mb-20px" shadow="hover">
            <el-skeleton :loading="loading" :rows="4" animated>
              <Echart :height="350" :options="lineOptionsData" />
            </el-skeleton>
          </el-card>
        </el-col>
      </el-row>
    </el-card>
    <el-card class="box-card" style="margin-top: 30px">
      <div class="titleItem">
        <div class="title-cls">实时概况</div>
        <div class="title-cls">
          回放日期：
          <el-date-picker
            v-model="value2"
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
            <el-radio label="2" size="large">下单订单数</el-radio>
            <div class="text1">我的：557</div>
            <div class="text2">最高：1036</div>
          </div>
          <div class="redioItem">
            <el-radio label="2" size="large">支付订单数</el-radio>
            <div class="text1">我的：557</div>
            <div class="text2">最高：1036</div>
          </div>
          <div class="redioItem">
            <el-radio label="2" size="large">支付金额</el-radio>
            <div class="text1">我的：557</div>
            <div class="text2">最高：1036</div>
          </div>
          <div class="redioItem">
            <el-radio label="2" size="large">下单卖家数</el-radio>
            <div class="text1">我的：557</div>
            <div class="text2">最高：1036</div>
          </div>
          <div class="redioItem">
            <el-radio label="2" size="large">支付买家数</el-radio>
            <div class="text1">我的：557</div>
            <div class="text2">最高：1036</div>
          </div>
          <div class="redioItem">
            <el-radio label="2" size="large">浏览-下单转化率</el-radio>
            <div class="text1">我的：557</div>
            <div class="text2">最高：1036</div>
          </div>
          <div class="redioItem">
            <el-radio label="2" size="large">加购物车人数</el-radio>
            <div class="text1">我的：557</div>
            <div class="text2">最高：1036</div>
          </div>
          <div class="redioItem">
            <el-radio label="2" size="large">加收藏夹人数</el-radio>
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

interface Mark {
  style: CSSProperties
  label: string
}

type Marks = Record<number, Mark | string>

const buttonRef = ref()
const value = ref(60)
const marks = reactive<Marks>({
  0: '0',
  20: '$1000',
  40: '$5000',
  60: '$10000',
  80: '$50000',
  100: '∞'
})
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
:deep(.el-slider__button-wrapper) {
  display: none;
}
:deep(.el-slider__bar) {
  height: 12px;
  background-color: #b8481e;
}
:deep(.el-slider__runway) {
  height: 12px;
}
:deep(.el-slider__stop) {
  display: none;
}
.tmain {
  padding-left: 60px;
  color: rgb(170, 170, 170);
  font-size: 12px;
  text-align: center;
}
.chartMaxBox {
  width: 3rem;
  position: absolute;
  top: 0;
}
.textBox {
  font-size: 16px;
  background-image: url(data:image/png;base64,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);
  background-size: 100% 100%;
  padding: 30px;
  width: 250px;
  position: relative;
  left: 35%;
}
.num {
  color: rgb(237, 110, 45);
  font-size: 28px;
}
</style>
