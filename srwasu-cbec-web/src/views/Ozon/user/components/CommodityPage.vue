<template>
  <div class="commodity-page">
    <h1 class="title">商店信息</h1>

    <div class="notice-bar">
      您可以在橱窗页面上更改橱窗上的商标和名称 <a href="#" class="link">了解更多信息</a>
    </div>

    <div class="content-wrapper">
      <!-- 左侧信息区域 -->
      <div class="info-section">
        <div class="shop-name">
          <div class="name-header">
            <span>商店名称</span>
            <i class="help-icon">?</i>
          </div>
          <div class="name-content">{{ userInfo.storeName }}</div>

        </div>
        <a href="#" class="change-name" @click.prevent="showDialog = true">更改名称</a>
        <div class="shop-table">
          <div class="table-header">
            <div class="col shop-col">店铺名称</div>
            <div class="col date-col">更新日期</div>
            <div class="col status-col">
              状态
              <i class="help-icon">?</i>
            </div>
          </div>
          <div class="table-row">
            <div class="col shop-col">{{ userInfo.storeName }}</div>
            <div class="col date-col">{{ userInfo.updateTime }}</div>
            <div class="col status-col">已确认</div>
          </div>
        </div>
      </div>

      <!-- 右侧说明区域 -->
      <div class="right-section">
        <div class="info-card">
          <h2 class="card-title">如何更改名称</h2>
          <p class="card-content">
            为了创建申请，请点击"更改名称"。我们将对新名称进行验证，如果没有问题，客户将在两天时间内看到该名称。
          </p>
          <p class="card-content">
            为了名称通过验证，名称不能有：
          </p>
          <ul class="restriction-list">
            <li>脏话或行话词汇；</li>
            <li>表情符号和不可阅读的字符；</li>
            <li>错字；</li>
            <li>商店联系方式，包括网站链接或电话号码；</li>
            <li>"最佳"，"第一"，"最"和其他你无法用文件确认的单词；</li>
            <li>去他卖家的商标；</li>
            <li>商品的简单清单；</li>
            <li>"Ozon"/"Озон"的单词。</li>
          </ul>
          <p class="card-content">
            如果名称未通过验证，在没有先前确认的名称情况下，我们将使用自动生成的商店名称或您的法人名称。
          </p>
        </div>
      </div>
    </div>

    <!-- 更改名称弹窗 -->
    <el-dialog
v-model="showDialog" :show-close="true" title="更改公司的名称" width="460px" :close-on-click-modal="false"
      custom-class="rename-dialog">
      <div class="dialog-content">
        <div class="info-section">
          <div class="info-icon">
            <i class="el-icon-info"></i>
          </div>
          <div class="info-text">通过验证后客户将看到商店的名称</div>
        </div>

        <div class="form-item">
          <div class="label">店铺的新名称 <span class="required">*</span></div>
          <el-input v-model="newShopName" placeholder="请输入新的店铺名称" />
        </div>
      </div>

      <template #footer>
        <div class="dialog-footer">
          <el-button class="cancel-btn" @click="showDialog = false">取消</el-button>
          <el-button class="submit-btn" type="primary" :disabled="!newShopName" @click="handleSubmit">
            发送以进行审核
          </el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { updateStoreNameApi } from '@/api/ozon/warehouse/index'
import { ElMessage } from 'element-plus'

const showDialog = ref(false)
const newShopName = ref('')

// 获取用户信息
const userInfo = JSON.parse(localStorage.getItem('userInfo') as string)

// 提交处理
const handleSubmit = async () => {
  if (newShopName.value) {
    try {
      await updateStoreNameApi({
        id: userInfo.id,
        storeName: newShopName.value
      })
      
      // 更新本地存储的用户信息
      userInfo.storeName = newShopName.value
      localStorage.setItem('userInfo', JSON.stringify(userInfo))
      
      // 触发全局事件，通知顶部导航栏更新
      window.dispatchEvent(new CustomEvent('userInfoUpdated'))
      
      ElMessage.success('更改名称成功')
      showDialog.value = false
      newShopName.value = '' // 清空输入框
    } catch (error) {
      console.error(error)
      ElMessage.error('更改名称失败')
    }
  }
}
</script>

<style scoped lang="less">
.commodity-page {
  padding: 20px 0;

  .title {
    font-size: 32px;
    font-weight: bold;
    margin-bottom: 40px;
  }

  .notice-bar {
    background: #f0f6ff;
    padding: 12px 16px;
    border-radius: 4px;
    margin-bottom: 24px;
    font-size: 14px;
    color: #333;

    .link {
      color: #0066cc;
      text-decoration: none;

      &:hover {
        text-decoration: underline;
      }
    }
  }

  .content-wrapper {
    display: flex;
    gap: 80px;
  }

  .info-section {
    flex: 1;

    .shop-name {
      width: 300px;
      margin-bottom: 10px;
      display: flex;
      justify-content: space-between;

      .name-header {
        display: flex;
        align-items: center;
        gap: 8px;
        margin-bottom: 8px;
        font-size: 16px;
        color: #666;
        font-weight: bold;

        .help-icon {
          width: 16px;
          height: 16px;
          border: 2px solid #999;
          border-radius: 50%;
          display: flex;
          align-items: center;
          justify-content: center;
          font-size: 11px;
          color: #999;
        }
      }

      .name-content {
        font-size: 14px;
        color: #333;
        margin-bottom: 8px;
      }


    }

    .change-name {
      color: #0066cc;
      text-decoration: none;
      font-size: 14px;
      font-weight: 800;

      &:hover {
        text-decoration: underline;
      }
    }

    .shop-table {
      margin-top: 20px;

      .table-header {
        display: flex;
        background: #f8f9fa;
        padding: 12px 16px;
        border-radius: 4px 4px 0 0;
        border: 1px solid #e5e7eb;
        border-bottom: none;

        .help-icon {
          width: 14px;
          height: 14px;
          border: 1px solid #999;
          border-radius: 50%;
          display: inline-flex;
          align-items: center;
          justify-content: center;
          font-style: italic;
          font-size: 11px;
          color: #999;
          margin-left: 4px;
        }
      }

      .table-row {
        display: flex;
        padding: 12px 16px;
        border: 1px solid #e5e7eb;
        border-radius: 0 0 4px 4px;
      }

      .col {
        font-size: 14px;
        color: #333;
      }

      .shop-col {
        flex: 1;
      }

      .date-col {
        width: 120px;
      }

      .status-col {
        width: 100px;
        display: flex;
        align-items: center;
      }
    }
  }

  .right-section {
    width: 340px;

    .info-card {
      background: #f4fafe;
      padding: 16px;
      border-radius: 8px;

      .card-title {
        font-size: 16px;
        font-weight: 700;
        color: #333;
        margin-bottom: 12px;
      }

      .card-content {
        font-size: 15px;
        color: #353434;
        line-height: 1.4;
        margin-bottom: 12px;

        &:last-child {
          margin-bottom: 0;
        }
      }

      .restriction-list {
        list-style: none;
        padding: 0;
        margin: 0 0 12px;

        li {
          font-size: 15px;
          color: #333;
          line-height: 1.6;
          position: relative;
          padding-left: 12px;

          &::before {
            content: '•';
            position: absolute;
            left: 0;
          }
        }
      }
    }
  }
}

// 更新弹窗相关样式
:deep(.rename-dialog) {
  .el-dialog__header {
    margin: 0;
    padding: 20px;
    border-bottom: 1px solid #e5e7eb;
    position: relative;

    .el-dialog__title {
      font-size: 18px;
      font-weight: 500;
      color: #333;
    }

    .el-dialog__close {
      position: absolute;
      right: 20px;
      top: 50%;
      transform: translateY(-50%);
      font-size: 18px;
      color: #999;
    }
  }

  .el-dialog__body {
    padding: 24px 20px;
  }

  .el-dialog__footer {
    padding: 16px 20px;
    border-top: 1px solid #e5e7eb;
    margin-top: 0;
  }

  .el-input__inner {
    height: 36px;
    line-height: 36px;
    border-color: #dcdfe6;

    &:focus {
      border-color: #409eff;
    }

    &::placeholder {
      color: #999;
    }
  }

  .el-button {
    height: 32px;
    padding: 0 16px;
    font-size: 14px;
    border-radius: 4px;

    &.cancel-btn {
      border-color: #dcdfe6;
      color: #333;

      &:hover {
        color: #409eff;
        border-color: #409eff;
        background: #fff;
      }
    }

    &.submit-btn {
      background: #409eff;
      border-color: #409eff;

      &:hover {
        background: #66b1ff;
        border-color: #66b1ff;
      }

      &:disabled {
        background: #a0cfff;
        border-color: #a0cfff;
        color: #fff;
      }
    }
  }
}

.dialog-content {
  .info-section {
    display: flex;
    align-items: center;
    gap: 12px;
    margin-bottom: 24px;

    .info-icon {
      width: 48px;
      height: 48px;
      background: #f0f6ff;
      border-radius: 50%;
      display: flex;
      align-items: center;
      justify-content: center;

      i {
        color: #409eff;
        font-size: 24px;
      }
    }

    .info-text {
      font-size: 14px;
      color: #333;
      line-height: 1.4;
      flex: 1;
    }
  }

  .form-item {
    .label {
      font-size: 14px;
      color: #333;
      margin-bottom: 8px;
      display: flex;
      align-items: center;

      .required {
        color: #f56c6c;
        margin-left: 4px;
      }
    }

    .error-message {
      margin-top: 8px;
      color: #f56c6c;
      font-size: 14px;
      line-height: 1.4;
    }
  }
}

.dialog-footer {
  display: flex;
  justify-content: center;
  gap: 12px;
}
</style>
