<template>
  <div class="company-page">
    <h1 class="title">公司信息</h1>

    <div class="content-wrapper">
      <!-- 左侧信息区域 -->
      <div class="info-section">
        <h2 class="section-title">基本信息</h2>

        <div class="info-list">
          <div class="info-item">
            <div class="label">卖家ID</div>
            <div class="value-wrapper">
              <div class="value">{{userInfo.storeId}}</div>
            </div>
          </div>

          <div class="info-item">
            <div class="label">法人名称</div>
            <div class="value-wrapper">
              <div class="value">{{userInfo.nickName}}</div>
            </div>
          </div>

          <div class="info-item">
            <div class="label">公司名称</div>
            <div class="value-wrapper">
              <div class="value">{{userInfo.country}}</div>
            </div>
          </div>

          <div class="info-item">
            <div class="label">法定地址</div>
            <div class="value-wrapper">
              <div class="value">{{userInfo.address}}</div>
            </div>
          </div>

          <div class="info-item">
            <div class="label">公司纳税人识别号</div>
            <div class="value-wrapper">
              <div class="value">{{userInfo.payTaxesCode}}</div>
            </div>
          </div>
        </div>
      </div>

      <!-- 右侧信息区域 -->
      <div class="right-section">
        <div class="info-card">
          <div class="card-header">
            <div class="icon-wrapper">
              <i class="icon">i</i>
            </div>
            <div class="text">您想更改您的信息吗？</div>
          </div>
          <div class="card-content">
            如果法律信息、文件或支付信息发生更改，请联系客服
          </div>
        </div>

        <div class="info-card">
          <div class="card-header">
            <div class="icon-wrapper">
              <i class="icon">i</i>
            </div>
            <div class="text">新的支付方式可用</div>
          </div>
          <ul class="payment-methods">
            <li class="method">PingPong</li>
            <li class="method">GEP</li>
          </ul>
          <a href="#" class="link more-info">了解更多信息</a>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
const userInfo = JSON.parse(localStorage.getItem('userInfo') as string)
// 这里可以添加需要的逻辑
</script>

<style scoped lang="less">
.company-page {
  padding: 20px 0;

  .title {
    font-size: 32px;
    font-weight: bold;
    margin-bottom: 40px;
  }

  .content-wrapper {
    display: flex;
    gap: 40px;
  }

  .info-section {
    flex: 1;

    .section-title {
      font-size: 24px;
      font-weight: 600;
      margin-bottom: 24px;
      color: #333;
    }

    .info-list {
      .info-item {
        display: flex;
        align-items: flex-start;
        margin-bottom: 20px;

        &:last-child {
          margin-bottom: 0;
        }

        .label {
          width: 140px;
          flex-shrink: 0;
          padding-right: 20px;
          color: #939aa1;
          font-size: 16px;
          line-height: 1.4;
        }

        .value-wrapper {
          flex: 1;

          .value {
            font-size: 16px;
            color: #253342;
            line-height: 1.4;
          }
        }
      }
    }
  }

  .right-section {
    width: 300px;

    .info-card {
      background: #f8f9fa;
      padding: 16px;
      border-radius: 4px;
      margin-bottom: 12px;

      &:last-child {
        margin-bottom: 0;
      }

      .card-header {
        display: flex;
        align-items: flex-start;
        gap: 8px;
        margin-bottom: 8px;

        .icon-wrapper {
          flex-shrink: 0;

          .icon {
            width: 25px;
            height: 25px;
            border: 1px solid #216bff;
            border-radius: 50%;
            display: flex;
            align-items: center;
            justify-content: center;
            font-style: italic;
            font-size: 18px;
            color: #216bff;
          }
        }

        .text {
          font-size: 18px;
          font-weight: 600;
          line-height: 1.4;
          color: #222121;
        }
      }

      .card-content {
        color: #666;
        line-height: 1.4;
        font-size: 16px;
      }

      .payment-methods {
        list-style: none;
        padding: 0;
        margin: 8px 0;

        .method {
          color: #333;
          line-height: 1.6;
          font-size: 16px;
          position: relative;
          padding-left: 12px;

          &::before {
            content: '•';
            position: absolute;
            left: 0;
          }
        }
      }

      .link {
        color: #2d79ff;
        text-decoration: none;
        font-size: 16px;
        font-weight: 600;

        &:hover {
          text-decoration: underline;
        }

        &.more-info {
          color: #2d79ff;
          font-size: 16px;
        }
      }
    }
  }
}
</style>
