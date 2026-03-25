<!--
 * @Author: lijiangdong
 * @Date: 2024-03-03 11:36:17
 * @LastEditTime: 2024-04-28 11:11:37
 * @LastEditors: maxing m1785110838@163.com
 * @FilePath: Login.vue
 * @Description: new js file
-->

<template>
  <div class="sgoMs7">
    <div class="fqzt">
      <div class="d1">TikTok Shop Seller Center</div>
      <div class="d2">Need help?</div>
    </div>
  </div>
  <div class="page">
    <div class="content">
      <header class="login-header" v-if="formState">
        <span class="title">Log in</span>
        <el-space>
          <span class="text">Don't have an account yet?</span>
          <span class="sign-up" @click="handlerSignUp">Sign up</span>
        </el-space>
      </header>
      <header class="sign-header" v-else>
        <div class="title">Sign up</div>
        <el-space>
          <span class="text"> Have a TikTok Shop or TikTok for Business account?</span>
          <span class="sign-up" @click="handlerSignUp">Log in</span>
        </el-space>
      </header>
      <LoginForm class="m-auto h-auto p-20px lt-xl:(rounded-3xl light:bg-white)" v-if="formState" />
      <RegisterForm class="m-auto h-auto p-20px lt-xl:(rounded-3xl light:bg-white)" v-else />
    </div>
  </div>
</template>

<script lang="ts" setup>
import { useAppStore } from '@/store/modules/app'
const appStore = useAppStore()

import { useDesign } from '@/hooks/web/useDesign'

import { LoginForm, MobileForm, QrCodeForm, RegisterForm, SSOLoginVue } from './components'

import { Footer } from '@/layout/components/Footer'

defineOptions({ name: 'Login' })
const formState = ref(true)
const footer = computed(() => appStore.getFooter)

const { t } = useI18n()
const { getPrefixCls } = useDesign()
const prefixCls = getPrefixCls('login')

const handlerSignUp = () => {
  formState.value = !formState.value
}
</script>

<style lang="scss" scoped>
.el-form {
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 3px 10px 0 rgb(0 0 0 / 14%);
  box-sizing: border-box;
}

.page {
  position: relative;
  height: 100%;
  // min-width: 1200px;
  min-height: 730px;
  // background: url("@/assets/imgs/login-bg.png") no-repeat center center;
  background-size: 100% 100%;
  box-sizing: border;

  .content {
    // right: 6.25%;
    width: 700px;
    height: 100%;
    margin: 10% auto;
    // padding: 0 120px;
    box-sizing: border-box;
    align-items: center;
    justify-content: space-between;

    .login-header {
      display: flex;
      justify-content: space-between;

      .title {
        font-size: 24px;
        font-weight: 700;
        line-height: 30px;
        color: #191d32;
      }

      .text {
        font-size: 14px;
        line-height: 20px;
      }

      .sign-up {
        font-size: 14px;
        font-weight: 500;
        line-height: 20px;
        color: #009995;
        cursor: pointer;
      }
    }

    .sign-header {
      .title {
        font-size: 24px;
        font-weight: 700;
        line-height: 30px;
        color: #191d32;
      }

      .text {
        font-size: 14px;
        line-height: 20px;
      }

      .sign-up {
        font-size: 14px;
        font-weight: 500;
        line-height: 20px;
        color: #369afe;
        cursor: pointer;
      }
    }

    .content-left {
      width: 400px;
      color: #666;

      img + img {
        margin-left: 20px;
      }

      .t1 {
        margin: 0;
        font-size: 34px;
        font-weight: 600;
        line-height: 3.5625rem;
        color: #ee4d2d;
      }

      .t2 {
        margin-bottom: 32px;
        font-size: 1.125rem;
        line-height: 1.5rem;
        color: #666;
      }

      .flex-bet {
        display: flex;
        justify-content: space-between;
        align-items: flex-end;
        padding-right: 110px;
        font-size: 16px;
        letter-spacing: 3px;

        p {
          margin: 5px 0;
        }
      }
    }

    .content-item {
      display: flex;
      width: 750px;
      height: 700px;
      padding: 0 120px;
      align-items: center;
      justify-content: center;
      box-sizing: border-box;
    }

    // .item-left {
    //   background: url("@/assets/imgs/login-bg2.png") no-repeat center center;
    //   background-size: 100% 100%;
    // }

    .item-right {
      overflow: hidden;
      background: #fff;
      border-radius: 40px;
    }
  }
}

.flex-center {
  display: flex;
}

.bottom {
  position: fixed;
  bottom: 30px;
  z-index: 1;
  width: 100%;
  font-size: 15px;
  color: #fff;
  text-align: center;
}

@media (width <=1730px) {
  .page {
    .content {
      padding: 0 60px;

      .content-left {
        h1 {
          font-size: 54px;
        }

        .flex-bet {
          padding-right: 30px;
          font-size: 14px;
        }
      }
    }
  }
}

@media (width <=1500px) {
  .page {
    .content {
      padding: 0 30px;

      .content-left {
        h1 {
          font-size: 44px;
        }

        .flex-bet {
          padding-right: 10px;
          font-size: 14px;
        }
      }
    }
  }
}

@media (width <=1100px) {
  .page {
    .content {
      display: flex;
      padding: 0 30px;
      align-items: center;
      justify-content: center;

      .content-left {
        display: none;
      }
    }
  }
}

.sgoMs7 {
  position: absolute;
  top: 0;
  width: 100%;
  height: 84px;
  box-shadow: 0 6px 6px rgb(0 0 0 / 6%);

  .fqzt {
    display: flex;
    width: 1200px;
    height: 100%;
    margin: 0 auto;
    align-items: center;
    justify-content: space-between;
  }

  .d1 {
    font-size: 32px;
    color: #009995;
  }

  .d2 {
    color: #009995;
  }
}
</style>
