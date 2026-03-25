<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: lijiangdong
 * @LastEditTime: 2024-02-06 15:41:15
 * @FilePath: \srwasu-cbec-web\src\views\B2B\campaign\createCampaign\components\selectProductDrawer.vue
 * @Descripttion: 
-->
<template>
  <el-drawer v-model="visiableDrawer" :close-on-click-modal="false" size="900">
    <div class="content-view">
      <div class="header">选择推广产品</div>
      <div class="tabs">
        <el-tabs v-model="activeName" class="demo-tabs">
          <el-tab-pane label="全部产品" name="0">
            <drawer-table @change="getProduct" :list="productList" />
          </el-tab-pane>
          <el-tab-pane label="新发产品" name="1" disabled />
          <el-tab-pane label="优质转化品" name="2" disabled />
          <el-tab-pane label="橱窗产品" name="3" disabled />
          <el-tab-pane label="优先推广品" name="4" disabled />
        </el-tabs>
      </div>
      <div class="footer">
        <el-button type="primary" size="large" round @click="confirm"> 确定 </el-button>
        <el-button type="default" size="large" round @click="close"> 取消 </el-button>
      </div>
    </div>
  </el-drawer>
</template>

<script lang="ts" setup>
import drawerTable from './drawerTable.vue'
const emits = defineEmits(['update:drawer', 'select'])
const props = defineProps({
  drawer: {
    type: Boolean,
    default: false
  },
  list: {
    type: Array,
    default: () => []
  }
})

watch(() => props.list, (val) => {
  productList.value = val
})

const activeName = ref<string>('0')
const visiableDrawer = computed({
  set: (val) => {
    emits('update:drawer', val)
  },
  get: () => props.drawer
})

const close = () => {
  visiableDrawer.value = false
}

const productList = ref<any[]>([])
const getProduct = (val: any) => {
  console.log(val)
  productList.value = val
}

const confirm = () => {
  emits('select', productList.value)
  visiableDrawer.value = false
}


</script>

<style lang="less">
div {
  box-sizing: border-box;
}

.el-drawer {
  background: #f2f2f2;
}

.content-view {
  width: 100%;
  background: #f2f2f2;

  .header {
    font-size: 24px;
    font-weight: 700;
    margin-bottom: 10px;
  }

  .footer {
    padding-top: 30px;
  }
}
</style>
