<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-03-18 17:03:01
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-11 15:59:29
 * @FilePath: index.vue
 * @Descripttion: 
-->
<template>
  <div style="min-width: 1280px">
    <div class="call-center-coupon">
      <section-header :data="couponRecord.indicatorsList" title="关键性指标" />

      <section class="conversion-rate">
        <div class="conversion-rate-left shadow">
          <section class="rate-left-item">
            <header class="title">改善整体转化率</header>
            <main class="left-item-content">
              <section class="item-content-item" v-for="(item, index) in couponRecord.conversionRateList" :key="index">
                <div class="coupon-content-box">
                  <div class="coupon-title">
                    <span>
                      <img :src="item.url" />
                    </span>
                    <span style="padding-left: 8px">{{ item.title }}</span>
                    <span class="tuijian" v-if="item.recommend">推荐</span>
                  </div>
                  <p class="desc">{{ item.desc }}</p>
                </div>
                <div class="create-coupon-box">
                  <span class="create-coupon" @click="handlerCreateTo(item)">
                    <el-space :size="12">
                      <span>创建优惠券</span>
                      <el-icon>
                        <ArrowRight />
                      </el-icon>
                    </el-space>
                  </span>
                </div>
              </section>
            </main>
          </section>
          <section class="rate-left-item">
            <header class="title">锁定特定发布渠道或买家群组</header>
            <main class="left-item-content">
              <section class="item-content-item" v-for="(item, index) in couponRecord.conversionRateBList" :key="index">
                <div class="coupon-content-box">
                  <div class="coupon-title">
                    <span>
                      <img :src="item.url" />
                    </span>
                    <span style="padding-left: 8px">{{ item.title }}</span>
                    <span class="tuijian" v-if="item.recommend">推荐</span>
                  </div>
                  <p class="desc">{{ item.desc }}</p>
                </div>
                <div class="create-coupon-box">
                  <span class="create-coupon" @click="handlerCreateTo(item)">
                    <el-space :size="12">
                      <span>创建优惠券</span>
                      <el-icon>
                        <ArrowRight />
                      </el-icon>
                    </el-space>
                  </span>
                </div>
              </section>
            </main>
          </section>
        </div>
        <div class="conversion-rate-right shadow">
          <header class="title">优惠券教学</header>
          <main class="rate-right-content">
            <nav class="nav-banner">
              <p>为何创建优惠券？</p>
              <div class="nav-banner-box">
                <p>
                  <span>·</span>
                  <span>订单提高</span>
                  <span>43%</span>
                </p>
                <p>
                  <span>·</span>
                  <span>销售收入提高</span>
                  <span>28%</span>
                </p>
              </div>
            </nav>
            <section class="rate-right-item" v-for="(item, index) in couponRecord.teachingList" :key="index">
              <div class="left-box">
                <img :src="item.url" />
                <span>{{ item.title }}</span>
              </div>
              <el-icon color="#e84f20">
                <ArrowRight />
              </el-icon>
            </section>
          </main>
        </div>
      </section>
      <section-table title="改善整体转化率" :tablist="tabsList" v-model:tab="activeName">
        <template #search>
          <el-space :size="16">
            <span class="search-txt">搜索</span>
            <el-input v-model="formData[searchType]" style="width: 448px" :placeholder="placeholderText()"
              class="input-with-select">
              <template #prepend>
                <el-select v-model="searchType" @change="handlerSelect" placeholder="请选择搜索类型" style="width: 115px">
                  <el-option label="优惠券名称" value="name" />
                  <el-option label="优惠券代码" value="code" />
                </el-select>
              </template>
            </el-input>
            <el-button color="#ee4d2d" @click="handlerSearch">搜索</el-button>
          </el-space>
        </template>

        <el-table :data="tableData" style="max-width: 100%" fit v-loading="loading">
          <el-table-column prop="name" label="优惠券 | 代码" width="312" fixed>
            <template #default="{ row }">
              <div class="table-title">
                <div class="img">
                  <img src="@/assets/imgs/shopee/dollar-colorful.5e618d0.png"
                    v-if="row.type == '0' || row.type == '3'" />
                  <img src="@/assets/imgs/shopee/percent-colorful.0e15568.png" v-else-if="row.type == '1'" />
                  <img src="@/assets/imgs/shopee/reward-percent-colorful.4ceae47.png" v-else-if="row.type == '2'" />
                  <span v-else></span>
                </div>
                <div class="title">
                  <p>
                    <span :class="['active', activeTypeCom(row.status)?.status]">{{
        activeTypeCom(row.status)?.title
      }}</span>
                  </p>
                  <p>
                    <span class="text">{{ row.name }}</span>
                  </p>
                  <p>
                    <span class="code">代码：SUNF{{ row.code }}</span>
                  </p>
                  <p v-if="row?.create">
                    <span class="active btn">{{ row.create }}</span>
                  </p>
                </div>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="type" label="优惠券类型" width="180">
            <template #default="{ row }">
              {{ couponCom(row.type)?.label }}
            </template>
          </el-table-column>
          <el-table-column prop="goods" label="商店范畴" width="144">
            <template #header="{ column }">
              <div style="display: flex; align-items: center">
                <span> {{ column.label }}</span>
                <el-tooltip class="box-item" effect="light" placement="top">
                  <template #content>
                    <div style="max-width: 250px">虽然优惠券适用于全部商品，但部分商品按照您所在国家的法规是被禁止进行促销活动的。</div>
                  </template>
                  <span style="padding-top: 5px; padding-left: 5px">
                    <el-icon size="14px" color="#909399">
                      <QuestionFilled />
                    </el-icon>
                  </span>
                </el-tooltip>
              </div>
            </template>
            <template #default="{ row }">
              <div class="system-box" v-if="row.goods?.length == '0'"> 全部商品 </div>
              <div class="system-box" v-else> {{ row.goods?.length }}个商品 </div>
            </template>
          </el-table-column>
          <el-table-column prop="buyer" label="目标买家" width="180">
            <template #header="{ column }">
              <div style="display: flex; align-items: center">
                <span> {{ column.label }}</span>
                <el-tooltip class="box-item" effect="light" placement="top">
                  <template #content>
                    <div style="max-width: 250px">优惠券仅供目标买家查看及领取</div>
                  </template>
                  <span style="padding-top: 5px; padding-left: 5px">
                    <el-icon size="14px" color="#909399">
                      <QuestionFilled />
                    </el-icon>
                  </span>
                </el-tooltip>
              </div>
            </template>
            <template #default="{ row }">
              <div class="system-box">
                {{ row.type == '2' ? '回购买家' : row.type == '1' ? '新买家' : '全部买家' }}
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="rewardMoney" label="折扣金额" width="180">
            <template #default="{ row }">
              <span v-if="row.reward == 0">{{ row.rewardMoney }}%折扣</span>
              <span v-else-if="row.reward == 1">RM{{ row.rewardMoney }}</span>
              <span v-else></span>
            </template>
          </el-table-column>
          <el-table-column prop="count" label="可使用量" width="180">
            <template #header="{ column }">
              <div style="display: flex; align-items: center">
                <span> {{ column.label }}</span>
                <el-tooltip class="box-item" effect="light" placement="top">
                  <template #content>
                    <div style="max-width: 250px">优惠券总数</div>
                  </template>
                  <span style="padding-top: 5px; padding-left: 5px">
                    <el-icon size="14px" color="#909399">
                      <QuestionFilled />
                    </el-icon>
                  </span>
                </el-tooltip>
              </div>
            </template>
            <template #default="{ row }">
              <div class="system-box">
                {{ row.count }}
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="count" label="已使用" width="180">
            <template #header="{ column }">
              <div style="display: flex; align-items: center">
                <span> {{ column.label }}</span>
                <el-tooltip class="box-item" effect="light" placement="top">
                  <template #content>
                    <div style="max-width: 250px">已使用的优惠券数量（不包括已取消和退货的订单）</div>
                  </template>
                  <span style="padding-top: 5px; padding-left: 5px">
                    <el-icon size="14px" color="#909399">
                      <QuestionFilled />
                    </el-icon>
                  </span>
                </el-tooltip>
              </div>
            </template>
            <template #default="{ row }">
              <div class="system-box">
                {{ useNumCom(row.count) }}
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="useBeginTime" label="优惠券领取期间" width="320">
            <template #default="{ row }">
              <span>{{ row.useBeginTime }} - {{ row.useEndTime }}</span>
            </template>
          </el-table-column>
          <el-table-column label="操作" fixed="right">
            <template #default="{ row }">
              <p :key="indes" v-for="(item, indes) in actionCom([1, 4, 7], row)">
                <el-link :underline="false" type="primary" @click="handlerAction({ row, type: item.type })">{{item.text }}</el-link>
              </p>
            
            </template>

          </el-table-column>
        </el-table>

        <template #footer>
          <el-pagination v-model:current-page="formData.pageNo" v-model:page-size="formData.pageSize"
            layout=" prev, pager, next, jumper, ->" :total="total" @current-change="handleCurrentChange" />
        </template>
      </section-table>
    </div>
  </div>
  <shareCoupon v-model:visiable="share" />
</template>

<script setup lang="ts">
import { couponPage, couponDelete } from '@/api/shopee/callCenter/coupon'
import sectionTable from '../components/sectionTable.vue'
import sectionHeader from '../components/sectionHeader.vue'
import shareCoupon from '../components/shareCoupon.vue'
import couponImgA from '@/assets/imgs/shopee/dollar-colorful.5e618d0.png'
import couponImgB from '@/assets/imgs/shopee/percent-colorful.0e15568.png'

import { couponRecord, tabsList, actionList } from '../common'
import { QuestionFilled, ArrowRight } from '@element-plus/icons-vue'
import * as shopeeApi from '@/api/shopee/callCenter/coupon'
const router = useRouter()
// data
const loading = ref(false)
const activeName = ref('0')
const searchType = ref('name')
const share = ref(false)
const tableData = ref([])

const formData = reactive({
  pageNo: 1,
  pageSize: 10,
  status: '',
  code: '',
  name: ''
})
const total = ref(0)
// computed
const useNumCom = computed(() => {
  return (num) => {
    return (Math.random() * num).toFixed(0)
  }
})
const placeholderText = computed(() => {
  return () => {
    return `请输入${searchType.value == '1' ? '优惠券名称' : '优惠券代码'}`
  }
})
const couponCom = computed(() => {
  return (type) => {
    const { conversionType } = couponRecord
    let obj = conversionType.find((itc) => itc.value == type)

    return obj
  }
})
const actionCom = computed(() => {
  return (arr: number[] = [], record) => {
    let arrs: { type: string | number; text: string }[] = []
    actionList.map((itc) => {
      if (arr.includes(Number(itc.type))) {
        arrs.push(itc)
      }
    })
    return arrs.filter((itv) => {
      return itv
      // if (itv.type == 7) {
      //   if (record.status == 2) {
      //     return true
      //   } else {
      //     return false
      //   }
      // } else {
      //   return true
      // }
    })
    
  }
})
const activeTypeCom = computed(() => {
  return (type) => {
    return couponRecord.tableState.find((itc) => itc.type == type)
  }
})
// function
const handleCurrentChange = (val: number) => {
  console.log(`current page: ${val}`)
}
// 操作
const handlerAction = ({ row, type }) => {
  switch (type * 1) {
    case 1:
      router.push(
        `/shopee/callCenter/coupon/couponEditer?way=detail&id=${row.id}&type=${row.type}`
      )
      break
    case 2:
      break
    case 3:
      // router.push(`/shopee/callCenter/coupon/couponEditer?way=copy&type=${val.row.couponType}`)
      break
    case 4:
      share.value = true
      break
    case 5:
      // router.push(
      //   `/shopee/callCenter/coupon/couponEditer?way=edit&status=${val.row.activeType}&type=${val.row.couponType}`
      // )

      break
    case 6:
      break
    case 7:
      ElMessageBox.confirm('确认删除该条信息', '提示', {
        confirmButtonText: '确认',
        cancelButtonText: '取消',
        type: 'warning'
      })
        .then(async () => {
          await couponDelete({ id: row.id })
          await ElMessage.success('删除成功')
          await loadTableData()
        })
        .catch(() => { })
      break
    default:
      break
  }
}

// 切换搜索类型 清空数据
const handlerSelect = () => {
  if (searchType.value == 'name') {
    formData.code = ''
  } else if (searchType.value == 'code') {
    formData.name = ''
  }
}
// 创建优惠券
const handlerCreateTo = (record) => {
  if (record?.type) {
    router.push(`/shopee/callCenter/coupon/couponEditer?way=create&type=${record.type}`)
  }
}
const deleteByid = async (id: any) => {
  console.log(id)
  shopeeApi.couponDelete({ id })  // 传递参数 { id: 123 }
    .then(response => {
      ElMessage.success('操作成功')
      window.location.reload();
      // const res1= couponPage(formData)
      // loading.value = false
      // tableData.value = res1.list
      console.log('Coupon deleted:', response); // 成功回调
    })
    .catch(error => {
      ElMessage.error('操作失败，请重试')
      console.error('Error deleting coupon:', error); // 失败回调
    });


}
const loadTableData = async () => {
  loading.value = true
  const res = await couponPage(formData)
  loading.value = false
  tableData.value = res.list
  total.value = res.total
}
const handlerSearch = () => {
  formData.pageNo = 1
  loadTableData()
}
watch(
  activeName,
  (newVal, oldVal) => {
    formData.status = newVal
    loadTableData()
  },
  {
    deep: true,
    immediate: true
  }
)
</script>

<style lang="scss" scoped>
* {
  box-sizing: border-box;
}

p {
  padding: 0;
  margin: 0;
}

.call-center-coupon {
  display: flex;
  width: 100%;
  max-width: 1640px;
  min-width: 1026px;
  min-height: calc(100vh - 75px - 72px);
  margin: 0 auto;
  // background-color: #fff;
  flex-direction: column;

  .shadow {
    border-radius: 4px;
    box-shadow: 0 1px 4px 0 rgb(0 0 0 / 10%);
  }

  // 关键指标
  .key-indicators {
    padding: 24px;
    margin-bottom: 24px;
    background-color: #fff;
    box-sizing: border-box;

    .key-indicators-title {
      display: flex;
      justify-content: space-between;
      align-items: center;
      margin-bottom: 24px;

      .title-left {
        display: flex;
        font-size: 18px;
        font-weight: 500;
        line-height: 20px;
        color: #333;

        .time {
          margin-left: 12px;
          font-size: 14px;
          font-weight: 400;
          color: #999;
        }
      }
    }

    .key-indicators-content {
      display: flex;

      .content-item {
        display: flex;
        width: 25%;
        min-width: fit-content;
        padding-left: 24px;
        border-right: 1px solid #e5e5e5;
        box-sizing: border-box;
        flex-direction: column;
        justify-content: space-around;

        &:nth-last-of-type(1) {
          border-right: 0;
        }

        .content-item-title {
          display: flex;
          font-weight: 500;
          line-height: 16px;
          color: #333;
          align-items: center;

          .qestion {
            margin-left: 4px;
            line-height: 16px;
          }
        }

        .content-item-num {
          margin: 8px 0;
          font-size: 22px;
          font-weight: 500;
          color: #333;

          .text {
            margin-right: 4px;
            font-size: 16px;
          }
        }

        .content-item-desc {
          color: #999;

          .rate {
            color: #333;
          }
        }
      }
    }
  }

  // 改善整体转化率
  .conversion-rate {
    display: flex;
    margin-bottom: 8px;
    box-sizing: border-box;
    justify-content: space-between;

    .title {
      margin-bottom: 16px;
      font-size: 18px;
      line-height: 20px;
      color: #333;
    }

    .conversion-rate-left {
      width: calc(100% - 24px - 326px);
      min-height: 487px;
      padding: 24px 0 24px 24px;
      margin-bottom: 24px;
      overflow-y: auto;
      background-color: #fff;
      box-sizing: border-box;

      .rate-left-item {
        .left-item-content {
          display: flex;

          .item-content-item {
            display: flex;
            flex-direction: column;
            justify-content: space-between;
            width: 278px;
            min-height: 140px;
            margin: 0 16px 16px 0;
            cursor: pointer;
            background-color: #fff;
            border: 1px solid #f6f6f6;
            border-radius: 2px;

            .coupon-content-box {
              display: flex;
              padding: 16px;
              text-align: left;
              flex: 1;
              flex-direction: column;
              justify-content: space-between;

              .coupon-title {
                display: flex;
                align-items: center;
                margin-left: 8px;
                font-size: 16px;
                font-weight: 500;
                line-height: 18px;
                color: #333;

                .tuijian {
                  padding: 2px 4px;
                  margin-left: 10px;
                  font-size: 10px;
                  font-weight: 500;
                  line-height: 12px;
                  color: #fff;
                  background-image: gradient(linear,
                      right top,
                      left top,
                      color-stop(8.63%, #fe9373),
                      color-stop(91.37%, #ee4d2d));
                  background-image: linear-gradient(270deg, #fe9373 8.63%, #ee4d2d 91.37%);
                  border-radius: 9px 2px 9px 9px;
                }
              }

              .desc {
                display: -webkit-box;
                height: 36px;
                margin-top: 5px;
                overflow: hidden;
                font-size: 14px;
                font-weight: 400;
                line-height: 18px;
                color: #999;
                text-overflow: ellipsis;
                word-break: break-word;
                -webkit-box-orient: vertical;
                -webkit-line-clamp: 2;
              }
            }

            .create-coupon-box {
              display: flex;
              align-items: center;
              justify-content: center;

              .create-coupon {
                height: 48px;
                font-size: 16px;
                line-height: 48px;
                color: #ee4d2d;
                border-top: 1px solid #f6f6f6;
              }
            }
          }
        }
      }
    }

    .conversion-rate-right {
      width: 326px;
      min-height: 487px;
      padding: 24px;
      margin-bottom: 24px;
      background-color: #fff;
      box-sizing: border-box;

      .rate-right-content {
        width: 100%;

        .nav-banner {
          display: flex;
          flex-direction: column;
          justify-content: flex-end;
          align-items: center;
          height: 187px;
          padding: 10px;
          margin-top: 16px;
          background-image: url('@/assets/imgs/shopee/coupon-bg.png');
          background-repeat: no-repeat;
          background-size: contain;
          border: 1px solid #f6f6f6;

          .nav-banner-box {
            p {
              margin-top: 8px;
              font-size: 14px;
              color: #666;

              span {
                &:nth-of-type(1) {
                  margin-right: 4px;
                }

                &:nth-last-of-type(1) {
                  color: #ee4d2d;
                  fill: #ee4d2d;
                }
              }
            }
          }

          p {
            font-size: 20px;
            font-weight: 500;
            line-height: 23px;
            color: #333;
          }
        }

        .rate-right-item {
          display: flex;
          margin-top: 24px;
          cursor: pointer;
          justify-content: space-between;
          align-items: center;

          .left-box {
            display: flex;
            align-items: center;

            span {
              margin-left: 8px;
              font-size: 14px;
              color: #333;
            }
          }
        }
      }
    }
  }

  // 优惠券列表
  .coupon-list {
    width: 100%;
    padding: 24px;
    margin-bottom: 16px;
    background-color: #fff;

    .title {
      margin-bottom: 16px;
      font-size: 18px;
      line-height: 20px;
      color: #333;
    }

    .tabs {
      :deep(.el-tabs__item.is-active) {
        color: #ee4d2d;
      }

      :deep(.el-tabs__active-bar) {
        background-color: #ee4d2d;
      }

      :deep(.el-tabs__item:hover) {
        color: #ee4d2d;
      }
    }

    .search {
      margin: 8px 0 20px;
      font-size: 14px;

      .search-txt {
        color: #333;
      }

      :deep(.el-input-group__prepend) {
        background-color: #fff;
      }

      :deep(.el-button) {
        margin-left: 8px;
        color: #ee4d2d;
        background-color: #fff;
        border-color: #ee4d2d;
      }
    }

    .coupon-table {
      width: 100%;

      :deep(.el-table th.el-table__cell) {
        font-size: 14px;
        font-weight: 400;
        background-color: #f5f5f5;
      }

      .table-title {
        display: flex;

        .img {
          width: 56px;
          height: 56px;
          margin-right: 8px;

          img {
            width: 100%;
            height: 100%;
          }
        }

        .title {
          font-size: 12px;

          .active {
            height: 18px;
            padding: 0 4px;
            border-style: none;
            border-radius: 2px;
            box-sizing: border-box;
          }

          .default {
            color: #666;
            background-color: #eee;
          }

          .success {
            color: #5c7;
            background-color: #eaf9ef;
          }

          .danger {
            color: #ee4d2d;
            background-color: #fff1f0;
          }

          .text {
            max-width: 100%;
            font-size: 14px;
            font-weight: 500;
            line-height: 16px;
            color: #333;
          }

          .btn {
            color: #ee4d2d;
            border: 1px solid #f6a696;
            border-radius: 2px;
          }
        }
      }
    }

    .pagination-footer {
      display: flex;
      justify-content: flex-end;
      align-items: center;
      padding: 24px 0;
    }
  }
}
</style>
