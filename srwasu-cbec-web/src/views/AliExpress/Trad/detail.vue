<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-10 11:00:47
 * @LastEditTime: 2024-03-22 16:08:45
 * @LastEditors: zuoben 1214237256@qq.com
 * @Reference: 
-->

<template>
  <div class="wrap-cls">
    <div class="bread-cls" style="margin-bottom: 10px">
      <div>
        <span
v-for="(it, index) in breadTags" :key="index" :class="{ isActiveRoute: it.route !== null }"
          @click="backTo(it)">
          {{ it.title }}
          <el-icon :color="'#666'" v-if="index !== breadTags?.length - 1" style="margin: 0 4px">
            <Icon icon="ep:arrow-right" :size="16" />
          </el-icon>
        </span>
      </div>
    </div>
    <div class="box-card table-cls" style="min-height: 270px">
      <div class="ctl-btns">
        <span>产品信息</span>
      </div>
      <!-- 列表 -->
      <div class="custom-table">
        <div class="productHead">
          <div class="table-col-1">产品信息</div>
          <div class="table-col-2">单价</div>
          <div class="table-col-3">数量</div>
          <div class="table-col-4">买家</div>
          <div class="table-col-5">订单状态</div>
        </div>
        <!-- <el-empty description="暂无数据" v-if="list?.length == 0" /> -->
        <div class="table-body-cls">
          <div class="table-row-cls">
            <div class="tr-info">
              <div>订单编号：{{ detailData.orderNo }}</div>
              <div>下单时间：{{ detailData.createTime }}</div>
              <div>金额：${{ detailData.amountPrice }}</div>
            </div>
            <div class="tr-column">
              <div class="table-col-1">
                <div class="head_cp">
                  <div>
                    <img :src="detailData.goodsImg" />
                  </div>
                  <div class="cp_describe"><span>商品名称：{{ detailData.goodsTitle }}</span>
                    <span>销售方式：{{ DICTIONARY.getTextByValue(DICTIONARY.ALIEXPRESS_SALE_TYPE, detailData.saleType)
                      }}</span>
                    <span>库存扣减：{{
          DICTIONARY.getTextByValue(DICTIONARY.ALIEXPRESS_INVENTORY_REDUCE_TYPE,
            detailData.inventoryReduceType)
        }}</span>
                  </div>
                </div>
              </div>
              <!--  单价  -->
              <div class="table-col-2">{{ detailData.retailPrice }}</div>
              <!--  数量  -->
              <div class="table-col-3">{{ detailData.num }}</div>
              <!--  买家  -->
              <div class="table-col-4">{{ detailData.buyerName }}</div>
              <!--  订单状态  -->
              <div class="table-col-5 detail-cls">
                {{ DICTIONARY.getTextByValue(DICTIONARY.ALIEXPRESS_ORDER_STATUS, detailData.status) }}
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
    <div class="box-card table-cls" style="min-height: 100px; margin-top: 30px;">
      <div class="ctl-btns">
        <span>时间记录</span>
      </div>
      <div class="text-cls">
        <div>
          <span>付款时间：{{ detailData.payTime }}</span>
        </div>
        <div>
          <span>订单创建：{{ detailData.createTime }}</span>
        </div>
      </div>
    </div>
    <div class="box-card table-cls" style="min-height: 200px; margin-top: 30px;">
      <div class="ctl-btns">
        <span>订单详情</span>
      </div>
      <div class="text-cls">
        <div>
          <span>收件人：{{ detailData.buyerInfo.cnhName }}</span>
        </div>
        <div>
          <span>地址：{{ detailData.buyerInfo.address }}</span>
        </div>
        <div>
          <span>国家：{{ detailData.buyerInfo.country }}</span>
        </div>
        <div>
          <span>手机：{{ detailData.buyerInfo.telephone }}</span>
        </div>
      </div>
    </div>
    <div class="box-card table-cls" style="min-height: 200px; margin-top: 30px;">
      <div class="ctl-btns">
        <span>交易地址</span>
      </div>
      <div class="title-line">发货地址</div>
      <div class="text-cls">
        <div>
          <span>发件人姓名：{{ detailData.sellerInfo?detailData.sellerInfo.companyCnhName:"" }}</span>
        </div>
        <div>
          <span>联系电话：{{ detailData.sellerInfo?detailData.sellerInfo.telephone:"" }}</span>
        </div>
        <div>
          <span>联系地址：{{ detailData.sellerInfo?detailData.sellerInfo.companyCnhAddress:"" }}</span>
        </div>
      </div>
      <div class="title-line">收货地址</div>
      <div class="text-cls">
        <div>
          <span>收件人姓名：{{ detailData.sellerInfo?detailData.buyerInfo.cnhName:"" }}</span>
        </div>
        <div>
          <span>联系电话：{{ detailData.sellerInfo?detailData.buyerInfo.telephone:"" }}</span>
        </div>
        <div>
          <span>联系地址：{{ detailData.sellerInfo?detailData.buyerInfo.address:"" }}</span>
        </div>
      </div>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import * as AliexpressApi from '@/api/aliExpress/trad'
import * as DICTIONARY from "@/utils/dictionary/vaue2text";

defineOptions({ name: 'TradingOrderDetail' })

const { go } = useRouter()

const detailData: any = ref({
  buyerInfo: {},
  sellerInfo: {}
})

const { query } = useRoute() // 查询参数

const {
  options: {
    history: { state }
  }
} = useRouter()

const routesMap: any = {
  '/smtTrading/index': '所有订单',
  '/smtTrading/toPay': '待付款',
  '/smtTrading/toSend': '待发货',
  '/smtTrading/toReceive': '待收货',
  '/smtTrading/complete': '已完成',

}

const breadTags = ref([
  { title: '您的位置', id: 1, route: null },
  { title: routesMap[state.back as string], id: 1, route: state.back },
  { title: '订单详情', id: 3, route: null }
])

const getDetail = async () => {
  const data = await AliexpressApi.getDetail(query.id)
  console.log(data)
  detailData.value = data;
}


// const pageTitle = ref<string>('')
// pageTitle.value = currentRoute.value?.meta.title as string

// const loading = ref(true) // 列表的加载中
// const total = ref(0) // 列表的总页数
// const list = ref([]) // 列表的数据
// const queryParams = reactive({
//   pageNo: 1,
//   pageSize: 10
//   // contactName: undefined,
//   // contactMobile: undefined,
//   // status: undefined,
//   // createTime: []
// })

/** 查询列表 */
// const getList = async () => {
//   loading.value = true
//   try {
//     const data = await TenantApi.getTenantPage(queryParams)
//     list.value = data.list
//     total.value = data.total
//   } finally {
//     loading.value = false
//   }
// }

/** 初始化 **/
onMounted(async () => {
  await getDetail()
})

const backTo = (menu) => {
  if (menu?.route) {
    // replace({
    //   path: menu.route
    // })
    go(-1)
  }
}
</script>

<style scoped lang="less">
.wrap-cls {
  width: 1200px;
  margin: auto;
}

.main-content {
  font-size: 14px;
  color: #363636;
  margin-top: 20px;
  min-height: 500px;
}

.box-card {
  background: #fff;
}

.pro-title {
  font-size: 18px;
  font-weight: 600;
  padding: 14px 20px;
  border-bottom: 1px solid #e6e6e6;

  >span {
    font-size: 14px;
    font-weight: 400;
    margin-left: 12px;

    >span {
      color: red;
    }
  }
}

.table-cls {
  padding: 10px 20px 20px;
}

.ctl-btns {
  display: flex;
  justify-content: space-between;
  padding: 14px 0;

  >span {
    color: #000;
    font-weight: bold;
  }

  >div {
    span {
      display: inline-block;
      font-size: 14px;
      text-align: center;
      margin-right: 18px;
      width: 88px;
      height: 32px;
      line-height: 32px;
      background: #ff5a59;
      border-radius: 5px;
      color: #fff;
      text-align: center;
      cursor: pointer;
    }
  }
}

:deep(.el-card__body) {
  padding: 0;
}

:deep(.el-table__header) {
  background: #f6f8fa;
}

:deep(.el-table th.el-table__cell) {
  background-color: #f6f8fa;
  color: #000;
}

:deep(.el-table tr) {
  color: #000;
}

:deep(.el-card) {
  border: none;
}

.star-cls {
  color: red;
  display: inline-block;
  margin: 0 4px;
}

.f-cls {
  display: flex;
  justify-content: center;
}

.head_cp {
  width: 400px;
  margin-left: 10px;
  display: flex;

  img {
    width: 90px;
    margin-left: 20px;
  }

  .cp_describe {
    font-size: 12px;
    width: 240px;
    display: flex;
    flex-direction: column;
    justify-content: space-between;
    margin-left: 10px;

    >span {
      color: #666;
    }

    >span:first-child {
      color: #000;
      font-weight: 500;
      white-space: nowrap;
      overflow: hidden;
      text-overflow: ellipsis;
      word-wrap: break-word;
    }
  }
}

// 自定义表格
.custom-table {
  .productHead {
    font-weight: bold;
    overflow: hidden;
    font-size: 14px;
    display: flex;
    padding: 12px;
    background: #f6f8fa;
    margin-top: 12px;
    justify-content: space-between;

    >div {
      flex-shrink: 0;
      display: flex;
      align-items: center;
    }
  }

  .table-body-cls {
    .table-row-cls {
      border-bottom: 1px solid #f2f2f2;
      padding: 10px 0 15px;
    }

    .tr-column {
      display: flex;
      justify-content: space-between;
      font-size: 14px;

      >div {
        flex-shrink: 0;
        display: flex;
        align-items: center;
      }
    }

    .tr-info {
      display: flex;
      align-items: center;
      margin: 10px 0 10px;
      font-size: 14px;

      >div {
        margin-left: 30px;
        color: #666;
      }
    }
  }

  .table-col-1 {
    width: 30%;
  }

  .table-col-2,
  .table-col-3 {
    width: 10%;
  }

  .table-col-4 {
    width: 15%;
  }

  .table-col-5 {
    width: 10%;
  }

  .table-col-6 {
    width: 10%;
  }

  .detail-cls {
    font-weight: bold;

    >span {
      cursor: pointer;
      color: var(--el-color-primary);
    }

    display: flex;
    flex-direction: column;
    justify-content: center;
    align-items: flex-start !important;
  }
}

.bread-cls {
  padding: 10px 10px;
  display: flex;
  font-size: 14px;
  align-items: center;

  >div>span {
    display: inline-flex;
    align-items: center;
    font-size: 14px;
  }
}

.isActiveRoute {
  font-weight: bold;
  cursor: pointer;

  &:hover {
    color: var(--el-color-primary);
  }
}

.title-line {
  font-size: 16px;
  background: #f6f8fa;
  padding: 10px;
  margin-top: 16px;
  margin-bottom: 10px;
  font-weight: bold;
}

.text-cls {
  // color: #363636;
  margin: 10px 0 0 10px;

  >div {
    padding: 5px 0;
    font-size: 14px;
  }
}
</style>
