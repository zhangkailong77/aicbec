<!--
 * @Description: 
 * @Author: zuoben
 * @Date: 2024-01-10 11:00:47
 * @LastEditTime: 2024-04-22 16:14:22
 * @LastEditors: maxing m1785110838@163.com
 * @Reference: 
-->
<template>
  <div class="main-content">
    <div class="content">
      <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick">
        <el-tab-pane label="全部" name="全部">
          <br />
        </el-tab-pane>
        <el-tab-pane label="尚未付款" name="尚未付款">
          <el-empty description="description" />
        </el-tab-pane>
        <el-tab-pane label="待出货" name="待出货" />
        <el-tab-pane label="运送中" name="运送中">
          <el-empty description="description" />
        </el-tab-pane>
        <el-tab-pane label="已完成" name="已完成" >
          <el-empty description="description" />

          </el-tab-pane>
        <el-tab-pane label="取消" name="取消">
          <el-empty description="description" />
        </el-tab-pane>
        <el-tab-pane label="退款/退货" name="退款/退货">
          <el-empty description="description" />
        </el-tab-pane>
        <el-tab-pane label="运送失败" name="运送失败">
          <el-empty description="description" />
        </el-tab-pane>
      </el-tabs>
      <div
        class="searchBox"
        v-if="activeName == '全部' || activeName == '待出货'"
      >
        <br />
        <el-input v-model="queryParams.name" placeholder="input order ID" class="input-with-select">
          <template #prepend>
            <el-select placeholder="Order ID" style="width: 115px">
              <el-option label="Restaurant" value="1" />
              <el-option label="Order No." value="2" />
              <el-option label="Tel" value="3" />
            </el-select>
          </template>
        </el-input>
        &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
        <el-button type="danger">搜索</el-button>
        <el-button>重设</el-button>
      </div>
      <ContentWrap
        style="margin-top: 20px"
        v-if="activeName == '全部' || activeName == '待出货'"
      >
        <el-tabs v-model="activeName1" class="demo-tabs" type="card">
          <el-tab-pane
            :label="item.label"
            :name="item.value"
            v-for="(item, index) in tablist"
            :key="index"
          />
        </el-tabs>
        <el-table v-loading="loading" :data="list">
          <el-table-column label="商品" align="center" width="330">
            <template #default="scope">
              <div class="head_cp">
                <imgPrivew :url="scope.row.productImg?.split(',')[0]" />
                <div class="cp_describe">
                  <span>{{ scope.row.title || '' }}</span>
                 
                  <span class="describe-tip">规格: {{ guigeCom(scope.row.specifications,scope.$index) }}</span>
                </div>
              </div>
            </template>
          </el-table-column>
          <el-table-column label="买家应付金额" align="center" prop="sellerSku">
            <template #default="scope">
              <div>RM{{ scope.row.price || '' }}</div>
            </template>
          </el-table-column>
          <el-table-column label="状态 倒数" align="center" prop="quantity">
            <template #default="scope">
              <div>
                <span>
                  <div>
                    {{
                      scope.row.status == 0
                        ? '处理中'
                        : scope.row.status == 1
                          ? '已发货'
                          : scope.row.status == -3
                            ? '有争议'
                            : scope.row.status == -2
                              ? '接受退货'
                              : scope.row.status == -4
                                ? '待发货'
                                : scope.row.status == -5
                                  ? '申请退款'
                                  : ''
                    }}
                  </div>
                </span>
              </div>
            </template>
          </el-table-column>
          <el-table-column label="所有渠道" align="center" prop="retailPrice" sortable>
            <template #default="scope">
              <div>
                {{ scope.row.chanel || '' }}
              </div>
            </template>
          </el-table-column>
          <el-table-column label="Action" align="center" min-width="70" fixed="right">
            <template #default="scope">
              <el-space direction="vertical">
                <div class="head">
                  <span>订单编号：{{ scope.row.orderNumber || '' }}</span>
                </div>
                <el-button
                  link
                  type="primary"
                  @click="createPlate(scope.row, 'all')"
                  v-if="scope.row.status == '-4'"
                >
                  安排出货
                </el-button>
                <el-button
                  link
                  type="primary"
                  @click="handleEdit(scope.row)"
                  :disabled="scope.row.printFlag == 1"
                  v-if="scope.row.status == 1"
                >
                  列印出货单
                </el-button>
              </el-space>
            </template>
          </el-table-column>
        </el-table>
        <!-- 分页 -->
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
      </ContentWrap>
    </div>
  </div>

  <el-dialog v-model="dialogFormVisible" width="500" title="出货">
    <img v-if="activeOrder.status == 1" :src="webImg1" style="width: 300px; margin-left: 70px" />
    <img v-else :src="webImg" style="width: 300px; margin-left: 70px" />

    <template #footer>
      <div class="dialog-footer">
        <el-button type="primary" @click="submitFun" v-if="activeOrder.status == 1">
          打印文件
        </el-button>
        <el-button type="primary" @click="submitEnter" v-else> 确认 </el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script lang="ts" setup>
import { ref, reactive, onMounted } from 'vue'
import {tableDataComApi} from './componentApi'
import * as TikTokApi from '@/api/tiktok/product'
// import { Search } from '@element-plus/icons-vue'
import webImg from '@/assets/imgs/shopee/1711524146977.jpg'
import webImg1 from '@/assets/imgs/shopee/1711524841961.jpg'
// import { Edit, ArrowDown } from '@element-plus/icons-vue'
import { reqMyOrder, reqUpdateMyOrder } from '@/api/shopee/product'
import { ElNotification } from 'element-plus'
import imgPrivew from './components/imgPrivew.vue'
defineOptions({ name: 'CarriagePlate' })

const dialogFormVisible = ref(false)
const activeType = ref('')
const activeOrder = ref({})

const { push } = useRouter()

const activeName = ref('待出货')
const activeName1 = ref('0,1,-4,-5')
const tablist = ref([])
const loading = ref(true) // 列表的加载中
let total = ref(0) // 列表的总页数
let list = ref([]) // 列表的数据
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  name: '',
  status: '0,1,-4'
})
const guigeCom = computed(()=> {
  return (record,index) => {
    let datas = record ?  JSON.parse(record) : []
    return datas[0]?.name && datas[0]?.list[index]?.value ? `${datas[0]?.name}:${datas[0]?.list[index]?.value}` : ''
  }
})

const handleClick = (val) => {
  if (val.props.name == '退款/退货') {
    push({ path: '/shopee/order/returnsRefunds' })
  }
}
/** 初始化 **/
onMounted(async () => {
  await getList()
})

/** 查询列表 */
const getList = async () => {
  loading.value = true
  try {
    const res = await reqMyOrder(queryParams)
    list.value = res.list
    total.value = res.total
  } finally {
    loading.value = false
  }
}

// 安排出货按钮
const createPlate = (row, type) => {
  activeType.value = type
  activeOrder.value = row
  dialogFormVisible.value = true
}

// 出货
const submitEnter = async () => {
  dialogFormVisible.value = false
  setTimeout(async () => {
    if (activeOrder.value.status == '-4') {
      activeOrder.value.status = 1
    }
    await reqUpdateMyOrder(activeOrder.value)
    await ElNotification({
      message: '操作成功',
      type: 'success'
    })
    await getList()
  }, 500)
}

const handleEdit = async (row) => {
  activeOrder.value = row
  dialogFormVisible.value = true
}

const submitFun = async () => {
  dialogFormVisible.value = false
  ElNotification({
    message: '操作成功',
    type: 'success'
  })
  activeOrder.value.printFlag = 1
  await reqUpdateMyOrder(activeOrder.value)
}
watch(
  activeName,
  (newVal, oldVal) => {
    if (activeName.value == '待出货') {
      tablist.value = [
        {
          label: '全部',
          value: '0,1,-4'
        },
        {
          label: '处理中',
          value: '-4'
        },
        {
          label: '已处理',
          value: '1'
        }
      ]
      activeName1.value = `0,1,-4`
    }else if(activeName.value == '全部'){
      tablist.value = []
      activeName1.value = `0,1,-4,-5`
    }
  },
  {
    immediate: true,
    deep: true
  }
)
watch(
  activeName1,
  (newVal, oldVal) => {
    queryParams.status = activeName1.value
    getList()
  },
  {
    deep: true
  }
)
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

    .describe-tip {
      display: inline-block;
      font-size: 13px;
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
</style>
