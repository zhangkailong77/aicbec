<template>
  <div class="advert">
    <div class="advert-header">
      <div class="advert-home" @click="home">广告列表</div>
      <span>></span>
      <div>广告活动详情</div>
    </div>
    <div class="advert-container">
      <div>
        <div class="advert-title">广告活动</div>
        <div class="advert-box">
          <div class="adver-box-header">设置</div>
          <div class="adver-box-content">
            <div class="adver-box-line">
              <div class="tit">广告活动名称:</div>
              <div class="txt">{{ info?.title }}</div>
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
              <div class="tit">每日预算:</div>
              <div class="txt">{{ '$' + info?.dailyBudget }}</div>
            </div>
            <div class="adver-box-line">
              <div class="tit">定位:</div>
              <el-radio>
                自动投放<br />
                亚马逊会根据您的商品信息将您的广告定向到所有相关的买家搜索
              </el-radio>
            </div>
          </div>
        </div>
      </div>
      <div>
        <div class="advert-title">广告组</div>
        <div class="advert-box">
          <div class="adver-box-header">设置</div>
          <div class="adver-box-content">
            <div class="adver-box-line">
              <div class="tit">广告活动名称:</div>
              <div class="txt">{{ info?.groupName }}</div>
            </div>
          </div>
        </div>

        <div class="advert-box">
          <div class="adver-box-header">商品</div>
          <div class="adver-box-shop">
            <div class="adver-box-shop-header">已添加{{ info?.goodsList.length }}件商品</div>
            <div class="adver-box-shop-content" v-for="(item, index) in info?.goodsList" :key="index">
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

        <div class="advert-box">
          <div class="adver-box-header">竞价</div>
          <div class="adver-box-content">
            <div class="adver-box-line">
              <div class="tit">默认竞价:</div>
              <div class="txt">{{ info?.price*1 == 0 ? '自动竞价' : `￥${info?.price}`}}</div>
            </div>
          </div>
        </div>

        <div class="advert-box">
          <div class="adver-box-header">关键词列表</div>
          <div class="adver-box-content">
            <div class="adver-box-keyword">已添加{{ info?.keywordList.length }}个关键词</div>
            <el-table
:data="info?.keywordList" style="width: 100%" :cell-style="{ textAlign: 'center' }"
              :header-cell-style="{ textAlign: 'center' }" border>
              <el-table-column prop="keyword" label="关键词" />
              <el-table-column prop="name" label="匹配类型">
                <span>否定类型</span>
              </el-table-column>
            </el-table>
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
import { advertisesGet } from '@/api/amazon/index.ts'

const route = useRoute()
const router = useRouter()
const info = ref()
const addPrice = computed(()=>{
  return arr => {
     if(arr?.length > 0){
      let newArr = arr.map(itc => {
      return itc?.goodsPrice || 0
    })
    return newArr.reduce((a,b) => {
      return a + b
    })
     }else{
      return 0
     }
  
  }
})
async function init() {
  const res = await advertisesGet({ id: route.query.id })
  info.value = res
}

onMounted(async () => {
  //详情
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
  width: 100px;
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
