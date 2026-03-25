<template>
  <div>
    <div class="phone-number-input">
      <img src="../../../assets/imgs/ozon/imgId.png" class="logo" />
      <h2>请完成注册</h2>
      <p>Ozon ID +86{{ phone }}</p>
      <p>您需要填写缺乏的信息。</p>

      <div class="input-group">
        <OzonCustomDrop
v-model="registereCountry" label="注册国家" :options="countryOptions" required
          error-message="请选择注册国家" />
      </div>

      <div class="input-group">
        <OzonCustomInput
v-model="creditCode" label="统一社会信用代码（中国大陆）/注册证明书编号" type="text" required
          error-message="请输入统一社会信用代码" />
      </div>

      <div class="input-group">
        <OzonCustomInput v-model="country" label="企业法定名称" type="text" required error-message="请输入企业法定名称" />
      </div>

      <div class="input-group">
        <OzonCustomInput v-model="storeName" label="店铺名称" type="text" required error-message="请输入店铺名称" />
      </div>

      <div class="input-group">
        <OzonCustomInput v-model="email" label="收取通知的电子邮箱" type="email" required error-message="请输入电子邮箱" />
      </div>

      <button @click="submitForm" class="submit-button">继续</button>

      <p class="notice">注册后将无法更改国家/地区。如果您想在其他国家/地区开设店铺，请创建一个新的个人账户。</p>
    </div>
    <div class="footer-links">
      <select v-model="language" class="language-select">
        <option value="zh-CN">中文(简体)</option>
      </select>
      <a href="#" class="help-center-link">帮助中心</a>
      <a href="#" class="privacy-policy-link">个人信息处理的条件</a>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import OzonCustomInput from '@/views/Ozon/components/OzonCustomInput.vue'
import OzonCustomDrop from '@/views/Ozon/components/OzonCustomDrop.vue'
import { ozonUserLoginApi } from '@/api/ozon/warehouse/index'
const router = useRouter()

let userInfo = JSON.parse(localStorage.getItem('userInfo') as string)
const TeamInfo = JSON.parse(localStorage.getItem('TeamInfo') as string)
const phone = ref(userInfo.phone as string)
const email = ref(userInfo.email as string)

const registereCountry = ref('中国')
const creditCode = ref('')
const country = ref('')
const storeName = ref('')
const language = ref('zh-CN')

// 定义下拉选项
const countryOptions = [
  { label: '中国', value: '中国' },
  // 可以添加更多国家选项
]



const submitForm = async () => {
  console.log(userInfo)
  const userId = Number(localStorage.getItem('userId'))
  // 提交表单逻辑
  let data = {
    "userId": userId,
    "phone": phone.value, //电话
    "nickName": userInfo.nickName,//姓名
    "email": email.value,//邮箱
    "registereCountry": registereCountry.value,//注册国家
    "country": country.value,//企业法定名称
    "creditId": creditCode.value,//统一社会信用代码
    "storeName": storeName.value,//店铺名称
    "storeId": TeamInfo.storeId,
    "matchId": TeamInfo.matchId
  }
  console.log(data)
  let res = await ozonUserLoginApi(data)
  localStorage.removeItem('userId')
  localStorage.setItem('userInfo', JSON.stringify(res))
  router.push('/ozonHome/homePage')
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
  width: 100%;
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

.notice {
  margin-top: 20px;
  font-size: 14px;
  line-height: 1.5;
  color: #666;
}

.footer-links {
  display: flex;
  justify-content: center;
  gap: 20px;
  margin-top: 20px;
}

.language-select {
  padding: 5px;
  border: 1px solid #ddd;
  border-radius: 4px;
}

.help-center-link,
.privacy-policy-link {
  font-size: 14px;
  color: #005bff;
  text-decoration: none;
}
</style>