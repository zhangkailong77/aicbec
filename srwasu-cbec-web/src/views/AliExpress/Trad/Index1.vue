<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-10 11:00:47
 * @LastEditTime: 2024-03-25 17:32:02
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
          <div class="table-col-2">退货/退款理由</div>
          <div class="table-col-3">用户诉求</div>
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
            </div>
            <div class="tr-column">
              <div class="table-col-1">
                <div class="head_cp">
                  <div>
                    <img :src="item.goodsFirImg" />
                  </div>
                  <div class="cp_describe">
                    <span>商品名称：{{ item.goodsTitle }}</span>
                    <span>销售方式：{{ item.saleType }}</span>
                    <span>库存扣减：{{ item.inventoryReduceType }}</span>
                  </div>
                </div>
              </div>
              <div class="table-col-2">{{ item.str1 }}</div>
              <div class="table-col-2">{{ item.str2 }}</div>
              <!--  单价  -->
              <div class="table-col-2">
                <div>金额：{{ item.retailPrice }}</div>
              </div>
              <!--  数量  -->
              <div class="table-col-3">{{ item.num }}</div>
              <!--  买家  -->
              <div class="table-col-4">{{ item.buyerName }}</div>
              <!--  订单状态  -->
              <div class="table-col-5 detail-cls">
                {{ item.state }}
                <!-- <span @click="reminderDeliveryFunc()">查看详情</span> -->
              </div>
              <!--  操作  -->
              <div class="table-col-6">
                <el-button
type="danger" @click="reminderDeliveryFunc(item.id)"
                  v-if="item.state != '已完成'">去处理</el-button>
                <el-button v-if="item.state == '已完成'"> {{ item.state }} </el-button>
              </div>
            </div>
          </div>
        </div>
      </div>
      <div class="f-cls">
        <Pagination
:total="total" v-model:page="queryParams.pageNo" v-model:limit="queryParams.pageSize"
          layout="prev, pager, next, jumper, ->, total" @pagination="getList" />
      </div>
    </div>
  </div>
  <el-dialog v-model="checkTemplateShow" title="修改" width="400px">
    <el-form>
      <el-form-item label="状态">
        <el-select placeholder="请选择状态" v-model="remiderDeliverParam.templateId">
          <el-option v-for="(item, index) in templateList" :key="index" :label="item.name" :value="item.id" />
        </el-select>
      </el-form-item>
      <el-form-item label="理由" v-if="remiderDeliverParam.templateId == '2'">
        <el-input v-model="textarea" :rows="2" type="textarea" placeholder="请输入" />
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
  </el-dialog>
</template>

<script lang="ts" setup>
import { ref, reactive, onMounted } from 'vue'
import * as AliexpressApi from '@/api/aliExpress/trad'
// import * as DICTIONARY from '@/utils/dictionary/vaue2text'
import { ElMessage } from "element-plus";

defineOptions({ name: 'TradingOrder' })

const { currentRoute } = useRouter()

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
const textarea = ref("")
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  status: status
  // contactName: undefined,
  // contactMobile: undefined,
  // status: undefined,
  // createTime: []
})

// const str1 = ref(["卖家发错货", "规时间未收到货，不想要了", "个人原因，不想要了"])
// const str2 = ref(["买家要求退货", "买家要求退款", "买家要求仅退款"])

/** 查询列表 */
const getList = async () => {
  loading.value = true
  try {
    // const data = await AliexpressApi.orderPage(queryParams)

    const orderList1 = localStorage.getItem("orderList1");
    console.log(orderList1)
    if (orderList1) {
      try {
        list.value = JSON.parse(orderList1);
      } catch (error) {

        list.value = [{
          id: 1,
          goodsFirImg: "https://yanzhilifang.oss-cn-beijing.aliyuncs.com/d64dee6ae104c6b5ea95aad64ad1db5a4a2a2b0774a7afccacf609b3cc864815.jpg",
          orderNo: "46474303741304017441",
          createTime: "2024-01-22 11:16:14",
          saleType: "打包出售",
          goodsTitle: "颜值罗拉(YANZ ROLA) Edge+(2024)",
          inventoryReduceType: "付款减库存",
          retailPrice: "599.99",
          num: "1",
          buyerName: "毛嘉伦",
          str1: "卖家发错货",
          str2: "买家要求退货",
          state: "待完成",
        }, {
          id: 2,
          goodsFirImg: "https://yanzhilifang.oss-cn-beijing.aliyuncs.com/d64dee6ae104c6b5ea95aad64ad1db5a4a2a2b0774a7afccacf609b3cc864815.jpg",
          orderNo: "4640130744371304",
          createTime: "2024-02-11 21:21:11",
          saleType: "打包出售",
          goodsTitle: "颜值罗拉(YANZ ROLA) Edge+(2024)",
          inventoryReduceType: "付款减库存",
          retailPrice: "599.99",
          num: "1",
          buyerName: "曾秀英",
          str1: "规定时间未收到货，不想要了",
          str2: "买家要求退款",
          state: "待完成",
        }, {
          id: 3,
          goodsFirImg: "https://yanzhilifang.oss-cn-beijing.aliyuncs.com/d64dee6ae104c6b5ea95aad64ad1db5a4a2a2b0774a7afccacf609b3cc864815.jpg",
          orderNo: "4647303441017304",
          createTime: "2024-03-12 12:26:33",
          saleType: "打包出售",
          goodsTitle: "颜值罗拉(YANZ ROLA) Edge+(2024)",
          inventoryReduceType: "付款减库存",
          retailPrice: "599.99",
          num: "1",
          buyerName: "孟晓明",
          str1: "个人原因，不想要了",
          str2: "买家要求仅退款",
          state: "待完成",
        }]
        localStorage.setItem("orderList1", JSON.stringify(list.value))
      }
    }
    else {
      list.value = [{
        id: 1,
        goodsFirImg: "https://yanzhilifang.oss-cn-beijing.aliyuncs.com/d64dee6ae104c6b5ea95aad64ad1db5a4a2a2b0774a7afccacf609b3cc864815.jpg",
        orderNo: "46474303741304017441",
        createTime: "2024-01-22 11:16:14",
        saleType: "打包出售",
        goodsTitle: "颜值罗拉(YANZ ROLA) Edge+(2024)",
        inventoryReduceType: "付款减库存",
        retailPrice: "599.99",
        num: "1",
        buyerName: "毛嘉伦",
        str1: "卖家发错货",
        str2: "买家要求退货",
        state: "待完成",
      }, {
        id: 2,
        goodsFirImg: "https://yanzhilifang.oss-cn-beijing.aliyuncs.com/d64dee6ae104c6b5ea95aad64ad1db5a4a2a2b0774a7afccacf609b3cc864815.jpg",
        orderNo: "4640130744371304",
        createTime: "2024-02-11 21:21:11",
        saleType: "打包出售",
        goodsTitle: "颜值罗拉(YANZ ROLA) Edge+(2024)",
        inventoryReduceType: "付款减库存",
        retailPrice: "599.99",
        num: "1",
        buyerName: "曾秀英",
        str1: "规定时间未收到货，不想要了",
        str2: "买家要求退款",
        state: "待完成",
      }, {
        id: 3,
        goodsFirImg: "https://yanzhilifang.oss-cn-beijing.aliyuncs.com/d64dee6ae104c6b5ea95aad64ad1db5a4a2a2b0774a7afccacf609b3cc864815.jpg",
        orderNo: "4647303441017304",
        createTime: "2024-03-12 12:26:33",
        saleType: "打包出售",
        goodsTitle: "颜值罗拉(YANZ ROLA) Edge+(2024)",
        inventoryReduceType: "付款减库存",
        retailPrice: "599.99",
        num: "1",
        buyerName: "孟晓明",
        str1: "个人原因，不想要了",
        str2: "买家要求仅退款",
        state: "待完成",
      }]
      localStorage.setItem("orderList1", JSON.stringify(list.value))
    }
    // list.value = data ? data.list : []
    // list.value = data
    total.value = 3

  } finally {
    loading.value = false
  }
}
/** 获取物流模板 */
const getFreightTemplates = async () => {
  loading.value = true
  try {
    // const data = await AliexpressApi.queryFreightTemplates()
    const data = [{
      name: "同意",
      id: 1,
    }, {
      name: "拒绝",
      id: 2,
    }]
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
  remiderDeliverParam.id = id
  checkTemplateShow.value = true
}
/** 提醒发货确认 */
const remiderDeliveryConfirm = async () => {
  // console.log("remiderDeliverParam:", remiderDeliverParam)
  // if (!remiderDeliverParam.templateId) {
  //   ElMessage.error('请选择物流模板.')
  //   return
  // }
  // AliexpressApi.reminderDelivery(remiderDeliverParam.id, remiderDeliverParam.templateId).then(res => {
  //   checkTemplateShow.value = false
  //   ElMessage.success("提醒发货成功")
  //   getList()
  // }).catch(err => {
  //   ElMessage.error('提醒发货失败.')
  // })
  if (!remiderDeliverParam.templateId) {
    ElMessage.error('请选择状态')
    return
  }
  if (remiderDeliverParam.templateId == '2' && !textarea.value) {
    ElMessage.error('请输入理由')
    return
  }
  // 退货计分
  //买家要求退货
  if (remiderDeliverParam.id == '1' && remiderDeliverParam.templateId == '1') {
    await AliexpressApi.tuihuojifen(remiderDeliverParam.id, 1);
  }
  // 买家要求退款
  if (remiderDeliverParam.id == '2' && remiderDeliverParam.templateId == '1') {
    await AliexpressApi.tuihuojifen(remiderDeliverParam.id, 1);
  }
  //买家要求仅退款
  if (remiderDeliverParam.id == '3' && remiderDeliverParam.templateId == '2') {
    await AliexpressApi.tuihuojifen(remiderDeliverParam.id, 1);
  }
  ElMessage.success("修改成功")
  checkTemplateShow.value = false
  remiderDeliverParam.templateId = "";
  textarea.value = "";

  list.value.forEach(element => {
    if (element.id == remiderDeliverParam.id) {
      element.state = "已完成";
    }
  });

  localStorage.setItem("orderList1", list.value ? JSON.stringify(list.value) : [])
}
/** 提醒收货 */
// const reminderReceiveFunc = (id) => {
//   ElMessageBox.confirm(
//     '确认提醒收货吗?',
//     '提醒',
//     {
//       confirmButtonText: '确认',
//       cancelButtonText: '取消',
//       type: 'warning',
//     }
//   )
//     .then(() => {
//       AliexpressApi.reminderReceive(id).then(res => {
//         ElMessage.success("提醒收货成功")
//         getList()
//       }).catch(err => {
//         ElMessage.error('提醒收货失败.')
//       })
//     })
//     .catch(() => {

//     })

// }

// const pressForPayment = () => {
//   ElMessage.success("处理成功")
//   // getList()
// }

/** 初始化 **/
onMounted(async () => {
  await getList()
  await getFreightTemplates()
})

// const handleDetail = (record: any) => {
//   // console.log(record)
//   // push({
//   //   path: '/smtTradingDetail',
//   //   query: { id: record.id }
//   // })
// }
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
