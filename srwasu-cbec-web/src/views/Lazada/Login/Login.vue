<!--
 * @Author: lijiangdong
 * @Date: 2024-03-03 11:36:17
 * @LastEditTime: 2024-04-28 16:19:29
 * @LastEditors: maxing m1785110838@163.com
 * @FilePath: Login.vue
 * @Description: new js file
-->

<template>
  <div class="sgoMs7">
    <div class="fqzt">
      <div class="d1">Lazada Seller Centre</div>
      <div class="d2">Need help?</div>
    </div>
  </div>
  <div class="page">
    <div class="content">
      <div class="content-left">
        <div>
          <div class="t1">Be a Power Seller</div>
          <div class="t2">Manage your shop efficiently on Lazada with our Lazada Seller Centre</div>
        </div>
        <div class="flex-center">
          <img width="400px" src="@/assets/imgs/shopee/9019759f347a781f.png" />
        </div>
      </div>
      <div class="content-item item-right">
        <!-- 账号登录 -->
        <LoginForm
          class="m-auto h-auto p-20px lt-xl:(rounded-3xl light:bg-white)"
          v-if="visiable"
          v-model:visiable="visiable"
        />
        <RegisterForm
          class="m-auto h-auto p-20px lt-xl:(rounded-3xl light:bg-white)"
          v-model:visiable="visiable"
          v-else
        />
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
const visiable = ref(true)
const { t } = useI18n()
const { getPrefixCls } = useDesign()
const prefixCls = getPrefixCls('login')
</script>

<style lang="scss" scoped>
.el-scrollbar__view > section {
  padding: 0 !important;
}

.el-form {
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 3px 10px 0 rgb(0 0 0 / 14%);
  box-sizing: border-box;
}

.page {
  position: relative;
  display: flex;
  height: 100%;
  // min-width: 1200px;
  min-height: calc(100vh - 200px);
  // background: url("@/assets/imgs/login-bg.png") no-repeat center center;
  background-size: 100% 100%;
  box-sizing: border;
  align-items: center;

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
    color: #ee4d2d;
  }

  .d2 {
    color: #ee4d2d;
  }
}

:global(.el-scrollbar__view > section) {
  padding: 0 !important;
}
</style>
