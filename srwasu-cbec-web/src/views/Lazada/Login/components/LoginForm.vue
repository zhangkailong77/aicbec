<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-04-25 16:20:13
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-29 17:07:22
 * @FilePath: LoginForm.vue
 * @Descripttion: 
-->
<template>
  <div>
    <el-form
      :model="formData"
      :rules="rules"
      ref="formRef"
      style="width: 400px; padding: 25px 40px 20px; background-color: #fff; border-radius: 8px"
    >
      <div class="header">
        <h4 class="sign-up">Login with Password</h4>
      </div>
      <el-form-item label="" />
      <el-form-item label="" prop="account">
        <el-input v-model="formData.account" placeholder="Mobile Number/ Email" />
      </el-form-item>
      <el-form-item label="" prop="password">
        <el-input v-model="formData.password" placeholder="Password" type="password" />
      </el-form-item>
      <el-form-item label="">
        <div class="w-[100%] m-b-8px blank-text">
          <XButton
            color="#478af8"
            title="Login"
            class="w-[100%] c-#fff!"
            type="primary"
            @click="handlerLogin"
          />
        </div>
        <div class="w-[100%]">
          <XButton
            color="#478af8"
            title="Login with OTP"
            class="w-[100%]"
            type="primary"
            plain
          />
        </div>
      </el-form-item>
      <el-form-item label="">
        <div class="primary-right">
          <el-link type="primary" :underline="false" @click="handlerCreate">Create a new account</el-link>
        </div>
      </el-form-item>
    </el-form>
  </div>
</template>

<script lang="ts" setup>
import {loginGet,sellerInfoPage} from '@/api/lazada/login/index'
const router = useRouter()
const message = useMessage()
const emit = defineEmits(['update:visiable'])
const formRef = ref()
const formData = reactive({
  account: '',
  password: '',
})
const rules = ref({
  account:[{required:true,message:'Required',trigger:'change'}],
  password:[{required:true,message:'Required',trigger:'change'}]

})


const handlerCreate = () => {
  emit('update:visiable',false)
}

const handlerLogin = () => {
  formRef.value.validate(async(valid) => {
    console.log('接口')
    if(valid){
      let data1 = await loginGet({phone: formData.account, password: formData.password })
    if(!data1) {
     await message.warning('该账号不存在！')
    }
    else {
      
      await  message.success('登录成功')
      const res = await sellerInfoPage({pageNo:1,pageSize:1})
      if(res?.list?.length > 0){
        router.replace({path: "/lazada"})
      }else{
        router.replace({path: "/lazada/registerShop"})

      }
    }
    }
  })
}


</script>
<style scoped lang="scss">
.code-box {
  display: flex;
  justify-content: center;
  gap: 20px;

  :deep(.el-input) {
    width: 45px;
    height: 48px;
  }
}

.primary-right {
  display: flex;
  width: 100%;
  justify-content: flex-end;
}

.header {
  display: flex;
  flex-flow: column;

  .sign-up {
    display: inline-block;
    margin: 0;
    font-size: 24px;
    font-weight: 500;
    letter-spacing: 0;
    color: #2b2b2b;
  }

  .sign-up-text {
    margin-bottom: 32px;
  }

  .tips {
    display: inline-block;
    font-size: 14px;
    letter-spacing: 0;
    color: #858b9c;
  }
}

.blank-text {
  :deep(.el-button) {
    color: #fff;
  }
}
</style>
