<template>
  <div>
    <div class="phone-number-input">
      <img src="../../../assets/imgs/ozon/imgId.png" class="logo" />
      <h2>输入验证码</h2>
      <p>我们已将验证码发送到

        {{ phoneNumber }}号码 </p>
      <div class="input-group">
        <OzonCustomInput v-model="codeNumber" type="tel" label="验证码" required error-message="请输入验证码" />
      </div>


      <div class="agreements">
        <label>
          <input type="checkbox" v-model="termsAgreed" />
          我同意Ozon服务的<a href="#">使用条款</a>和个人数据处理条款
        </label><br />
        <label>
          <input type="checkbox" v-model="adAgreed" />
          我同意接收广告性质的信息
        </label>
      </div>
      <div class="content">
        <button @click="submitPhoneNumber" class="submit-button" :disabled="!termsAgreed || !adAgreed">注册</button>
        <div class="links">
          <a href="#">使用邮箱登录</a>
          <a href="#">没有收到验证码？</a>
        </div>
      </div>
    </div>
    <div class="bottom-links">
      <div style="margin: 0 18px 0 0;">Ozon ID 是什么？</div>
      <div>开始使用 Ozon 卖家</div>
    </div>
  </div>


</template>

<script lang="ts" setup>
import { ref, } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import OzonCustomInput from '@/views/Ozon/components/OzonCustomInput.vue'

const router = useRouter()
const route = useRoute()

const phoneNumber = ref(route.params.phone as string)
const codeNumber = ref('')
const termsAgreed = ref(false)
const adAgreed = ref(false)

let userInfo = JSON.parse(localStorage.getItem('userInfo') as string)
codeNumber.value = userInfo.code

const submitPhoneNumber = () => {
  if (userInfo.nickName) {
    router.push('/ozonHome/homePage')
  } else {
    router.push({
      name: 'nameLogin',
    })
  }

}


</script>

<style scoped>
.phone-number-input {
  max-width: 400px;
  padding: 20px 40px;
  margin: 0 auto 20px;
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

.content {
  display: flex;
  flex-direction: column;
  align-items: center;

}

.content p {
  margin-bottom: 10px;
}

.content a {
  color: #007bff;
  text-decoration: none;
}

.content input {
  width: 100%;
  padding: 10px;
  margin-bottom: 20px;
  border: 1px solid #ccc;
  border-radius: 5px;
}

.countdown {
  margin-bottom: 20px;
  color: #6c757d;
}

.agreements label {
  display: block;
  margin-bottom: 10px;
}

.agreements label input {
  margin-right: 10px;
}

.button {
  width: 100%;
  padding: 10px;
  cursor: pointer;
  background-color: #e9ecef;
  border: none;
  border-radius: 5px;
}

.links a {
  display: block;
  margin-top: 20px;
  color: #007bff;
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