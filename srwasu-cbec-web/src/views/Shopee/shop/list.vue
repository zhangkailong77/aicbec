<!--
 * @Description: 
 * @Author: zuoben
 * @Date: 2024-01-10 11:00:47
 * @LastEditTime: 2024-04-22 16:57:47
 * @LastEditors: maxing m1785110838@163.com
 * @Reference: 
-->
<template>
  <el-card class="main-content">
    <el-form :model="form" label-width="auto">
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="商品名称">
            <el-input
              v-model="form.name"
              placeholder="Please input at least first 2 characters of word"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="类别">
            <el-input v-model="form.name" placeholder="Select" />
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="商品数量" class="line_input">
            <el-input v-model="form.name" placeholder="最少" />
            &nbsp;&nbsp;&nbsp;&nbsp;——&nbsp;&nbsp;&nbsp;&nbsp;
            <el-input v-model="form.name" placeholder="最多" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="销售" class="line_input">
            <el-input v-model="form.name" placeholder="最少" />
            &nbsp;&nbsp;&nbsp;&nbsp;——&nbsp;&nbsp;&nbsp;&nbsp;
            <el-input v-model="form.name" placeholder="最多" />
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-button type="danger" size="large">搜索</el-button>
        <el-button size="large">重置</el-button>
      </el-row>
    </el-form>
  </el-card>
  <br />
  <br />
  <br />
  <div class="main-content">
    <div class="content">
      <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick">
        <el-tab-pane label="全部" name="全部">
          <div class="searchBox">
            <div>
              <h5>6个商品</h5>
            </div>
            <div class="btn_list">
              <el-button type="primary" size="large" link>优化您的商品</el-button>
              <el-button type="danger" size="large">新增商品</el-button>
              <el-button size="large">批量工具</el-button>
            </div>
          </div>
          <br />

          <div class="content consten_warp">
            <el-card v-for="a in 14" :key="a" style="width: 283px; margin: 10px">
              <img
                style="width: 100%"
                src="https://cf.shopee.com.my/file/my-11134207-7r98w-ltta8rt7d45q86_tn"
                alt=""
              />
              <p
                style="
                  display: -webkit-box;
                  margin: 5px 10px;
                  overflow: hidden;
                  word-break: break-all;
                  -webkit-box-orient: vertical;
                  -webkit-line-clamp: 2;
                "
                >Camera Bracket Thicken Extension Stand
                (50cm)ExtensionExtensionExtensionExtensionExtension</p
              >
              <div class="line1">
                <p style="margin: 5px 10px">RM10.90 - RM15.90</p>
                <p style="margin: 5px 10px">商品数量200</p>
              </div>
              <div class="line2">
                <p style="margin: 5px 10px"
                  ><el-icon>
                    <View /> </el-icon
                ></p>
                <p style="margin: 5px 10px"
                  ><el-icon>
                    <Bell /> </el-icon
                ></p>
                <p style="margin: 5px 10px">销售200</p>
              </div>
              <div class="line1 line_btn">
                <el-button
                  ><el-icon>
                    <Edit /> </el-icon
                ></el-button>

                <el-dropdown trigger="click">
                  <el-button>
                    <span>
                      <el-icon>
                        <More />
                      </el-icon>
                    </span>
                  </el-button>
                  <template #dropdown>
                    <el-dropdown-menu>
                      <el-dropdown-item>推广</el-dropdown-item>
                      <el-dropdown-item>复制</el-dropdown-item>
                      <el-dropdown-item>实时预览</el-dropdown-item>
                      <el-dropdown-item>下架</el-dropdown-item>
                      <el-dropdown-item>点我置顶推广</el-dropdown-item>
                    </el-dropdown-menu>
                  </template>
                </el-dropdown>
              </div>
            </el-card>
          </div>
        </el-tab-pane>
        <el-tab-pane label="架上商品" name="架上商品">
          <el-empty description="description" />
        </el-tab-pane>
        <el-tab-pane label="已售完" name="已售完">
          <el-empty description="description" />
        </el-tab-pane>
        <el-tab-pane label="审查中" name="审查中">
          <el-empty description="description" />
        </el-tab-pane>
        <el-tab-pane label="违规" name="违规">
          <el-empty description="description" />
        </el-tab-pane>
        <el-tab-pane label="未上架" name="未上架">
          <el-empty description="description" />
        </el-tab-pane>
      </el-tabs>
    </div>
  </div>

  <el-dropdown ref="dropdown1" trigger="click" style="margin-right: 30px">
    <span class="el-dropdown-link"> Dropdown List1 </span>
    <template #dropdown>
      <el-dropdown-menu>
        <el-dropdown-item>Action 1</el-dropdown-item>
        <el-dropdown-item>Action 2</el-dropdown-item>
        <el-dropdown-item>Action 3</el-dropdown-item>
        <el-dropdown-item disabled>Action 4</el-dropdown-item>
        <el-dropdown-item divided>Action 5</el-dropdown-item>
      </el-dropdown-menu>
    </template>
  </el-dropdown>
  <el-dialog v-model="dialogFormVisible" width="500" title="出货">
    <img v-if="selectActive == 1" :src="webImg" alt="" style="width: 300px; margin-left: 70px" />
    <img v-if="selectActive == 2" :src="webImg1" alt="" style="width: 300px; margin-left: 70px" />
    <template #footer>
      <div class="dialog-footer">
        <el-button type="primary" @click="submitFun" v-if="selectActive == 1"> 确认 </el-button>
        <el-button type="primary" @click="submitFun" v-if="selectActive == 2"> 打印文件 </el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script lang="ts" setup>
import { ref, reactive, onMounted } from 'vue'
// import * as TikTokApi from '@/api/tiktok/product'
// import { Search } from '@element-plus/icons-vue'
import webImg from '@/assets/imgs/shopee/1711524146977.jpg'
import webImg1 from '@/assets/imgs/shopee/1711524841961.jpg'
import { View, Bell, Edit, More } from '@element-plus/icons-vue'

import { ElNotification, DropdownInstance } from 'element-plus'

defineOptions({ name: 'CarriagePlate' })

const dropdown1 = ref<DropdownInstance>()

const dialogFormVisible = ref(false)
const selectActive = ref()

const { push } = useRouter()

const activeName = ref('全部')
const activeName1 = ref('全部')

const form = reactive({
  name: '',
  region: ''
})
// const handleClick = (tab: TabsPaneContext, event: Event) => {
//   console.log(tab, event)
// }
const loading = ref(true) // 列表的加载中
const total = ref(0) // 列表的总页数
const list: any = ref() // 列表的数据
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  name: ''
})
const data = [
  {
    id: 1,
    himg: 'https://cf.shopee.com.my/file/3bb3052a2105dfb2a50514a8ee691005#/',
    spec: '规格: V380 PRO,CCTV ONLY [YZ3CXQ08WH YZ3CXQ08WH]',
    goodsFirImg:
      'https://yanzhilifang.oss-cn-beijing.aliyuncs.com/d64dee6ae104c6b5ea95aad64ad1db5a4a2a2b0774a7afccacf609b3cc864815.jpg',
    orderNo: '46474303741304017441',
    createTime: '2024-01-22 11:16:14',
    saleType: '待出货',
    productName: '颜值罗拉(YANZ ROLA) Edge+(2024)',
    inventoryReduceType: ' Doorstep Delivery ',
    retailPrice: '599.99',
    buyerName: '毛嘉伦',
    state: '1'
  },
  {
    id: 2,
    himg: 'https://cf.shopee.com.my/file/3bb3052a2105dfb2a50514a8ee691005#/',
    spec: '规格: V380 PRO,CCTV ONLY [YZ3CXQ08WH YZ3CXQ08WH]',
    goodsFirImg:
      'https://yanzhilifang.oss-cn-beijing.aliyuncs.com/d64dee6ae104c6b5ea95aad64ad1db5a4a2a2b0774a7afccacf609b3cc864815.jpg',
    orderNo: '4640130744371304',
    createTime: '2024-02-11 21:21:11',
    saleType: '打包出售',
    goodsTitle: '颜值罗拉(YANZ ROLA) Edge+(2024)',
    inventoryReduceType: 'Doorstep Delivery',
    retailPrice: '599.99',
    buyerName: '曾秀英',
    state: '2'
  }
]

/** 查询列表 */
const getList = async () => {
  loading.value = true
  try {
    // const data = await TikTokApi.queryProdectPage(queryParams)
    // list.value = data.list
    list.value = data
    // localStorage.setItem("orderList1", JSON.stringify(list.value))
    total.value = list.value.length
  } finally {
    loading.value = false
  }
}

/** 初始化 **/
onMounted(async () => {
  await getList()
})

// const addFun = () => {
//   push({
//     path: "/addProduct"
//   })
// }

// const success = () => {
//   // push({
//   //   path: "/success"
//   // })
// }

const handleEdit = async (id) => {
  selectActive.value = id
  dialogFormVisible.value = true
}

const submitFun = async () => {
  dialogFormVisible.value = false
  ElNotification({
    message: 'success',
    type: 'success'
  })
}

// const cancelFun = async () => {
//   dialogFormVisible.value = false;
//   form.name = "";
// }

// const handleCopy = async (record: any) => {
//   ElNotification({
//     message: 'success',
//     type: 'success'
//   })
//   await getList()
// }

// const handleDelete = async (record: any) => {
//   console.log(record)
//   await TikTokApi.queryProdectDelete({ id: record.id })
//   ElNotification({
//     title: 'success',
//     message: 'delete success',
//     type: 'success'
//   })
//   await getList()
// }

const handleClick = (val) => {
  console.log(val.props.label)
  if (val.props.label == '全部') {
    list.value = data
  }
  if (val.props.label == '处理中') {
    list.value = data.filter((item) => {
      return item.state == '1'
    })
  }
  if (val.props.label == '已处理') {
    list.value = data.filter((item) => {
      return item.state == '2'
    })
  }

  if (val.props.label == '退款/退货') {
    // push({
    //   path: "/shopee/order/returnsRefunds"
    // })
  }
}

const createPlate = (id) => {
  selectActive.value = id
  dialogFormVisible.value = true
}

function showClick() {
  if (!dropdown1.value) return
  dropdown1.value.handleOpen()
}
</script>

<style scoped lang="less">
.main-content {
  width: 1640px;
  margin: auto;
  background-color: #fff;
}

.demo-tabs {
  // font-size: 24px;
}

.content {
  margin: 30px;
}

.product-title {
  display: flex;
  align-items: center;

  // margin: 12px 0;
  > span {
    font-weight: bold;
    font-size: 22px;
  }

  span:nth-child(2) {
    color: #57988f;
    font-size: 14px;
    margin-left: 10px;
  }
}

.table-cls {
  padding: 10px 20px 20px;
}

.head {
  display: flex;
  align-items: center;
  height: 40px;
  // background-color: hsla(0,0%,96%,.5);
  margin-bottom: 20px;

  img {
    margin-right: 10px;
    width: 25px;
    border-radius: 50%;
  }
}

.head_cp {
  // width: 400px;
  margin-left: 10px;
  display: flex;

  img {
    width: 50px;
    height: 50px;
  }

  .cp_describe {
    width: 240px;
    display: flex;
    flex-direction: column;
    justify-content: space-between;
    margin-left: 10px;
    align-items: flex-start;

    > span:first-child {
      color: #000;
      font-weight: 500;
      white-space: nowrap;
      overflow: hidden;
      text-overflow: ellipsis;
      word-wrap: break-word;
    }
  }
}

.add-cls {
  padding: 6px 10px;
  padding-bottom: 9px;
  font-size: 12px;
  margin-left: 30px;
  background: #2d80dd;
  border-radius: 5px;
  color: #fff;
  cursor: pointer;
}

:deep(.el-card__body) {
  padding: 0;
}

:deep(.el-table th.el-table__cell) {
  color: #000;
}

:deep(.el-table tr) {
  color: #000;
}

:deep(.el-card) {
  border: none;
  background: rgba(255, 255, 255, 0);
}

.searchBox {
  background-color: white;
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.f-cls {
  display: flex;
  justify-content: center;
  margin-top: 30px;
}

.label {
  margin-top: 20px;

  span {
    margin-right: 30px;
    font-weight: bold;
  }

  img {
    width: 100%;
  }

  div:nth-child(2) {
    text-align: right;
  }
}

.input-with-select {
  width: 750px;
}

:deep(.el-select) {
  width: 180px !important;
}

.block-col-2 .demonstration {
  display: block;
  color: var(--el-text-color-secondary);
  font-size: 14px;
  margin-bottom: 20px;
}

.block-col-2 .el-dropdown-link {
  display: flex;
  align-items: center;
}

:deep(.el-dialog__body) {
  text-align: center;
}

:deep(.el-form) {
  margin: 30px;
}

:deep(.line_input .el-form-item__content) {
  display: flex;
  flex-direction: row;
  align-items: center;
  flex-wrap: nowrap;
}

.consten_warp {
  display: flex;
  justify-content: flex-start;
  flex-wrap: wrap;
  margin-top: 0;
}

.line1 {
  display: flex;
  justify-content: s;

  p:nth-child(1) {
    color: #ee4d2d;
  }
}

.line2 {
  display: flex;
  justify-content: space-between;
}

.line_btn {
  border-top: 1px solid rgba(0, 0, 0, 0.05);
  padding: 10px;
  display: flex;
  justify-content: space-around;

  .el-button {
    width: 133px;
  }
}
:deep(.el-tabs__item) {
  font-size: 16px;
  margin: 12px;
}
</style>
