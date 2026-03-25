<!--
 * @Author: lijiangdong
 * @Date: 2024-03-03 11:36:17
 * @LastEditTime: 2024-03-28 16:40:17
 * @LastEditors: zuoben 1214237256@qq.com
 * @FilePath: \srwasu-cbec-web\src\views\Login\Login.vue
 * @Description: new js file
-->

<template>
  <div class="sgoMs7">
    <div class="fqzt">
      <div class="d1">Shopee Seller Centre</div>
      <div class="d2">Need help?</div>
    </div>
  </div>
  <div class="page">
    <div class="content">
      <div class="content-left">
        <div>
          <div class="t1">Be a Power Seller</div>
          <div class="t2">Manage your shop efficiently on Shopee with our Shopee Seller Centre</div>
        </div>
        <div class="flex-center">
          <img width="400px" src="@/assets/imgs/shopee/9019759f347a781f.png" />
        </div>
      </div>
      <div class="content-item item-right">
        <!-- 账号登录 -->
        <LoginForm class="m-auto h-auto p-20px lt-xl:(rounded-3xl light:bg-white)" />
        <RegisterForm class="m-auto h-auto p-20px lt-xl:(rounded-3xl light:bg-white)" />
      </div>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { underlineToHump } from '@/utils'
import { useAppStore } from '@/store/modules/app'
const appStore = useAppStore()

import { useDesign } from '@/hooks/web/useDesign'

import { LoginForm, MobileForm, QrCodeForm, RegisterForm, SSOLoginVue } from './components'

import { Footer } from '@/layout/components/Footer'

defineOptions({ name: 'Login' })

const footer = computed(() => appStore.getFooter)

const { t } = useI18n()
const { getPrefixCls } = useDesign()
const prefixCls = getPrefixCls('login')
</script>

<style lang="scss" scoped>
.el-form {
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 3px 10px 0 rgba(0, 0, 0, .14);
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
    display: flex;
    width: 1040px;
    height: 100%;
    margin: auto;
    // padding: 0 120px;
    box-sizing: border-box;
    align-items: center;
    justify-content: space-between;

    .content-left {
      color: #666;
      width: 400px;

      img+img {
        margin-left: 20px;
      }

      .t1 {
        margin: 0;
        font-size: 34px;
        font-weight: 600;
        color: #ee4d2d;
        line-height: 3.5625rem;
      }

      .t2 {
        color: #666;
        font-size: 1.125rem;
        line-height: 1.5rem;
        margin-bottom: 32px;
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
      width: 600px;
      height: 700px;
      padding: 0 120px;
      box-sizing: border-box;
      align-items: center;
      justify-content: center;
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
  box-shadow: 0 6px 6px rgba(0, 0, 0, .06);
  height: 84px;
  position: absolute;
  top: 0px;
  width: 100%;

  .fqzt {
    margin: 0 auto;
    width: 1200px;
    display: flex;
    align-items: center;
    justify-content: space-between;
    height: 100%;
  }

  .d1 {
    color: #ee4d2d;
    font-size: 32px;
  }
  .d2 {
    color: #ee4d2d;
  }
}
</style>
