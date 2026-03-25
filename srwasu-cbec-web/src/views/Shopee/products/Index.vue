<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-10 11:00:47
 * @LastEditTime: 2024-03-21 09:40:04
 * @LastEditors: zuoben 1214237256@qq.com
 * @Reference: 
-->
<template>
  <div>
    <el-row :gutter="20" style="width:1640px;margin:auto;">
      <el-col :span="16">
        <img class="banner" :src="bannerImg" />

        <el-card>
          <template #header>
            <div class="card-header">
              <div>
                <h3>待办清单</h3>
              </div>
              <div>您需要处理的事情</div>
            </div>
          </template>
          <el-row>
            <el-col :span="6">
              <el-result title="0" sub-title=" 未付款 " />
            </el-col>
            <el-col :span="6">
              <el-result title="0" sub-title=" 待处理出货 " />
            </el-col>
            <el-col :span="6">
              <el-result title="0" sub-title=" 已处理出货 " />
            </el-col>
            <el-col :span="6">
              <el-result title="0" sub-title=" 待取消 " />
            </el-col>
          </el-row>
          <el-row>
            <el-col :span="6">
              <el-result title="0" sub-title=" 待退货/退款 " />
            </el-col>
            <el-col :span="6">
              <el-result title="0" sub-title=" 已禁止/压制商品 " />
            </el-col>
            <el-col :span="6">
              <el-result title="0" sub-title=" 已售出商品 " />
            </el-col>
            <el-col :span="6">
              <el-result title="0" sub-title=" 接下来的活动 " />
            </el-col>
          </el-row>
        </el-card>
        <br />
        <el-card>
          <template #header>
            <div class="card-header1">
              <div>
                <h3>商业分析</h3>
                <div>已付订单方面的商店数据概述</div>
              </div>
              <div><el-button type="primary" link>更多></el-button></div>
            </div>
          </template>
          <img style="width: 100%;" :src="shangyeImg" />
        </el-card>
        <br />
        <el-card>
          <template #header>
            <div class="card-header1">
              <div>
                <h3>我的行销活动</h3>
                <div>行销工具&促销报名</div>
              </div>
              <div><el-button type="primary" link>更多></el-button></div>
            </div>
          </template>
          <h3>Shopee活动</h3>
          <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick">
            <el-tab-pane label="日历" name="first">
              <!-- <el-date-picker
                v-model="value1"
                type="date"
                placeholder="Pick a day"
                size="large"
              /> -->

              <el-row>
                <el-col :span="10">
                  <el-calendar v-model="value" /></el-col>
                <el-col :span="14">
                  <el-scrollbar height="400px">
                    <p v-for="item in 20" :key="item" class="scrollbar-demo-item">{{ item }}，Low Price Deals - April
                      2024</p>
                  </el-scrollbar>
                </el-col>
              </el-row>
              <!-- <el-empty description="description" /> -->
            </el-tab-pane>
            <el-tab-pane label="商品活动" name="second">
              <el-empty description="description" />
            </el-tab-pane>
            <el-tab-pane label="优惠券活动" name="third">
              <el-empty description="description" />
            </el-tab-pane>
            <el-tab-pane label="Shopee直播" name="fourth">
              <el-empty description="description" />
            </el-tab-pane>
          </el-tabs>
          <h3>热门工具</h3>
          <br />
          <el-row>
            <el-col :span="4">
              <el-result class="result1" title="优惠券" sub-title="在结账时给买家提供优惠券以更低的价格销售且提高订单">
                <template #icon>
                  <el-image :src="voucher" />
                </template>
              </el-result>
            </el-col>
            <el-col :span="5">
              <el-result class="result1" title="折扣促销" sub-title="为您的商品设定折扣以提高销售">
                <template #icon>
                  <el-image :src="discount" />
                </template>
              </el-result>
            </el-col>
            <el-col :span="5">
              <el-result class="result1" title="捆绑优惠" sub-title="通过提供商品套装折扣以提高每个订单的平均消费">
                <template #icon>
                  <el-image :src="bundle" />
                </template>
              </el-result>
            </el-col>
            <el-col :span="5">
              <el-result class="result1" title="店铺限时抢购" sub-title="创建限时折扣优惠以提高您商店的商品销售">
                <template #icon>
                  <el-image :src="shopFlash" />
                </template>
              </el-result>
            </el-col>
            
            <el-col :span="4">
              <el-result class="result1" title="关注礼" sub-title="通过奖励新粉丝优惠券以吸引买家关注您的商店">
                <template #icon>
                  <el-image :src="follow" />
                </template>
              </el-result>
            </el-col>
          </el-row>
        </el-card>
        <br />
        <el-card>
          <template #header>
            <div class="card-header1">
              <div>
                <h3>表现</h3>
                <div>表现将反映商店的各种指标质量</div>
              </div>
              <div><el-button type="primary" link>更多></el-button></div>
            </div>
          </template>
          <h3>Shopee活动</h3>
          <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick">
            <el-tab-pane label="违反上架规范" name="first">
              <el-table :data="tableData" style="width: 100%">
                <el-table-column prop="name" label="指标" />
                <el-table-column prop="address" label="我的商店" />
                <el-table-column prop="date" label="目标" />
              </el-table>
            </el-tab-pane>
            <el-tab-pane label="订单完成率" name="second">
              <el-empty description="description" />
            </el-tab-pane>
            <el-tab-pane label="客服" name="third">
              <el-empty description="description" />
            </el-tab-pane>
            <el-tab-pane label="买家满意度" name="fourth">
              <el-empty description="description" />
            </el-tab-pane>
          </el-tabs>
        </el-card>
        <br />
        <el-card>
          <template #header>
            <div class="card-header1">
              <div>
                <h3>计分</h3>
                <div>卖家计分为一个管理商场运营表现的制度，以公平和透明的方式鼓励良好的卖家表现</div>
              </div>
              <div><el-button type="primary" link>更多></el-button></div>
            </div>
          </template>
          <img style="width: 100%;" :src="jifen" />
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card style="max-width: 480px">
          <template #header>
            <div class="card-header1">
              <div>
                <h3>公告</h3>
              </div>
              <div><el-button type="primary" link>更多></el-button></div>
            </div>
          </template>
          <img style="width: 100%;" :src="gonggaoImg" />
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script lang="ts" setup>
// import webImg from '@/assets/imgs/tiktok/1707120455016.jpg'
import bannerImg from '@/assets/imgs/shopee/1710748510421.jpg'
import gonggaoImg from '@/assets/imgs/shopee/1710752098500.jpg'
import shangyeImg from '@/assets/imgs/shopee/1710752333811.jpg'


import voucher from '@/assets/imgs/shopee/voucher.png'
import discount from '@/assets/imgs/shopee/discount.png'
import bundle from '@/assets/imgs/shopee/bundle.png'
import shopFlash from '@/assets/imgs/shopee/shop-flash-sale.png'
import follow from '@/assets/imgs/shopee/follow-prize.png'

import jifen from '@/assets/imgs/shopee/1710754103043.jpg'
// import { QuestionFilled, Bottom, ArrowRightBold, Edit } from '@element-plus/icons-vue'

defineOptions({ name: 'AccountInfo' })

const activeName = ref('first')
const radio1 = ref('Today')
const handleClick = (tab: TabsPaneContext, event: Event) => {
  console.log(tab, event)
}
const tableData = [
  {
    date: '0',
    name: '严重违规商品',
    address: '0',
  },
  {
    date: '≤10.00%',
    name: '预购商品的 %',
    address: '0.00%',
  },
  {
    date: '2016-05-04',
    name: '违反其他上架规范',
    address: '1',
  },
]
</script>

<style scoped lang="less">
.banner {
  margin-bottom: 10px;
  width: 100%;
}

:deep(.el-card__header) {
  border: none;
}

.card-header div:nth-child(2) {
  font-size: 12px;
  line-height: 0px;
}

:deep(.el-result__icon) {
  display: none;
}

:deep(.el-result) {
  padding-top: 0px;
}

.card-header1 {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

:deep(.result1 .el-result__icon) {
  display: block;
  width: 56px;
}

:deep(.el-calendar-table .el-calendar-day) {
  height: auto;
}

.scrollbar-demo-item {
  display: flex;
  align-items: center;
  justify-content: flex-start;
  height: 50px;
  margin: 10px;
  text-align: center;
  border-radius: 4px;
  // background: var(--el-color-primary-light-9);
  // color: var(--el-color-primary);
}
</style>
