<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-04-17 12:35:40
 * @LastEditors: DaiJiaMing 852863600@qq.com
 * @LastEditTime: 2024-05-06 10:27:13
 * @FilePath: index.vue
 * @Descripttion: 
-->
<template>
  <div class="promotions-tools-index">
    <header class="promotions-tools-header">
      <span>Promotions</span>
    </header>
    <el-tabs v-model="activeName" class="demo-tabs">
      <el-tab-pane :label="item.label" :name="item.value" v-for="item in tablist" :key="item.value" />
    </el-tabs>
    <main class="main-card" v-if="activeName === '0'">
      <div class="card-box">
        <header class="title">Promotional tools</header>
        <main class="content">
          <div class="card-item" v-for="item in list" :key="item.id" @click="goPage(item.path)">
            <div class="item-top">
              <p class="title">{{ item.title }}</p>
              <p class="desc">{{ item.desc }}</p>
            </div>
            <div class="btn">
              <el-button color="#009995" size="small">Create</el-button>
              <el-button size="small">Learn more</el-button>
            </div>
          </div>
        </main>
      </div>
    </main>
    <template v-else>
      <el-card shadow="never" class="m-b-20">
        <div class="flex-box flex-jc-sb m-b-20">
          <div class="flex-box" style="width: 300px">
            <div class="font-18 font-b color-b m-r-10">Analytics</div>
            <div class="font-14 font-b-500 color-c">Apr 21,2024 - Apr 27,2024</div>
          </div>
          <div class="flex-box">
            <div class="font-b color-g hover-pointer">View more</div>
            <el-icon class="m-l-5" color="#009995">
              <ArrowRight />
            </el-icon>
          </div>
        </div>
        <div class="flex-box flex-jc-sb">
          <div class="" style="width: 30%">
            <div class="flex-box m-b-10">
              <div class="font-14 font-b color-b m-r-5">GMV</div>
              <el-tooltip
placement="top-start"
                content="The total value of orders with at least one applied seller-funded promotion, including refunded orders.">
                <el-icon color="#bbb">
                  <QuestionFilled />
                </el-icon>
              </el-tooltip>
            </div>
            <div class="flex-box m-b-10 font-20 font-b color-b">
              <span class="m-r-5">RM</span><span>91,322.35</span>
            </div>
            <div class="flex-box m-b-10">
              <div class="font-12 font-b-500 color-c m-r-10">vs. prior 7 days</div>
              <el-icon class="m-r-10" color="#e34c53">
                <Bottom />
              </el-icon>
              <div class="font-12 font-b color-b" style="color: #e34c53">3.94%</div>
            </div>
          </div>

          <div class="" style="width: 30%">
            <div class="flex-box m-b-10">
              <div class="font-14 font-b color-b m-r-5">Orders</div>
              <el-tooltip
placement="top-start"
                content="The total number of orders placed with at least one applied seller-funded promotion, including refunded orders.">
                <el-icon color="#bbb">
                  <QuestionFilled />
                </el-icon>
              </el-tooltip>
            </div>
            <div class="flex-box m-b-10 font-20 font-b color-b">
              1971
            </div>
            <div class="flex-box m-b-10">
              <div class="font-12 font-b-500 color-c m-r-10">vs. prior 7 days</div>
              <el-icon class="m-r-10" color="#57983b">
                <Top />
              </el-icon>
              <div class="font-12 font-b color-b" style="color: #57983b">1714.85%</div>
            </div>
          </div>

          <div class="" style="width: 30%">
            <div class="flex-box m-b-10">
              <div class="font-14 font-b color-b m-r-5">Buyers</div>
              <el-tooltip
placement="top-start"
                content="The total number of users who placed orders with at least one applied seller-funded promotion, including refunded orders.">
                <el-icon color="#bbb">
                  <QuestionFilled />
                </el-icon>
              </el-tooltip>
            </div>
            <div class="flex-box m-b-10 font-20 font-b color-b">
              1891
            </div>
            <div class="flex-box m-b-10">
              <div class="font-12 font-b-500 color-c m-r-10">vs. prior 7 days</div>
              <el-icon class="m-r-10" color="#57983b">
                <Top />
              </el-icon>
              <div class="font-12 font-b color-b" style="color: #57983b">1606.96%</div>
            </div>
          </div>
        </div>
        <div class=""></div>
      </el-card>
      <el-card shadow="never">
        <el-tabs v-model="activeTab" class="m-b-10">
          <el-tab-pane label="All Statuses" name="All" />
          <el-tab-pane label="Ongoing" name="Ongoing">
            <template #label>
              <div>
                Ongoing <span class="m-l-5 font-b-500 color-c">0</span>
              </div>
            </template>
          </el-tab-pane>
          <el-tab-pane label="Upcoming" name="Upcoming">
            <template #label>
              <div>
                Upcoming <span class="m-l-5 font-b-500 color-c">0</span>
              </div>
            </template>
          </el-tab-pane>
          <el-tab-pane label="Deactivated" name="Deactivated" />
          <el-tab-pane label="Ended" name="Ended" />
        </el-tabs>

        <div class="m-b-10">
          <el-select v-model="dataType" style="width: 200px" class="m-r-10">
            <el-option label="All promotional tools" value="All" />
            <el-option label="Coupon" value="Coupon" />
            <el-option label="Flash Deal" value="Flash" />
            <el-option label="Shipping fee discount" value="Shipping" />
            <el-option label="Product discount" value="Product" />
          </el-select>
          <el-input style="width: 400px" :suffix-icon="Search" placeholder="Enter promotion name" />
        </div>

        <div class="table-wrap">
          <el-table :data="promotionList" :header-cell-style="{ background: '#f8f8f8' }">
            <el-table-column prop="name" label="Promotion name" show-overflow-tooltip fixed width="200" />
            <el-table-column prop="status" label="Status" show-overflow-tooltip fixed>
              <template #default>
                <el-tag type="success">Ongoing</el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="beginTime" label="Start time(GMT+8)" show-overflow-tooltip fixed width="170">
              <template #default="scope">
                <div v-if="!scope.row.beginTime">Indefinite</div>
                <div v-else>{{ scope.row.beginTime }}</div>
              </template>
            </el-table-column>
            <el-table-column prop="endTime" label="End time(GMT+8)" show-overflow-tooltip fixed width="170">
              <template #default="scope">
                <div v-if="!scope.row.endTime">Indefinite</div>
                <div v-else>{{ scope.row.endTime }}</div>
              </template>
            </el-table-column>
            <el-table-column prop="type" label="Type" show-overflow-tooltip fixed width="170">
              <template #default="scope">
                <div v-if="scope.row.type == 0">Product discount</div>
                <div v-else-if="scope.row.type == 1">Flash Deal</div>
                <div v-else-if="scope.row.type == 2">Buy More Save More</div>
                <div v-else-if="scope.row.type == 3">Gift with Purchase</div>
                <div v-else-if="scope.row.type == 4">Shipping fee discount</div>
                <div v-else-if="scope.row.type == 5">Coupon</div>
                <div v-else-if="scope.row.type == 6">Bundle Deal</div>
                <div v-else>Unknown</div>
              </template>
            </el-table-column>
            <el-table-column label="Action" fixed="right" width="150px">
              <template #default="scope">
                <el-button color="#eee">View</el-button>
                <el-popover placement="bottom-end" trigger="click" :width="200">
                  <template #reference>
                    <el-button color="#eee" :icon="ArrowDown" />
                  </template>
                  <div>
                    <div class="btn-style" @click="editPromotion(scope.row.id, scope.row.type, 'edit')">Edit</div>
                    <div class="btn-style" @click="editPromotion(scope.row.id, scope.row.type, 'Duplicate')">Duplicate</div>
                    <div class="btn-style">Deactivate</div>
                  </div>
                </el-popover>
              </template>
            </el-table-column>
          </el-table>
        </div>

      </el-card>
    </template>
  </div>
</template>

<script setup lang="ts">
import {
  QuestionFilled,
  MoreFilled,
  Search,
  Filter,
  RefreshLeft,
  Sort,
  Download,
  ArrowDown
} from '@element-plus/icons-vue'
import { list } from '../common'
import { ref, reactive, onMounted } from 'vue'
import { reqPromotions, deletePromotions } from '@/api/tiktok/promotions'
import { useRouter, useRoute } from 'vue-router';
const $router = useRouter()
const $route = useRoute()

const activeName = ref('1')
const tablist = [
  { label: 'Create a promotion', value: '0' },
  { label: 'Manage your promotions', value: '1' }
]

const activeTab = ref('All')
const dataType = ref('All')

onMounted(() => {
  getPromotions()
})

const params = reactive({
  pageNo: 1,
  pageSize: 10
})
let promotionList = ref([])
const getPromotions = async () => {
  const res = await reqPromotions(params)
  promotionList.value = res.list || ''
}

// 跳转编辑
const editPromotion = (id, type, from) => {
  let path = ''
  if(type === 1) path = '/promotions/tools/fashDeal/create'
  else if (type === 4) path = '/promotions/tools/feeDiscount/create'

  $router.push({
    path,
    query: { id, from }
  })
}

const goPage = (path) => {
  $router.push(path)
}
</script>

<style lang="scss" scoped>
$color-text-1: rgb(0 0 0 / 92%);
$color-text-2: rgb(0 0 0 / 55%);
$color-text-3: rgb(0 0 0 / 92%);
$background-color-1: #009995;

@import url('@/views/TikTok/tiktok.scss');

* {
  box-sizing: border-box;
}

p {
  padding: 0;
  margin: 0;
}

.promotions-tools-index {
  width: 1038px;
  margin: 0 auto;

  .promotions-tools-header {
    display: flex;
    align-items: center;
    margin-bottom: 16px;
    font-size: 28px;
    font-weight: 600;
    line-height: 36px;
    color: $color-text-1;
  }

  .demo-tabs {
    :deep(.el-tabs__nav-wrap::after) {
      height: 0;
    }

    :deep(.el-tabs__item:hover) {
      color: $color-text-3;
    }

    :deep(.el-tabs__active-bar) {
      background-color: $background-color-1;
    }

    :deep(.el-tabs__item.is-active) {
      color: $color-text-3;
    }
  }

  .main-card {
    width: 100%;
    padding-top: 16px;
    overflow: hidden;
    box-sizing: border-box;

    .card-box {
      width: 100%;
      padding: 24px;
      background-color: #fff;
      border-radius: 8px;

      >.title {
        font-size: 20px;
        font-weight: 600;
        line-height: 30px;
        color: $color-text-1;
      }

      .content {
        display: flex;
        margin-top: 16px;
        flex-wrap: wrap;
        gap: 16px;

        .card-item {
          display: flex;
          padding: 16px;
          border: 1px solid rgb(0 0 0 / 10%);
          border-radius: 4px;
          flex: calc(50% - 32px);
          flex-direction: column;
          justify-content: space-between;

          .item-top {
            >.title {
              font-size: 16px;
              font-weight: 600;
              line-height: 24px;
              color: $color-text-1;
            }

            >.desc {
              margin-top: 8px;
              font-size: 14px;
              line-height: 20px;
              color: $color-text-2;
            }
          }

          .btn {
            margin-top: 16px;
          }
        }
      }
    }
  }
}
</style>
