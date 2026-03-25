<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-02-22 18:42:37
 * @FilePath: productList.vue
 * @Descripttion: 
-->
<template>
  <div class="product-list">
    <div class="box">
      <header class="action-box">
        <span style="padding-left: 15px" class="btn-bottom">
          <el-form :inline="true" :model="searchForm" class="demo-form-inline">
            <el-form-item label="推广状态">
              <el-select v-model="searchForm.status" placeholder="推广状态" style="width: 96px; height: 30px" clearable>
                <el-option :label="item.label" :value="item.value" v-for="(item, index) in statusList" :key="index" />
              </el-select>
            </el-form-item>
            <el-form-item label="">
              <el-input
v-model="searchForm.productName" placeholder="请输入产品名称" clearable
                style="width: 290px; height: 30px" />
            </el-form-item>
            <el-form-item>
              <el-button @click="searchData" color="#409eff" plain round>查询</el-button>
              <el-button type="text" @click="onClear">清除所有筛选</el-button>
            </el-form-item>
          </el-form>
        </span>
        <div class="btn-top">
          <span class="action-cread">
            <el-button @click="handlerAddProduct" round>添加产品</el-button></span>
          <el-button-group class="ml-4">
            <el-button round @click="handlerAction('1')">启动</el-button>
            <el-button @click="handlerAction('0')">暂停</el-button>
            <el-button round @click="handlerAction('del')">删除</el-button>
          </el-button-group>
        </div>
      </header>
      <main class="table-box">
        <el-table
ref="multipleTableRef" @selection-change="selectionChange" v-loading="loading" :data="tableData"
          style="width: 100%; min-height: 500px" size="small">
          <el-table-column type="selection" width="55" />
          <el-table-column prop="status" label="状态" width="150px" fixed>
            <template #default="scope">
              <span v-if="scope.row.status == '0'" style="display: flex;">
                <span
                  style="display: block; width: 3px; height: 10px; margin-right: 3px; background-color: rgb(142 159 168);"></span>
                <span style="display: block; width: 3px; height: 10px; background-color: rgb(142 159 168);"></span>
              </span>
              <span
v-else
                style="display: block; width: 10px; height: 10px; background-color: rgb(28 193 28); border-radius: 50%;"></span>
            </template>
          </el-table-column>
          <el-table-column width="300px" prop="productName" label="产品名称" fixed>
            <template #default="{ row }">
              <span style="display: flex;">
                <span style="width: 40px; height: 40px;">
                  <el-image :src="row.productImg" />
                </span>
                <span style="padding-left: 15px;">{{ row.productName }}</span>
                
              </span>
            </template>
          </el-table-column>
          <el-table-column prop="goodsStatus" label="商品状态" width="150px" fixed>
            普通商品
          </el-table-column>
          <el-table-column prop="speedStatus" label="加速状态" width="150px"/>
          <el-table-column prop="exposureNum" label="曝光量" width="150px">
            <template #header="{ column }">
              <div style="display: flex; align-items: center">
                <span> {{ column.label }}</span>
                <el-tooltip class="box-item" effect="light" placement="bottom">
                  <template #content>
                    <div style="max-width: 250px">点击为t-2的数据</div>
                  </template>
                  <span style="padding-top: 5px; padding-left: 5px">
                    <el-icon size="14px" color="#909399">
                      <QuestionFilled />
                    </el-icon>
                  </span>
                </el-tooltip>
              </div>
            </template>
            <template #default="scope">{{ scope.row.exposureNum }}</template>
          </el-table-column>
          <el-table-column prop="clickNum" label="点击量" width="150px">
            <template #header="{ column }">
              <div style="display: flex; align-items: center">
                <span> {{ column.label }}</span>
                <el-tooltip class="box-item" effect="light" placement="bottom">
                  <template #content>
                    <div style="max-width: 250px">点击量/曝光量，为t-2的数据</div>
                  </template>
                  <span style="padding-top: 5px; padding-left: 5px">
                    <el-icon size="14px" color="#909399">
                      <QuestionFilled />
                    </el-icon>
                  </span>
                </el-tooltip>
              </div>
            </template>
            <template #default="scope">{{ scope.row.clickNum }}</template>
          </el-table-column>
          <el-table-column prop="clickRate" label="点击率" width="150px">
            <template #header="{ column }">
              <div style="display: flex; align-items: center">
                <span> {{ column.label }}</span>
                <el-tooltip class="box-item" effect="light" placement="bottom">
                  <template #content>
                    <div style="max-width: 250px">花费为t-2的数据</div>
                  </template>
                  <span style="padding-top: 5px; padding-left: 5px">
                    <el-icon size="14px" color="#909399">
                      <QuestionFilled />
                    </el-icon>
                  </span>
                </el-tooltip>
              </div>
            </template>
            <template #default="scope">{{ scope.row.clickRate }}</template>
          </el-table-column>
          <el-table-column prop="spend" label="花费" width="150px">
            <template #header="{ column }">
              <div style="display: flex; align-items: center">
                <span> {{ column.label }}</span>
                <el-tooltip class="box-item" effect="light" placement="bottom">
                  <template #content>
                    <div style="max-width: 250px">系统提供行业智能出价和手动出价两种方式。
                      行业智能出价，将基于行业出价水平、您的预
                      算、流量质量等为您智能调价，并通过机器学
                      习为您获取更多转化效果；手动出价，点击价
                      格=总消耗/总点击量，系统将给出出价建议，
                      并基于您的出价为您智能调整出价。受限于价
                      格限定、流量竞争环境变化等因素，手动设置
                      出价，可能会错失部分高价值流量，优化能力 弱于行业智能出价。</div>
                  </template>
                  <span style="padding-top: 5px; padding-left: 5px">
                    <el-icon size="14px" color="#909399">
                      <QuestionFilled />
                    </el-icon>
                  </span>
                </el-tooltip>
              </div>
            </template>
            <template #default="scope">{{ scope.row.spend }}</template>
          </el-table-column>
          <el-table-column prop="averageCost" label="平均点击花费" width="150px">
            <template #header="{ column }">
              <div style="display: flex; align-items: center">
                <span> {{ column.label }}</span>
                <el-tooltip class="box-item" effect="light" placement="bottom">
                  <template #content>
                    <div style="max-width: 250px">点击量/曝光量，为t-2的数据</div>
                  </template>
                  <span style="padding-top: 5px; padding-left: 5px">
                    <el-icon size="14px" color="#909399">
                      <QuestionFilled />
                    </el-icon>
                  </span>
                </el-tooltip>
              </div>
            </template>
            <template #default="scope">{{ scope.row.clickNum }}</template>
          </el-table-column>
          <el-table-column label="操作" width="150px" />
          <el-table-column prop="groupName" label="产品分组" width="150px" />
        </el-table>
        <div class="pagination-box">
          <el-pagination
v-model:current-page="currentPage" :page-size="1" background next-text="下一页" prev-text="上一页"
            jumper-text="前往" layout="prev, pager, next,jumper,total" :total="total" />
        </div>
      </main>
    </div>
  </div>
  <table-dialog v-model:visiable="visiableDialog" v-if="visiableDialog" @submit="handlerTableSubmit" ref="tabDiaRef" />
</template>
<script lang="ts" setup>
import { VideoPause, VideoPlay, QuestionFilled, Edit, Loading } from '@element-plus/icons-vue'
import { ElTable } from 'element-plus'
import tableDialog from './tableDialog.vue'
import { get as campaignGet } from '@/api/B2B/campaign/index'
import { page as productPage, create as productCreate, update as productUpdate, del as productDel } from '@/api/B2B/campaign/product'


const route = useRoute()
const router = useRouter()
const tabDiaRef = ref()
const loading = ref(false)
const stateLoading = ref(false)
const multipleTableRef = ref<InstanceType<typeof ElTable>>()

const statusList = [
  {
    label: '全部',
    value: ''
  },
  {
    label: '开始',
    value: '1'
  },
  {
    label: '暂停',
    value: '0'
  }
]
const tableData = ref([])
const tableSection = ref([])
const currentPage = ref<number>(1)
const productNameValue = ref<number | null>(null)
const dayBudgetValue = ref<number | null>(null)
const visiableDialog = ref<boolean>(false)
const handlerAddProduct = () => {
  visiableDialog.value = true
  nextTick(() => {
    tabDiaRef.value.disableTables(tableData.value)
  })
}
// 搜索条件
const searchForm = reactive({
  status: '',
  id: route.query.id,
  productName: ''
})
const total = ref(0)
const openproductName = (item) => {
  productNameValue.value = item.id
}

const onSubmit = () => {
  productNameValue.value = null
}
const onCancle = () => {
  productNameValue.value = null
}


const onClear = () => {
  searchForm.status = ''
  searchForm.productName = ''
}
const handlerDetail = () => {
  router.push('/b2b/campaignDetails')
}
const searchData = async () => {
  loading.value = true
  const res = await campaignGet(searchForm)
  loading.value = false

  tableData.value = res
  total.value = res.length
}
// 新增产品
const handlerTableSubmit = async (record) => {
  let obj = record.map(itc => {
    return {
      promotionId: route.query.id,
      productId: itc.id,
      status: 0
    }
  })
  await productCreate(obj)
  await searchData()
  ElMessage({
    type: 'success',
    message: '操作成功'
  })
}
// 删除数据 修改状态 
const handlerAction = async (type) => {
  if (type == 'del') {
    let ids = tableSection.value.map(itc => itc.id).join(',')
    await productDel({ id: ids })
  } else {
    if (tableSection.value.length == 0) {
      return ElMessage({
        type: 'warning',
        message: '请至少选择一项'
      })
    }
    const obj = JSON.parse(JSON.stringify(tableSection.value))
    obj.map(itc => {
      itc.status = type
    })
    await productUpdate(obj)
  }
  await searchData()
  ElNotification({
    type: 'success',
    title: '操作成功'
  })
}

// table选中项
const selectionChange = (val) => {
  tableSection.value = val
}
onMounted(async () => {
  await searchData()

})
defineExpose({total})
</script>
<style scoped lang="less">
.product-list {
  width: 100%;

  .box {
    width: 100%;

    .action-box {
      width: 100%;
      box-sizing: border-box;
      padding: 10px;
      margin-bottom: 10px;

      .btn-bottom {
        height: 50px;

        width: 100%;
        display: flex;

        :deep(.demo-form-inline .el-form-item__label) {
          font-size: 12px;
          color: #999;
        }

        :deep(.el-input),
        :deep(.el-select) {
          font-size: 12px;
        }
      }

      .action-cread {
        :deep(.el-button) {
          border: 1px solid rgb(16, 71, 245);
          color: rgb(16, 71, 245);
        }
      }

      :deep(.el-button) {
        height: 28px;
      }
    }

    .table-box {
      .video-item {
        display: flex;
        align-items: center;
        font-size: 12px;
      }
    }

    .pagination-box {
      width: 100%;
      padding-top: 5px;

      :deep(.el-pagination__total) {
        flex: 1;
        display: flex;
        justify-content: flex-end;
      }
    }
  }
}
</style>
