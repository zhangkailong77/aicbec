<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-03-13 18:02:25
 * @FilePath: offerDialog.vue
 * @Descripttion: 
-->
<template>
  <el-dialog v-model="dialogVisible" title="我的报价模板" width="1000px">
    <div class="offer-dialog">
      <div class="tip">
        <el-icon size="12" color="#409EFF">
          <Warning />
        </el-icon>
        <span style="padding-left: 5px">报价模板使用将会替换报价表单中的产品信息</span>
      </div>
      <div class="offer-table">
        <el-table :data="tableData" style="width: 100%" v-loading="loading">
          <el-table-column prop="productName" label="模板名称">
            <template #default="{ row }">
              <div class="model-name">
                <div class="imgs">
                  <el-image :src="imgComputed(row.productImgUrl)" />
                </div>
                <span style="padding-left: 10px">{{ row.productName }}</span>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="intervalPrice" label="单价" width="130">
            <template #default="{ row }">
              <span>{{ `${priceComputed(row.intervalPrice, 'price')} ${row.unit}` }}</span>
            </template>
          </el-table-column>
          <el-table-column prop="moq" label="起订量" width="100">
            <template #default="{ row }">
              <span>{{ `${priceComputed(row.intervalPrice, 'num')}` }}</span>
            </template>
          </el-table-column>
          <el-table-column prop="ids" label="产品数量" width="80">
            <template #default="{ row }">
              <span>{{ row.ids?.length }}</span>
            </template>
          </el-table-column>

          <el-table-column prop="period" label="更新时间" width="120" />
          <el-table-column label="操作" width="150">
            <template #default="{ row }">
              <el-space :size="10">
                <el-button type="text" @click="handlerUse(row)">使用</el-button>
                <el-button type="text" @click="handlerDelete(row)">删除</el-button>
              </el-space>
            </template>
          </el-table-column>
        </el-table>
        <div class="pagination-box">
          <el-pagination
@current-change="handlerPagination" v-model:current-page="formData.pageNo"
            :page-size="formData.pageSize" size="small" background next-text="下一页" prev-text="上一页" jumper-text="前往"
            layout="prev, pager, next,jumper,total" :pager-count="1" :total="total" />
        </div>
      </div>
    </div>
  </el-dialog>
</template>

<script setup lang="ts">
import { page as modelPage, del as modelDel } from '@/api/B2B/rfq/model'
import { get as offerGet, del as offerDel } from '@/api/B2B/offer/index'

import { Warning } from '@element-plus/icons-vue'
interface TableList {
  modelName: string
  price: string
  moq: string
  productNum: string
  updateTime: string
}
const emits = defineEmits(['update:visiable', 'submit'])
const props = defineProps({
  visiable: {
    type: Boolean,
    default: false
  }
})
const loading = ref(false)
const tableData = ref<Array<TableList>>([

])
const formData = reactive({
  pageNo: 1,
  pageSize: 5
})
const imgComputed = computed(()=>{
  return imgStr => {
    return imgStr ? imgStr.split(',')[0] : ''
  }
})
const priceComputed = computed(() => {
  return (record, type) => {
    let arr = isJson(record)
    return arr.map(itv => itv[type]).join(',')
  }
})
const total = ref(0)
const currentPage = ref<number>(1)

const dialogVisible = computed({
  set: (val) => {
    emits('update:visiable', val)
  },
  get: () => props.visiable
})
const handlerPagination = () => {
  initData()
}
const initData = async () => {
  const res = await modelPage(formData)

  const ids = res.list.map(itc => itc.productPriceInfoId)
  const list = await offerGet({ ids: ids.join(',') })
  list.map(itc => {
    res.list.map(itv => {
      let ars = itv.productPriceInfoId.split(',')
      if (ars.includes(itc.id + '')) {
        itc.affect = itv
        itc.ids = ars
      }

    })
  })
  console.log(list, '模板信息')
  tableData.value = list
  total.value = res.total
}
const handlerUse = (record) => {
  emits('submit', record)
  dialogVisible.value = false
}
const handlerDelete = async (row) => {
  loading.value = true
  await offerDel({ id: row.id })
  await modelDel({ id: row.affect.id })
  await initData()
  loading.value = false
  ElNotification({
    type: 'success',
    title: '删除成功'
  })

}
function isJson(val) {
  let str: any = []
  try {
    str = JSON.parse(val)
  } catch {
    str = []
  } finally {
    return str
  }
}
onMounted(() => {
  initData()
})
</script>

<style lang="less" scoped>
.offer-dialog {
  width: 100%;

  .tip {
    display: flex;
    align-items: center;
    width: 100%;

    color: #606266;
    font-size: 14px;
  }

  .offer-table {
    width: 100%;

    .model-name {
      display: flex;
      align-items: center;

      .imgs {
        width: 96px;
        height: 83px;
        background-color: #666;
      }
    }

    .pagination-box {
      width: 100%;
      padding-top: 5px;

      :deep(.el-pagination > .is-last) {
        flex: 1;
        display: flex;
        justify-content: flex-end;
      }
    }
  }
}
</style>
