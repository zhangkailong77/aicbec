<template>
  <div class="paymentway">
    <div class="paymentway-header">
      <div class="paymentway-home" @click="home">首页</div>
      <span>></span>
      <div>存款方式</div>
    </div>
    <div class="paymentway-container">
      <div class="paymentway-titview">
        <div>存款方式</div>
      </div>
      <div class="paymentway-content" v-if="depositFlag">
        <div class="paymentway-box left">
          <div class="paymentway-card">银行卡</div>
          <div class="paymentway-car">
            <div class="cardiv">
              <div v-if="imgsFlag">{{ info?.creditCard.replace(/(\d{4})\d{8,11}(\d{4})/, "$1***********$2") }}</div>
              <div v-else>{{ info?.creditCard }}</div>
            </div>
            <div @click="onimgs">
              <img class="imgs" v-if="imgsFlag" src="@/assets/imgs/amaz/show.png" />
              <img class="imgs" v-else src="@/assets/imgs/amaz/hide.png" />
            </div>
          </div>
          <div class="btn" @click="replaceDeposit">替换存款方式</div>
        </div>
        <div class="paymentway-box">
          <div class="paymentway-title">所在国家地区</div>
          <div>{{ info?.identityCountry }}</div>
          <div class="paymentway-title">账户持有人姓名</div>
          <div>{{ info?.cardholder }}</div>
        </div>
        <div class="paymentway-box">
          <div class="paymentway-title">分配的商城</div>
          <div class="paymentway-shop">
            <img class="imgs" :src="info?.countryImg" />
            <div class="paymentway-txt">{{ info?.companyName }}</div>
          </div>
        </div>
      </div>
      <div v-else>
        <div class="paymentway-content deposit">
          <div class="div">
            <div class="tit">用于亚马逊配送</div>
            <div class="div-content">
              <img class="img" :src="info?.countryImg" />
              <p>{{ info?.url }}</p>
            </div>
          </div>
          <div class="div">
            <div class="tit">当前存款方法:</div>
            <div class="div-content">
              <div class="content-div">
                <p class="p">银行卡账户</p>
                <p>{{ info?.creditCard.replace(/(\d{4})\d{8,11}(\d{4})/, "$1***********$2") }}</p>
              </div>
              <div class="content-div">
                <p class="p">银行所在国家/地区</p>
                <p>{{ info?.country }}</p>
                <p class="p">账户持有人姓名</p>
                <p>{{ info?.cardholder }}</p>
              </div>
            </div>
          </div>
        </div>

        <div class="paymentway-content account">
          <div>银行账户</div>
          <div>选择您要分配的存款方式</div>
          <div>{{ info?.creditCard.replace(/(\d{4})\d{8,11}(\d{4})/, "$1***********$2") }}</div>
        </div>

        <div class="paymentway-content box">
          <p class="title">识别您的银行账户</p>
          <p>为防止滥用您的银行账户，您需要验证末尾数字为{{ info?.creditCard.slice(-4) }}的账户详情，并提供完整的账号。</p>
          <p class="tit">银行账号</p>
          <el-input class="input" v-model="oldCardNum" placeholder="请输入旧卡号" />
        </div>

        <div class="paymentway-content box">
          <p class="title">输入新的银行卡号</p>
          <p>请务必提供完整并且正常的的账号。</p>
          <p class="tit">银行账号</p>
          <el-input class="input" v-model="newCardNum" placeholder="请输入新卡号" />
        </div>
        <div class="card-foter">
          <div @click="cancel">取消</div>
          <div @click="confirm">设置存款方式</div>
        </div>
      </div>
    </div>
    <foter />
  </div>
</template>

<script lang="ts" setup>
import { useRouter, useRoute } from "vue-router"
import { onMounted, ref } from "vue"
import foter from "@/views/Amazon/foter/foter.vue"
import { updateInfo, accountInfo } from '@/api/amazon/index.ts'
import { ElNotification } from 'element-plus'
import { useUserStore } from '@/store/modules/user'
const store = useUserStore()
const router = useRouter()
const route = useRoute()
const depositFlag = ref(true)
const imgsFlag = ref(true);
const oldCardNum = ref(); //旧的银行卡号
const newCardNum = ref(); //新的银行卡号

const info = ref()

async function init() {
  try {
    const result = accountInfo({ uid: store.user.id })
    const data = await result; // 解析响应数据
    info.value = data; // 将结果存储到响应式变量中
  } catch (error) {
    console.error('Error fetching data:', error);
  }
}

onMounted(() => {
  init()
})

//替换存款方式
const replaceDeposit = () => {
  depositFlag.value = false;
}

//取消
const cancel = () => {
  depositFlag.value = true;
}

//设置存款方式
const confirm = async () => {
  if (!oldCardNum.value) {
    ElNotification.error({
      title: '错误',
      message: '请输入旧卡号',
    })
    return
  } else if (oldCardNum.value != info.value.creditCard) {
    ElNotification.error({
      title: '错误',
      message: '请确保旧卡号输入正确',
    })
    return
  } else if (!newCardNum.value) {
    ElNotification.error({
      title: '错误',
      message: '请输入新卡号',
    })
    return
  } else if (!/^\d{16,19}$/.test(newCardNum.value)) {
    ElNotification.error({
      title: '错误',
      message: '请输入16位或17位或19位银行卡号',
    })
    return
  } else {
    const result = await updateInfo({
      id: info.value.id,
      creditCard: newCardNum.value,
    })
    if (result) {
      ElNotification.success({
        title: '成功',
        message: '成功修改银行卡',
      })
      setTimeout(() => {
        depositFlag.value = true;
        init()
      }, 500)
      return
    } else {
      console.log("失败")
    }
  }
}

const home = () => {
  router.go(-1)
}

const onimgs = () => {
  imgsFlag.value = !imgsFlag.value
}

</script>

<style scoped>
.paymentway {
  padding: 10px 20px;
}

.paymentway-header {
  display: flex;
  align-items: center;
  font-size: 15px;
}

.paymentway-home {
  font-weight: 600;
  cursor: pointer;
}

.paymentway-header span {
  margin: 0 5px;
}

.paymentway-container {
  width: 70%;
}

.paymentway-titview {
  display: flex;
  padding: 10px 0;
  font-size: 13px;
  justify-content: space-between;
  border-bottom: 1px solid #ddd;
}

.paymentway-content {
  display: flex;
  margin-top: 30px;
  border: 1px solid #ddd;
  border-radius: 5px;
}

.paymentway-content .paymentway-box {
  flex: 1;
  padding: 15px;
}

.paymentway-car {
  display: flex;
  justify-content: space-between;
}

.paymentway-card {
  margin-bottom: 10px;
  font-size: 20px;
  font-weight: 500;
}

.paymentway-car .cardiv {
  font-size: 18px;
}

.paymentway-car .imgs {
  width: 20px;
}

.paymentway-content .left .btn {
  margin-top: 10px;
  font-size: 13px;
  line-height: 40px;
  text-align: center;
  cursor: pointer;
  background: #e0e0e0;
}

.paymentway-box div {
  /* font-size: 13px; */
}

.paymentway-title {
  font-size: 18px;
  color: #767676;
}

.paymentway-shop {
  display: flex;
}

.paymentway-shop {
  margin-top: 10px;
}

.imgs {
  width: 60px;
}

.paymentway-txt {
  margin-left: 10px;
  font-size: 15px;
}

.deposit {
  padding: 30px 10px;
}

.deposit .div {
  flex: 1;

}

.deposit .div .tit {
  padding-bottom: 10px;
  font-size: 20px;
  border-bottom: 1px solid #d1d1d1;
}

.deposit .div:first-child {
  margin-right: 20px;
}

.deposit .div .div-content {
  display: flex;
  margin-top: 10px;
}

.div-content .img {
  width: 100px;
  margin-right: 20px;
}

.div-content p {
  margin: 0;
  font-size: 20px;
}

.div-content .content-div {
  flex: 1;
}

.content-div p {
  margin: 0;
  margin-top: 10px;
}

.content-div .p {
  color: #767676;
}

.account {
  display: flex;
  flex-direction: column;
}

.account div {
  padding: 30px 20px;
  font-size: 20px;
  border-bottom: 1px solid #d1d1d1;
}

.account div:first-child {
  background: #dfdddd;
}

.account div:last-child {
  font-size: 15px;
  color: rgb(70 173 213);
  border-bottom: none
}

.box {
  display: flex;
  padding: 30px 20px;
  background: #dfdddd;
  flex-direction: column;
}

.box p {
  margin: 0;
}

.box p.title {
  font-size: 23px;
  font-weight: 500;
}

.box p.tit {
  margin-top: 20px;
  font-size: 19px;
  color: #626060;
}

.box .input {
  margin-top: 10px;
}

.card-foter {
  display: flex;
  padding: 0 100px;
  margin: 50px 0 20px;
  box-sizing: border-box;
}

.card-foter div {
  flex: 1;
  height: 50px;
  line-height: 50px;
  text-align: center;
  cursor: pointer;
}

.card-foter div:first-child {
  margin-right: 50px;
  background: #e0e0e0
}

.card-foter div:last-child {
  background: #febd69;
}
</style>