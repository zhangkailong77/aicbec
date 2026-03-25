<template>
  <div class="advert">
    <div class="advert-header">
      <div class="advert-home" @click="home">优惠券列表</div>
      <span>></span>
      <div>优惠券详情</div>
    </div>
    <div class="advert-container">
      <div>
        <div class="advert-title">优惠券</div>
        <div class="advert-box">
          <div class="adver-box-header">设置</div>
          <div class="adver-box-content">
            <div class="adver-box-line">
              <div class="tit">优惠券名称:</div>
              <div class="txt">{{ info?.name }}</div>
            </div>
            <div class="adver-box-line">
              <div class="timer-div">
                <div class="tit">开始时间:</div>
                <div class="timer">{{ info?.startTime }}</div>
              </div>
              <div class="timer-div">
                <div class="tit">结束时间:</div>
                <div class="timer">{{ info?.endTime }}</div>
              </div>
            </div>
            <div class="adver-box-line">
              <div class="tit">预算:</div>
              <div class="txt">{{ info?.budget }}</div>
            </div>
            <div class="adver-box-line">
              <div class="tit">优惠券条件:</div>
              <div class="txt">
                <span v-if="info?.discountCondition == 0">只能使用一次</span>
                <span v-if="info?.discountCondition == 1">一个优惠券可以多次使用</span>
              </div>
            </div>
            <div class="adver-box-line">
              <div class="tit">折扣方式:</div>
              <div class="txt">
                <span v-if="info?.discountType == 0">百分比折扣</span>
                <span v-if="info?.discountType == 1">现金折扣</span>
              </div>
            </div>
            <div class="adver-box-line">
              <div class="tit">折扣面额:</div>
              <div v-if="info?.discountType == 0">{{ info?.percentDiscount }}%</div>
              <div v-if="info?.discountType == 1">{{ info?.cashDiscount }}$</div>
            </div>
            <div class="adver-box-line">
              <div class="tit">主关键词:</div>
              <div class="txt">{{ info?.keyword }}</div>
            </div>
            <div class="adver-box-line">
              <div class="tit">优惠券可领取的群体:</div>
              <div class="txt">
                <span v-if="info?.couponGroup == 0">所有卖家</span>
                <span v-if="info?.couponGroup == 1">所有买家</span>
                <span v-if="info?.couponGroup == 2">学术</span>
                <span v-if="info?.couponGroup == 3">家庭用户</span>
              </div>
            </div>
          </div>
        </div>
      </div>
      <div>
        <div class="advert-box">
          <div class="adver-box-shop">
            <div class="adver-box-shop-header">已添加{{ info?.goodsCouponsRespVOS.length }}件商品</div>
            <div class="adver-box-shop-content" v-for="(item, index) in info?.goodsCouponsRespVOS" :key="index">
              <img class="imgs" :src="item.goodsImg" />
              <div>
                <div class="adver-box-title">{{ item.goodsTitle }}</div>
                <div class="adver-box-foter">
                  <div class="price">${{ item.goodsPrice }}</div>
                  <div class="inventory">库存:{{ item.goodsStock }}</div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ref, reactive, onMounted } from 'vue'
import ElementPlus from 'element-plus'
import { useRouter, useRoute } from 'vue-router'
import { couponsDetail } from '@/api/amazon/index.ts'

const router = useRouter()
const route = useRoute()
const info = ref()
console.log(route.query)

async function init() {
  const result = await couponsDetail({ id: route.query.id })
  info.value = result
  console.log(result)
}

onMounted(async () => {
  init()
})

const home = () => {
  router.go(-1)
}
</script>

<style scoped>
.advert {
  padding: 10px 20px;
}

.advert-header {
  display: flex;
  align-items: center;
  font-size: 15px;
}

.advert-home {
  font-weight: 600;
  cursor: pointer;
}

.advert-header span {
  margin: 0 5px;
}

.advert-container {
  padding: 40px 30px;
}

.advert-title {
  font-size: 12px;
}

.advert-box {
  margin: 20px 50px;
  border: 1px solid #ddd;
}

.adver-box-header {
  padding: 20px;
  font-size: 12px;
  border-bottom: 1px solid #ddd;
}

.adver-box-content {
  padding: 20px 40px;
}

.adver-box-line {
  display: flex;
  align-items: center;
  margin-bottom: 30px;
}

.adver-box-line .tit {
  margin-right: 15px;
}

.timer-div {
  display: flex;
  align-items: center;
}

.timer-div .tit {
  margin-right: 15px;
}

.timer-div .timer {
  font-size: 12px;
}

.adver-box-content .tit {
  width: 120px;
  font-size: 12px;
  font-weight: 600;
  text-align: right;
}

.adver-box-content .txt {
  font-size: 12px;
}

.adver-box-shop {
  font-size: 12px;
}

.adver-box-shop-header {
  padding: 20px;
  border-bottom: 1px solid #ddd;
}

.adver-box-shop-content {
  display: flex;
  align-items: center;
  padding: 20px;
  border-bottom: 1px solid #ddd;
}

.adver-box-shop-content .imgs {
  height: 100px;
  margin-right: 20px;
}

.adver-box-shop .adver-box-shop-content:last-child {
  border-bottom: none;
}

.adver-box-title {
  font-size: 12px;
}

.adver-box-foter {
  display: flex;
  margin-top: 20px;
}

.adver-box-foter .price {
  margin-right: 15px;
  color: red;
}

.adver-box-keyword {
  font-size: 12px;
}
</style>
