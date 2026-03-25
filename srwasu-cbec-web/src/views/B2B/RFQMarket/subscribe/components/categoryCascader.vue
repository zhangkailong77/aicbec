<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-02-21 16:55:57
 * @FilePath: categoryCascader.vue
 * @Descripttion: 
-->
<template>
  <div class="category-cascader">
    <header class="nav">
      <el-button type="text" size="small" @click="cateGoryVisiable = true"> 商机订阅 </el-button>
      <el-icon>
        <ArrowRight />
      </el-icon>
      <span>类目选择</span>
    </header>
    <div class="search">
      <el-input
size="default" v-model="searchForm.keywords" @change="handlerSearch" class="w-50 m-2" style="width: 300px"
        clearable placeholder="请输入产品关键词：如Apparel" :suffix-icon="Search" />
    </div>
    <div class="cascader-box">
      <div class="select-main">
        <el-cascader-panel
v-model="cascaderForm.value" ref="cascaderRef" :options="filterData(searchForm.keywords)"
          filterable :filter-method="filterMethod" @change="handlerSelect" :props="{
            label: 'title',
            value: 'id',
            children: 'children',
          }" size="large" />
      </div>
      <div class="select-box">
        <el-space :size="10">
          <span> 您当前选择的是：</span>
          <span v-for="(item, index) in cascaderForm.label" :key="index">
            {{ item }}
            <el-icon v-if="cascaderForm.label.length - 1 != index">
              <DArrowRight />
            </el-icon>
          </span>

        </el-space>
      </div>
    </div>
    <div class="footer-btn">
      <el-button type="warning" @click="handlerOk">确认订阅</el-button>
    </div>
  </div>
</template>

<script setup lang="ts">

import { DArrowRight, Search, ArrowRight } from '@element-plus/icons-vue'
import { forEach } from 'min-dash';
const emits = defineEmits(['update:visiable', 'submit'])
const props = defineProps({
  visiable: {
    type: Boolean,
    default: true
  },
  data: {
    type: Array,
    default: () => []
  },
  allList: {
    type: Array,
    default: () => []
  }
})
const filterData = computed(() => {
  return str => {
    return props.data.filter(itc => itc?.title?.indexOf(str) != -1)
  }
})
const keyWordFilter = computed(() => {
  return (record) => {
    return props.allList.map(itc => {
      let listArr = itc.value.value
      let longlist = listArr
      let shortlist = record
      if (record.length != listArr.length) {
        longlist = record.length > listArr.length ? record : listArr
        shortlist = record.length < listArr.length ? record : listArr
      }

      let flagArr = longlist.map((itb, index) => {
        return shortlist[index] ? itb == shortlist[index] : false
      })
      return flagArr.every(item => item === true)
    })
  }
})
const type = ref('add')
const updateData = ref({})
const cateGoryVisiable = computed({
  set: (val) => { emits('update:visiable', val) },
  get: () => props.visiable
})
const cascaderRef = ref()
const cascaderForm = reactive({
  label: [],
  value: []
})
const searchForm = reactive({
  keywords: '',
  level: 2
})
const loadData = (data) => {
  console.log(data)
  type.value = 'update'
  updateData.value = data
  cascaderForm.label = data.value.label
  cascaderForm.value = data.value.value

}

const handlerOk = () => {
  let arrFalg = keyWordFilter.value(cascaderForm.value)
  if (arrFalg.some(itc => itc)) {
    return ElMessage({
      type: 'error',
      message: '该类目已订阅'
    })
  }
  if (type.value == 'update') {
    updateData.value.value.label = cascaderForm.label
    updateData.value.value.value = cascaderForm.value
    emits('submit', { record: updateData.value, type: type.value })
  } else if (type.value == 'add') {
    emits('submit', { record: cascaderForm, type: type.value })
  }
  emits('update:visiable', true)
}

const handlerSelect = () => {
  const node = cascaderRef.value.getCheckedNodes()
  cascaderForm.label = node[0].pathLabels
}
const filterMethod = (node, keyword) => {
  console.log(node, keyword)
  return true
}
const handlerSearch = () => {
  // 过滤

}

defineExpose({
  loadData
})
</script>

<style lang="less" scoped>
div {
  box-sizing: border-box;
}

.category-cascader {
  background-color: #fff;

  .nav {
    padding-bottom: 10px;
    display: flex;
    align-items: center;
    font-size: 12px;
  }

  .search {
    margin: 20px 0;

    :deep(.el-input__wrapper) {
      border-radius: 25px;
    }
  }

  .cascader-box {
    width: 930px;

    .select-main {
      width: 100%;
      height: 380px;
      background-color: #dae2ed;
      padding: 10px;
      display: flex;
      flex-direction: column;

      :deep(.el-cascader-panel) {
        height: 100%;
      }

      :deep(.el-cascader-menu) {
        background-color: #fff;

        &:nth-of-type(n + 2) {
          margin-left: 15px;
        }
      }

      :deep(.el-cascader-menu__wrap.el-scrollbar__wrap) {
        height: 100%;
      }
    }

    .select-box {
      width: 100%;
      height: 40px;
      background: #f5f5f5;
      border: 0 solid #dedede;
      padding-left: 30px;
      display: flex;
      align-items: center;
      font-size: 12px;
      color: #333;
    }
  }

  .footer-btn {
    width: 100%;
    display: flex;
    justify-content: center;
    margin-top: 40px;
    margin-bottom: 30px;
    text-align: center;
  }
}
</style>
