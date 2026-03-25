<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-10 11:00:47
 * @LastEditTime: 2024-02-04 10:33:32
 * @LastEditors: zuoben 1214237256@qq.com
 * @Reference: 
-->
<template>
  <div>
    <div class="product-title">
      <span>运费模板列表</span>
    </div>
    <div class="searchBox">
      <el-input v-model="queryParams.name" placeholder="请输入运费模板名称" class="input-with-select" style="width: 280px">
        <template #append>
          <el-button :icon="Search" @click="getList" />
        </template>
      </el-input>
      <span @click="createPlate(undefined)" class="add-cls">新增运费模板</span>
    </div>
    <!-- 列表 -->
    <ContentWrap style="margin-top: 20px">
      <el-table v-loading="loading" :data="list">
        <el-table-column label="模板名称" align="center" prop="name" />
        <el-table-column label="物流名称" align="center" prop="expressCnhName" />
        <el-table-column label="到达时间" align="center" prop="arrivalDay">
          <template #default="scope">
            <div v-show="scope.row.arrivalTimeType == 1">
              {{ scope.row.arrivalDay }}天
            </div>
            <div v-show="scope.row.arrivalTimeType == 2">
              {{ scope.row.arrivalTime }}
            </div>
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center" min-width="70" fixed="right">
          <template #default="scope">
            <el-button link type="primary" @click="handleEdit(scope.row)" v-if="scope.row.isDefault == 1">
              取消默认
            </el-button>
            <el-button link type="primary" @click="handleEdit(scope.row)" v-if="scope.row.isDefault == 0">
              设为默认
            </el-button>
            <el-button link type="primary" @click="createPlate(scope.row.id)"> 编辑 </el-button>
            <el-button link type="danger" @click="handleDelete(scope.row)"> 删除 </el-button>
          </template>
        </el-table-column>
      </el-table>
      <!-- 分页 -->
      <div class="f-cls">
        <!-- 分页 -->
        <Pagination :total="total" v-model:page="queryParams.pageNo" v-model:limit="queryParams.pageSize"
          layout="prev, pager, next, jumper, ->, total" @pagination="getList" />
      </div>
    </ContentWrap>
  </div>
</template>

<script lang="ts" setup>
import { ref, reactive, onMounted } from 'vue'
import * as AliExpressApi from '@/api/aliExpress/product'
import { Search } from '@element-plus/icons-vue'

import { ElNotification } from 'element-plus'

defineOptions({ name: 'CarriagePlate' })

const { push } = useRouter()

const loading = ref(true) // 列表的加载中
const total = ref(0) // 列表的总页数
const list = ref([]) // 列表的数据
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  name: ''
})

/** 查询列表 */
const getList = async () => {
  loading.value = true
  try {
    const data = await AliExpressApi.getTemplatePage(queryParams)
    list.value = data.list
    total.value = data.total
  } finally {
    loading.value = false
  }
}

/** 初始化 **/
onMounted(async () => {
  await getList()
})

const handleEdit = async (record: any) => {
  // console.log(record)
  await AliExpressApi.freightSetDefault(record.id, record.isDefault == 0 ? 1 : 0)
  ElNotification({
    title: '成功',
    message: '执行成功',
    type: 'success'
  })
  await getList()
}

const handleDelete = async (record: any) => {
  console.log(record)
  await AliExpressApi.templateDelete(record.id)
  ElNotification({
    title: '成功',
    message: '删除成功',
    type: 'success'
  })
  await getList()
}

const createPlate = (id) => {
  push({
    path: '/smtMasMg/add',
    query: { id: id }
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

.product-title {
  display: flex;
  align-items: center;

  // margin: 12px 0;
  >span {
    font-weight: bold;
    font-size: 22px;
  }
}

.table-cls {
  padding: 10px 20px 20px;
}

.add-cls {
  padding: 6px 10px;
  padding-bottom: 9px;
  font-size: 12px;
  margin-left: 100px;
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
  padding: 20px 10px 10px;
}

.f-cls {
  display: flex;
  justify-content: center;
  margin-top: 30px;
}
</style>
