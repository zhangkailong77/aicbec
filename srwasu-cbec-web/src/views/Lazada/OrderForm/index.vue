<template>
  <div class="page-view-container">
    <h3>订单管理</h3>
    <el-alert
      title="欢迎使用新版订单管理页面，有任何问题和建议可以反馈 反馈!"
      type="success"
      :closable="false"
      show-icon
    />
    <el-tabs
      v-model="activeName"
      class="demo-tabs"
      @tab-click="handleClick"
      style="margin-top: 20px"
    >
      <el-tab-pane label="全部" name="全部">
        <br />
      </el-tab-pane>
      <el-tab-pane label="未支付" name="未支付" />
      <el-tab-pane label="待发货" name="待发货" />
      <el-tab-pane label="运输在途" name="运输在途" />
      <el-tab-pane label="妥投" name="妥投" />
      <el-tab-pane label="妥投失败" name="妥投失败" />
      <el-tab-pane label="取消" name="取消" />
      <el-tab-pane label="退货/退款" name="退货/退款">
        <el-empty description="description" />
      </el-tab-pane>

      <div class="box-tabs" v-if="activeName == '待发货'">
        <el-tabs v-model="tabName" type="card" class="demo-tabs">
          <el-tab-pane :name="items.value" v-for="items in tablist" :key="items.value">
            <template #label>
              <div class="tab-num">
                <img :src="items.icon" />
                <span>{{ items.label }}</span>
                <span class="num">{{ items.num }}</span>
              </div>
            </template>
          </el-tab-pane>
        </el-tabs>

        <section class="card-item search-box">
          <el-form label-position="right" label-width="auto" :model="formData" label-suffix="：">
            <el-form-item label="" prop="status">
              <template #label>
                <div class="flexalign-centr">
                  <span class="new">NEW</span>
                  <span class="label-text"> 履约SLA </span>
                </div>
              </template>
              <div class="status-rest">
                <el-radio-group v-model="formData.status" size="large" @change="handlerChange">
                  <el-radio-button
                    :label="item.value"
                    v-for="item in sla"
                    :key="item.value"
                    @click="handlerClick(item, 'status')"
                  >
                    {{ item.label }}({{ item.num }})
                  </el-radio-button>
                </el-radio-group>
              </div>
            </el-form-item>
            <el-form-item label="优先配送" prop="content">
              <template #label>
                <div class="flexalign-centr">
                  <span class="new">NEW</span>
                  <span class="label-text"> 优先配送 </span>
                </div>
              </template>
              <el-radio-group v-model="formData.content" size="large" @change="handlerChange">
                <el-radio-button
                  :label="item.value"
                  v-for="item in peisong"
                  :key="item.value"
                  @click="handlerClick(item, 'content')"
                >
                  {{ item.label }}
                </el-radio-button>
              </el-radio-group>
            </el-form-item>
            <el-form-item label="打印状态" prop="print">
              <el-checkbox-group v-model="formData.print" size="large">
                <el-checkbox-button :label="item.value" v-for="item in printList" :key="item.value">
                  {{ item.label }}
                </el-checkbox-button>
              </el-checkbox-group>
            </el-form-item>
            <el-form-item label="订单日期" prop="date">
              <el-radio-group v-model="formData.date" size="large" @change="handlerChange">
                <el-radio-button
                  :label="item.value"
                  v-for="item in datelist"
                  :key="item.value"
                  @click="handlerClick(item, 'date')"
                >
                  {{ item.label }}
                </el-radio-button>
              </el-radio-group>
              <div class="p-l-20px">
                <el-date-picker
                  :disabled="formData.date != '4'"
                  v-model="formData.time"
                  style="width: 300px"
                  type="daterange"
                  range-separator="-"
                  start-placeholder="Start date"
                  end-placeholder="End date"
                  size="large"
                />
              </div>
            </el-form-item>
            <el-form-item>
              <div class="input-form">
                <div class="input-form-item">
                  <el-input v-model="formData.orderNumber" placeholder="订单号" size="large">
                    <template #append>
                      <el-button :icon="Search" />
                    </template>
                  </el-input>
                </div>
                <div class="input-form-item">
                  <el-select v-model="formData.wuliu" placeholder="首公里物流" size="large">
                    <el-option
                      v-for="(item, index) in wuliuList"
                      :key="index"
                      :label="item"
                      :value="item"
                    />
                  </el-select>
                </div>
                <div class="input-form-item">
                  <el-input v-model="formData.goodsName" placeholder="商品名" size="large">
                    <template #append>
                      <el-button :icon="Search" />
                    </template>
                  </el-input>
                </div>
              </div>
            </el-form-item>
            <el-form-item v-if="showFold">
              <div class="input-form">
                <div class="input-form-item">
                  <el-select v-model="formData.huoType" placeholder="交货类型" size="large">
                    <el-option
                      v-for="item in jiaohuo"
                      :key="item.value"
                      :label="item.label"
                      :value="item.value"
                    />
                  </el-select>
                </div>
                <div class="input-form-item">
                  <el-input v-model="formData.buyer" placeholder="卖家SKU" size="large">
                    <template #append>
                      <el-button :icon="Search" />
                    </template>
                  </el-input>
                </div>
                <div class="input-form-item">
                  <el-input v-model="formData.customName" placeholder="顾客姓名" size="large">
                    <template #append>
                      <el-button :icon="Search" />
                    </template>
                  </el-input>
                </div>
              </div>
              <div class="input-form p-t-20px">
                <div class="input-form-item">
                  <el-select v-model="formData.orderType" placeholder="订单类型" size="large">
                    <el-option
                      v-for="item in orderList"
                      :key="item.value"
                      :label="item.label"
                      :value="item.value"
                    />
                  </el-select>
                </div>
                <div class="input-form-item">
                  <el-select v-model="formData.pay" placeholder="支付渠道" size="large">
                    <el-option
                      v-for="(item, index) in payList"
                      :key="index"
                      :label="item"
                      :value="item"
                    />
                  </el-select>
                </div>
                <div class="input-form-item">
                  <el-select v-model="formData.timeBao" placeholder="时效保证" size="large">
                    <el-option
                      v-for="item in shixiao"
                      :key="item.value"
                      :label="item.label"
                      :value="item.value"
                    />
                  </el-select>
                </div>
              </div>
            </el-form-item>
          </el-form>
          <div class="fold">
            <el-link :underline="false" @click="showFold = !showFold" type="primary">
              <span>Show {{ showFold ? 'Less' : 'More' }}</span>
              <el-icon class="el-icon--right">
                <ArrowUp v-if="showFold" />
                <ArrowDown v-else />
              </el-icon>
            </el-link>
          </div>
        </section>
      </div>
      <div class="box" v-else>
        <div class="flex">
          <div class="searchText">订单日期:</div>
          <el-button>今天</el-button>
          <el-button>昨天</el-button>
          <el-button>过去7天</el-button>
          <el-button>过去30天</el-button>
          <el-button>自定义</el-button>
          <div style="width: 400px">
            <el-date-picker
              v-model="value1"
              type="datetimerange"
              range-separator="-"
              start-placeholder="起始日期"
              end-placeholder="结束日期"
              style="margin-left: 10px"
            />
          </div>
        </div>
        <div class="flex" style="margin-top: 20px">
          <div class="searchText">订单类型:</div>
          <el-button>全部</el-button>
          <el-button>普通</el-button>
          <el-button>预付款订单</el-button>
          <el-button>优惠卷</el-button>
          <el-button>o2o</el-button>
          <el-button>InStore O2O</el-button>
          <el-button>预售订单</el-button>
        </div>
        <el-row :gutter="10" style="margin-top: 20px">
          <el-col :span="4">
            <el-input v-model="queryParams.orderNumber" placeholder="订单号" />
          </el-col>
          <el-col :span="4">
            <el-input v-model="queryParams.title" placeholder="商品名" />
          </el-col>
          <el-col :span="4">
            <el-input v-model="queryParams.sellerSku" placeholder="卖家sku" />
          </el-col>
          <el-col :span="4">
            <el-input v-model="input" placeholder="时效" />
          </el-col>
          <el-col :span="4">
            <div>
              <el-button size="small" type="primary" plain class="card-button" @click="getList"
                >搜索</el-button
              >
              <el-button size="small" type="info" plain class="card-button" @click="resetForm"
                >重置</el-button
              >
            </div>
          </el-col>
        </el-row>
        <!-- <el-row :gutter="10" style="margin-top: 10px;">
                <el-col :span="4">
                   <el-input v-model="input"  placeholder="类型" />
                </el-col>
                <el-col :span="4">
                  <el-input v-model="input"  placeholder="顾客姓名" />
                </el-col>
              </el-row> -->
      </div>
      <div class="box flex" style="margin-top: 20px; justify-content: space-between">
        <div></div>
        <el-dropdown>
          <el-button>
            排序，最近创建的优先<el-icon class="el-icon--right"><arrow-down /></el-icon>
          </el-button>
          <template #dropdown>
            <el-dropdown-menu>
              <el-dropdown-item>最近创造的优先</el-dropdown-item>
              <el-dropdown-item>最早创造的优先</el-dropdown-item>
              <el-dropdown-item>最近更新的优先</el-dropdown-item>
              <el-dropdown-item>最早更新的优先</el-dropdown-item>
            </el-dropdown-menu>
          </template>
        </el-dropdown>
      </div>
      <div v-loading="loading">
        <el-row
          :gutter="20"
          class="titconer"
          style="margin-top: 20px; background: #fff; border-radius: 8px"
        >
          <el-col :span="8">商品</el-col>
          <el-col :span="4">总计</el-col>
          <el-col :span="4">发货</el-col>
          <el-col :span="4">状态</el-col>
          <el-col :span="4">操作</el-col>
        </el-row>
        <div class="boxs" v-if="list.length > 0">
          <div class="box" style="margin-top: 20px" v-for="(item, index) in list" :key="index">
            <div class="box-center">
              <div class="box-center-left">
                <img
                  src="https://img.alicdn.com/imgextra/i2/O1CN01r8YtY0214uDzCoqLj_!!6000000006932-2-tps-120-120.png"
                  alt=""
                />
                <span style="color: #409eff">Natthaphon Sukpom</span>
                <el-icon><ChatLineRound color="#409EFF" /></el-icon>
                <span>(1 商品)</span>
              </div>
              <div class="box-center-right">
                <span style="margin-right: 20px"
                  >订单号:<span style="color: #409eff">{{ item.orderNumber }}</span></span
                >
                <span style="margin-right: 20px"
                  >创建时间:<span>{{ item.createTime }}</span></span
                >
              </div>
            </div>
            <el-divider style="margin: 10px 0" />
            <el-row :gutter="20" style="margin-top: 20px">
              <el-col :span="8">
                <el-row :gutter="20">
                  <el-col :span="2" class="imgbg">
                    <img :src="item.productImg" alt="" />
                  </el-col>
                  <el-col :span="20">
                    <div class="left-text-box">
                      <p>{{ item.title }}</p>
                      <div class="leftimg-text">
                        <span>type: <span>YZ-QJ31+32GB</span></span>
                      </div>
                      <div class="leftimg-text">
                        <span>卖家SKU:<span>YZ3CQQ02WF+YZ3CSO632SD</span></span>
                      </div>
                      <div class="leftimg-text" v-if="cardState">
                        <span>预计交货时间: <span>23 Apr 2024 ~ 24 Apr 2024</span></span>
                        <div style="margin-top: 4px">
                          <el-tag type="primary">Tag 1</el-tag>
                        </div>
                      </div>
                      <el-button
                        v-if="!cardState"
                        class="button-bg el-icon--right buttonborder-hide"
                        type="primary"
                        plain
                        @click="cardStateLink()"
                      >
                        更多<el-icon class="el-icon--right"><ArrowDown /></el-icon>
                      </el-button>
                      <el-button
                        v-else
                        class="button-bg el-icon--right buttonborder-hide"
                        type="primary"
                        plain
                        @click="cardStateLink()"
                      >
                        收起<el-icon class="el-icon--right"><ArrowUp /></el-icon>
                      </el-button>
                    </div>
                  </el-col>
                </el-row>
              </el-col>
              <el-col :span="4">
                <p>฿{{ item.price }}</p>
                <el-button size="small" type="primary" plain>货到付款</el-button>
              </el-col>
              <el-col :span="4">
                <p>标准</p>
                <p>FM 3PL: LEX TH(1)</p>
              </el-col>
              <el-col :span="4">
                <p>
                  {{
                    item.status == '-3'
                      ? '有争议'
                      : item.status == '-4'
                        ? '待发货'
                        : item.status == '-2'
                          ? '已退款'
                          : item.status == '-5'
                            ? '申请退款中'
                            : item.status == '200'
                              ? '退回仓库'
                              : item.status == '400'
                                ? '退款中'
                                : item.status == '600'
                                  ? '已拒绝'
                                  : item.status == '0'
                                    ? '待处理'
                                    : item.status == '1'
                                      ? '已发货'
                                      : item.status == '2'
                                        ? '待交付物流'
                                        : item.status == '-6'
                                          ? '待打包'
                                          : '关闭退款'
                  }}
                </p>
                <el-tag type="primary">71.3 hrs</el-tag>
                <div class="flex" style="margin-top: 10px">
                  <div class="iconText">
                    <el-icon class="iconImg"><Printer /></el-icon>
                    <span>AWB</span>
                  </div>
                  <div class="iconText" style="margin-right: 20px; margin-left: 20px">
                    <el-icon class="iconImg"><Printer /></el-icon>
                    <span>发票</span>
                  </div>
                  <div class="iconText">
                    <el-icon class="iconImg"><Printer /></el-icon>
                    <span>拣货单</span>
                  </div>
                </div>
              </el-col>
              <el-col :span="4">
                <el-button
                  type="primary"
                  v-if="item?.status == '-6'"
                  @click="handlerPackage(item, '-4')"
                  >打包 & 打印</el-button
                >
                <el-button
                  type="primary"
                  v-if="item?.status == '-4'"
                  @click="handlerPackage(item, '1')"
                  >准备发货</el-button
                >
                <el-button
                  type="primary"
                  v-if="
                    item?.status == '1' ||
                    item?.status == '-5' ||
                    item?.status == '200' ||
                    item?.status == '400' ||
                    item?.status == '600' ||
                    item?.status == '-3'
                  "
                  @click="handlerPackage(item)"
                  >物流状态</el-button
                >
                <div style="margin-top: 10px">
                  <el-dropdown>
                    <el-button type="primary" plain>
                      更多操作
                      <el-icon class="el-icon--right"><ArrowDown /></el-icon>
                    </el-button>
                    <template #dropdown>
                      <el-dropdown-menu>
                        <el-dropdown-item
                          @click="handlerAction(itvm, item)"
                          v-for="(itvm, indvx) in statusCom(item)"
                          :key="indvx"
                          :disabled="itvm.disabled"
                          >{{ itvm.label }}</el-dropdown-item
                        >
                        <!-- <el-dropdown-item @click="Printing()">打印发票</el-dropdown-item>
                              <el-dropdown-item>安排发货</el-dropdown-item>
                              <el-dropdown-item>打印拣货清单</el-dropdown-item>
                              <el-dropdown-item>发票编号</el-dropdown-item>
                              <el-dropdown-item>卖家备注</el-dropdown-item>
                              <el-dropdown-item>取消订单</el-dropdown-item> -->
                      </el-dropdown-menu>
                    </template>
                  </el-dropdown>
                </div>
              </el-col>
            </el-row>
          </div>
        </div>

        <div class="box" v-else>
          <el-empty description="description" />
        </div>
      </div>
    </el-tabs>
    <div class="f-cls">
      <!-- 分页 -->
      <Pagination
        :total="total"
        v-model:page="queryParams.pageNo"
        v-model:limit="queryParams.pageSize"
        layout="prev, pager, next, jumper, ->, total"
        @pagination="getList"
      />
    </div>
    <el-dialog v-model="dialogTableVisible" title="Shipping address" width="800">
      <el-table :data="gridData">
        <el-table-column property="date" label="Date" width="150" />
        <el-table-column property="name" label="Name" width="200" />
        <el-table-column property="address" label="Address" />
      </el-table>
    </el-dialog>

    <el-dialog v-model="dialogFormVisible" title="" width="35%">
      <div>
        <img src="@/assets/imgs/Invoice.png" alt="" style="width: 100%" />
        <!-- src="@/assets/imgs/decorate-right.png" -->
      </div>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="PrinterOk">打印</el-button>
        </div>
      </template>
    </el-dialog>
    <el-dialog v-model="wuliuVisible" title="" width="35%">
      <div>
        <img src="@/assets/imgs/wuliu.png" alt="" style="width: 100%" />
        <!-- src="@/assets/imgs/decorate-right.png" -->
      </div>
      <template #footer>
        <div class="dialog-footer">
          <el-button type="primary" @click="WuliuOk">确定</el-button>
        </div>
      </template>
    </el-dialog>
    <CreatePackge v-model:visiable="visiable" v-model:data="selectData" @submit="loadPackgeData" />
  </div>
</template>
<script lang="ts" setup>
import CreatePackge from './components/CreatePackge.vue'
import {
  statusBtn,
  tablist,
  sla,
  peisong,
  printList,
  wuliuList,
  jiaohuo,
  orderList,
  payList,
  shixiao,
  datelist
} from './common'
import { ArrowDown, ChatLineRound, Printer, ArrowUp, Search } from '@element-plus/icons-vue'
import * as AliExpressApi from '@/api/lazada/commodity'
const { push } = useRouter()
const { query } = useRoute()
const total = ref(0)
let list = ref([]) // 列表的数据
const visiable = ref(false)
const loading = ref(false)
const wuliuVisible = ref(false)
const showFold = ref(false)
const tabName = ref('0')
const activeName = ref('全部')
const selectData = ref([])
const dialogFormVisible = ref(false)
const cardState = ref(false)
const value1 = ref<[Date, Date]>([new Date(2000, 10, 10, 10, 10), new Date(2000, 10, 11, 10, 10)])
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  name: '',
  status: '',
  orderNumber: '',
  sellerSku: '',
  title: ''
})
const formData = reactive({
  status: '',
  content: '',
  rate: '',
  quality: '',
  delivery: '',
  seller: '',
  productId: '',
  orderId: '',
  buyer: '',
  time: '',
  date: '',
  print: [],
  orderNumber: '',
  goodsName: '',
  customName: '',
  orderType: '',
  pay: '',
  wuliu: '',
  huoType: '',
  timeBao: ''
})
const selectField = ref()
const resetForm = () => {
  queryParams.orderNumber = ''
  queryParams.sellerSku = ''
  queryParams.title = ''
  getList()
}
const statusCom = computed(() => {
  return (record) => {
    let index = statusBtn.findIndex((itc) => itc.status == record.status)
    console.log(index != -1 ? statusBtn[index].list : [])
    return index != -1 ? statusBtn[index].list : []
  }
})
const handlerAction = async (record, row) => {
  switch (record.value) {
    case '0':
      // 重新打包
      row.status = '-6'
      await AliExpressApi.lazadaorderUpdte(row)
      await getList()
      await ElMessage.success('重新打包成功')
      break
    case '4':
    case '5':
    case '6':
    case '7':
    case '8':
      Printing()
      break
  }
}
const cardStateLink = () => {
  cardState.value = !cardState.value
}
const handlerPackage = async (record, status) => {
  selectData.value = [record]
  if (!status) {
    // 查看物流状态
    wuliuVisible.value = true
    return
  } else {
    record.status = status
  }

  await AliExpressApi.lazadaorderUpdte(record)

  if (status == -4) {
    visiable.value = true
  } else if (status == 1) {
    await getList()
    await ElMessage.success('发货成功')
  }
}
const loadPackgeData = async (val) => {
  if (val == 0) {
    await getList()
  } else if (val == 1) {
    selectData.value[0].status = '1'
    await AliExpressApi.lazadaorderUpdte(selectData.value[0])
    await ElMessage.success('发货成功')
    Printing()
  } else if (val == 2) {
    Printing()
  }
}
const WuliuOk = () => {
  wuliuVisible.value = false
}
const handleClick = async (val) => {
  if (val.props.label == '全部') {
    queryParams.status = ''
    getList()
  }
  if (val.props.label == '未支付' || val.props.label == '妥投' || val.props.label == '妥投失败') {
    queryParams.status = '-99'
    getList()
  }
  if (val.props.label == '待发货') {
    queryParams.status = '-4'
    getList()
  }
  if (val.props.label == '运输在途') {
    queryParams.status = '1'
    getList()
  }

  if (val.props.label == '退货/退款') {
    push({
      path: '/lazada/orderform/return'
    })
  }
}
/** 初始化 **/
onMounted(async () => {
  await getList()
})
// watch(
//   activeName,
//   (newVal, oldVal) => {
//     queryParams.status = activeName.value
//     getList()
//   },
//   {
//     deep: true
//   }
// )
/** 查询列表 */
const getList = async () => {
  loading.value = true
  // try {
  const res = await AliExpressApi.lazadaorderpage(queryParams)
  list.value = res.list
  total.value = res.total
  // } finally {
  loading.value = false
  // }
}
const Printing = () => {
  dialogFormVisible.value = true
}
const PrinterOk = () => {
  dialogFormVisible.value = false
  ElMessage.success('打印成功')
}
const handlerClick = (record, field) => {
  if (formData[field] == record.value) {
    selectField.value = field
    formData[field] = ''
  } else {
    selectField.value = ''
  }
}
const handlerChange = () => {
  if (selectField.value) {
    formData[selectField.value] = ''
  }
}
</script>
<style scoped lang="less">
.page-view-container {
  height: 100%;
  padding: 12px 0;
  margin: 0 24px;
}
.box {
  width: 99%;
  height: auto;
  background: #fff;
  border-radius: 8px;
  padding: 10px;
}
.searchText {
  line-height: 30px;
  font-size: 14px;
  margin-right: 10px;
}
.box-center {
  display: flex;
  justify-content: space-between;
}
.box-center-left img {
  width: 20px;
  height: 20px;
  position: relative;
  top: 4px;
}
.box-center-left span {
  margin-left: 10px;
  margin-right: 10px;
  font-size: 14px;
}
.box-center-right span {
  font-size: 14px;
}
p,
span {
  font-size: 14px;
}
.iconText span {
  margin-left: 8px;
}
.iconImg {
  position: relative;
  top: 2px;
}
.imgbg {
  margin-right: 20px;
}
.imgbg img {
  width: 60px;
  height: 60px;
}
.leftimg-text span {
  font-size: 12px;
  color: #858b9c;
}
.left-text-box p {
  margin-bottom: 0px;
}
.buttonborder-hide {
  border: none;
}
.buttonborder-hide:hover {
  background: none;
  color: #409eff;
}
.button-bg {
  background: #fff;
}
.titconer {
  background: #fff;
  border-radius: 28px;
  padding: 10px;
}
.box-tabs {
  width: 100%;
  :deep(.el-tabs--card > .el-tabs__header .el-tabs__nav) {
    border: none;
    border-radius: 4px 4px 0 0;
  }
  :deep(.el-tabs__nav.is-top) {
    width: 100%;
    display: flex;
    gap: 16px;
  }
  :deep(.el-tabs__item.is-top) {
    flex: 1;
    text-align: center;
    background: #f5f8fc;
    border-top: 4px solid #f5f8fc;
    border-bottom: none;
    border-left: none;
    border-right: none;
    border-radius: 8px;
    height: 56px;
    font-weight: 500;
    box-shadow: 2px 5px 10px #0000000a;
    color: #000000a6;
  }
  :deep(.el-tabs__item.is-top.is-active) {
    background-color: #fff;
    border-top: 4px solid #1a7aff;
    color: #1a7aff;
  }
  .tab-num {
    display: flex;
    align-items: center;
    justify-content: center;
    gap: 8px;
    .num {
      display: block;
      width: 16px;
      height: 16px;
      line-height: 16px;
      font-size: 12px;
      background-color: #1a7aff;
      color: #fff;
      border-radius: 100%;
      overflow: hidden;
    }
  }
}
:deep(.el-tabs--card > .el-tabs__header) {
  border-bottom: none;
}
:deep(.el-tabs__nav-wrap::after) {
  display: none;
}
.card-item {
  min-width: 100px;
  padding: 12px 20px 16px;
  margin-bottom: 16px;
  overflow: hidden;
  background: #fff;
  border: 0 solid transparent;
  border-radius: 18px;
  box-shadow: 0 1px 12px 1px rgb(132 152 208 / 7%);
}

.search-box {
  margin-top: 20px;
  .new {
    background-color: red;
    color: white;
    margin-right: 6px;
    margin-bottom: 3px;
    line-height: 1.166667;
    white-space: nowrap;
    font-size: 12px;
    padding-left: 4px;
    padding-right: 4px;
    border-radius: 4px;
  }
  .status-rest {
    display: flex;
    width: 100%;
    justify-content: space-between;
    align-items: center;

    :deep(.el-button) {
      height: 28px;
      padding: 0 12px;
      font-size: 14px;
      background: #fff;
      border-color: #c4c6cf;
      border-style: solid;
      border-width: 1px;
      border-radius: 8px;
    }
  }

  :deep(.el-radio-group),
  :deep(.el-checkbox-group) {
    display: flex;
    gap: 16px;
  }

  :deep(.el-radio-button),
  :deep(.el-checkbox-button) {
    color: #5e667d;
    background-color: #f2f3f7;
    border: 1px solid #f2f3f7;
    border-radius: 8px;
  }

  :deep(.el-radio-button__inner),
  :deep(.el-checkbox-button__inner) {
    color: #5e667d;
    background-color: #f2f3f7;
    border: 1px solid #f2f3f7;
    border-radius: 8px;
  }

  :deep(.is-active .el-radio-button__inner),
  :deep(.is-checked .el-checkbox-button__inner) {
    color: #fff;
    background-color: #1a71ff;
    border-color: #1a71ff;
  }

  :deep(.el-form-item__label) {
    color: #111;
  }

  .input-form {
    display: flex;
    width: 100%;
    gap: 16px;

    .input-form-item {
      width: calc(20% - 16px);

      :deep(.el-input),
      :deep(.el-select) {
        width: 100%;
      }
    }
  }

  .fold {
    display: flex;
    margin-top: 8px;
    justify-content: center;
  }
}
</style>
