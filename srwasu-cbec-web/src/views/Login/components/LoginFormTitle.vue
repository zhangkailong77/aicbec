<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2023-12-29 23:06:04
 * @LastEditTime: 2024-03-04 14:07:43
 * @LastEditors: lijiangdong
 * @Reference: 
-->

<template>
  <div>
    <h2 class="enter-x mb-3 text-center text-2xl font-bold xl:text-center xl:text-3xl">
      <!-- {{ getFormTitle }} -->
      <!-- 跨境电商综合实训平台 -->
      <!-- <img width="320" src="@/assets/imgs/login-title.jpg" /> -->
    </h2>
    <!-- <h3 class="enter-x mb-3 text-center text-2xl font-bold xl:text-center" style="color: #3A44D6;">登录</h3> -->
  </div>
</template>

<script lang="ts" setup>
import { LoginStateEnum, useLoginState } from './useLogin'

defineOptions({ name: 'LoginFormTitle' })

const { t } = useI18n()

const { getLoginState } = useLoginState()

const getFormTitle = computed(() => {
  const titleObj = {
    [LoginStateEnum.RESET_PASSWORD]: t('sys.login.forgetFormTitle'),
    [LoginStateEnum.LOGIN]: t('sys.login.signInFormTitle'),
    [LoginStateEnum.REGISTER]: t('sys.login.signUpFormTitle'),
    [LoginStateEnum.MOBILE]: t('sys.login.mobileSignInFormTitle'),
    [LoginStateEnum.QR_CODE]: t('sys.login.qrSignInFormTitle'),
    [LoginStateEnum.SSO]: t('sys.login.ssoFormTitle')
  }
  return titleObj[unref(getLoginState)]
})
</script>
