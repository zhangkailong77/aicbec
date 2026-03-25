<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-03-13 11:58:26
 * @FilePath: productManageSort.vue
 * @Descripttion: 
-->
<script setup lang="ts">
import tabHeaderButton from './tabHeaderButton.vue'
import groupTree from './groupTree.vue'
import Sortable from 'sortablejs'
import { useB2bStore } from '@/store/modules/b2b'

import { page as baseInfoPage, PageFace, batchUpdate, FormFace } from '@/api/B2B/baseinfo/index'

defineExpose({
  initData
})
const store = useB2bStore()
console.log(store.$state.sortRadio,'数据----')
const visible = ref<boolean>(false)
const formData = reactive<PageFace>({
  pageNo: 1,
  pageSize: 5,
  productGroup: '',
  productKeyword: '',
  model: '',
  marketingStatus: 4, // 营销信息状态
  status: 5, // 出口信息状态
  productCategory: '',
  sort:false
})
const tableRef = ref()
const newTable = ref([])
const total = ref<number>(1)
const tableData = ref<FormFace[]>([])
const multipleSelection = ref<FormFace[]>([])
const btnList: { text: string; id: string }[] = [
  { text: '调整分组', id: '1' },
  { text: '保存', id: '2' }
]
const handlerClick = async (item) => {
  console.log(item, '点击')
  if (item?.id == '1') {
    // productGroup
    visible.value = true
  } else if (item?.id == '2') {
    // productGroup
    console.log(tableData.value)
    const res = await batchUpdate(newTable.value)
    ElNotification({
      title: '保存',
      message: res ? '保存成功' : '保存失败',
      type: res ? 'success' : 'error'
    })
  }
}

const handlerSearch = (scope) => {
  initData(formData.productGroup)
}
async function initData(id) {
  if (id) {
    formData.productGroup = id
  } else {
    formData.productGroup = ''
  }
  formData.sort = store.$state.sortRadio
  const res = await baseInfoPage(formData)
  total.value = res.total
  tableData.value = res.list
  newTable.value = isJson(JSON.stringify(tableData.value))
}
const handleSelectionChange = (val) => {
  multipleSelection.value = val
  console.log(multipleSelection.value)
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
  const ele = tableRef.value.$el.querySelector('.el-table__body > tbody')
  Sortable.create(ele, {
    animation: 300,
    fallbackOnBody: true,
    handle: '.move',
    onEnd: function ({ newIndex, oldIndex }) {
      console.log(tableRef.value, 'tableRef.value')
      nextTick(() => {
        const currRow = newTable.value.splice(oldIndex, 1)[0]
        newTable.value.splice(newIndex, 0, currRow)
      })
    }
  })
})

initData(null)
</script>
<template>
  <div class="tab-box">
    <tab-header-button :list="btnList" @select="handlerClick" />
    <el-table
      ref="tableRef"
      :data="tableData"
      @selection-change="handleSelectionChange"
      style="width: 100%"
      row-key="id"
      border
    >
      <el-table-column type="selection" width="55" />
      <el-table-column
        label="编辑序号排序"
        type="index"
        width="150px"
        :sortable="true"
        :sort-method="(a, b) => a - b"
      />

      <el-table-column prop="packageImg" label="图片">
        <template #default="{ row }">
          <el-image :src="row.packageImg" :lazy="true" />
        </template>
      </el-table-column>
      <el-table-column prop="productName" label="产品名称&型号">
        <template #default="{ row }">
          <span>{{ row.productName }}{{ row.model ? `& ${row.model} ` : '' }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="productHeadName" label="负责人">
        <template #default="{ row }">
          <span>{{ row.productHeadName }}</span>
        </template>
      </el-table-column>
      <el-table-column label="排序">
        <span class="move">
            <el-button size="small" type="default">排序</el-button>
          </span>
      </el-table-column>
    </el-table>
    <div class="pagination-box">
      <el-pagination
        v-model:current-page="formData.pageNo"
        v-model:page-size="formData.pageSize"
        @current-change="handlerSearch"
        @size-change="handlerSearch"
        prev-text="上一页"
        next-text="下一页"
        layout="prev, pager, next, jumper, ->, total"
        :page-sizes="[5, 10, 20, 30, 40, 50]"
        :total="total"
      />
    </div>
    <group-tree v-model:visible="visible" :data="multipleSelection" />
  </div>
</template>
<style lang="less" scoped>
.tab-box {
  width: 100%;

  .pagination-box {
    height: 57px;
    width: 100%;
    display: flex;
    justify-content: flex-end;
    align-items: center;
    padding-top: 30px;
    position: relative;

    :deep(.el-pagination__sizes) {
      position: absolute;
      left: 0;
      top: 50%;
      transform: translateY(-50%);
    }
  }
}
</style>
