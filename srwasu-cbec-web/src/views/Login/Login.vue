<!--
 * @Author: lijiangdong
 * @Date: 2024-03-03 11:36:17
 * @LastEditTime: 2024-03-13 10:17:25
 * @LastEditors: lijiangdong
 * @FilePath: \srwasu-cbec-web\src\views\Login\Login.vue
 * @Description: new js file
-->

<template>
  <div class="page">
    <div class="content">
      <div class="content-left">
        <div class="flex-center">
          <!-- <img width="120px" height="120px" src="@/assets/imgs/logo4.png" />
          <img  width="120px" height="120px" src="@/assets/imgs/login-logo4.png" />
          <img width="120px" height="120px" src="@/assets/imgs/login-logo3.png" /> -->
        </div>
        <div class="mt-80px">
          <!-- <h1>全国高校商业精英挑战赛</h1>
          <h1>国际贸易竞赛跨境电商赛道</h1> -->
          <h1></h1>
        </div>
        <div class="flex-bet mt-200px">
          <div>
            <div>
              <!-- <p>主办单位:</p>
              <p>中国国际贸易促进委员会商业行业委员会</p>
              <p>中国国际商会商业行业商会</p>
              <p>中国商业经济学会</p> -->
            </div>
            <div class="mt-25px">
              <!-- <p>承办单位:</p>
              <p>中国国际贸易促进委员会商业行业委员会</p>
              <p>颜值立方（厦门)产教融合科技集团有限责任公司</p> -->
            </div>
          </div>
          <div>
            <div>
              <!-- <p>技术支持单位:</p>
              <p>颜值立方（厦门)产教融合科技集团有限责任公司</p> -->
            </div>
            <div class="mt-25px">
              <!-- <p>媒体支持:</p>
              <p>《中国对外贸易》杂志、《中国贸易报》等</p> -->
            </div>
          </div>
        </div>
      </div>
      <div class="content-item item-right">
        <!-- 账号登录 -->
        <LoginForm class="m-auto h-auto p-20px lt-xl:(rounded-3xl light:bg-white)" />
        <RegisterForm class="m-auto h-auto p-20px lt-xl:(rounded-3xl light:bg-white)" />
      </div>
    </div>
  </div>
  <!-- <div class="bottom">闽ICP备2023022185号 版权所有@颜值立方</div> -->
  <Footer v-if="footer" />
</template>

<script lang="ts" setup>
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
.page {
  position: relative;
  height: 100%;
  // min-width: 1200px;
  min-height: 730px;
  // background: url("@/assets/imgs/login-bg.png") no-repeat center center;
  background: url("@/assets/imgs/ai-login-bg.png") no-repeat center center;
  background-size: 100% 100%;
  box-sizing: border;

  .content {
    position: absolute;
    top: 5%;
    // right: 6.25%;
    display: flex;
    width: 100%;
    padding: 0 120px;
    box-sizing: border-box;
    // width: 600px;
    // height: 650px;
    // overflow: hidden;
    // border-radius: 40px;
    align-items: flex-end;
    justify-content: space-between;

    .content-left {
      color: #fff;

      img+img {
        margin-left: 30px;
      }

      h1 {
        margin: 0;
        font-size: 64px;
        font-weight: 600;
        // 字体间距
        letter-spacing: 5px;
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
</style>
