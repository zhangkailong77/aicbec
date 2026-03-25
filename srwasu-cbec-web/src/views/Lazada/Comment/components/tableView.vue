<template>
  <div class="table-view">
    <el-checkbox-group>
      <header class="table-header-top">
        <el-space :size="20">
          <el-checkbox />
          <div class="huifu-box">
            <span class="text-num">0</span>
            <span class="text">已选择</span>
          </div>
          <el-button plain color="#1a71ff"> 批量回复(1)</el-button>
        </el-space>
      </header>
      <header class="table-header">
        <span>内容</span>
        <span>评分</span>
        <span>商品质量</span>
        <span>
          转发至“店铺动态”
          <el-tooltip class="box-item" effect="light" placement="bottom">
            <template #content>
              <div style="max-width: 250px"
                >图文review可以被转发至“店铺动态”。优质review将会促进订单转化。Lazada平台也会挑选店铺内优质review转发至Like频道（Lazada
                app第二个按钮），这些优质review也会增加你的商品曝光。</div
              >
            </template>
            <span style="padding-top: 5px; padding-left: 5px">
              <el-icon size="14px" color="#909399">
                <QuestionFilled />
              </el-icon>
            </span>
          </el-tooltip>
        </span>
        <span>操作 </span>
      </header>
      <main class="table-data">
        <section class="goods-item" v-for="item in 10" :key="item">
          <header class="order-header">
            <div class="left">
              <el-space :size="16">
                <el-checkbox />
                <div class="order">
                  <span class="text">订单:</span>
                  <el-link :underline="false" type="primary">
                    <span>850195582095107</span>
                    <el-icon class="el-icon--right"><DocumentCopy /></el-icon>
                  </el-link>
                </div>
              </el-space>
            </div>
            <div class="right">
              <el-space :size="10">
                <el-avatar
                  :size="16"
                  src="https://cube.elemecdn.com/3/7c/3ea6beec64369c2642b92c6726f1epng.png"
                />
                <el-link :underline="false" type="primary">
                  <span>Timming</span>
                  <el-icon class="el-icon--right"><ChatDotSquare /></el-icon>
                </el-link>
              </el-space>
            </div>
          </header>
          <section class="conetnt">
            <div class="item-box">
              <p class="form-item">
                <span class="label">主评：</span>
                <span class="value"
                  >สินค้าตรงตามปก
                  พร้อมใช้งานครับบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบบ</span
                >
              </p>
              <div class="imgs">
                <img
                  src="https://lzd-img-global.slatic.net/g/ugc/8094132bb23e416e9dc578ff9b1953d9_2_1713621168.963127.jpg_2200x2200q80.jpg_.webp"
                  style="width: 100%; height: 100%"
                />
              </div>
              <p class="sub-item">
                <span class="label">创建:</span>
                <span class="value">
                  <el-space :size="2">
                    <span>20</span>
                    <span>四月</span>
                    <span>2024</span>
                  </el-space>
                </span>
              </p>
              <p class="sub-item">
                <span class="label">修改:</span>
                <span class="value">
                  <el-space :size="2">
                    <span>20</span>
                    <span>四月</span>
                    <span>2024</span>
                  </el-space>
                </span>
              </p>
            </div>
            <div class="item-box">
              <div class="form-item">
                <label class="label">整体评分:</label>
                <el-rate v-model="start" disabled text-color="#ff9900" size="large" />
              </div>
              <div class="form-item">
                <label class="label">商品质量:</label>
                <el-rate v-model="start" disabled text-color="#ff9900" size="large" />
              </div>
              <div class="form-item">
                <label class="label">物流评分:</label>
                <el-rate v-model="start" disabled text-color="#ff9900" size="large" />
              </div>
              <div class="form-item">
                <label class="label">卖家服务评分:</label>
                <el-rate v-model="start" disabled text-color="#ff9900" size="large" />
              </div>
            </div>
            <div class="item-box">
              <div class="imgc">
                <img
                  src="https://lzd-img-global.slatic.net/g/p/b9c1435c51d1ccdb14225ae12c2c357a.png_80x80q80.png_.webp"
                  style="width: 100%; height: 100%"
                />
              </div>
              <div class="contents">
                <p class="desc">
                  CCTV Wi-Fi ใหม่ปี 2023 มีกล้อง 2 ตัว 2 เลนส์ 5MP/1080PSouthOcean CSDDR มุมกว้าง
                  หมุนได้ 360 องศา อินพุตลำโพงไมโครโฟน Ai สำหรับภาพสียามค่ำคืน
                </p>
                <div class="id-name">
                  <span>ID: 4872555718</span>
                  <el-icon class="el-icon--right"><DocumentCopy /></el-icon>
                </div>
              </div>
            </div>
            <div class="item-box">
              <el-switch />
            </div>
            <div class="item-box">
              <el-space direction="vertical">
                <el-button color="#1a71ff"> 回复</el-button>
                <el-button plain color="#1a71ff"> 报告审查</el-button>
              </el-space>
            </div>
          </section>
        </section>
        <footer class="pagination-footer">
          <el-pagination background layout="prev, pager, next,total ,jumper" :total="1000" />
        </footer>
      </main>
    </el-checkbox-group>
  </div>
</template>

<script setup lang="ts">
import { DocumentCopy, QuestionFilled, ChatDotSquare } from '@element-plus/icons-vue'
const start = ref(5)
</script>

<style lang="scss" scoped>
* {
  box-sizing: border-box;
}

p {
  padding: 0;
  margin: 0;
}

.table-view {
  width: 100%;

  .table-header-top {
    display: flex;
    align-items: center;
    padding: 16px;

    .huifu-box {
      font-size: 14px;

      :deep(.el-button) {
        height: 32px;
        padding: 0 12px;
        font-size: 14px;
        border-width: 1px;
        border-radius: 8px;
      }

      .text-num {
        margin-right: 4px;
        color: #858b9c;
      }

      .text {
        color: #000000a6;
      }
    }
  }

  .table-header {
    display: flex;
    padding: 12px 0;
    margin-bottom: 0;
    background: #f5f8fd;
    border: 1px solid #eee;
    border-radius: 12px;
    box-shadow: none;

    > span {
      padding-left: 16px;
      font-family: Roboto;
      font-size: 14px;
      font-style: normal;
      font-weight: 400;
      line-height: 16px;
      color: #2e3346;
      text-align: left;

      &:nth-of-type(1) {
        flex: 3;
      }

      &:nth-of-type(2) {
        flex: 2;
      }

      &:nth-of-type(3) {
        flex: 1.5;
      }

      &:nth-of-type(4) {
        flex: 1;
      }

      &:nth-of-type(5) {
        flex: 1;
      }
    }
  }

  .table-data {
    width: 100%;

    .goods-item {
      width: 100%;
      padding: 0;
      margin-top: 15px;
      overflow: hidden;
      background: #fff;
      border: 1px solid #e3e7f1;
      border-radius: 12px;
      box-shadow: 0 1px 12px 1px rgb(132 152 208 / 7%);

      .order-header {
        position: relative;
        display: flex;
        margin-bottom: 0;
        background: #f5f8fd;
        justify-content: space-between;
        align-items: center;

        .left,
        .right {
          display: flex;
          height: 40px;
          padding: 0 16px;
          align-items: center;
        }
      }

      .conetnt {
        display: flex;

        .item-box {
          padding-left: 16px;
          margin: 12px 5px 5px 16px;
          font-family: Roboto;
          font-size: 14px;
          font-style: normal;
          font-weight: 400;
          line-height: 16px;
          color: #2e3346;
          text-align: left;

          &:nth-of-type(1) {
            flex: 3;
            border-right: 1px solid #e3e7f1;

            .form-item {
              margin-bottom: 4px;
              overflow: hidden;
              font-size: 12px;
              line-height: 18px;
              letter-spacing: 0;
              color: #333;
              word-break: break-word;
              cursor: pointer;

              .label {
                font-weight: 700;
              }

              .value {
                font-weight: 400;
              }
            }

            .imgs {
              position: relative;
              z-index: 1;
              width: 64px;
              height: 64px;
              cursor: pointer;
              border: 1px solid #ebecf0;
              border-radius: 8px 4px;
            }

            .sub-item {
              margin: 4px 0;
              font-family: Roboto;
              font-size: 12px;
              font-style: normal;
              font-weight: 400;
              line-height: 16px;
              color: #858b9c;
            }
          }

          &:nth-of-type(2) {
            border-right: 1px solid #e3e7f1;
            flex: 2;

            .form-item {
              height: auto;
              font-family: Roboto;
              font-size: 14px;
              font-style: normal;
              font-weight: 400;
              line-height: 16px;
              color: #4f5669;

              .label {
                display: inline-block;
                width: 45%;
                min-width: 44px;
                text-align: left;
              }

              &:nth-of-type(1) {
                font-weight: 700;
              }
            }
          }

          &:nth-of-type(3) {
            position: relative;
            z-index: 0;
            display: flex;
            font-size: 0.9em;
            border-right: 1px solid #e3e7f1;
            flex: 1.5;

            .imgc {
              width: 36px;
              height: 36px;
              border: 1px solid #ebecf0;
              border-radius: 8px 4px;
            }

            .contents {
              display: flex;
              margin-left: 8px;
              flex: 1;
              flex-direction: column;

              .desc {
                display: -webkit-box;
                width: 80%;
                max-height: 2.6em;
                overflow-y: hidden;
                font-family: Roboto;
                font-size: 14px;
                font-style: normal;
                font-weight: 400;
                line-height: 20px;
                color: #4f5669;
                text-overflow: ellipsis;
                -webkit-box-orient: vertical;
                -webkit-line-clamp: 2;
              }

              .id-name {
                display: flex;
                width: fit-content;
                max-width: 100%;
                overflow: hidden;
                font-size: 12px;
                color: #858b9c;
                align-items: center;
              }
            }
          }

          &:nth-of-type(4) {
            border-right: 1px solid #e3e7f1;
            flex: 1;
          }

          &:nth-of-type(5) {
            flex: 1;
            display: flex;
            justify-content: center;

            :deep(.el-button) {
              width: 120px;
            }
          }
        }
      }
    }

    .pagination-footer {
      padding-bottom: 20px;
      margin-top: 20px;
    }
  }
}
</style>
