<template>
  <div>
    <div class="phone-number-input">
      <img src="../../../assets/imgs/ozon/imgId.png" class="logo" />
      <h2>输入电子邮件</h2>
      <p>我们已将验证码发送到<br />
        {{ emailNumber }}邮箱。 </p>
      <div class="input-group">
        <OzonCustomInput label="验证码" v-model="code" type="tel" error-message="请输入验证码" required />
      </div>
      <button @click="submitPhoneNumber" class="submit-button">登录</button>
      <div class="links" style="width: 350px;">
        <p style="text-align: center;">
          点击该按钮表示您同意使用Ozon服务的<text style="color: #007bff;">条款</text>和个人数据<text style="color: #007bff;">处理</text>的条款
        </p>
        <a href="#" class="email-login-link">返回主页</a>
      </div>
    </div>
    <div class="bottom-links">
      <div style="margin: 0 18px 0 0;">Ozon ID 是什么？</div>
      <div>开始使用 Ozon 卖家</div>
    </div>
  </div>
</template>

<script lang="ts" setup>
import OzonCustomInput from '@/views/Ozon/components/OzonCustomInput.vue'
import { ref } from 'vue'
import { useRouter, } from 'vue-router'

const router = useRouter()


const emailNumber = ref('')
const code = ref('')


const generateRandomNumber = () => {
  return Math.floor(100000 + Math.random() * 900000).toString()
}
code.value = generateRandomNumber()

const submitPhoneNumber = () => {
  router.push({
    name: 'codeLogin',
  })
}

</script>

<style scoped>
.phone-number-input {
  max-width: 400px;
  padding: 20px 40px;
  margin: 0 auto 20px;
  margin-bottom: 20px;
  border: 1px solid rgb(204 214 228 / 60%);
  border-radius: 25px;
  box-shadow: 0 0 10px rgb(0 0 0 / 10%);
  box-shadow: none;
}

.logoImg {
  width: 230px;
  margin: 10px 20px;
}

.logo {
  width: 150px;
  margin-bottom: 20px;
}

h2 {
  margin-bottom: 10px;
  font-size: 24px;
}

p {
  margin-bottom: 28px;
  font-size: 16px;
  line-height: 24px;
  letter-spacing: .2px;
}

.input-group {
  display: flex;
  align-items: center;
  margin-bottom: 20px;
}

.country-code {
  width: 100px;
  margin-right: 10px;
}

.phone-number {
  flex: 1;
  padding: 10px;
  border: 1px solid #ccc;
  border-radius: 5px;
}

.submit-button {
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

.or-divider {
  position: relative;
  margin-bottom: 20px;
  text-align: center;
}

.or-divider span {
  position: relative;
  z-index: 1;
  padding: 0 10px;
  background-color: white;
}

.or-divider::before,
.or-divider::after {
  position: absolute;
  top: 50%;
  width: calc(50% - 50px);
  height: 1px;
  background-color: #ccc;
  content: '';
}

.or-divider::before {
  left: 0;
}

.or-divider::after {
  right: 0;
}

.apple-login,
.gosuslugi-login {
  width: 100%;
  padding: 12px 20px;
  margin-bottom: 10px;
  font-size: 17px;
  font-weight: 600;
  color: white;
  cursor: pointer;
  background-color: black;
  border: none;
  border-radius: 5px;
}

.apple-icon,
.gosuslugi-icon {
  width: 20px;

}

.email-login-link,
.forgot-password-link {
  display: block;
  margin-bottom: 10px;
  color: #007bff;
  text-align: center;
  text-decoration: none;
}

.bottom-links {
  display: flex;
  max-width: 400px;
  padding-right: 40px;
  margin: 0 auto;
  margin-bottom: 50px;
  font-size: 14px;
  color: #005bff;
  cursor: pointer;
  justify-content: flex-end;
}

.bottom-links div:hover {
  text-decoration: underline;
}
</style>