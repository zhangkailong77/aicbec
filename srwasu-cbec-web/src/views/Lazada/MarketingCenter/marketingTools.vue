<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-04-23 16:19:49
 * @LastEditors: liangkai 971484265@qq.com
 * @LastEditTime: 2024-04-29 09:45:16
 * @FilePath: marketingTools.vue
 * @Descripttion: 
-->
<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-04-23 16:19:49
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-25 14:33:58
 * @FilePath: marketingTools.vue
 * @Descripttion: 
-->
<template>
  <div class="marketing-tools">
    <header class="breadcrumb">
      <el-breadcrumb :separator-icon="ArrowRight">
        <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
        <el-breadcrumb-item>营销工具</el-breadcrumb-item>
      </el-breadcrumb>
    </header>
    <h3 class="title">营销工具</h3>
    <section class="card-item tip">
      <img :src="toolsSvg" />
      <span class="text">
        感谢您使用营销工具，请留下您的宝贵
        <span class="link">建议</span>
      </span>
    </section>
    <section class="card-item conversion-rate">
      <header class="title">
        <div class="card-header">
          <span class="text">
            采纳智能优惠推荐，提升<span class="color-text">34%</span> 购买转化率
          </span>
          <el-link :underline="false" type="primary" :icon="RefreshRight">刷新卡片信息</el-link>
        </div>
        <p class="sub-title">这些商品具有很大的销售提升潜力</p>
      </header>
      <section class="recommendation">
        <div class="next-box badge">
          <img :src="tuijianSvg" />
          <span class="text-o">智能推荐</span>
        </div>
        <div class="recommendation-box">
          <div class="left">
            <div class="goods">
              <div class="image-card">
                <img
                  src="https://lzd-img-global.slatic.net/g/p/a8f570fb86abb4dcde773c5e1710b333.png_120x120q75.png_.webp" />
              </div>
              <div class="desc">
                <p class="desc-text">กล้องติดรถยนต์ 2023 กล้อง 3 กล้องติดรถยนต์ 1080P กล้องถอยหลัง เมนูไทย
                  เครื่องบันทึกภาพการขับขี่กลางคืน Car DVR เครื่องบันทึกการขับขี่</p>
                <p class="price">
                  <span class="currency-text">฿</span>
                  <span class="number-text-scope">529</span>
                </p>
              </div>
            </div>
            <div class="line-box">
              <div class="space-line"></div>
              <div class="triangle"></div>
            </div>
            <div class="coupon">
              <div class="voucher-card">
                <div class="voucher-left">
                  <div class="content">
                    <span class="currency-text">฿</span>
                    <span class="number-text-scope">50</span>
                    <span class="currency-icon">
                      <el-icon color="#1a71ff" :size="17">
                        <EditPen />
                      </el-icon>
                    </span>
                  </div>
                  <p class="desc">最低消费<span class="currency-text">฿</span><span class="number-text-scope">1,060</span>
                  </p>
                  <div class="half-circle half-circle-top"></div>
                  <div class="half-circle half-circle-bottom"></div>
                </div>
                <div class="voucher-right">
                  <p class="title">专属商品优惠券</p>
                  <p class="desc">特定商品</p>
                  <p class="time">2024/04/25 ~ 2025/04/25</p>
                </div>
              </div>
              <el-button color="#1a71ff">采纳建议</el-button>
            </div>
          </div>
          <div class="right">
            <img :src="upSvg" />
          </div>
        </div>
      </section>
    </section>

    <section class="card-item tool-collection">
      <header class="title">
        <span class="text"> 工具合集 </span>
      </header>
      <main class="collection-box">
        <section class="item-box-1">
          <h5 class="title">为您推荐的工具</h5>
          <div class="item-box">
            <div class="item-item" v-for="(item, index) in toolCollection" :key="index"
              @click="PageToolCollection(item)">
              <div class="div-box">
                <div class="div-item">
                  <div class="imgs">
                    <img :src="item.url" />
                  </div>
                  <div class="right-content">
                    <p class="title">{{ item.title }}</p>
                    <p class="desc">{{ item.desc }}</p>
                    <el-tag :type="typeCom(item)"> {{ item.tag }}</el-tag>
                  </div>
                </div>
                <div class="div-ites">
                  <div class="imgs">
                    <img :src="item.img" />
                  </div>
                  <div class="desc">{{ item.subtitle }}</div>
                </div>
                <div class="btn-box">
                  <el-button :class="itb.value == '0' ? 'manger-btn' : 'create-btn'" v-for="itb in item.btnlist"
                    :key="itb.value">{{ itb.label }}</el-button>
                </div>
              </div>
            </div>
          </div>
        </section>
        <section class="radio-boax">
          <el-radio-group v-model="status" size="large">
            <el-radio-button :label="item.value" v-for="item in actionlist" :key="item.value">
              {{ item.label }}
            </el-radio-button>
          </el-radio-group>
        </section>
        <div class="item-box item-box-box">
          <div class="item-item" v-for="(item, index) in toolList" :key="index" @click="PageToolCollection(item)">
            <div class="div-box">
              <div class="div-item">
                <div class="imgs">
                  <img :src="item.url" />
                </div>
                <div class="right-content">
                  <p class="title">{{ item.title }}</p>
                  <p class="desc">{{ item.desc }}</p>
                  <el-tag :type="typeCom(item)"> {{ item.tag }}</el-tag>
                </div>
              </div>
              <div class="div-ites">
                <div class="imgs">
                  <img :src="item.img" />
                </div>
                <div class="desc">{{ item.subtitle }}</div>
              </div>
              <div class="btn-box">
                <el-button :class="itb.value == '0' ? 'manger-btn' : 'create-btn'" v-for="itb in item.btnlist"
                  :key="itb.value">{{ itb.label }}</el-button>
              </div>
            </div>
          </div>
        </div>
      </main>
    </section>
    <section class="card-item ongoing-marketing">
      <header class="title">
        <span class="text"> 进行中的营销活动 </span>
      </header>
      <header class="action-list">
        <el-tabs v-model="activeName" class="demo-tabs">
          <el-tab-pane :label="item.label" :name="item.value" v-for="item in actionData" :key="item.value" />
        </el-tabs>
      </header>
      <main class="table-box">
        <tableView />
      </main>
    </section>
    <section class="card-item ongoing-marketing">
      <header class="title">
        <div class="card-header">
          <span class="text"> 卖家指南 </span>
          <el-link :underline="false" @click="showFold = !showFold" type="primary">
            <span> {{ showFold ? '隐藏' : '展示内容' }}</span>
            <el-icon class="el-icon--right">
              <ArrowUp v-if="showFold" />
              <ArrowDown v-else />
            </el-icon>
          </el-link>
        </div>
        <p class="sub-title" v-if="showFold">使用营销工具提升转化率</p>
      </header>
      <main class="buyer-box" v-if="showFold">
        <section class="buyer-item" v-for="(item, index) in sellerGuide" :key="index">
          <div class="imgs">
            <img :src="item.url" />
          </div>
          <span class="tags">{{ item.tags }}</span>
          <p class="desc">{{ item.title }}</p>
          <span class="eyes">
            <el-icon>
              <View />
            </el-icon>
            <span class="p-l-5px">{{ item.num }}</span>
          </span>
        </section>
      </main>
    </section>
  </div>
</template>

<script setup lang="ts">
import { toolCollection, toolList, actionlist, actionData, sellerGuide } from './commom'
import toolsSvg from '@/assets/svgs/tiktok/tools.svg'
import tuijianSvg from '@/assets/svgs/tiktok/tuijian.svg'
import upSvg from '@/assets/svgs/tiktok/up.svg'
import tableView from './components/tableView.vue'
import {
  ArrowRight,
  RefreshRight,
  ArrowUp,
  ArrowDown,
  EditPen,
  View
} from '@element-plus/icons-vue'
const { push } = useRouter()
const showFold = ref(false)
const status = ref('0')
const activeName = ref('0')
const typeCom = computed(() => {
  return (record) => {
    let type = record.type || ''
    return type == '0' ? '' : type == '1' ? 'success' : type == '2' ? 'danger' : ''
  }
})
const router = useRouter();
const titleToPathMap = {
  '店铺闪购': '/lazada/Flashpurchase/list',
  '常规优惠券': '/lazada/Coupon/list',
  '多件多折': '/lazada/FlexiCombo/list',
  '早鸟价': '/lazada/EarlyBirdPrice/list',
  '新用户优惠券': '/lazada/NewCustomer/list',
  '店铺粉丝优惠券': '/lazada/FanCoupons/list',
  '包邮': '/lazada/FreeShipping/list',
  '加购优惠': '/lazada/AddtoCartDiscount/list',
  '其他优惠券': '/lazada/OtherCoupons/list',
  '批发价': '/lazada/WholesalePrice/list'
};

// 方法：点击工具项时触发
const PageToolCollection = (item) => {
  const path = titleToPathMap[item.title];
  if (path) {
    router.push({ path });
  } else {
    console.warn(`未找到路径映射的标题: ${item.title}`);
  }
};
</script>

<style lang="scss" scoped>
$ct1: rgb(0 0 0 / 65%);
$ct2: #1a71ff;
$ct3: #4f5669;

* {
  box-sizing: border-box;
}

p {
  padding: 0;
  margin: 0;
}

.marketing-tools {
  width: 100%;
  height: 100%;
  padding: 12px 24px;
  margin: 0 auto;

  .breadcrumb {
    margin-bottom: 16px;
  }

  >.title {
    position: relative;
    display: flex;
    margin-right: 4px;
    font-size: 24px;
    font-weight: 600;
    color: $ct1;
    align-items: center;
  }

  .card-item {
    min-width: 100px;
    padding: 12px 20px 16px;
    margin-bottom: 16px;
    background: #fff;
    border: 0 solid transparent;
    border-radius: 18px;
    box-shadow: 0 1px 12px 1px rgb(132 152 208 / 7%);

    >.title {
      margin-bottom: 20px;

      .text {
        font-size: 20px;
        font-style: normal;
        font-weight: 700;
        line-height: 23px;
        color: #2e3346;
      }

      .sub-title {
        margin-top: 8px;
        margin-bottom: 16px;
        font-family: Roboto;
        font-size: 14px;
        font-style: normal;
        font-weight: 400;
        line-height: 16px;
        color: #595f6d;
      }
    }
  }

  .tip {
    color: $ct1;

    img {
      vertical-align: middle;
    }

    .text {
      margin: 0 8px 0 12px;
      vertical-align: middle;
      cursor: pointer;
    }

    .link {
      color: $ct2;
    }
  }

  .conversion-rate {
    .card-header {
      display: flex;
      align-items: center;
      justify-content: space-between;
    }

    .recommendation {
      height: 206px;
      padding: 0 0 18px;
      margin: 18px 0;
      background: rgb(232 241 255 / 20%);
      border: 1px solid #d1e3ff;
      border-radius: 16px;
      flex-flow: column;

      .badge {
        position: relative;
        top: -1px;
        left: -1px;
        display: flex;
        width: 93px;
        padding: 4px 12px;
        color: #fff;
        background: linear-gradient(90deg, #1a71ff 0%, #e168ff 100%);
        border-radius: 16px 0;
        flex-flow: row;
        align-items: center;

        img {
          margin: 0 3px 0 0;
        }

        .text-o {
          font-size: 12px;
          color: #fff;
        }
      }

      .recommendation-box {
        display: flex;
        height: 160px;
        margin-top: 6px;
        justify-content: space-between;

        .left {
          display: flex;

          .goods {
            margin: 0 30px;

            .image-card {
              position: relative;
              z-index: 0;
              display: flex;
              width: 120px;
              height: 120px;
              overflow: hidden;
              border-radius: 12px;
              justify-content: center;
              align-items: center;

              img {
                width: 100%;
                height: 100%;
              }
            }

            .desc {
              font-size: 14px;
              line-height: 16px;

              .desc-text {
                width: 120px;
                margin: 4px 0;
                overflow: hidden;
                color: $ct1;
                text-overflow: ellipsis;
                white-space: nowrap;
              }

              .price {
                font-size: 1em;
                white-space: nowrap;

                .currency-text {
                  margin-right: 0.2em;
                  font-size: 0.8em;
                  font-weight: 300;
                  color: #999;
                }

                .number-text-scope {
                  font-size: 1em;
                  color: $ct1;
                }
              }
            }
          }

          .line-box {
            display: flex;
            flex-flow: row;
            align-items: center;
            margin: 0 22px 0 0;

            .space-line {
              height: 168px;
              border-right: 1px solid #e3e7f1;
            }

            .triangle {
              position: relative;
              right: 1px;
              width: 0;
              height: 0;
              border-top: 8px solid rgb(0 0 0 / 0%);
              border-bottom: 9px solid rgb(0 0 0 / 0%);
              border-left: 8px solid #e3e7f1;
            }
          }

          .coupon {
            display: flex;
            flex-flow: column;
            justify-content: space-around;
            align-items: center;

            .voucher-card {
              position: relative;
              display: flex;
              height: 102px;
              margin-bottom: 16px;
              font-size: 14px;
              line-height: 12.17px;
              color: #fe4f65;
              background: #fff6f7;
              border: 2px solid #fecfd5;
              border-radius: 16px;

              .voucher-left {
                position: relative;
                display: flex;
                width: 180px;
                padding: 10px;
                border-radius: 16px;
                flex-direction: column;
                justify-content: center;
                align-items: center;

                .half-circle {
                  position: absolute;
                  left: 172px;
                  z-index: 1;
                  width: 16px;
                  height: 8px;
                  background: #fff;
                  border: 2px solid #fecfd5;
                  border-top: none;
                  border-bottom-right-radius: 10px;
                  border-bottom-left-radius: 10px;
                }

                .half-circle-top {
                  top: -2px;
                }

                .half-circle-bottom {
                  bottom: -2px;
                  transform: rotate(180deg);
                }

                &::before {
                  position: absolute;
                  top: 20%;
                  right: 0;
                  height: 60%;
                  border-right: 1px dashed #fe4960;
                  content: '';
                }

                .content {
                  display: flex;
                  margin: 0 0 4px;

                  .currency-text {
                    margin-right: 0.2em;
                    font-size: 0.8em;
                    font-weight: 300;
                  }

                  .number-text-scope {
                    font-size: 1em;
                  }

                  .currency-icon {
                    position: relative;
                    top: -2px;
                    margin: 0 0 0 2.5px;
                    cursor: pointer;
                  }
                }

                .desc {
                  margin: 4px 0 0;

                  .currency-text {
                    margin-right: 0.2em;
                    font-size: 0.8em;
                    font-weight: 300;
                  }

                  .number-text-scope {
                    font-size: 1em;
                  }
                }
              }

              .voucher-right {
                display: flex;
                min-width: 297px;
                padding: 20px 24px;
                border-radius: 16px;
                flex-direction: column;
                justify-content: space-between;

                .title {
                  display: inline-block;
                  margin: 0 0 2.5px;
                  margin-bottom: 5px;
                  font-size: 20px;
                  font-weight: 700;
                }

                .desc {
                  margin: 2.5px 0;
                  font-size: 14px;
                }

                .time {
                  margin: 2.5px 0 0;
                  font-size: 14px;
                }
              }
            }

            :deep(.el-button) {
              height: 40px;
              padding: 0 88px;
              font-size: 18px;
              border-radius: 8px;
            }
          }
        }

        .right {
          position: relative;
          right: 18px;
          bottom: -16px;
          display: flex;
          flex-direction: column;
          justify-content: flex-end;
        }
      }
    }
  }

  .tool-collection {
    .collection-box {
      .item-box-1 {
        position: relative;
        display: flex;
        padding: 16px 16px 12px;
        background: #e8f1ff;
        background-image: url('@/assets/svgs/tiktok/bg.svg');
        border-radius: 16px;
        flex-direction: column;

        .title {
          z-index: 5;
          margin: 0 0 12px;
          font-size: 16px;
          font-weight: 500;
          color: $ct1;
        }
      }

      .radio-boax {
        margin: 16px 0;

        :deep(.el-radio-group) {
          gap: 16px;
        }

        :deep(.el-radio-button) {
          color: #5e667d;
          background-color: #f2f3f7;
          border: 1px solid #f2f3f7;
          border-radius: 8px;
        }

        :deep(.el-radio-button__inner) {
          color: #5e667d;
          background-color: #f2f3f7;
          border: 1px solid #f2f3f7;
          border-radius: 8px;
        }

        :deep(.is-active .el-radio-button__inner) {
          color: #fff;
          background-color: #1a71ff;
          border-color: #1a71ff;
        }
      }
    }
  }

  .item-box {
    display: flex;
    flex-wrap: wrap;
    gap: 20px;

    .item-item {
      position: relative;
      width: calc(33% - 20px);
      min-height: 117px;

      .div-box {
        position: absolute;
        width: 100%;
        height: 117px;
        max-width: 1000px;
        padding: 16px;
        overflow: hidden;
        cursor: pointer;
        background: #fff;
        border: 1px solid #e2e4f1;
        border-radius: 12px;
        transition: height 0.11s linear;

        .btn-box {
          display: flex;
          gap: 8px;
          width: 100%;
          align-items: center;
          justify-content: space-around;

          .manger-btn {
            height: 34px;
            line-height: 32px;
            color: #1a71ff;
            border: 1px solid #76aaff;
            border-radius: 8px;
            flex: 1;
          }

          .create-btn {
            height: 34px;
            line-height: 32px;
            color: #fff;
            background: #1a71ff;
            border-color: #1a71ff;
            border-radius: 8px;
            flex: 1;
          }
        }

        .div-item {
          display: flex;
          width: 100%;
        }

        .div-ites {
          display: flex;
          width: calc(100% - 16px);
          height: 150px;
          padding: 0 10px;
          margin: 16px 8px;
          overflow: hidden;
          background: #f5f8fd;
          border-radius: 8px;
          align-items: center;
          justify-content: center;

          .imgs {
            width: 150px;
            height: 150px;

            img {
              width: 100%;
              height: 100%;
            }
          }

          .desc {
            display: -webkit-box;
            margin-left: 13px;
            overflow: hidden;
            font-size: 12px;
            line-height: 14px;
            color: #2e3346;
            text-overflow: ellipsis;
            -webkit-box-align: start;
            -webkit-box-orient: vertical;
            -webkit-line-clamp: 7;
          }
        }

        &:hover {
          z-index: 999;
          height: 331px;
          // height: 331px;
          box-shadow: 0 4px 40px #0000001a;
        }
      }

      .imgs {
        width: 60px;
        height: 60px;
        margin-right: 16px;

        img {
          width: 100%;
          height: 100%;
        }
      }

      .right-content {
        .title {
          margin-bottom: 8px;
          font-size: 18px;
          line-height: 21px;
          color: #2e3346;
        }

        .desc {
          display: -webkit-box;
          height: 28px;
          margin-bottom: 9px;
          overflow: hidden;
          font-size: 12px;
          line-height: 14px;
          color: #595f6d;
          text-overflow: ellipsis;
          -webkit-box-align: start;
          -webkit-box-orient: vertical;
          -webkit-line-clamp: 2;
        }
      }
    }
  }

  .ongoing-marketing {
    .card-header {
      display: flex;
      align-items: center;
      justify-content: space-between;
    }

    >.title {
      .sub-title {
        margin: 5px 0 12px;
        color: #acb2c4;
      }
    }

    .buyer-box {
      display: flex;
      flex-wrap: wrap;
      gap: 18px;

      .buyer-item {
        display: flex;
        flex-direction: column;
        width: calc(20% - 18px);

        .imgs {
          width: 100%;
          margin-bottom: 9px;
          overflow: hidden;
          border-radius: 8px;
          aspect-ratio: 1/0.53;

          img {
            width: 100%;
          }
        }

        .tags {
          width: fit-content;
          padding: 0 8px;
          margin-bottom: 9px;
          font-size: 12px;
          line-height: 20px;
          color: #757f9c;
          text-align: center;
          background-color: #f2f3f7;
          border-radius: 4px;
        }

        .desc {
          display: -webkit-box;
          height: 16px;
          margin-bottom: 8px;
          overflow: hidden;
          font-size: 14px;
          font-weight: 700;
          line-height: 16px;
          color: #2f333e;
          text-overflow: ellipsis;
          -webkit-box-align: start;
          -webkit-box-orient: vertical;
          -webkit-line-clamp: 1;
        }

        .eyes {
          display: flex;
          align-items: center;
          margin-left: 4px;
          font-size: 14px;
          line-height: 16px;
          color: #757f9c;
        }
      }
    }
  }
}
</style>
