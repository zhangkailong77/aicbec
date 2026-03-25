<template>
  <div class="mask" v-if="loading" v-loading="loading"></div>
  <div class="index">
    <div class="title">卖家账户信息</div>
    <el-row>
      <div class="index-left">
        <div class="index-welcome">
          <div>欢迎 {{ info?.username }}</div>
          <div class="index-pointer" @click="account">您的卖家资料</div>
        </div>
        <div class="index-status">
          <div class="index-status-header">
            <div>商品状态</div>
            <div class="index-pointer" @click="Holiday">假期设置</div>
          </div>
          <div class="index-status-footer">
            <span v-if="info?.vacation == 0"> 当前商品状态可售（商品在亚马逊在售） </span>
            <span v-if="info?.vacation == 1"> 当前商品状态不可售（商品在亚马逊不可售） </span>
          </div>
        </div>
        <div class="index-status">
          <div class="index-status-header">
            <div>商品状态</div>
          </div>
          <div class="index-box index-border">
            <div class="tit" @click="service">我要开店</div>
            <div>
              <div>专业</div>
              <div v-if="info?.url">({{ info?.url }})</div>
              <div v-else>暂无填写链接</div>
              <div>个人</div>
              <div v-if="info?.url">({{ info?.url }})</div>
              <div v-else>暂无填写链接</div>
            </div>
          </div>
          <div class="index-box">
            <div class="tit" @click="service">亚马逊物流</div>
            <div>
              <div>已注册</div>
              <div>(Amazon.com,Amazon.za)</div>
              <div>(Amazon.com.mx)</div>
            </div>
          </div>
        </div>
      </div>
      <div class="index-center">
        <div class="index-payment">
          <div class="index-payment-header">付款信息</div>
          <div class="index-payment-content">
            <div class="index-pointer" @click="payment">存款方式</div>
            <div>付费方式</div>
          </div>
        </div>
        <div class="index-payment">
          <div class="index-payment-header">业务信息</div>
          <div class="index-payment-content">
            <div class="index-pointer" @click="office">办公地址</div>
            <div class="index-pointer" @click="RegisterAddress">正式注册地址</div>
          </div>
        </div>
        <div class="index-payment">
          <div class="index-payment-header">发货和退货信息</div>
          <div class="index-payment-content">
            <div class="index-pointer" @click="returnGoods">退货信息</div>
            <div class="index-pointer" @click="Distribution">退货地址</div>
          </div>
        </div>
        <div class="index-payment">
          <div class="index-payment-header">税务信息</div>
          <div class="index-payment-content">
            <div class="index-pointer" @click="TaxInformation">税务信息</div>
          </div>
        </div>
      </div>
      <div class="index-right">
        <div class="index-right-box">
          <div class="index-right-header" @click="question">常见问题</div>
          <div class="index-right-content problem" @click="question">Question1</div>
        </div>
        <div class="index-right-box">
          <div class="index-right-header">相关链接</div>
          <div class="index-right-content index-pointer" @click="loginset">登录设置</div>
        </div>
      </div>
    </el-row>
  </div>
</template>

<script lang="ts" setup name="Index">
import { useRouter } from 'vue-router'
import { onMounted, ref } from 'vue'
import { accountInfo, sellersPage } from '@/api/amazon/index.ts'
import { useUserStore } from '@/store/modules/user'
const store = useUserStore()
const router = useRouter()
const loading = ref(true)
const info = ref()

onMounted(async () => {
  loading.value = true
  const result = await sellersPage({ uid: store.user.id })
  console.log(result)
  if (result.list?.length > 0) {
    info.value = await accountInfo({ uid: store.user.id })
    localStorage.setItem('amazonInfo', JSON.stringify(info.value))
    loading.value = false;
  } else {
    router.replace('/register')
  }

})

//卖家资料
const account = () => {
  console.log(router)
  router.push('/amazon/accountInfo')
}

const Holiday = () => {
  router.push({
    path: '/amazon/vacation',
    query: {
      id: info.value.id,
      vacation: info.value.vacation
    }
  })
}

const service = () => {
  router.push('/amazon/myServices')
}

//存款方式
const payment = () => {
  router.push('/amazon/paymentway')
}

//办公地址
const office = () => {
  router.push({
    path: '/amazon/officeAdres',
    query: {
      id: info.value.id
    }
  })
}
//正式注册地址
const RegisterAddress = () => {
  router.push({
    path: '/amazon/RegisterAddress',
    query: {
      id: info.value.id
    }
  })
}

//退货信息
const returnGoods = () => {
  router.push({
    path: '/amazon/ReturnGoods',
    query: {
      id: info.value.id
    }
  })
}

//退货地址
const Distribution = () => {
  router.push({
    path: '/amazon/Distribution',
    query: {
      id: info.value.id
    }
  })
}

//税务信息
const TaxInformation = () => {
  router.push({
    path: '/amazon/TaxInformation',
    query: {
      id: info.value.id
    }
  })
}

//常见问题 question
const question = () => {
  router.push('/amazon/question')
}

//登录设置
const loginset = () => {

  console.log(info.value)
  router.push({
    path: '/amazon/LandingPage',
    query: {
      id: info.value.id,
      email: info.value.email,
      password: info.value.password
    }
  })
}
</script>

<style scoped>
.index {
  padding: 0 20px;
}

.title {
  margin: 10px 0 15px;
  font-size: 13px;
  font-weight: 700;
  color: #e77600;
}

.index-left,
.index-right {
  width: 20%;
}

.index-center {
  flex: 1;
  margin: 0 20px;
}

.index-welcome {
  display: flex;
  justify-content: space-between;
  padding: 10px;
  font-size: 12px;
  border: 1px solid #ddd;
  border-radius: 5px;
}

.index-pointer {
  color: #007185 !important;
  cursor: pointer;
}

.index-status {
  margin-top: 10px;
  border: 1px solid #ddd;
  border-radius: 5px;
}

.index-status-header {
  display: flex;
  padding: 10px;
  font-size: 12px;
  background: #f0f2f2;
  justify-content: space-between;
}

.index-status-footer {
  padding: 10px 0;
  font-size: 12px;
  text-align: center;
}

.index-box {
  display: flex;
  padding: 10px;
  font-size: 13px;
  flex-direction: row;
  justify-content: center;
  align-items: center;
}

.index-box .tit {
  margin-right: 10px;
  font-weight: 600;
  cursor: pointer;
}

.index-status .index-border {
  border-bottom: 1px solid #ddd;
}

.index-payment {
  margin-bottom: 10px;
  border: 1px solid #ddd;
  border-radius: 5px;
}

.index-payment-header {
  padding: 10px;
  font-size: 13px;
  background: #f0f2f2;
}

.index-payment-content {
  display: flex;
  padding: 10px 20px 20px;
  font-size: 13px;
}

.index-payment-content div {
  flex: 1;
}

.index-right-box {
  margin-bottom: 10px;
  border: 1px solid #ddd;
  border-radius: 5px;
}

.index-right-header {
  padding: 10px;
  font-size: 13px;
  background: #f0f2f2;
}

.index-right-content {
  padding: 10px 20px 20px;
  font-size: 13px;
  color: #999;
}

.problem {
  cursor: pointer;
}

.mask {
  position: fixed;
  top: 0;
  left: 0;
  z-index: 999;
  width: 100%;
  height: 100%;
  background: #fff;
}
</style>
