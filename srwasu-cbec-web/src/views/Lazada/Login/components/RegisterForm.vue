<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-04-25 16:20:13
 * @LastEditors: liangkai 971484265@qq.com
 * @LastEditTime: 2024-05-15 14:26:02
 * @FilePath: RegisterForm.vue
 * @Descripttion: 
-->
<template>
  <div>
    <el-form
      :model="formData"
      :rules="rules"
      ref="formRef"
      style="width: 400px; padding: 25px 40px 20px; background-color: #fff; border-radius: 8px"
      v-if="flagArr[0]"
    >
      <div class="header">
        <h4 class="sign-up">Sign up as a Lazada Seller</h4>
        <div class="tips">sign up in 2 steps, 0% commission of your business</div>
      </div>
      <el-form-item label="" />
      <el-form-item label="" prop="phone">
        <el-input v-model="formData.phone" placeholder="08XXXXXXXX" />
      </el-form-item>
      <el-form-item label="">
        <div class="w-[100%] m-b-8px blank-text">
          <XButton
            color="#478af8"
            :loading="loading"
            title="Send OTP via Voice Call"
            class="w-[100%] c-#fff!"
            type="primary"
          />
        </div>
        <div class="w-[100%]">
          <XButton
            color="#478af8"
            :loading="loading"
            title="Verify with SMS"
            class="w-[100%]"
            type="primary"
            @click="handlerSMS"
            plain
          />
        </div>
      </el-form-item>
      <el-form-item label="">
        <div class="primary-right">
          <el-link type="primary" :underline="false" @click="handlerCreate">Log in</el-link>
        </div>
      </el-form-item>
    </el-form>
    <el-form
      ref="formRef"
      :model="formData"
      :rules="rules"
      style="width: 400px; padding: 25px 40px 20px; background-color: #fff; border-radius: 8px"
      v-else-if="flagArr[1]"
    >
      <div class="header">
        <h4 class="sign-up sign-up-text">Enter the Code</h4>
        <div class="tips">Enter the 6-digit code sent to: + 66 0813111112 in in SMS</div>
      </div>
      <el-form-item label="" />
      <el-form-item label="" prop="code">
        <div class="code-box">
          <el-input
            ref="input"
            v-model="code[item - 1]"
            v-for="item in 6"
            :key="item"
            @input="handlerCodeChange(item)"
            @keydown.delete="handlerBackSpace(item)"
            type="password"
            maxlength="1"
          />
        </div>
      </el-form-item>
      <el-form-item label="">
        <div class="w-[100%] m-b-8px blank-text">
          <XButton
            color="#478af8"
            :loading="loading"
            title="Next"
            class="w-[100%] c-#fff!"
            type="primary"
            @click="handlerCode('next')"
          />
        </div>
        <div class="w-[100%]">
          <XButton
            color="#478af8"
            :loading="loading"
            title="Back"
            class="w-[100%]"
            type="primary"
            plain
            @click="handlerCode('back')"
          />
        </div>
      </el-form-item>
    </el-form>
    <el-form
      ref="formRef"
      :model="formData"
      :rules="rules"
      label-position="top"
      style="width: 400px; padding: 25px 40px 20px; background-color: #fff; border-radius: 8px"
      v-else-if="flagArr[2]"
    >
      <div class="header">
        <h4 class="sign-up">Set your Password</h4>
        <div class="tips"></div>
      </div>
      <el-form-item label="" />
      <el-form-item label="Account type" prop="accountType">
        <el-radio-group v-model="formData.accountType">
          <el-radio :label="0">Individual seller</el-radio>
          <el-radio :label="1">Business Seller</el-radio>
        </el-radio-group>
      </el-form-item>
      <el-form-item label="" prop="email">
        <el-input v-model="formData.email" placeholder="Please enter your email address" />
      </el-form-item>
      <el-form-item label="" prop="password">
        <el-input v-model="formData.password" type="password" placeholder="Please enter password" />
        <p class="c-#606266  m-0">
          <el-space :size="5">
            <el-icon color="#67C23A">
              <CircleCheck />
            </el-icon>
            <span> At least 1  </span>
            <el-icon color="#67C23A">
              <CircleCheck />
            </el-icon>
            <span> At least 1  </span>
            <el-icon color="#67C23A">
              <CircleCheck />
            </el-icon>
            <span> At least 8  </span>
          </el-space>
        </p>
      </el-form-item>
      <el-form-item label="" prop="confimPassword">
        <el-input v-model="formData.confimPassword" type="password" placeholder="请输入确认密码" />
        <p class="c-#606266 m-0">
          <el-space :size="5">
            <el-icon color="#67C23A">
              <CircleCheck />
            </el-icon>
            <span> At least 1 </span>
            <el-icon color="#67C23A">
              <CircleCheck />
            </el-icon>
            <span> At least 1 </span>
            <el-icon color="#67C23A">
              <CircleCheck />
            </el-icon>
            <span> At least 8 </span>
          </el-space>
        </p>
      </el-form-item>
      <el-form-item label="">
        <div class="w-[100%] m-b-8px blank-text">
          <XButton
            color="#478af8"
            title="Next"
            @click="handlerSubmit"
            class="w-[100%] c-#fff!"
            type="primary"
          />
        </div>
      </el-form-item>
      <el-form-item label="" />
    </el-form>
    <div v-else></div>
  </div>
</template>

<script lang="ts" setup>
import { loginCreate } from '@/api/lazada/login/index'
import { CircleCheck } from '@element-plus/icons-vue'
const emit = defineEmits(['update:visiable'])
const flagArr = ref([true, false, false])
const formRef = ref()
const input = ref()
const formData = reactive({
  phone: '',
  accountType: 0,
  email: '',
  password: '',
  confimPassword: '',
  code: ''
})
const code = ref(['', '', '', '', '', ''])
const rules = ref({
  phone: [
    {
      validator: (rule: any, value: any, callback: any) => {
        if (formData.phone) {
          let reg = /^(?:(?:\+|00)86)?1[3-9]\d{9}$/
          if (reg.test(formData.phone)) {
            callback()
          } else {
            callback(new Error('Incorrect phone number'))
          }
        } else {
          callback(new Error('This field is required'))
        }
      },
      trigger: 'change'
    }
  ]
})
const formDataRules = {
  phone: [
    {
      validator: (rule: any, value: any, callback: any) => {
        if (formData.phone) {
          let reg = /^(?:(?:\+|00)86)?1[3-9]\d{9}$/
          if (reg.test(formData.phone)) {
            callback()
          } else {
            callback(new Error('Incorrect phone number'))
          }
        } else {
          callback(new Error('This field is required'))
        }
      },
      trigger: 'change'
    }
  ],
  accountType: [
    {
      validator: (rule: any, value: any, callback: any) => {
        if (formData.accountType) {
          callback()
        } else {
          callback(new Error('This field is required'))
        }
      },
      trigger: 'change'
    }
  ],
  email: [
    {
      validator: (rule: any, value: any, callback: any) => {
        if (formData.email) {
          let reg =
            /^(([^<>()[\]\\.,;:\s@"]+(\.[^<>()[\]\\.,;:\s@"]+)*)|(".+"))@((\[[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\])|(([a-zA-Z\-0-9]+\.)+[a-zA-Z]{2,}))$/
          if (reg.test(formData.email)) {
            callback()
          } else {
            callback(new Error('Incorrect email address'))
          }
        } else {
          callback(new Error('This field is required'))
        }
      },
      trigger: 'change'
    }
  ],
  password: [
    {
      validator: (rule: any, value: any, callback: any) => {
        if (formData.password) {
          let reg = /^[a-zA-Z0-9]{8,20}$/
          if (reg.test(formData.password)) {
            if (
              formData.confimPassword &&
              formData.password &&
              formData.confimPassword != formData.password
            ) {
              callback(new Error('Two passwords do not match'))
            } else {
              callback()
            }
          } else {
            callback(new Error('Incorrect password format'))
          }
        } else {
          callback(new Error('This field is required'))
        }
      },
      trigger: 'change'
    }
  ],
  confimPassword: [
    {
      validator: (rule: any, value: any, callback: any) => {
        if (formData.confimPassword) {
          let reg = /^[a-zA-Z0-9]{8,20}$/
          if (reg.test(formData.confimPassword)) {
            if (
              formData.confimPassword &&
              formData.password &&
              formData.confimPassword != formData.password
            ) {
              callback(new Error('Two passwords do not match'))
            } else {
              callback()
            }
          } else {
            callback(new Error('Incorrect password format'))
          }
        } else {
          callback(new Error('This field is required'))
        }
      },
      trigger: 'change'
    }
  ],
  code: [
    {
      validator: (rule: any, value: any, callback: any) => {
        let flag = code.value.every((itc) => itc)

        if (flag) {
          let codes = code.value.join('')

          let reg = /^\d{6}$/
          if (reg.test(codes)) {
            callback()
          } else {
            callback(new Error('Incorrect code'))
          }
        } else {
          callback(new Error('This field is required'))
        }
      },
      trigger: 'change'
    }
  ]
}
const codeCom = computed(() => {
  return () => {
    let content: string[] = []
    code.value.map((itc) => {
      if (itc) {
        content.push(itc)
      }
    })
    return content.length >= 5 ? 5 : content.length
  }
})
const getCode = computed(() => {
  return () => {
    let max = 999999
    let min = 100000
    let Mnum = Math.floor(Math.random() * (max - min + 1)) + min + ''

    return Mnum.split('')
  }
})
const handlerCreate = () => {
  emit('update:visiable', true)
}
const handlerSMS = () => {
  // 输入电话
  rules.value = {
    phone: formDataRules.phone
  }
  console.log(formRef.value)
  formRef.value.validate((valid) => {
    if (valid) {
      flagArr.value[0] = false
      flagArr.value[1] = true
      rules.value = {
        code: formDataRules.code
      }

      nextTick(() => {
        console.log(getCode.value(), 'getCode.value()--')
        code.value = getCode.value()
      })
    }
  })
}
const handlerCode = (type) => {
  if (type == 'next') {
    formRef.value.validate((valid) => {
      if (valid) {
        flagArr.value[1] = false
        flagArr.value[2] = true
        rules.value = {
          email: formDataRules.email,
          password: formDataRules.password,
          confimPassword: formDataRules.confimPassword
        }
      }
    })
  } else {
    flagArr.value[0] = true
    flagArr.value[1] = false
    rules.value = {
      phone: formDataRules.phone
    }
  }
}
const handlerSubmit = () => {
  formRef.value.validate(async (valid) => {
    if (valid) {
      await loginCreate({
        phone: formData.phone,
        password: formData.password,
        sellerType: formData.accountType,
        email: formData.email
      })
      await ElMessage.success('注册成功')
      emit('update:visiable', true)
    }
  })
}
const handlerCodeChange = (index) => {
  if (code.value[index - 1] && index < 6) {
    input.value[index].focus()
  }
}
const handlerBackSpace = (index) => {
  if (!code.value[index - 1]) {
    input.value[index - 2].focus()
  }
}
</script>
<style scoped lang="scss">
p {
  margin: 0;
}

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
