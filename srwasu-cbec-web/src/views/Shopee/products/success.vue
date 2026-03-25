<!--
 * @Description: 
 * @Author: zuoben
 * @Date: 2024-01-10 11:00:47
 * @LastEditTime: 2024-04-22 16:09:39
 * @LastEditors: maxing m1785110838@163.com
 * @Reference: 
-->
<template>
  <div class="main-content">
    <div class="content">
      <div class="searchBox">
        <br />
        <h3>退货/退款</h3>
        <div class="row_line">
          <h6>关键操作</h6>
          &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<el-button>回复买家</el-button
          ><el-button>提供证据</el-button><el-button>验证商品</el-button
          ><el-button>查看已获Shopee批准的退款</el-button>
        </div>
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
      <br />
      <ContentWrap style="margin-top: 20px">
        <el-table v-loading="loading" :data="list">
          <!-- <el-table-column type="selection" width="35" /> -->
          <el-table-column label="商品" align="center" width="590">
            <template #default="scope">
            
              <div class="head-order">
                <span>订单编号：{{ scope.row.orderNumber || '--' }}</span>
                 <span>申请单号：{{ scope.row.bank || '--' }}</span>
              </div>
              <div class="head_cp">
                <imgPrivew :url="scope.row.productImg?.split(',')[0]" />
                <div class="cp_describe">
                  <span>{{ scope.row.title || '--' }}</span>
                  <span>规格:{{ guigeCom(scope.row.specifications,scope.$index) }}</span>

                </div>
              </div>
            </template>
          </el-table-column>
          <el-table-column label="金额" align="center" prop="price">
            <template #default="scope">
              <div>RM{{ scope.row.price || '--' }}</div>
            </template>
          </el-table-column>
          <el-table-column label="申请原因" align="center" prop="sellerSku">
            <template #default="scope">
              <div>{{ scope.row.reason || '--' }}</div>
            </template>
          </el-table-column>
          <el-table-column label="申请解决方案" align="center" prop="sellerSku">
            <template #default="scope">
              <div>{{ scope.row.refundType || '--' }}</div>
            </template>
          </el-table-column>
          <el-table-column label="申请状态" align="center" prop="status">
            <template #default="scope">
              <span>
                {{
                  scope.row.status == -3
                    ? '有争议'
                    : scope.row.status == -2
                      ? '接受退货'
                      : scope.row.status == -5
                        ? '申请退款'
                        : ''
                }}
              </span>
            </template>
          </el-table-column>
          <el-table-column label="正向物流" align="center" prop="logistics">
            <template #default="scope">
              <el-button type="success" link>{{ scope.row.logistics || '--' }}</el-button>
            </template>
          </el-table-column>
          <el-table-column label="逆向物流" align="center" prop="logistics">
            <template #default>
              <el-button type="success" link>未开始</el-button>
            </template>
          </el-table-column>
          <el-table-column label="Action" align="center" min-width="70" fixed="right">
            <template #default="scope">
              <el-button
                link
                type="primary"
                @click="createPlate(scope.row)"
                v-if="!(scope.row.status == -2 || scope.row.status == -3)"
              >
                处理
              </el-button>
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

  <el-dialog v-model="dialogFormVisible" width="500" title="处理">
    <el-form label-width="auto">
      <el-form-item label="处理方式：">
        <el-select placeholder="请选择处理方式" v-model="templateId" style="width: 100% !important">
          <el-option
            v-for="(item, index) in templateList"
            :key="index"
            :label="item.name"
            :value="item.id"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="争议问题类型" v-if="templateId == '2'">
        <el-select placeholder="争议问题类型" v-model="templateType" style="width: 100% !important">
          <el-option
            v-for="(item, index) in templateTypeList"
            :key="index"
            :label="item"
            :value="item"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="理由：" v-if="templateId == '2'">
        <el-input v-model="textarea" :rows="2" type="textarea" placeholder="请输入理由" />
      </el-form-item>
    </el-form>
    <template #footer>
      <div class="dialog-footer">
        <el-button type="primary" @click="submitFun"> 确认 </el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script lang="ts" setup>
import { ref, reactive, onMounted } from 'vue'
import { reqMyOrder, reqUpdateMyOrder } from '@/api/shopee/product'
import { reqAddress } from '@/api/shopee/setting'
import { useRouter } from 'vue-router'
import imgPrivew from './components/imgPrivew.vue'
const $router = useRouter()
// import * as TikTokApi from '@/api/tiktok/product'
// import { Search } from '@element-plus/icons-vue'
// import webImg from '@/assets/imgs/shopee/1711524146977.jpg'
// import webImg1 from '@/assets/imgs/shopee/1711524841961.jpg'
// import { Edit, ArrowDown } from '@element-plus/icons-vue'

import { ElNotification } from 'element-plus'

defineOptions({ name: 'CarriagePlate' })

const dialogFormVisible = ref(false)
const loading = ref(true) // 列表的加载中
const total = ref(0) // 列表的总页数
const list: any = ref([]) // 列表的数据
const templateList = [
  { name: '接受', id: 1 },
  { name: '争议', id: 2 }
]
const templateTypeList = [
  '我已发货并具有发货证明',
  '我寄出的商品正处于良好的状态',
  '其他'
]
const orderlist = ref([])
const templateType = ref('')
const templateId = ref()
const textarea = ref('')
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  name: '',
  status: '-3,-2,-5'
})

/** 初始化 **/
onMounted(() => {
  getList()
  getAddressList()
})

const addressList = ref([])
const getAddressList = async () => {
  const res = await reqAddress({ paheNo: 1, pageSize: 10 })
  addressList.value = res.list.reverse() || []
}
// 1 发货  -2 同意 -3 有争议
const guigeCom = computed(()=> {
  return (record,index) => {
    let datas = record ?  JSON.parse(record) : []
    return datas[0]?.name && datas[0]?.list[index]?.value ? `${datas[0]?.name}:${datas[0]?.list[index]?.value}` : ''
  }
})
/** 查询列表 */
const getList = async () => {
  loading.value = true
  try {
    const res = await reqMyOrder(queryParams)
    if (res.list && res.list.length) {
      list.value = res.list.filter((itc) => itc.refundType)
    }
    total.value = res.total
    loading.value = false
  } finally {
    loading.value = false
  }
}

const activeOrder = ref({})
const createPlate = (row) => {
  activeOrder.value = row
  templateId.value = null
  textarea.value = ''
  dialogFormVisible.value = true
}

const submitFun = async () => {
  if (!templateId.value) {
    ElMessage.error('请选择处理方式')
    return
  }
  if (templateId.value == '1' && !addressList.value.length) {
    dialogFormVisible.value = false
    ElMessageBox.alert(
      '此操作需要至少一条地址信息，检测到您还没有添加地址，是否前往"我的地址"进行设置？',
      '提示',
      {
        confirmButtonText: 'OK',
        cancelButtonText: 'Cancel',
        type: 'warning'
      }
    ).then(() => {
      console.log($router)
      $router.push({ path: '/shopee/setting/address' })
    })
    return
  }
  if (templateId.value == '2' && !textarea.value) {
    ElMessage.error('请输入理由')
    return
  }
  const status = templateId.value == 1 ? '-2' : '-3'
  activeOrder.value.status = status
  activeOrder.value.statusChinese = templateType.value
  activeOrder.value.chanel = textarea.value

  dialogFormVisible.value = false
  updateOrderStatus()
}

const updateOrderStatus = async () => {
  await reqUpdateMyOrder(activeOrder.value)
  getList()
  ElNotification({
    message: '操作成功',
    type: 'success'
  })
}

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

// const handleEdit = async (id) => {
//   selectActive.value = id;
//   dialogFormVisible.value = true;
// }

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

// const handleClick = (val) => {
//   console.log(val.props.label)
//   if (val.props.label == "全部") {
//     list.value = data
//   }
//   if (val.props.label == "处理中") {
//     list.value = data.filter((item) => {
//       return item.state == "1"
//     })
//   }
//   if (val.props.label == "已处理") {
//     list.value = data.filter((item) => {
//       return item.state == "2"
//     })
//   }
// }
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
  // background-color: hsla(0,0%,96%,.5);
  margin-bottom: 10px;

  img {
    margin-right: 10px;
    width: 25px;
    border-radius: 50%;
  }
}
.head-order{
display: flex;
gap: 5px;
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

.row_line {
  display: flex;
  align-items: center;
}
</style>
