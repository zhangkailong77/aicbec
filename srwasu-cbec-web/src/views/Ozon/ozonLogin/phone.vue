<template>
  <div>
    <div class="phone-number-input">
      <img src="../../../assets/imgs/ozon/imgId.png" class="logo" />
      <h2>输入电话号码</h2>
      <p>我们会向您发送验证码或给您打电话。您无需接听电话。验证码可以发送到电子邮件或短信。</p>
      <div class="input-group">
        <select v-model="countryCode" class="country-code">
          <option value="+86">+86</option>
          <!-- Add more country codes here -->
        </select>
        <OzonCustomInput label="电话号码" v-model="phoneNumber" type="tel" error-message="请输入电话号码" required />
      </div>
      <button @click="submitPhoneNumber" class="submit-button">登录</button>
      <div class="or-divider">
        <span>或</span>
      </div>
      <button class="apple-login">
        <img src="@/assets/imgs/ozon/ion.png" class="apple-icon" />
        从Apple登录
      </button>
      <button class="gosuslugi-login" style="color: #000;background-color: #fff;">
        <img src="@/assets/imgs/ozon/ion1.png" class="gosuslugi-icon" />
        用 Gosuslugi (政府服务网站) 登录
      </button>
      <div class="links">
        <a href="#" class="email-login-link">使用邮箱登录</a>
        <a href="#" class="forgot-password-link">无法登录</a>
      </div>
    </div>
    <div class="bottom-links">
      <div style="margin: 0 18px 0 0;">Ozon ID 是什么？</div>
      <div>开始使用 Ozon 卖家</div>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import OzonCustomInput from '@/views/Ozon/components/OzonCustomInput.vue'
import { ozonLoginApi, getOzonUserApi } from '@/api/ozon/warehouse/index'
const router = useRouter()
const countryCode = ref('+86')
const phoneNumber = ref('')

const TeamInfo = JSON.parse(localStorage.getItem('TeamInfo') as string)
const submitPhoneNumber = async () => {
  let res = await ozonLoginApi({
    storeId: TeamInfo.storeId,
    matchId: TeamInfo.matchId,
    phone: phoneNumber.value
  })
  // 获取团队创建的信息 如没有则注册 若有直接登录
  let res1 = await getOzonUserApi({
    storeId: TeamInfo.storeId,
    matchId: TeamInfo.matchId,
  })
  if (res1 == null) {
    let data = {
      phone: phoneNumber.value,
      code: res
    }
    localStorage.setItem('userInfo', JSON.stringify(data))
    router.push({
      name: 'emailLogin',
    })
  } else {
    // console.log(res1)
    localStorage.setItem('userInfo', JSON.stringify({
      ...res1,
      phone: phoneNumber.value,
      code: res
    }))
    router.push({
      name: 'codeLogin',
    })
  }


}
</script>

<style scoped>
.phone-number-input {
  max-width: 400px;
  padding: 20px 40px;
  margin: 0 auto;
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