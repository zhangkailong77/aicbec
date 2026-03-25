<template>
  <div class="page">
    <div class="commodity-add-page">
      <div class="header">
        <h1 class="title">添加商品</h1>
        <a href="#" class="help-link">了解详细信息</a>
      </div>

      <div class="limits-info">
        <div class="limit-item">
          <el-tooltip content="商品总数量限制" placement="top">
            <div class="info-icon-wrapper">
              <el-icon>
                <InfoFilled />
              </el-icon>
            </div>
          </el-tooltip>
          <span class="label">商品总限额</span>
          <span class="number-tag">999</span>
        </div>
        <div class="limit-item">
          <el-tooltip content="每日可添加商品数量" placement="top">
            <div class="info-icon-wrapper">
              <el-icon>
                <InfoFilled />
              </el-icon>
            </div>
          </el-tooltip>
          <span class="label">每日限额：</span>
          <span class="limit-text">可以添加</span>
          <span class="number-tag">999</span>
          <span class="limit-text">可以更改</span>
          <span class="number-tag">2000</span>
        </div>
      </div>

      <div class="content-wrapper">
        <!-- 左侧添加方式 -->
        <div class="left-section">
          <div class="method-row">
            <!-- 手动添加模块 -->
            <div class="method-card manual-card" @click="handleEditProduct">
              <img src="@/assets/imgs/ozon/manual-add.png" alt="手动添加" />
            </div>

            <!-- 通过模板模块 -->
            <div class="method-card">
              <img src="@/assets/imgs/ozon/template-add.png" alt="通过模板" />
            </div>
          </div>

          <!-- Seller API 模块 -->
          <div class="method-row">
            <div class="method-card api-card">
              <img src="@/assets/imgs/ozon/api-add.png" alt="通过API" />
            </div>
          </div>

          <!-- 添加新的产品创建模块 -->
          <div class="method-row">
            <div class="method-card products-card">
              <img src="@/assets/imgs/ozon/products-create.png" alt="其他卖家已在Ozon上销售相同商品" />
            </div>
          </div>
        </div>

        <!-- 右侧信息卡片 -->
        <div class="right-section">
          <!-- 减少物流成本卡片 -->
          <div class="info-card">
            <img src="@/assets/imgs/ozon/reduce-cost.png" alt="减少物流成本" />
          </div>

          <!-- 随时随地添加商品卡片 -->
          <div class="info-card">
            <img src="@/assets/imgs/ozon/mobile-add.png" alt="随时随地添加商品" />
          </div>
        </div>
      </div>
    </div>
  </div>
</template>
<script setup lang="ts">
import { InfoFilled } from '@element-plus/icons-vue'
import { useRouter } from 'vue-router'

const router = useRouter()
// 这里可以添加需要的逻辑
// 编辑商品
const handleEditProduct = () => {
  router.push('/ozonProduct/CommodityCreate')
}
</script>

<style scoped lang="less">
.page {
  width: 100%;
  height: 100%;
  background-color: #fff;
}

.commodity-add-page {
  padding: 30px;
  width: 80%;
  margin: 0 auto;
  margin-bottom: 50px;

  .header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 24px;

    .title {
      margin-top: 24px;
      font-size: 36px;
      font-weight: 700;
      color: #333;
      margin: 0;
    }

    .help-link {
      color: #005bff;
      text-decoration: none;
      font-size: 18px;
      font-weight: 700;

      &:hover {
        text-decoration: underline;
      }
    }
  }

  .limits-info {
    display: flex;
    gap: 24px;
    margin-bottom: 32px;

    .limit-item {
      display: flex;
      align-items: center;
      gap: 8px;
      padding: 8px 16px;
      background: #fff;
      border: 1px solid #e4e7ed;
      border-radius: 20px;

      .info-icon-wrapper {
        display: flex;
        align-items: center;
        justify-content: center;
        width: 20px;
        height: 20px;
        background-color: #fff;
        border-radius: 50%;
        cursor: help;

        .el-icon {
          font-size: 14px;
          color: #005bff;
        }
      }

      .label {
        font-size: 18px;
        color: #000000;
        font-weight: 700;
      }

      .limit-text {
        font-size: 16px;
        color: #000000;
      }

      .number-tag {
        display: inline-flex;
        align-items: center;
        justify-content: center;
        min-width: 40px;
        height: 24px;
        padding: 0 8px;
        background: #f0f2f5;
        border-radius: 12px;
        font-size: 14px;
        color: #333;
      }
    }
  }

  .content-wrapper {
    display: flex;
    gap: 24px;

    .left-section {
      flex: 2;
      display: flex;
      flex-direction: column;
      gap: 24px;

      .method-row {
        display: flex;
        gap: 24px;
      }

      .method-card {
        flex: 1;

        img {
          width: 100%;
          height: auto;
          object-fit: contain;
        }

        &.manual-card {
          cursor: pointer;
          transition: all 0.3s ease;
          border: 2px solid transparent;
          border-radius: 12px;

          &:hover {
            border-color: #e5f1ff;
            background-color: #f5f9ff;
            box-shadow: 0 0 0 2px #e5f1ff;
          }
        }
      }

      .api-card {
        width: 100%;
      }

      .products-card {
        width: 100%;

        img {
          width: 100%;
          height: auto;
          object-fit: contain;
        }
      }
    }

    .right-section {
      flex: 1;
      display: flex;
      flex-direction: column;
      gap: 24px;

      .info-card {
        img {
          width: 100%;
          height: auto;
        }
      }
    }
  }
}
</style>
