<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-03-13 12:04:42
 * @FilePath: groupManageSort.vue
 * @Descripttion: 
-->
<script setup lang="ts">
import {Warning} from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox, ElTable, ElNotification } from 'element-plus'
import tabHeaderButton from './tabHeaderButton.vue'
import { useB2bStore } from '@/store/modules/b2b'

import { del, page as groupPage, create as groupCreate, update as groupUpdate, batchUpdate } from '@/api/B2B/group/index'
import tableChild from './tableChild.vue'
defineExpose({
  initData
})
interface TableList {
  id: number
  name: string
  hasChildren?: boolean
  children?: TableList[]
}

const emits = defineEmits(['handlerProduct'])
const store = useB2bStore()


const btnList: { text: string; id: string }[] = [
  { text: '添加一级分组', id: '1' },
  { text: '重命名', id: '2' },
  { text: '保存', id: '3' },
  { text: '产品排序设置', id: '4' }
]
const tableData = ref<Array<TableList>>([])
const sortRadio = ref(store.$state.sortRadio)

const centerDialogVisible = ref<boolean>(false)
watch(sortRadio,(newVal,oldVal)=>{
store.setSortRadio(newVal)
})
const groups = computed(() => {
  return (arr) => {
    return arr.map((itc, index) => {
      return { children: groups.value(itc.children, itc), name: itc.name, id: itc.id, sort: itc?.sort ? itc.sort : index,status:itc.status }
    })
  }
})
const formatter = computed(() => {
  let ars = []
  let index: number = 0;
  return arr => {
    arr.map(itc => {
      ars.push(itc)
      index++
      if (itc.children?.length > 0) {
        formatter.value(itc.children)
      }
    })
    return ars
  }
})
const openAddGroup = (item) => {
  ElMessageBox.prompt('请输入分组名称', '添加分组', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    inputValidator: (val) => {
      console.log(val)
      if (val) {

        return true
      } else {
        ElMessage({
          type: 'error',
          message: `分组名称不能为空`
        })
        return false
      }
    }
  })
    .then(async ({ value }) => {
      console.log(value, item)
      let parentId: number = item ? item.id : 0
      let sort: number = item?.children?.length > 0 ? item.children[item.children.length - 1].sort + 1 : tableData.value.length + 1
      await groupCreate({ parentId, name: value, childNodes: '[]', sort: sort })
      initData()
      ElMessage({
        type: 'success',
        message: `分组添加成功`
      })
    })
    .catch(() => { })
}
const handlerClick = (item) => {
  switch (item.id) {
    case '1':
      openAddGroup(null)
      break
    case '2':
      openRename()
      break
    case '3':
      openSave()
      break
    case '4':
      centerDialogVisible.value = true
      break
  }
}

const openRename = async () => {
  // const res= await groupUpdate({id:currentRow.value})
  store.$state.oldValue = store.$state.productStore?.name
  store.$state.editer = true

}
const openSave = async () => {
  let newTable = isJson(JSON.stringify(formatter.value(tableData.value)))
  newTable.map((itc, i) => {
    itc.sort = i
    delete itc.children
  })
  await batchUpdate(newTable)
  await initData()
  ElNotification({
    title: '保存',
    message: '保存成功',
    type: 'success'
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

async function handlerDelete(item) {
  const res = await del({ id: item.id })
  if (res) {
    initData()
  }

  ElNotification({
    title: '提示',
    message: res ? '删除成功' : '删除失败',
    type: res ? 'success' : 'error'
  })
}
function handlerProductManage(item) {
  console.log(item, '跳转')
  emits('handlerProduct', item.id)

}

async function initData() {

  const res = await groupPage({ pageNo: 1, pageSize: 100 })
  nextTick(() => {
    tableData.value = groups.value(res)
  })

}

const handlerOk = async (row) => {
  console.log(row, '修改---')
  await groupUpdate(row)
  store.$state.editer = false

  ElNotification({
    title: '提示',
    message: '重命名成功',
    type: 'success'
  })
}

onMounted(async()=>{
 await initData()
})
</script>
<template>
  <div class="tab-box">
    <tab-header-button :list="btnList" @select="handlerClick" />
    <table class="el-table el-table__header mx-table" style="width: 100%">
      <colgroup>
        <col name="el-table_1_column_1" width="400" />
        <col name="el-table_1_column_2" width="20%" />
        <col name="el-table_1_column_3" width="20%" />
        <col name="el-table_1_column_4" width="20%" />
        <col name="el-table_1_column_5" width="20%" />
      </colgroup>
      <thead>
        <tr>
          <th class="el-table_1_column_1 is-leaf el-table__cell">
            <div class="cell">分组名称（组内产品天数）</div>
          </th>
          <th class="el-table_1_column_2 is-leaf el-table__cell">
            <div class="cell">添加子分组</div>
          </th>
          <th class="el-table_1_column_3 is-leaf el-table__cell">
            <div class="cell">删除</div>
          </th>
          <th class="el-table_1_column_4 is-leaf el-table__cell">
            <div class="cell">组内产品管理</div>
          </th>
          <th class="el-table_1_column_5 is-leaf el-table__cell">
            <div class="cell">排序</div>
          </th>
        </tr>
      </thead>
    </table>
    <tableChild
v-model:value="tableData" @handler-product="handlerProductManage" @handler-add="openAddGroup"
      @handler-ok="handlerOk" @handler-del="handlerDelete" />
    <el-dialog v-model="centerDialogVisible" title="新产品排序设置" width="20%" center>
      <div class="dialog-box">
        <div class="dialog-left">
          <el-icon size="60" color="#69a3d6">
            <Warning />
          </el-icon>
        </div>
        <div class="dialog-right">
          <div class="label-title">选择新产品排序规则:</div>
          <el-radio :label="true" v-model="sortRadio" name="product">新产品置末</el-radio>
          <el-radio :label="false" v-model="sortRadio" name="product">新产品置顶</el-radio>
        </div>
      </div>
      <template #footer>
        <span class="dialog-footer">
          <el-button type="primary" @click="centerDialogVisible = false"> 确定 </el-button>

          <el-button @click="centerDialogVisible = false">取消</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>
<style lang="less">
.tab-box {
  width: 100%;
  .mx-table{
    .el-table__cell {
      width: 20%;
      border-right: var(--el-table-border);
      border-top: var(--el-table-border);

      box-sizing: border-box;
      padding-left: 5px;

      &:first-of-type {
        min-width: 400px;
        border-left: var(--el-table-border);
      }
    }
  }

  :deep(.el-table td.el-table__cell div) {
    display: flex;
    align-items: center;
  }

  :deep(.el-table__row.current-row) {
    background-color: #4e92bf;
  }

  :deep(.el-table__row.current-row .cell) {
    &:first-of-type {
      display: flex;
      align-items: center;
    }
  }

  .dialog-box {
    display: flex;
    justify-content: center;
    align-items: center;

    .dialog-right {
      display: flex;
      flex-direction: column;
      padding-left: 15px;
    }
  }

  .label-title {
    font-size: 12px;
  }

  .dialog-footer {
    display: flex;
    justify-content: center;
  }
}
</style>
