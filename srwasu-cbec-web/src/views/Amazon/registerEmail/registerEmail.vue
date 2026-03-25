<template>
  <div class="wrap">
    <div class="wrap-box">
      <div class="headerlogo">
        <img class="logo" src="@/assets/imgs/amaz/registerlogo.png" />
      </div>
      <div class="tab-box">
        <div class="tab-div-tit">验证电子邮箱地址</div>
        <div class="tab-div-tisp">为验证您的email，我们向2112@qq.com发送了一个验证码</div>
        <div class="tab-line">
          <span class="span">输入验证码</span>
          <el-input v-model="yzcode" placeholder="请输入验证码" />
        </div>
        <div class="create-btn" @click="createAccount">创建您的 Amazon 账户</div>
        <div class="tab-foter">
          创建账户，即视为您同意遵守 Amazon 的<span>使用条件</span>和<span>隐私声明。</span>
        </div>
        <div class="yazheng" @click="retrieve">重新发送验证码</div>
      </div>
      <div class="foter">
        <div class="foter-header">
          <span>使用条件</span>
          <span>隐私声明</span>
          <span>帮助</span>
        </div>
        <div class="foter-tisp">版权所有 © 1999-2021 年，亚马逊公司或其附属公司</div>
      </div>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ElNotification, ElMessage } from 'element-plus'
import { useRoute } from 'vue-router'
import { onMounted, ref } from 'vue'
const route = useRoute()
const router = useRouter()
console.log(route.query)

const yzcode = ref('')
const randomCode = ref('')

//随机生成6位验证码
const generateRandomCode = () => {
  let code = ''
  for (let i = 0; i < 6; i++) {
    code += Math.floor(Math.random() * 10) // 生成一个0到9之间的随机数字
  }
  return code
}

onMounted(() => {
  // 调用函数生成随机验证码
  randomCode.value = generateRandomCode()
  yzcode.value = randomCode.value
  ElNotification({
    title: '已向您的邮箱发送了一条验证码',
    type: 'success'
  })
})

//重新获取验证码
const retrieve = () => {
  ElNotification({
    title: '已向您的邮箱发送了一条验证码',
    type: 'success'
  })
  randomCode.value = generateRandomCode()
  yzcode.value = randomCode.value
}

const createAccount = () => {
  if (randomCode.value != yzcode.value) {
    ElMessage.error('验证码错误')
    return
  }
  router.push({
    path: '/registerSuccess'
  })
}
</script>

<style scoped>
.wrap {
  width: 100%;
  height: 100vh;
  margin: 0 auto;
  overflow-y: scroll;
}

.wrap-box {
  display: flex;
  width: 380px;
  height: auto;
  padding: 50px 0;
  margin: auto;
  box-sizing: border-box;
  flex-direction: column;
  align-items: center;
  justify-content: center;
}

.headerlogo {
  display: flex;
  flex-direction: row;
  align-items: center;
  justify-content: center;
}

.logo {
  height: 30px;
}

.tab-box {
  width: 100%;
  padding: 20px 10px;
  margin-top: 20px;
  border: 1px solid #ddd;
  box-sizing: border-box;
}

.tab-div-tit {
  font-size: 20px;
}

.tab-div-tisp {
  margin: 20px 0;
  font-size: 12px;
}

.tab-line {
  margin-top: 10px;
}

.tab-line .span {
  font-size: 12px;
}

.create-btn {
  width: 100%;
  height: 30px;
  padding: 5px 0;
  margin-top: 30px;
  font-size: 12px;
  line-height: 30px;
  text-align: center;
  cursor: pointer;
  background: #febd69;
}

.tab-foter {
  margin-top: 10px;
  font-size: 12px;
}

.tab-foter span {
  color: #aaa;
}

.yazheng {
  padding: 20px 0;
  font-size: 13px;
  color: #0066c0;
  text-align: center;
  cursor: pointer;
}

.foter {
  padding: 30px 0;
}

.foter-header {
  display: flex;
  font-size: 13px;
  color: #999;
  flex-direction: row;
  align-items: center;
  justify-content: center;
}

.foter-header span:nth-child(2) {
  margin: 0 30px;
}

.foter-tisp {
  margin-top: 20px;
  font-size: 12px;
}
</style>
