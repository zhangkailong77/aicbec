<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-10 11:00:47
 * @LastEditTime: 2024-03-25 14:54:05
 * @LastEditors: zuoben 1214237256@qq.com
 * @Reference: 
-->
<template>
  <div>
    <div class="box-card table-cls" style="min-height: 300px">
      <div class="ctl-btns">
        <span>{{ pageTitle }}</span>
      </div>
      <!-- 列表 -->
      <div class="custom-table">
        <div class="productHead">
          <div class="table-col-1">产品信息</div>
          <div class="table-col-2">单价</div>
          <div class="table-col-3">数量</div>
          <div class="table-col-4">买家</div>
          <div class="table-col-5">订单状态</div>
          <div class="table-col-6">操作</div>
        </div>
        <el-empty description="暂无数据" v-if="list?.length == 0" />
        <div class="table-body-cls" v-else>
          <div v-for="item in list" :key="item.id" class="table-row-cls">
            <div class="tr-info">
              <div>订单编号：{{ item.orderNo }}</div>
              <div>下单时间：{{ item.createTime }}</div>
              <!-- <div>金额：{{ item.amountPrice }}</div> -->
            </div>
            <div class="tr-column">
              <div class="table-col-1">
                <div class="head_cp">
                  <div>
                    <img :src="item.goodsImg" />
                  </div>
                  <div class="cp_describe"><span>商品名称：{{ item.goodsTitle }}</span> <span>销售方式：{{
          DICTIONARY.getTextByValue(DICTIONARY.ALIEXPRESS_SALE_TYPE, item.saleType)
        }}</span>
                    <span>库存扣减：{{
            DICTIONARY.getTextByValue(DICTIONARY.ALIEXPRESS_INVENTORY_REDUCE_TYPE, item.inventoryReduceType)
          }}</span>
                  </div>
                </div>
              </div>
              <!--  单价  -->
              <div class="table-col-2">${{ item.retailPrice }}</div>
              <!--  数量  -->
              <div class="table-col-3">{{ item.num }}</div>
              <!--  买家  -->
              <div class="table-col-4">{{ item.buyerName }}</div>
              <!--  订单状态  -->
              <div class="table-col-5 detail-cls">
                {{ DICTIONARY.getTextByValue(DICTIONARY.ALIEXPRESS_ORDER_STATUS, item.status) }}
                <span @click="handleDetail(item)">查看详情</span>
              </div>
              <!--  操作  -->
              <div class="table-col-6">
                <el-button type="primary" v-if="item.status == 1" @click="reminderDeliveryFunc(item.id)">去发货
                </el-button>
                <el-button type="success" v-else-if="item.status == 2" @click="reminderReceiveFunc(item.id)">提醒收货
                </el-button>
                <el-button type="danger" v-else-if="item.status == 0" @click="pressForPayment()">催付款
                </el-button>
                <template v-else>
                  {{ DICTIONARY.getTextByValue(DICTIONARY.ALIEXPRESS_ORDER_STATUS, item.status) }}
                </template>
              </div>
            </div>
          </div>
        </div>
      </div>
      <!-- <ContentWrap>
        <el-table v-loading="loading" :data="list">
          <el-table-column label="产品信息" align="left" prop="packageId" width="400px">
            <template #default="scope">
              <div class="head_cp">
                <div>
                  <img
                    src="https://rcg.oss-cn-hangzhou.aliyuncs.com/20240109/file/037231c1-d1f4-474a-af9c-50cc612d028e.webp"
                  />
                </div>
                <div class="cp_describe"
                  ><span>测试商品</span> <span>销售方式：按件出售{{ scope.row.packageId }}</span>
                  <span>库存扣减：付款减库存</span></div
                >
              </div>
            </template>
          </el-table-column>
          <el-table-column label="售价(USD)" align="center" prop="name" />
          <el-table-column label="库存" align="center" prop="name" />
          <el-table-column label="运营模版" align="center" prop="name" />
          <el-table-column label="操作" align="center" min-width="70" fixed="right">
            <template #default="scope">
              <div class="ope-cls">
                <div>
                  <el-button link type="primary" @click="handleEdit(scope.row)">
                    取消推荐
                  </el-button>
                </div>
              </div>
            </template>
          </el-table-column>
        </el-table>
        <div class="f-cls">
          <Pagination
            :total="total"
            v-model:page="queryParams.pageNo"
            v-model:limit="queryParams.pageSize"
            layout="prev, pager, next, jumper, ->, total"
            @pagination="getList"
          />
        </div>
      </ContentWrap> -->
      <!-- 列表 -->
      <div class="f-cls">
        <Pagination
:total="total" v-model:page="queryParams.pageNo" v-model:limit="queryParams.pageSize"
          layout="prev, pager, next, jumper, ->, total" @pagination="getList" />
      </div>
    </div>
  </div>
  <!-- <el-dialog v-model="checkTemplateShow" title="选择物流模板" width="400px">
    <el-form>
      <el-form-item label="物流模板">
        <el-select placeholder="请选择物流模板" v-model="remiderDeliverParam.templateId">
          <el-option v-for="(item, index) in templateList" :key="index" :label="item.name" :value="item.id" />
        </el-select>
      </el-form-item>
    </el-form>
    <template #footer>
      <span class="dialog-footer">
        <el-button @click="checkTemplateShow = false">取消</el-button>
        <el-button type="primary" @click="remiderDeliveryConfirm">
          确定
        </el-button>
      </span>
    </template>
  </el-dialog> -->
</template>

<script lang="ts" setup>
import { ref, reactive, onMounted } from 'vue'
import * as AliexpressApi from '@/api/aliExpress/trad'
import * as DICTIONARY from '@/utils/dictionary/vaue2text'
import { ElMessage, ElMessageBox } from "element-plus";

defineOptions({ name: 'TradingOrder' })

const { push, currentRoute } = useRouter()

const pageTitle = ref<string>('')

const checkTemplateShow = ref(false)
pageTitle.value = currentRoute.value?.meta.title as string

const pageStr = ref([
  '待付款',
  '待发货',
  '待收货',
  '已完成'
])

const status = pageStr.value.indexOf(pageTitle.value) == -1 ? "" : pageStr.value.indexOf(pageTitle.value)

const loading = ref(true) // 列表的加载中
const total = ref(0) // 列表的总页数
const list: any = ref([]) // 列表的数据
const templateList: any = ref([]) // 物流模板
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  status: status
  // contactName: undefined,
  // contactMobile: undefined,
  // status: undefined,
  // createTime: []
})

/** 查询列表 */
const getList = async () => {
  loading.value = true
  try {
    const data: any = await AliexpressApi.orderPage(queryParams)
    console.log(data)
    list.value = data ? data.list : []
    total.value = data ? data.total : 0
  } finally {
    loading.value = false
  }
}
/** 获取物流模板 */
const getFreightTemplates = async () => {
  loading.value = true
  try {
    const data = await AliexpressApi.queryFreightTemplates()
    templateList.value = data
  } finally {
    loading.value = false
  }
}
/** 提醒发货 */

const remiderDeliverParam = reactive({
  id: "",
  templateId: ""
})
const reminderDeliveryFunc = (id) => {
  // remiderDeliverParam.id = id
  // checkTemplateShow.value = true

  push({
    path: '/smtTrading/delivery',
    query: { id: id }
  })
}
/** 提醒发货确认 */
// const remiderDeliveryConfirm = () => {
//   console.log("remiderDeliverParam:", remiderDeliverParam)
//   if (!remiderDeliverParam.templateId) {
//     ElMessage.error('请选择物流模板.')
//     return
//   }
//   // AliexpressApi.reminderDelivery(remiderDeliverParam.id, remiderDeliverParam.templateId).then(res => {
//   checkTemplateShow.value = false
//   ElMessage.success("提醒发货成功")
//   localStorage.setItem("orderList", JSON.stringify(list.value));
//   // getList()
//   // }).catch(err => {
//   //   ElMessage.error('提醒发货失败.')
//   // })

// }
/** 提醒收货 */
const reminderReceiveFunc = (id) => {
  ElMessageBox.confirm(
    '确认提醒收货吗?',
    '提醒',
    {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'warning',
    }
  )
    .then(() => {
      // AliexpressApi.reminderReceive(id).then(res => {
      // list.value.forEach(element => {
      //   if (element.id == id) {
      //     element.status = 3;
      //   }
      // });
      ElMessage.success("提醒收货成功")
      // localStorage.setItem("orderList", JSON.stringify(list.value));
      // getList()
      // }).catch(err => {
      //   ElMessage.error('提醒收货失败.')
      // })
    })
  // .catch(() => { })

}

const pressForPayment = () => {
  ElMessage.success("催付款成功")
  // getList()
}

/** 初始化 **/
onMounted(async () => {
  await getList()
  await getFreightTemplates()
})

const handleDetail = (record: any) => {
  console.log(record)
  push({
    path: '/smtTradingDetail',
    query: { id: record.id }
  })
}
</script>

<style scoped lang="less">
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
</style>
