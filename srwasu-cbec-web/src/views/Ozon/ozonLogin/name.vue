<template>
  <div>
    <div class="phone-number-input">
      <img src="../../../assets/imgs/ozon/imgId.png" class="logo" />
      <div style="display: flex;">
        <img src="../../../assets/imgs/ozon/nameImg.png" style="width: 26px;height: 26px;margin: auto 0;" />
        <p style="margin: auto 20px;">+86 {{ phone }}</p>
      </div>

      <h2>填写您的信息</h2>
      <p>要继续，请填写缺乏的信息。 </p>
      <div class="input-group">
        <OzonCustomInput v-model="name1" type="text" label="名字" required error-message="请输入名字" />
      </div>

      <div class="input-group">
        <OzonCustomInput v-model="name2" type="text" label="姓" required error-message="请输入姓" />
      </div>


      <button @click="submitPhoneNumber" class="submit-button">继续</button>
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

const router = useRouter()
let userInfo = JSON.parse(localStorage.getItem('userInfo') as string)
const phone = ref(userInfo.phone as string)
const name1 = ref('')
const name2 = ref('')

const submitPhoneNumber = () => {
  let nickName = name2.value  + name1.value
  userInfo.nickName = nickName
  localStorage.setItem('userInfo', JSON.stringify(userInfo))
  router.push({
    name: 'userMes',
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