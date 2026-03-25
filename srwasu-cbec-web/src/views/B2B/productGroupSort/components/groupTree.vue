<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-02-02 17:19:29
 * @FilePath: groupTree.vue
 * @Descripttion: 
-->
<template>
  <el-dialog v-model="dialogVisible"  title="调整分组" width="30%">
    <div class="tree-box">
      <header class="actions">
        <span>所有分组</span>
        <el-button @click="handlerAddGroup">添加分组</el-button>
      </header>
      <el-tree :data="tableData" node-key="id" :props="defaultProps" ref="treeRef" />
    </div>
    <template #footer>
      <span class="dialog-footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handlerOk"> 确定 </el-button>
      </span>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import { ElMessage, ElMessageBox, ElNotification } from 'element-plus'
import { del, page as groupPage, create as groupCreate, update as groupUpdate, save as groupSave } from '@/api/B2B/group/index'
import {batchUpdate} from '@/api/B2B/baseinfo/index'
const emits = defineEmits(['update:visible'])
const props = defineProps({
  visible: {
    type: Boolean,
    default: false
  },
  data: {
    type: Array,
    default: () => []
  }
})

interface TableList {
  id: number
  name: string
  hasChildren?: boolean
  children?: TableList[]
}
const treeRef = ref()

const tableData = ref<Array<TableList>>([
])
const dialogVisible = computed({
  get: () => props.visible,
  set: (val) => {
    emits('update:visible', val)
  }
})
const groups = computed(() => {
  let index: number = 0;
  return arr => {
    return arr.map(itc => {
      index++
      return { children: groups.value(itc.children), name: itc.name, id: itc.id, sort: index }
    })
  }
})
const handlerAddGroup = (item) => {
  ElMessageBox.prompt('请输入分组名称2', '添加分组', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    inputValidator: (val) => {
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
  }).then(async ({ value }) => {
      let sort: number = tableData.value.length
      const res = await groupCreate({ parentId:0, name: value, childNodes: '[]', sort: sort })
      console.log(res)
      initData()
      ElMessage({
        type: 'success',
        message: `分组添加成功`
      })
    })
    .catch(() => { })
}

const handlerOk = async () => {
  // props.data
  let newData = props.data.map(itc => {
    let itv = JSON.parse(JSON.stringify(itc))
    itv.productGroup = treeRef.value.getCurrentKey()
    return itv
  })
  const res = await batchUpdate(newData)
  
  dialogVisible.value = false
  ElNotification({
    title: '保存',
    message: res ? '保存成功' : '保存失败',
    type: res ? 'success' : 'error'
  })
}
async function initData() {
  const res = await groupPage({ pageNo: 1, pageSize: 100 })
  nextTick(() => {
    tableData.value = groups.value(res)
  })
}

initData()
const defaultProps = {
  label: 'name',
  value:'id',
  children: 'children'
}
</script>

<style lang="less">
.tree-box {
  width: 100%;
  .actions {
    display: flex;
    justify-content: space-between;
  }
}
</style>
