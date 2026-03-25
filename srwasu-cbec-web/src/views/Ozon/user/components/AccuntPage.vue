<template>
  <div class="account-page">
    <h1 class="title">账户</h1>

    <div class="content-wrapper">
      <!-- 左侧信息区域 -->
      <div class="info-section">
        <div class="info-group">
          <div class="label">用户</div>
          <div class="value">{{userInfo.nickName}}</div>
        </div>

        <div class="info-group">
          <div class="label">Ozon ID</div>
          <div class="value">{{userInfo.ozonId}}</div>
        </div>

        <div class="info-group">
          <div class="label">电话号码</div>
          <div class="value">+86{{ userInfo.phone }}</div>
        </div>
      </div>

      <!-- 右侧管理账户区域 -->
      <div class="manage-section">
        <h2>管理账户</h2>
        <p>您可以在Ozon ID个人用户信息中查看有关您的账户的所有信息，而且进行设置。</p>
        <a href="#" class="link">转到您的 Ozon ID 个人资料</a>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
// 这里可以添加需要的逻辑
const userInfo = JSON.parse(localStorage.getItem('userInfo') as string)
</script>

<style scoped lang="less">
.account-page {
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

    .info-group {
      margin-bottom: 24px;
      border: 1px solid #e0e0e0;
      padding: 8px;
      border-radius: 10px;
      .label {
        color: #666;
        font-size: 14px;
        margin-bottom: 2px;
      }

      .value {
        font-size: 18px;
        color: #333;
        font-weight: 500;
      }
    }
  }

  .manage-section {
    width: 380px;
    background: #f4fafe;
    padding: 24px;
    border-radius: 4px;
    h2 {
      font-size: 24px;
      margin-bottom: 16px;
      margin-top: 0px;
      font-weight: bold;

    }

    p {
      color: #0c1d56;
      line-height: 1.5;
      margin-bottom: 16px;
      
    }

    .link {
      color: #005bff;
      text-decoration: none;
      font-size: 18px;
      font-weight: bold;
      &:hover {
        text-decoration: underline;
      }
    }
  }
}
</style>