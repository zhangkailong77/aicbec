<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-04-07 10:11:48
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-15 09:53:06
 * @FilePath: index.vue
 * @Descripttion: 
-->
<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-04-07 10:11:48
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-11 10:44:50
 * @FilePath: index.vue
 * @Descripttion: 
-->
<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-04-07 10:11:48
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-07 15:12:06
 * @FilePath: index.vue
 * @Descripttion: 
-->
<template>
  <div class="shopee-balance-box">
    <div class="page-content-wrapper">
      <div class="balance-content">
        <section class="box-item">
          <header class="title">
            <span>余额概述</span>
            <span></span>
          </header>
          <main class="content">
            <section class="left">
              <div class="text">
                <span class="text-1">卖家余额</span>
                <span class="text-2">自动提款:关</span>
              </div>
              <div class="action-rmb">
                <span class="rmb">
                  <el-statistic :value="backAccountInfo.money" :precision="2">
                    <template #prefix> RM </template>
                  </el-statistic>
                </span>
                <el-button color="#ee4d2d" size="large" @click="handlerDrawing">提款</el-button>
              </div>
            </section>
            <section class="right">
              <section class="title-action">
                <span>我的银行账号</span>
                <el-link type="primary" :underline="false" @click="handlerTo">
                  <span>更多</span>
                  <el-icon class="el-icon--right"><ArrowRight /></el-icon>
                </el-link>
              </section>
              <section class="validate-account" v-if="backAccountInfo.info?.length > 0">
                <div class="account-left">
                  <div class="img"></div>
                  <div class="titles">
                    <p>
                      {{ backAccountInfo.info?.[0]?.bankName }}
                      <span class="tip" v-if="backAccountInfo.info?.[0]?.flag == 1">预设</span>
                    </p>
                    <p>已验证</p>
                  </div>
                </div>
                <div class="account-right">
                  <span>*** {{ bankNumCom(backAccountInfo.info?.[0]?.bankNum) }}</span>
                </div>
              </section>
              <section class="validate-account no-account" v-else>
                <span>暂无银行卡</span>
              </section>
            </section>
          </main>
        </section>
        <section class="box-item">
          <header class="title">
            <span>最近的交易</span>
            <span></span>
          </header>
          <main class="content-item">
            <header class="header-content">
              <div class="btn-item">
                <el-date-picker
                  v-model="time"
                  type="daterange"
                  :shortcuts="shortcuts"
                  format="YYYY/MM/DD"
                  value-format="YYYY-MM-DD"
                  start-placeholder="开始时间"
                  end-placeholder="结束时间"
                  @change="loadTableData"
                />
              </div>
              <div class="btn-item">
                <el-space>
                  <el-button>导出</el-button>
                  <el-button :icon="Operation" />
                </el-space>
              </div>
            </header>
            <main class="tabs-table">
              <el-tabs v-model="activeName" class="demo-tabs" type="card">
                <el-tab-pane
                  :label="item.label"
                  :name="item.name"
                  v-for="(item, index) in tablist"
                  :key="index"
                />
              </el-tabs>
              <el-table :data="tableData" class="table-box" v-loading="loading">
                <el-table-column prop="date" label="日期" width="180" />
                <el-table-column prop="img" label="" width="180">
                  <template #default="{ row }">
                    <img :src="imgCom(row.type)" />
                  </template>
                </el-table-column>
                <el-table-column prop="describeType" label="种类 | 描述">
                  <template #default="{ row }">
                    <p class="title">{{ row.title }}</p>
                    <p class="desc">{{ row.desc }}</p>
                  </template>
                </el-table-column>
                <el-table-column prop="order" label="订单编号" width="180" v-if="activeName == 4" />
                <el-table-column prop="total" label="总计" width="120">
                  <template #default="{ row }">
                    <span :style="{ color: row?.total < 0 ? '' : '#00bfa5' }">{{
                      row?.total < 0 ? row.total : '+' + row.total
                    }}</span>
                  </template>
                </el-table-column>
                <el-table-column prop="status" label="状态" width="100" />
                <el-table-column label="" width="30">
                  <template #default>
                    <el-icon>
                      <ArrowRightBold />
                    </el-icon>
                  </template>
                </el-table-column>
              </el-table>
            </main>
            <footer class="pagination-footer">
              <el-pagination
                v-model:current-page="form.pageNo"
                v-model:page-size="form.pageSize"
                layout=" prev, pager, next, jumper, ->"
                :total="total"
                @current-change="handleCurrentChange"
              />
            </footer>
          </main>
        </section>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { accoutInfo } from '@/api/shopee/finance/balance'
import { bankPage } from '@/api/shopee/finance/bankAccount'
import { balance, shortcuts, tableDataA } from '../common'
import { ArrowRight, Operation, ArrowRightBold } from '@element-plus/icons-vue'

const router = useRouter()

const backAccountInfo = reactive({
  money: 0,
  info: []
})
const form = reactive({
  beginTime: '',
  endTime: '',
  pageNo: 1,
  pageSize: 10
})

const total = ref(0)
const activeName = ref(0)
const tablist = balance.tablist
const icCardList = ref([])   
const loading = ref(false)
const time = ref(shortcuts[1].value())
const tableData = ref<
  {
    date: string
    img: string
    type: number
    title: string
    desc: string
    order: string
    total: string
    status: string
  }[]
>([])

// computed
const bankNumCom = computed(() => {
  return (str) => {
    return (str && str.substr(-4)) || ''
  }
})
const tableDataCom = computed(() => {
  return () => {
    return activeName.value == 0
      ? tableDataA
      : tableDataA.filter((itc) => itc.type == activeName.value)
  }
})
const imgCom = computed(() => {
  return (type) => {
    return tablist.find((itc) => itc.name == type)?.img
  }
})

// function
const handlerDrawing = () => {
  if (backAccountInfo.money <= 0) return ElMessage.warning('暂无金额无法提现')
  if (icCardList.value?.length <= 0) return ElMessage.warning('请添加银行卡')

  router.push('/shopee/bank/balance/drawing')
}
const handleCurrentChange = () => {
  console.log('')
}

const handlerTo = () => {
  router.push('/shopee/bank/account/index')
}
const loadTableData = () => {
  tableData.value = []
  loading.value = true
  setTimeout(() => {
    tableData.value = tableDataCom.value()
    loading.value = false
  }, 1000)
}
const loadData = async () => {
  const res = await accoutInfo()
  const res2 = await bankPage({ pageNo: 1, pageSize: 100,})
  let res2Data = res2.list.filter(itc => itc.flag == 1)

  backAccountInfo.money = res.money
  icCardList.value = res2.list
  backAccountInfo.info = res2Data
}
watch(
  activeName,
  () => {
    loadTableData()
  },
  { immediate: true, deep: true }
)
onMounted(async () => {
  await loadData()
})
</script>

<style lang="scss" scoped>
* {
  box-sizing: border-box;
}

p {
  padding: 0;
  margin: 0;
}

.shopee-balance-box {
  width: 100%;
  min-width: 1280px;

  .page-content-wrapper {
    position: relative;
    display: flex;
    width: 100%;
    max-width: 1640px;
    min-width: 1026px;
    min-height: calc(100vh - 75px - 72px);
    margin: 0 auto;
    flex-direction: column;
    background-color: #fff;

    .balance-content {
      width: 100%;
      padding: 24px;
      margin: 16px auto 0;
      border-radius: 2px;

      .box-item {
        width: 100%;
        margin-bottom: 32px;

        > .title {
          display: flex;
          margin-bottom: 16px;
          font-size: 18px;
          font-weight: 500;
          line-height: 18px;
          color: #333;
          justify-content: space-between;
          align-items: center;
        }

        .content {
          display: flex;
          padding: 24px;
          margin: 16px auto 0;
          background: #fff;
          border: 1px solid #e9e9e9;
          border-radius: 2px;
          box-shadow: 0 1px 4px 0 rgb(0 0 0 / 10%);
          justify-content: space-between;
          align-items: center;

          .left {
            .text {
              margin-bottom: 16px;

              .text-1 {
                margin-right: 8px;
                font-size: 16px;
                font-weight: 500;
                color: #4c4c4c;
              }

              .text-2 {
                font-size: 14px;
                color: #999;
              }
            }

            .action-rmb {
              display: flex;
              align-items: center;

              .rmb {
                :deep(.el-statistic__content) {
                  margin: 0;
                  margin-right: 16px;
                  font-size: 28px;
                  font-weight: 500;
                  line-height: 1em;
                  color: #333;
                }
              }
            }
          }

          .right {
            padding-left: 24px;
            border-left: 1px solid #eee;

            .title-action {
              display: flex;
              margin-bottom: 16px;
              font-size: 16px;
              font-weight: 500;
              justify-content: space-between;
              align-items: center;
            }

            .validate-account {
              display: flex;
              cursor: pointer;
              justify-content: space-between;

              .account-left {
                display: flex;
                align-items: center;

                .img {
                  width: 32px;
                  height: 32px;
                  margin-right: 16px;
                  background-image: url('@/assets/imgs/shopee/img_mywallet_default@3x.png');
                  background-position: center center;
                  background-repeat: no-repeat;
                  background-size: cover;
                }

                .titles {
                  p {
                    font-size: 14px;

                    &:nth-of-type(1) {
                      margin-right: 8px;
                      font-weight: 500;
                      color: #2673dd;

                      .tip {
                        padding: 2px 4px;
                        margin-left: 16px;
                        font-size: 12px;
                        color: #40d0bd;
                        vertical-align: middle;
                        background: rgb(64 208 189 / 15%);
                        border-radius: 2px;
                      }
                    }

                    &:nth-of-type(2) {
                      display: flex;
                      max-width: 145px;
                      overflow: hidden;
                      color: #999;
                      text-overflow: ellipsis;
                      white-space: nowrap;
                      align-items: center;
                    }
                  }
                }
              }

              .account-right {
                font-family: 'Courier New', Courier, 'Lucida Console', Monaco, monospace;
                font-size: 1em;
                color: #2673dd;
              }
            }

            .no-account {
              min-width: 200px;
              min-height: 40px;
              color: #888;
            }
          }
        }

        .content-item {
          .header-content {
            display: flex;
            justify-content: space-between;
            align-items: center;
          }

          .tabs-table {
            margin-top: 16px;

            .table-box {
              .title {
                overflow: hidden;
                font-size: 15px;
                color: #4c4c4c;
                text-overflow: ellipsis;
                white-space: nowrap;
              }

              .desc {
                font-size: 13px;
                color: #888;
              }

              :deep(.el-table__row) {
                cursor: pointer;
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
    }
  }
}
</style>
