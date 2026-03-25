<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-10 11:00:47
 * @LastEditTime: 2024-03-21 10:36:05
 * @LastEditors: zuoben 1214237256@qq.com
 * @Reference: 
-->
<template>
  <div>
    <div class="product-title">
      <span>产品管理</span>
    </div>
    <section class="product-tab">
      <ul class="option">
        <li :class="[{ isActiveMenu: activeMenu == 2 }]" @click="changeMenu(2)">
          草稿箱（{{ total2 }}）
        </li>
        <li :class="[{ isActiveMenu: activeMenu == 1 }]" @click="changeMenu(1)">
          正在销售（{{ total1 }}）
        </li>
        <li :class="[{ isActiveMenu: activeMenu == 0 }]" @click="changeMenu(0)">
          已下架（{{ total0 }}）
        </li>
      </ul>
      <ul class="proBtn">
        <li @click="handleCreate">新增商品</li>
        <li @click="handleDelete">批量删除</li>
      </ul>
    </section>

    <div class="box-card table-cls" style="min-height: 300px">
      <div class="searchBox">
        <el-select
          v-model="queryParams.inventorySearch"
          class="m-2"
          placeholder="库存"
          clearable
          style="width: 160px"
        >
          <el-option
            v-for="item in options1"
            :key="item.value"
            :label="item.label"
            :value="item.value"
          />
        </el-select>
        <el-select
          v-model="queryParams.freightTemplateId"
          class="m-2"
          placeholder="运费模板"
          style="width: 160px"
          clearable
        >
          <el-option
            v-for="item in templateList"
            :key="item.id"
            :label="item.name"
            :value="item.id"
          />
        </el-select>
        <el-input
          v-model="queryParams.title"
          placeholder="请输入商品标题"
          class="input-with-select"
          style="width: 240px"
        >
          <template #append>
            <el-button :icon="Search" @click="getList" />
          </template>
        </el-input>
        <span @click="resetSearch" class="reset-cls">清空筛选条件</span>
      </div>
      <!-- 列表 -->
      <ContentWrap>
        <el-table v-loading="loading" :data="list" @selection-change="handleSelectionChange">
          <el-table-column type="selection" width="55" />
          <el-table-column label="产品信息" align="left" prop="packageId" width="400px">
            <template #default="scope">
              <div class="head_cp">
                <div>
                  <img :src="scope.row.firstImg" />
                </div>
                <div class="cp_describe">
                  <span>商品名称：{{ scope.row.title }}</span>
                  <span>销售方式：按件出售{{ scope.row.saleType }}</span>
                  <span>库存扣减：{{ scope.row.inventoryReduceType }}</span>
                </div>
              </div>
            </template>
          </el-table-column>
          <el-table-column label="售价(USD)" align="center" prop="retailPrice" />
          <el-table-column label="库存" align="center" prop="inventory" />
          <el-table-column label="运营模版" align="center" prop="freightTemplateId">
            <template #default="scope">
              {{ freightTemplateFormat(scope.row.freightTemplateId) }}
            </template>
          </el-table-column>
          <el-table-column label="操作" align="center" min-width="70" fixed="right">
            <template #default="scope">
              <div class="ope-cls">
                <div>
                  <el-button link type="primary" @click="handleEdit(scope.row)"> 编辑 </el-button>
                </div>
                <div v-if="scope.row.putAway == 0">
                  <el-button
                    link
                    type="primary"
                    @click="productWindowRecommend(scope.row.id, 1)"
                    v-if="scope.row.recommend == 0"
                  >
                    设为橱窗推荐
                  </el-button>
                  <el-button
                    link
                    type="primary"
                    @click="productWindowRecommend(scope.row.id, 0)"
                    v-if="scope.row.recommend == 1"
                  >
                    取消推荐
                  </el-button>
                </div>
                <div>
                  <el-button
                    v-if="scope.row.putAway == 0"
                    link
                    type="primary"
                    @click="productOnOffShelf(scope.row.id, 1)"
                  >
                    下架
                  </el-button>
                  <el-button
                    v-if="scope.row.putAway == 1"
                    link
                    type="primary"
                    @click="productOnOffShelf(scope.row.id, 0)"
                  >
                    上架
                  </el-button>
                  <el-button link type="danger" @click="goodsDelete(scope.row.id)">
                    删除
                  </el-button>
                </div>
              </div>
            </template>
          </el-table-column>
        </el-table>
        <!-- 分页 -->
        <div class="f-cls">
          <Pagination
            v-if="activeMenu == 2"
            :total="total2"
            v-model:page="queryParams.pageNo"
            v-model:limit="queryParams.pageSize"
            layout="prev, pager, next, jumper, ->, total"
            @pagination="getList"
          />
          <Pagination
            v-if="activeMenu == 1"
            :total="total1"
            v-model:page="queryParams.pageNo"
            v-model:limit="queryParams.pageSize"
            layout="prev, pager, next, jumper, ->, total"
            @pagination="getList"
          />
          <Pagination
            v-if="activeMenu == 0"
            :total="total0"
            v-model:page="queryParams.pageNo"
            v-model:limit="queryParams.pageSize"
            layout="prev, pager, next, jumper, ->, total"
            @pagination="getList"
          />
        </div>
      </ContentWrap>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ref, reactive, onMounted } from 'vue'
import * as AliExpressApi from '@/api/aliExpress/product'
import { Search } from '@element-plus/icons-vue'

import { ElMessage, ElNotification } from 'element-plus'

defineOptions({ name: 'ProductMg' })

const { push } = useRouter()

const activeMenu = ref(1)

const options1 = ref([
  {
    value: '1',
    label: '小于100'
  },
  {
    value: '2',
    label: '100-1000'
  },
  {
    value: '3',
    label: '大于1000'
  }
])

const resetSearch = async () => {
  queryParams.title = ''
  queryParams.inventory = ''
  queryParams.freightTemplateId = ''
  queryParams.inventorySearch = ''
  await getList()
}

let templateList: any = ref([])
const loading = ref(true) // 列表的加载中
const total0 = ref(0) // 列表的总页数
const total1 = ref(0) // 列表的总页数
const total2 = ref(0) // 列表的总页数
const list: any = ref([])
const list0 = ref([]) // 列表的数据
const list1 = ref([]) // 列表的数据
const list2 = ref([]) // 列表的数据
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  name: null,
  freightTemplateId: '',
  inventorySearch: '',
  title: '',
  putAway: 0
})

/** 查询列表 */
const getList = async () => {
  loading.value = true
  try {
    templateList.value = await AliExpressApi.getTemplateQueryFreightTemplates()
    // console.log(templateList.value)
    queryParams.putAway = 0
    const data0 = await AliExpressApi.getGoodsPage(queryParams)
    list1.value = data0.list
    total1.value = data0.total

    queryParams.putAway = 1
    const data1 = await AliExpressApi.getGoodsPage(queryParams)
    list0.value = data1.list
    total0.value = data1.total

    queryParams.putAway = 2
    const data2 = await AliExpressApi.getGoodsPage(queryParams)
    list2.value = data2.list
    total2.value = data2.total

    if (activeMenu.value == 1) {
      list.value = list1.value
    }
    if (activeMenu.value == 2) {
      list.value = list2.value
    }
    if (activeMenu.value == 0) {
      list.value = list0.value
    }
    console.log(list1.value)
  } finally {
    loading.value = false
  }
}

const productOnOffShelf = async (id, state) => {
  await AliExpressApi.productOnOffShelf(id, state)
  ElNotification({
    title: '成功',
    message: '执行成功',
    type: 'success'
  })
  await getList()
}

const productWindowRecommend = async (id, state) => {
  await AliExpressApi.productWindowRecommend(id, state)
  ElNotification({
    title: '成功',
    message: '执行成功',
    type: 'success'
  })
  await getList()
}

const goodsDelete = async (id) => {
  await AliExpressApi.goodsDelete(id)
  ElNotification({
    title: '成功',
    message: '删除成功',
    type: 'success'
  })
  await getList()
}

/** 初始化 **/
onMounted(async () => {
  await getList()
})

const changeMenu = async (type: number) => {
  if (type == activeMenu.value) {
    return
  }

  activeMenu.value = type

  if (type == 2) {
    list.value = []
    total2.value = 0
  } else {
    queryParams.pageNo = 1
    await getList()
  }
}

const multipleSelection = ref<any[]>([])
const handleSelectionChange = (val) => {
  multipleSelection.value = val.map((item) => item.id)
}

const freightTemplateFormat = (val) => {
  for (var i = 0; i < templateList.value.length; i++) {
    if (val == templateList.value[i].id) {
      return templateList.value[i].name
    }
  }
}

const handleCreate = () => {
  push({
    path: '/smtPro/index'
  })
}

const handleDelete = async () => {
  if (multipleSelection.value?.length == 0) {
    ElMessage.error('请选择要删除的商品')
    return
  }
  console.log(multipleSelection.value)

  await AliExpressApi.goodsBatchDeleted(multipleSelection.value)
  await getList()
}

const handleEdit = (record: any) => {
  console.log(record)
  push({
    path: '/smtPro/addProduct',
    query: {
      id: record.id
    }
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
.btn-group {
  display: flex;
  > div {
    width: 100px;
    height: 40px;
    line-height: 40px;
    background: #ff5a59;
    color: #fff;
    border-radius: 5px;
    text-align: center;
    cursor: pointer;
  }
  > div:nth-child(2),
  > div:nth-child(3) {
    background: #ff8b80;
    margin-left: 14px;
  }
}

.product-title {
  display: flex;
  align-items: center;
  // margin: 12px 0;
  > span {
    font-weight: bold;
    font-size: 22px;
  }
}

.box-card {
  background: #fff;
}

.isActiveMenu {
  background-color: #fff !important;
}

.pro-title {
  font-size: 18px;
  font-weight: 600;
  padding: 14px 20px;
  border-bottom: 1px solid #e6e6e6;
  > span {
    font-size: 14px;
    font-weight: 400;
    margin-left: 12px;
    > span {
      color: red;
    }
  }
}

.product-tab {
  display: flex;
  justify-content: space-between;
  margin-top: 10px;
  ul {
    list-style: none;
    margin: 0;
    padding: 0;
    > li:first-child {
      margin-left: 0;
    }
    > li {
      font-size: 14px;
      list-style: none;
      float: left;
      padding: 14px 20px;
      background: #ececed;
      margin-left: 10px;
      border-top-left-radius: 5px;
      border-top-right-radius: 5px;
      cursor: pointer;
    }
  }
  .proBtn {
    > li {
      font-size: 14px;
      list-style: none;
      float: left;
      padding: 7px 16px;
      background-color: #ff5a59;
      border-radius: 5px;
      color: #fff;
      margin-left: 10px;
      cursor: pointer;
    }
  }
}

.table-cls {
  padding: 10px 20px 20px;
}

.head_cp {
  width: 400px;
  margin-left: 10px;
  display: flex;
  img {
    width: 100px;
  }
  .cp_describe {
    width: 240px;
    display: flex;
    flex-direction: column;
    justify-content: space-between;
    margin-left: 10px;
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

.reset-cls {
  color: rgb(64, 158, 255);
  font-size: 14px;
  cursor: pointer;
  line-height: 32px;
  margin-left: 12px;
}

:deep(.el-card__body) {
  padding: 0;
}
:deep(.el-table tr) {
  color: #000;
}
:deep(.el-table__header) {
  background: #f6f8fa;
}
:deep(.el-table th.el-table__cell) {
  background-color: #f6f8fa;
  color: #000;
}
:deep(.el-card) {
  border: none;
}
.f-cls {
  display: flex;
  justify-content: center;
  margin-top: 30px;
}
</style>
