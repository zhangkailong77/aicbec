<template>
  <div class="account">
    <div class="account-header">
      <div class="account-home" @click="home">首页</div>
      <span>></span>
      <div>账户信息</div>
    </div>
    <div class="account-titview">
      <div>账户信息</div>
      <div class="zhuce" @click="register">体验企业信息注册流程</div>
    </div>
    <div class="account-content">
      <div>
        <div class="title">商城</div>
        <div class="acount-shop-info">
          <img class="img" :src="info?.countryImg" />
          <div class="text">{{ info?.companyName }}</div>
        </div>
      </div>
      <div class="container">
        <div class="title">商店详细信息</div>
        <div class="acount-shop-detail">
          <div class="tit">显示名称</div>
          <div>{{ info?.storeName }}</div>
        </div>
        <div class="acount-shop-detail">
          <div class="tit">店面链接</div>
          <div>{{ info?.url }}</div>
        </div>
      </div>
      <div>
        <div class="title">客户服务信息</div>
        <div class="acount-shop-detail">
          <div class="tit">电子邮件</div>
          <div>{{ info?.email }}</div>
          <div class="tit">电话</div>
          <div>{{ info?.telephone }}</div>
          <div class="tit">回复电子邮件</div>
          <div>{{ info?.email }}</div>
          <div class="tit">负责人姓名</div>
          <div>{{info?.lastName + info?.firstName  }}</div>
        </div>
      </div>
    </div>

    <foter />
  </div>
</template>

<script lang="ts" setup name="Account">
import { onMounted, ref } from "vue"
import { useRouter } from "vue-router"
import { ElMessage, ElMessageBox } from 'element-plus'
import foter from "@/views/Amazon/foter/foter.vue"
import { accountInfo } from '@/api/amazon/index.ts'
import { useUserStore } from '@/store/modules/user'
const store = useUserStore()
const router = useRouter()
const info = ref();

onMounted(async () => {
  const result = await accountInfo({ uid: store.user.id })
  info.value = result
  console.log("@", result)
})


const home = () => { router.go(-1) }


const register = () => {
  ElMessageBox.confirm(
    '是否要重新体验企业信息注册流程,重新注册后之前数据会被覆盖且无法找回,是否继续',
    '提示',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning',
    }
  ).then(() => {
    router.push('/register')
  })

}

</script>

<style scoped>
.account {
  padding: 10px 20px;
}

.account-header {
  display: flex;
  align-items: center;
  font-size: 15px;
}

.account-home {
  font-weight: 600;
  cursor: pointer;
}

.account-header span {
  margin: 0 5px;
}

.account-titview {
  display: flex;
  padding: 10px 0;
  font-size: 13px;
  justify-content: space-between;
  border-bottom: 1px solid #ddd;
}

.account-titview .zhuce {
  color: #4169e1;
  cursor: pointer;
}

.account-content {
  display: flex;
  padding: 10px;
  margin-top: 10px;
  border: 1px solid #ddd;
  border-radius: 5px;
}

.account-content div {
  flex: 1;
}

.container {
  margin: 0 20px;
}

.account-content div .title {
  padding-bottom: 10px;
  font-size: 13px;
  border-bottom: 1px solid #ddd;
}


.acount-shop-info {
  display: flex;
  flex-direction: row;
  margin-top: 10px;
}

.acount-shop-info .img {
  width: 80px;
  margin-right: 10px;
}

.acount-shop-info .text {
  font-size: 12px;
}

.acount-shop-detail {
  margin-top: 10px;
  font-size: 12px;
}

.acount-shop-detail .tit {
  color: #555;
}

.acount-shop-detail div {
  margin-bottom: 5px;
}
</style>