<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-03-13 16:33:56
 * @FilePath: listTableCard.vue
 * @Descripttion: 
-->

<template>
  <div class="list-card">
    <el-card class="box-card">
      <template #header>
        <div class="card-header">
          <span class="titles">为你推荐的商机</span>
        </div>
      </template>
      <div class="item-box">
        <div v-for="(item, index) in listData" :key="index" class="item-box-item">
          <div class="item-left">
            <div class="item-title">
              <span class="round-die"></span>
              <span class="text-portie" @click="handlerDetail(item)">
                SAMSUNG Galaxy A14 4G LTE (128GB + 4GB) Unlocked Worldwide (Only T-Mobile/Mint/Metro USA Market) 6.6""
                50MP Triple Camera + (15W Wall Charger)
              </span>
            </div>
            <div class="item-sign">
              <el-button>报价反馈</el-button>
              <!-- <span class="item-num">{{ `${item.num} ${item.pieces}` }}</span> -->
              <span class="item-num">{{ `${item.num}` }}</span>
              <span class="item-address">
                <span style="padding-right: 5px">发布地点</span>
                <img :src="item.destinationCountryImg" alt="" />
                {{ item.destinationCountry }}
              </span>
            </div>
            <div class="item-content">

              [Shockproof Protection] Shockproof case specially designed for Samsung Galaxy A14 4G/5G (2023
              released).Double layer structure made by premium flexible rubber and hard polycarbonate material can provide
              additional shock absorption protection.Reinforced corner effectively absorb bumps from any angle when
              dropping.
            </div>
            <div class="item-time">{{ item.period }}发布</div>
          </div>
          <div class="item-right">
            <div class="item-right-title">
              <div class="names">
                <span>{{ splitName(item.personCharge) }}</span>
                <span>{{ item.personalName }}</span>
              </div>
              <div class="email">
                <el-input readonly size="small" placeholder="Email Confirmed" value="" />
              </div>
            </div>
            <div class="item-right-price">
              <div class="pric-box">
                <span>
                  <el-button color="#ff6a00" @click="handlerQuotation(item)" :disabled="item.surplusQuotationSeat <= 0">立即报价</el-button>
                </span>
                <span> 剩余 <span>{{ item.surplusQuotationSeat > 0 ? item.surplusQuotationSeat : 0}}</span>个报价席位 </span>
              </div>
              <div class="position-close" @click="handlerDel(item)">
                <el-icon size="18px">
                  <Close />
                </el-icon>
              </div>
            </div>
          </div>
        </div>
      </div>

      <template #footer>Footer content</template>
    </el-card>
    <div class="pagination-box">
      <el-pagination v-model:current-page="searchForm.pageNo" :page-size="searchForm.pageSize" size="small" background next-text="下一页" prev-text="上一页" layout="prev, pager, next,total" :total="total" />
    </div>
  </div>
</template>

<script lang="ts" setup>
import { Close } from '@element-plus/icons-vue'
import { page as offerPage, del as offerDel } from '@/api/B2B/businessInfo/index'
defineExpose({
  offerList
})

const router = useRouter()
const total = ref(0)
const listData = ref([])
const searchForm = reactive({
  pageNo: 1,
  pageSize: 10,
  productName: '',
  productCode: ''
})
const splitName = computed(() => {
  return str => {
    return str ? str.slice(0, 1) : ''
  }
})
const handlerQuotation = (record) => {
  router.push(`/b2b/RFQform?id=${record.id}`)
}
const handlerDetail = (item) => {
  router.push(`/b2b/RFQDetail?id=${item.id}`)
}
// 初始化数据
async function offerList(data) {
  if (data) {
    searchForm.productName = data.productName
  }

  const res = await offerPage(searchForm)
  listData.value = res.list
  total.value = res.total
}
const handlerDel = async (record) => {
  await offerDel({ id: record.id })
  ElNotification({
    title: '成功',
    message: '删除成功',
    type: 'success'
  })
  await offerList(undefined)
}
offerList(undefined)
</script>

<style lang="less" scoped>
.list-card {
  .box-card {
    width: 100%;
    box-sizing: border-box;
    padding: 0 19px;

    .card-header {
      width: 100%;
      height: 57px;
      line-height: 57px;

      .titles {
        color: #333;
        font-size: 14px;
      }
    }

    .item-box {
      width: 100%;

      .item-box-item {
        width: 100%;
        min-height: 163px;
        display: flex;
        padding: 20px 0;
        box-sizing: border-box;
        border-bottom: 1px solid #dae2ed;

        .item-left {
          width: 60%;

          .item-title {
            .round-die {
              display: inline-block;
              border-radius: 50%;
              width: 8px;
              height: 8px;
              background-color: #f33;
              margin-right: 10px;
            }

            .text-portie {
              cursor: pointer;
            }

            width: calc(100% - 10px);
            text-overflow: ellipsis;
            white-space: nowrap;
            overflow: hidden;

            display: inline-block;
            font-size: 14px;
            font-weight: 400;
            color: #3592d9;
          }

          .item-sign {
            width: 100%;
            box-sizing: border-box;
            height: 33px;
            margin-top: 28px;
            font-size: 12px;
            font-weight: 400;
            color: #999;
            display: flex;
            align-items: center;

            :deep(.el-button) {
              font-size: 12px;
              color: #999;
              padding: 6px;
            }

            .item-num {
              margin-left: 30px;
            }

            .item-address {
              margin-left: 50px;

              img {
                width: 24px;
                height: 16px;
              }
            }
          }

          .item-content {
            margin-top: 18px;
            font-size: 12px;
            color: #666;
          }

          .item-time {
            font-size: 12px;
            color: #666;
            margin: 18px 0 12px;
          }
        }

        .item-right {
          width: 40%;
          display: flex;

          .item-right-title {
            width: 50%;
            border-left: 1px solid #dae2ed;
            display: flex;
            flex-direction: column;
            justify-content: center;
            box-sizing: border-box;
            padding: 0 20px;

            .names {
              font-size: 12px;
              font-weight: 400;

              span {
                &:first-of-type {
                  width: 24px;
                  height: 24px;
                  background: rgb(235, 236, 240);
                  display: inline-block;
                  border-radius: 50%;
                  text-align: center;
                  line-height: 24px;
                  color: rgb(0, 0, 0);
                }

                &:last-of-type {
                  color: #666;
                  padding-left: 10px;
                }
              }
            }

            .email {
              margin-top: 15px;
            }
          }

          .item-right-price {
            position: relative;

            width: 50%;
            border-left: 1px solid #dae2ed;
            font-size: 14px;
            font-weight: 400;

            .pric-box {
              width: 100%;
              height: 100%;
              display: flex;
              flex-direction: column;
              justify-content: center;
              align-content: center;
              box-sizing: border-box;
              padding: 0 20px;

              >span {
                &:first-of-type {
                  :deep(.el-button) {
                    color: #fff;
                  }

                  display: flex;
                  justify-content: center;
                }

                &:last-of-type {
                  margin-top: 15px;
                  color: #666;
                  text-align: center;

                  span {
                    font-size: 14px;
                    font-weight: 400;

                    color: #ff7519;
                  }
                }
              }
            }

            .position-close {
              position: absolute;
              top: 0;
              right: 0;
              cursor: pointer;

              &:hover {
                transform: scale(1.2);
              }
            }
          }
        }
      }
    }

    :deep(.el-card__header),
    :deep(.el-card__body) {
      padding: 0;
    }
  }

  .pagination-box {
    width: 100%;
    padding-top: 5px;

    :deep(.el-pagination) {
      background-color: #f3f4f5;
    }

    :deep(.el-pagination__total) {
      flex: 1;
      display: flex;
      justify-content: flex-end;
      background-color: #f3f4f5;
    }
  }
}
</style>
