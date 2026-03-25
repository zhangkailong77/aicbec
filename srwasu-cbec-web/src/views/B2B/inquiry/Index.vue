<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-01-27 09:28:12
 * @FilePath: Index.vue
 * @Descripttion: 
-->

<template>
  <div class="inquiry-box">
    <header class="inquiry-header">
      <div class="header-left">
        <h1 class="guide-title">智能接待再升级</h1>
        <p class="guide-content"> 开启智能接待可提高10%的商机，超50%商家已开通 </p>
        <div class="start-btn">
          <el-button color="#1047f5" round>立即开启</el-button>
        </div>
      </div>
      <div class="header-right">
        <img src="" />
      </div>
      <div class="position-close">
        <el-icon size="18px">
          <Close />
        </el-icon>
      </div>
    </header>
    <main class="inquiry-main">
      <div class="main-title">
        <span class="titles">接待数据</span>
        <div class="action-btn">
          <el-button type="text" :icon="QuestionFilled">指标详情</el-button>
          <el-button type="text" :icon="Histogram">数据明细</el-button>
        </div>
      </div>
      <div class="main-tips">
        <div class="tip-item">
          <span class="tip-lable">
            <span>
              <el-icon size="16">
                <ChatLineSquare />
              </el-icon>
            </span>
            <span>我的回复时长</span>
            <span>
              <el-tooltip class="box-item" effect="light" content="过去30天卖家对买家当天首条咨询的平均响应时间" placement="bottom">
                <el-icon size="18">
                  <QuestionFilled />
                </el-icon>
              </el-tooltip>
            </span>
          </span>
          <span class="tip-value">
            <span>1</span>
            hrs
          </span>
        </div>
        <div class="tip-item">
          <span class="tip-lable">
            <span>
              <el-icon size="16">
                <Shop />
              </el-icon>
            </span>
            <span>店铺回复时长</span>
            <span></span>
          </span>
          <span class="tip-value">
            <span>1</span>
            hrs
          </span>
        </div>
        <div class="tip-item">
          <span class="tip-lable">
            <span>
              <el-icon size="16">
                <CaretRight />
              </el-icon>
            </span>
            <span>我的及时回复率</span>
            <span>
              <el-tooltip class="box-item" effect="light" content="过去30天卖家对买家当天首条咨询的平均响应时间" placement="bottom">
                <el-icon size="18">
                  <QuestionFilled />
                </el-icon>
              </el-tooltip>
            </span>
          </span>
          <span class="tip-value">
            <span style="color: red">100%</span>
          </span>
        </div>
        <div class="tip-item">
          <span class="tip-lable">
            <span>
              <el-icon size="16">
                <Shop />
              </el-icon>
            </span>
            <span>店铺回复时长</span>
            <span></span>
          </span>
          <span class="tip-value">
            <span>100%</span>
          </span>
        </div>
      </div>
      <div class="main-table">
        <inquiry-table />
      </div>
    </main>
    <footer class="inquiry-footer"> </footer>
  </div>
</template>

<script lang="ts" setup>
import {
  Close,
  QuestionFilled,
  Histogram,
  ChatLineSquare,
  Shop,
  CaretRight
} from '@element-plus/icons-vue'
import inquiryTable from './components/inquiryTable.vue'
</script>

<style scoped lang="less">
.inquiry-box {
  width: 100%;
  min-height: calc(100vh - 60px);
  background-color: #f5f7fa;

  .inquiry-header {
    position: relative;
    box-sizing: border-box;
    margin: 16px 16px 0;
    background-color: #fff;
    padding: 6px 100px 1px 20px;
    display: flex;
    flex-flow: row nowrap;
    border-radius: 10px;

    .header-left {
      flex-grow: 1;

      .guide-title {
        color: #333;
        font-size: 18px;
        font-weight: 700;
      }

      .guide-content {
        color: #333;
        font-size: 14px;
        margin: 10px 0;
        padding: 0;
      }

      .start-btn {
        :deep(.el-button) {
          width: 117px;
          height: 28px;
          line-height: 28px;
          color: #fff;
          text-align: center;
          cursor: pointer;
          font-size: 12px;
          padding: 0;
        }
      }
    }

    .header-right {
      display: flex;
      align-items: center;
      flex-shrink: 0;

      img {
        width: 220px;
        height: 16px;
      }
    }

    .position-close {
      position: absolute;
      right: 30px;
      top: 20px;
    }
  }

  .inquiry-main {
    width: 90%;
    margin: 0 auto;
    font-size: 0;

    .main-title {
      display: flex;
      justify-content: space-between;
      align-items: center;
      padding: 12px 0;

      .titles {
        font-size: 18px;
        color: #333;
        padding: 12px 0;
        overflow: hidden;
      }
    }

    .main-tips {
      display: flex;
      flex-flow: row nowrap;
      justify-content: flex-start;
      align-items: center;
      flex-shrink: 0;
      height: 46px;
      margin: 0;
      border: 1px solid #eee;
      border-radius: 10px;
      background-color: #fff;
      color: #666;
      font-size: 12px;

      .tip-item {
        display: flex;
        align-items: center;
        height: 20px;
        padding: 0 20px;

        .tip-lable {
          >span {
            :deep(.el-icon) {
              vertical-align: middle;
            }

            &:nth-of-type(1) {
              padding-right: 5px;
            }

            &:nth-of-type(3) {
              padding-left: 4px;
              padding-right: 10px;
            }
          }
        }

        .tip-value {
          color: #333;
          font-size: 14px;

          span {
            font-weight: 700;
            padding-right: 5px;
          }
        }
      }
    }
  }

  .inquiry-footer {}
}
</style>
