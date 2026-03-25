<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-02-19 18:16:07
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-02-21 10:16:10
 * @FilePath: tableChild.vue
 * @Descripttion: 
-->


<script setup lang='ts' name="tableChild">
import draggable from 'vuedraggable'
import { Delete, ArrowRight } from '@element-plus/icons-vue'
import { useB2bStore } from '@/store/modules/b2b'

const store = useB2bStore()
const emits = defineEmits(['update:value', 'handlerDel', 'handlerAction', 'handlerProduct', 'handlerAdd','handlerOk'])
const props = defineProps({
  value: {
    type: Array,
    default: () => []
  }
})
const getProduct = computed(() => store.getProduct)
const currentVal = ref('')
const vHover = {
  mounted: (el, binding, vnode) => {
    el.onmouseover = () => {
      el.className = `el-table__row hover`
    }
    el.onmouseleave = () => {
      el.className = `el-table__row`

    }
  }
}


const tableCom = computed({
  set: (val) => emits('update:value', val),
  get: () => props.value
})
const arrDetail = computed(() => {
  return obj => {
    return obj['children']?.length || false
  }
})
// 添加分组
const handlerAdd = (item) => {
  emits('handlerAdd', item)
}
// 组内产品管理
const handlerProduct = (item) => {
  emits('handlerProduct', item)
}
// 删除
const handlerDel = (item) => {
  emits('handlerDel', item)
}
// 修改
const handlerOk = (item) => {
  if(store.$state.productStore?.name){
    store.$state.productStore.name = store.$state.oldValue
  }
  emits('handlerOk', item)

}

const handlerSelect = (element) => {
  currentVal.value = element.name
  store.setProductStore(element)
}
</script>

<template>
  <table class="el-table el-table__body" style="width: 100%">
    <colgroup>
      <col name="el-table_1_column_1" width="100%" />
    </colgroup>
    <tbody>

      <draggable :list="tableCom" handle=".move">
        <template #item="{ element }">
          <div class="draggable">
            <tr class="el-table__row" v-hover @click="handlerSelect(element)">
              <td class="el-table__cell"   :class="{ active: getProduct?.id == element.id }">
                <span>
                  <el-icon
class="icon-route" v-if="arrDetail(element) > 0" :class="{ 'icon-route-show': element.status }"
                    @click="element.status = !element.status">
                    <ArrowRight />
                  </el-icon>
                </span>
                <span v-if="store.$state.editer && store.getProduct?.id == element?.id" style="padding-left: 10px;" >
                  <el-space alignment="center" :size="5">
                    <el-input v-model="store.$state.oldValue" />
                    <el-button @click="handlerOk(element)">确认</el-button>
                    <el-button @click="store.$state.editer = false">取消</el-button>
                  </el-space>
                </span>
                <span v-else>
                  {{ element?.name }}{{ arrDetail(element) > 0 ? `(${arrDetail(element)})` : `` }}
                </span>

              </td>
              <td class="el-table__cell" :class="{ active: getProduct?.id == element.id }"><el-button
size="small"
                  type="text" @click="handlerAdd(element)">添加子分组</el-button></td>
              <td class="el-table__cell" :class="{ active: getProduct?.id == element.id }">
                <el-button size="small" type="text" @click="handlerDel(element)">
                  <el-icon>
                    <Delete />
                  </el-icon>
                </el-button>
              </td>
              <td class="el-table__cell" :class="{ active: getProduct?.id == element.id }"><el-button
size="small"
                  type="text" @click="handlerProduct(element)">组内产品管理</el-button></td>
              <td class="el-table__cell" :class="{ active: getProduct?.id == element.id }"><el-button
size="small"
                  class="move">排序</el-button></td>
            </tr>
            <tableChild
@handler-product="handlerProduct" @handler-del="handlerDel" @handler-add="handlerAdd" @handler-ok="handlerOk"
              v-model:value="element['children']" v-if="element.status" />
          </div>
        </template>
      </draggable>
    </tbody>
  </table>
</template>

<style lang='less' scoped>
.icon-route {
  transition: transform .3s ease-in-out;
  transform: rotate(0deg);
}

.icon-route-show {
  transition: transform .3s ease-in-out;
  transform: rotate(90deg);
}

.draggable {
  width: 100%;
  display: flex;
  flex-wrap: wrap;

  .el-table__row {
    width: 100%;

    display: flex;

    .el-table__cell {
      width: 20%;
      border-right: var(--el-table-border);
      box-sizing: border-box;
      padding-left: 5px;

      &:first-of-type {
        min-width: 400px;
        border-left: var(--el-table-border);
      }
    }
  }
}

.active {
  background-color: #93c5fd80;
  transition: background-color .25s ease !important;

}

.hover {
  .el-table__cell {
    background-color: var(--el-table-row-hover-bg-color) !important;
    transition: background-color .25s ease !important;
  }

  .active {
    background-color: var(--el-table-row-hover-bg-color) !important;
    transition: background-color .25s ease !important;
  }
}
</style>