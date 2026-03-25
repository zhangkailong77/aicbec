<template>
  <div class="step-run">
    <div class="step-header">
      <span class="title">3 steps to get up and running</span>
      <span class="sub-num">0/3 complete</span>
    </div>
    <p class="desc">Check off these to-dos to kick-start your business on TikTok Shop.</p>
    <div class="started-box">
      <div class="started-item">
        <header class="title">Tell us about your business</header>
        <div class="content">
          <div class="left">
            <div class="left-icon">
              <el-icon :size="30" color="#0000008c">
                <Shop />
              </el-icon>
            </div>
            <div class="left-desc">
              <div class="sub-title">Register your business</div>
              <div class="sub-desc">
                Add your {{ '{{about_business_registration\}\}' }} to establish your shop on TikTok
              </div>
            </div>
          </div>
          <el-button color="#009995" @click="handlerTo('1')">Get started</el-button>
        </div>
      </div>
      <div class="started-item">
        <header class="title">Get your shop ready to go</header>
        <div class="content">
          <div class="left">
            <div class="left-icon">
              <el-icon :size="30" color="#0000008c">
                <Handbag />
              </el-icon>
            </div>
            <div class="left-desc">
              <div class="sub-title">Add your first product</div>
              <div class="sub-desc">
                Start building your shop inventory by <span style="color: #009995;cursor: pointer;">adding your first product </span>or products.
              </div>
            </div>
          </div>
          <el-button color="#009995" @click="handlerTo('2')">Get started</el-button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { Shop,Handbag } from '@element-plus/icons-vue'
const {replace} = useRouter()

const handlerTo = (type) => {
  if(type == '1'){
    replace({ path: '/storeEntry/register'})
  }else if(type == '2'){
    replace({ path: '/products/index'})

  }

}
</script>

<style lang="scss" scoped>
$color-text-1: #000000eb;
$color-text-2: #000000a6;
$color-text-3: #0000008c;
$bg-color-1: #009995;
$border-color-1: #00000024;

* {
  box-sizing: border-box;
}

p {
  margin: 0;
}

.step-run {
  max-width: 826px;
  margin: 20px auto;

  .step-header {
    display: flex;
    align-items: center;
    justify-content: space-between;
    font-size: 14px;

    .title {
      font-size: 16px;
      font-weight: 700;
      color: $color-text-1;
    }

    .sub-num {
      color: $color-text-3;
    }
  }

  .desc {
    margin: 16px 0;
    color: $color-text-3;
  }

  .started-box {
    width: 100%;
    padding: 0 20px;

    .started-item {
      padding: 20px;
      margin-top: 20px;
      background-color: #fff;
      border-radius: 8px;

      .title {
        padding-bottom: 20px;
        font-size: 16px;
        font-weight: 700;
        color: $color-text-1;
      }

      .content {
        display: flex;
        align-items: center;
        padding: 20px 0;
        padding-right: 20px;
        justify-content: space-between;
        border: 1px solid $border-color-1;
        border-radius: 8px;

        .left {
          display: flex;

          .left-icon {
            padding: 0 16px;
          }

          .left-desc {
            .sub-title {
              font-weight: 700;
              color: $color-text-1;
            }

            .sub-desc {
              font-size: 14px;
              color: $color-text-3;
            }
          }
        }
      }
    }
  }
}
</style>
