<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-02-26 10:01:01
 * @FilePath: chatList.vue
 * @Descripttion: 
-->
<template>
  <div class="chat-list">
    <div class="info">
      <div class="header">
        <div class="acavtor"></div>
        <div class="name-action">
          <div class="name-action-name">
            <el-text type="primary">{{ customer?.countryName }}</el-text>
            <span class="img">
              <img src="@/assets/imgs/b2b/china.png" />
            </span>
          </div>
          <div class="name-action-action">
            <el-button type="text" :icon="Plus"> 加为客户 </el-button>
          </div>
        </div>
      </div>
      <div class="info-item">
        <span class="info-label">公司名称</span>
        <span class="info-value">公司名称21</span>
      </div>
      <div class="info-item">
        <span class="info-label">商业类型</span>
        <span class="info-value">2</span>
      </div>
      <div class="info-item">
        <span class="info-label">销售平台</span>
        <span class="info-value">-</span>
      </div>
      <div class="info-item">
        <span class="info-label">注册时间</span>
        <span class="info-value"></span>
      </div>
      <div class="info-item">
        <span class="info-label">公司官网</span>
        <span class="info-value">http://公司网址.com</span>
      </div>
      <div class="info-item">
        <span class="info-label">邮箱</span>
        <span class="info-value">1205285738@qq.com</span>
      </div>
      <div class="info-item">
        <span class="info-label">手机</span>
        <span class="info-value">12345678901</span>
      </div>
      <div class="info-item">
        <span class="info-label">座机</span>
        <span class="info-value">-</span>
      </div>
    </div>
    <div class="cusstmer-data">
      <div class="title">客户行为数据</div>
      <div class="sub-title"> 近90天站内行为（数据为T+2） </div>
      <div class="customter-list">
        <div class="list-item" v-for="item in 6" :key="item">
          <h6 class="num">131</h6>
          <div class="text">产品浏览数</div>
        </div>
      </div>
      <div class="cusstmer-li">
        <div class="li-item">
          <span class="li-item-title">最近搜索</span>
        </div>
        <div class="li-item">
          <span class="li-item-title">客户隐藏</span>
        </div>
        <div class="li-item">
          <span class="li-item-title">最常采购行业</span>
          <div class="li-item-box">
            <span style="color: #999">Cotton Bags 丨 Paper Boxes</span>
          </div>
        </div>
        <div class="li-item">
          <span class="li-item-title">最近询盘产品</span>
        </div>
        <div class="li-item">
          <div class="li-item-box img-list">
            <div class="product-item" v-for="item in 4" :key="item">{{ item }}</div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { Plus } from '@element-plus/icons-vue'
 defineProps({
  customer:{
    type:Object,
    default:() => {}
  }
})
</script>

<style lang="less" scoped>
div {
  box-sizing: border-box;
}
.chat-list {
  width: 100%;
  .info {
    width: 100%;
    padding: 16px 0 12px 24px;
    .header {
      width: 100%;
      display: flex;
      height: 40px;
      margin-bottom: 30px;
      .acavtor {
        width: 40px;
        height: 40px;
        border-radius: 100%;
        background-color: #666;
        margin-right: 15px;
      }
      .name-action {
        .name-action-name {
          display: flex;
          align-items: center;
          .img {
            width: 21px;
            padding-left: 5px;
            img {
              width: 21px;
            }
          }
        }
        .name-action-action {
        }
      }
    }
    .info-item {
      margin-bottom: 18px;
      overflow: hidden;
      display: flex;
      line-height: normal;
      font-size: 14px;
      color: #666;

      font-weight: 400;
      .info-label {
        text-align: right;
        width: 100px;
        white-space: nowrap;
        padding-right: 10px;
        &::after {
          content: ':';
        }
      }
      .info-value {
        text-align: left;
        text-overflow: ellipsis;
        white-space: nowrap;
        overflow: hidden;
      }
    }
  }
  .cusstmer-data {
    width: 100%;
    background: #fff;
    height: auto;
    padding: 21px 0 10px 25px;
    margin-top: 10px;
    .title {
      font-size: 18px;
      color: #333;
      margin-bottom: 18px;
    }
    .sub-title {
      font-size: 14px;
      color: #333;
      margin-top: 20px;
      margin-bottom: 18px;
    }
    .customter-list {
      display: flex;
      flex-wrap: wrap;
      .list-item {
        width: 33.3%;
        height: 55.5px;
        display: flex;
        flex-direction: column;
        border-right: 1px solid #ecedf0;
        border-bottom: 1px solid #ecedf0;
        padding-left: 17px;

        .num {
          font-size: 14px;
          font-weight: 400;
          color: #333;
          margin-bottom: 10px;
          margin-top: 0;
        }
        .text {
          font-size: 14px;
          font-weight: 400;
          color: #999;
        }
        &:nth-of-type(4n),
        &:first-of-type {
          padding-left: 0;
        }
        &:nth-of-type(3n) {
          border-right: 0;
        }

        &:nth-last-of-type(1) {
          border-bottom: 0;
        }
        &:nth-last-of-type(2) {
          border-bottom: 0;
        }
        &:nth-last-of-type(3) {
          border-bottom: 0;
        }
      }
    }
    .cusstmer-li {
      .li-item {
        font-size: 14px;
        font-weight: 400;
        color: #666;
        margin-bottom: 18px;
        .li-item-box {
        }
        .img-list {
          display: flex;
          // flex-wrap: wrap;
          .product-item {
            width: 90px;
            height: 90px;
            background-color: #999;
            margin-right: 14px;
            margin-bottom: 14px;
          }
        }
      }
    }
  }
}
</style>
