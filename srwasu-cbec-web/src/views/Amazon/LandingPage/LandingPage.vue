<template>
  <div class="login">
    <div class="login-header">
      <div class="login-home" @click="home">首页</div>
      <span>></span>
      <div>登录设置</div>
    </div>
    <div class="login-container">
      <div class="login-titview">
        <div>登录设置</div>
      </div>
      <div class="login-password">
        <div>修改密码</div>
      </div>
      <div class="login-content">
        <div>
          <span class="login-span">原密码</span>
          <el-input class="login-input" v-model="oldPas" disabled placeholder="" />
        </div>
        <div>
          <span class="login-span">新密码</span>
          <el-input class="login-input" v-model="newPas" type="password" placeholder="" />
        </div>
        <div class="login-email">
          <div class="email-account">
            邮箱账号:
            <div class="account">{{ email }}</div>
          </div>
          <div class="login-Code" @click="yzcode">发送验证码</div>
        </div>
        <div class="login-tisp">为了增加安全性，请输入已发送到您邮箱的一次性密码:</div>
        <div style="margin-top: 20px" v-if="flag">
          <span class="login-span">输入一次性密码</span>
          <el-input class="login-input" v-model="yzname" placeholder="" />
        </div>
      </div>
      <div class="login-btn">
        <div class="cancel" @click="home">取消</div>
        <div class="tijiao" @click="submit">提交</div>
      </div>
    </div>
    <foter />
  </div>
</template>

<script lang="ts" setup name="">
import { useRouter, useRoute } from "vue-router"
import { ref, onMounted } from 'vue'
import { updateInfo } from '@/api/amazon/index.ts'
import { ElNotification } from 'element-plus'
import foter from "@/views/Amazon/foter/foter.vue"
const router = useRouter()
const route = useRoute()
const oldPas = ref()
const newPas = ref()
const email = ref()
const id = ref()
const randomCode = ref('')
const yzname = ref()
const flag = ref(false)

onMounted(() => {
  oldPas.value = route.query.password;
  email.value = route.query.email;
})

//随机生成6位验证码
const generateRandomCode = () => {
  let code = '';
  for (let i = 0; i < 6; i++) {
    code += Math.floor(Math.random() * 10); // 生成一个0到9之间的随机数字
  }
  return code;
}


const yzcode = () => {
  flag.value = true
  // 调用函数生成随机验证码
  randomCode.value = generateRandomCode();
  yzname.value = randomCode.value
}

//提交
const submit = async () => {
  if (!newPas.value) {
    ElNotification.error({ title: "请输入新密码!" })
    return
  } else if (!flag.value) {
    ElNotification.error({ title: "请发送验证码" })
    return
  } else if (yzname.value != randomCode.value) {
    ElNotification.error({ title: "验证码错误" })
    return
  }

  const result = await updateInfo({
    id: route.query.id,
    password: newPas.value,
  })
  if (result) {
    ElNotification.success({ title: "修改密码成功" })
    setTimeout(() => {
      router.go(-1)
    }, 500)
    return
  } else {
    console.log("修改失败")
    return
  }
}


const home = () => {
  router.go(-1)
}

</script>

<style scoped>
.login {
  padding: 10px 20px;
}

.login-header {
  display: flex;
  align-items: center;
  font-size: 15px;
}

.login-home {
  font-weight: 600;
  cursor: pointer;
}

.login-header span {
  margin: 0 5px;
}

.login-container {
  width: 50%;
}

.login-titview {
  display: flex;
  padding: 10px 0;
  font-size: 13px;
  justify-content: space-between;
  border-bottom: 1px solid #ddd;
}

.login-password {
  display: flex;
  margin-top: 20px;
  font-size: 12px;
  justify-content: space-between;
}

.login-content {
  padding: 30px;
  margin-top: 20px;
  border: 1px solid #ddd;
  border-radius: 5px;
}

.login-span {
  font-size: 12px;
}

.login-input {
  margin: 5px 0 10px;
}

.login-email,
.email-account {
  display: flex;
  font-size: 12px;
  flex-direction: row;
}

.email-account .account {
  margin: 0 20px 0 10px;
}

.login-Code {
  color: #ffad42;
  cursor: pointer;
}

.login-tisp {
  margin: 15px 0 0;
  font-size: 12px;
}

.login-btn {
  display: flex;
  margin-top: 30px;
}

.login-btn div {
  font-size: 13px;
  line-height: 40px;
  text-align: center;
  flex: 1;
  cursor: pointer;
}

.login-btn .cancel {
  margin-right: 20px;
  background: #e0e0e0;
}

.login-btn .tijiao {
  background: #febd69;
}
</style>