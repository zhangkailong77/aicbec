<template>
  <Form v-show="getShow" :rules="rules" :schema="schema" class="w-[100%] dark:(border-1 border-[var(--el-border-color)] border-solid)" hide-required-asterisk size="large" @register="register">
    <template #title>
      <LoginFormTitle style="width: 100%" />
    </template>

    <template #code="form">
      <div class="w-[100%] flex">
        <el-input v-model="form['code']" :placeholder="t('login.codePlaceholder')" />
      </div>
    </template>

    <template #register>
      <div class="w-[100%]">
        <XButton color="#ee4d2d" :loading="loading" :title="t('login.register')" class="w-[100%]" type="primary" @click="loginRegister()" />
      </div>
      <div class="mt-15px w-[100%]">
        <XButton :title="t('login.hasUser')" class="w-[100%]" @click="handleBackLogin()" />
      </div>
    </template>
  </Form>
</template>
<script lang="ts" setup>
import type { FormRules, ElMessage } from 'element-plus'

import { useForm } from '@/hooks/web/useForm'
import { useValidator } from '@/hooks/web/useValidator'
import LoginFormTitle from './LoginFormTitle.vue'
import { LoginStateEnum, useLoginState } from './useLogin'
import { FormSchema } from '@/types/form'

import { loginCreate } from '@/api/shopee/login'

defineOptions({ name: 'RegisterForm' })

const { t } = useI18n()
const { required, lengthRange, isPhone } = useValidator()
const { register, elFormRef, methods } = useForm()
const { handleBackLogin, getLoginState } = useLoginState()
const getShow = computed(() => unref(getLoginState) === LoginStateEnum.REGISTER)

const schema = reactive<FormSchema[]>([
  {
    field: 'title',
    colProps: {
      span: 24
    }
  },
  {
    field: 'username',
    label: '手机号',
    value: '',
    component: 'Input',
    colProps: {
      span: 24
    },
    componentProps: {
      placeholder: '请输入手机号'
    }
  },
  {
    field: 'password',
    label: t('login.password'),
    value: '',
    component: 'InputPassword',
    colProps: {
      span: 24
    },
    componentProps: {
      style: {
        width: '100%'
      },
      // strength: true,
      placeholder: t('login.passwordPlaceholder')
    }
  },
  // {
  //   field: 'nickname',
  //   label: '姓名',
  //   value: '',
  //   component: 'Input',
  //   colProps: {
  //     span: 24
  //   },
  //   componentProps: {
  //     placeholder: '请输入姓名'
  //   }
  // },
  // {
  //   field: 'school',
  //   label: '学校',
  //   value: '',
  //   component: 'Input',
  //   colProps: {
  //     span: 24
  //   },
  //   componentProps: {
  //     placeholder: '请输入学校'
  //   }
  // },
  // {
  //   field: 'className',
  //   label: '班级',
  //   value: '',
  //   component: 'Input',
  //   colProps: {
  //     span: 24
  //   },
  //   componentProps: {
  //     placeholder: '请输入班级'
  //   }
  // },
  // {
  //   field: 'teamName',
  //   label: '团队名称',
  //   value: '',
  //   component: 'Input',
  //   colProps: {
  //     span: 24
  //   },
  //   componentProps: {
  //     placeholder: '请输入团队名称'
  //   }
  // },
  // {
  //   field: 'role',
  //   label: '角色',
  //   value: '',
  //   component: 'Select',
  //   colProps: {
  //     span: 24
  //   },
  //   componentProps: {
  //     style: {
  //       width: '100%'
  //     },
  //     options: [
  //       {
  //         label: '队员',
  //         value: '队员'
  //       },
  //       {
  //         label: '队长',
  //         value: '队长'
  //       }
  //     ],
  //     placeholder: '请选择角色'
  //   }
  // },
  // {
  //   field: 'check_password',
  //   label: t('login.checkPassword'),
  //   value: '',
  //   component: 'InputPassword',
  //   colProps: {
  //     span: 24
  //   },
  //   componentProps: {
  //     style: {
  //       width: '100%'
  //     },
  //     strength: true,
  //     placeholder: t('login.passwordPlaceholder')
  //   }
  // },
  // {
  //   field: 'code',
  //   label: t('login.code'),
  //   colProps: {
  //     span: 24
  //   }
  // },
  {
    field: 'register',
    colProps: {
      span: 24
    }
  }
])

const rules: FormRules = {
  username: [required(), isPhone()],
  password: [required(), lengthRange({ min: 6, max: 12, message: '密码长度为6-12位' })],
  nickname: [required()],
  teamName: [required()],
  school: [required()],
  className: [required()],
  role: [required()],
  // check_password: [required()],
  // code: [required()]
}

const loading = ref(false)
// UserType
interface UserType {
  username: string
  password: string
  nickname: string
  teamName: string
  school: string
  className: string
  role: string
}

const loginRegister = async () => {
  loading.value = true
  const formRef = unref(elFormRef)
  formRef?.validate(async (valid) => {
    if (valid) {
      // 获取form表单数据
      const form = await methods.getFormData<UserType>()
      console.log('form', form)

      // const remark = {
      //   teamName: form.teamName,
      //   school: form.school,
      //   className: form.className,
      //   role: form.role
      // }
      // const params = {
      //   deptId: 101,
      //   mobile: form.username,
      //   username: form.username,
      //   password: form.password,
      //   nickname: form.nickname,
      //   remark: JSON.stringify(remark)
      // }

      const res = await loginCreate({ phone: form.username, password: form.password });
      console.log(res)
      // const res = await LoginApi.register(params)
      // 提示注册成功
      if (res) {
        ElMessage.success('注册成功')
        // ElMessage.success('注册成功,请等待审核...')
        handleBackLogin()
      }

      
    }
  })
}
</script>