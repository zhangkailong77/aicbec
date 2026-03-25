<template>
  <div class="login-register-container">
    <img src="../../../assets/imgs/ozon/logo2.png" class="logo" />
    <div class="form-container">
      <h2>登录和注册</h2>
      <p>请使用您的电话号码登录。如果您还没有个人帐户，可以通过单击下面的按钮进行注册。</p>
      <button class="login-button" @click="goToLogin">登录</button>
      <button class="register-button" @click="goToLogin">注册</button>
    </div>
    <div class="footer-links">
      <select v-model="language" class="language-select">
        <option value="zh-CN">中文(简体)</option>
        <!-- Add more language options here -->
      </select>
      <a href="#" class="help-center-link">帮助中心</a>
      <a href="#" class="privacy-policy-link">个人信息处理的条件</a>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { getTeamInfo as getTeamInfoApi } from "@/api/race/teamMenbers/index";
const router = useRouter()
const language = ref('zh-CN')

// 设置团队ID和比赛ID
onMounted(async () => {
  const res = await getTeamInfoApi()
  const userId = Number(localStorage.getItem('userId'))
  let data = {
    storeId: userId,
    matchId: 0,
  }
  if (res.teamsDO) {
    data.storeId = Number(res.teamsDO.id)
  }
  if (res.schedules) {
    data.matchId = Number(res.schedules.id)
  }
  localStorage.setItem('TeamInfo', JSON.stringify(data))
})
const goToLogin = () => {
  // 导航到登录页面
  router.push({ name: 'phoneLogin' })
}
</script>

<style scoped>
.login-register-container {
  max-width: 448px;
  padding-bottom: 20px;
  margin: 40px auto 0;
  background-color: #f8f9fa;
}

.logo {
  display: block;
  width: 238px;
  margin: 0 auto 32px;
}

.form-container {
  padding: 32px 31px 25px;
  margin-bottom: 26px;
  text-align: center;
  background-color: white;
  border: 1px solid #D4D9E2;
  border-radius: 10px;
  box-shadow: none;
}

h2 {
  margin: 0 0 8px;
  font-size: 28px;
  font-weight: 600;
  line-height: 36px;
  letter-spacing: normal;
  font-variant-numeric: normal;
}

p {
  margin: 0 0 32px;
  font-size: 15px;
  font-weight: 400;
  line-height: 24px;
  letter-spacing: 0;
  color: rgb(0 17 34 / 56%);
  font-variant-numeric: normal
}

.login-button,
.register-button {
  width: 100%;
  padding: 12px 20px;
  margin-bottom: 10px;
  font-size: 17px;
  font-weight: 600;
  color: white;
  cursor: pointer;
  background-color: #005bff;
  border: none;
  border-radius: 5px;
}

.register-button {
  color: #007bff;
  background-color: #e9ecef;
}

.footer-links {
  display: flex;
  justify-content: center;
  margin-top: 20px;
}

.language-select {
  margin-right: 10px;
}

.help-center-link,
.privacy-policy-link {
  margin-left: 10px;
  color: #007bff;
  text-decoration: none;
}
</style>