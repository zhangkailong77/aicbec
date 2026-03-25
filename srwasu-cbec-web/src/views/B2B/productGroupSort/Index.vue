<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-02-20 18:35:07
 * @FilePath: Index.vue
 * @Descripttion: 
-->

<template>
  <div class="product-group-sort">
    <header class="header-title">分组管理与排序</header>
    <section class="tips"
      >分组:3, 已分组产品:0, 未分组产品: 2
      您的改动将在24小时内更新到您的网站上。（不包含已下架产品）</section
    >
    <main class="sort-box-tab">
      <el-tabs type="border-card" class="demo-tabs" v-model="active" @tab-click="handlerTab">
        <el-tab-pane name="1" label="分组管理与排序">
          <group-manage-sort @handler-product="goProduct"  ref="groupRef"/>
        </el-tab-pane>
        <el-tab-pane name="2" label="产品管理与排序">
          <product-manage-sort ref="productRef" />
        </el-tab-pane>
      </el-tabs>
    </main>
  </div>
</template>

<script lang="ts" setup>
import groupManageSort from './components/groupManageSort.vue'
import productManageSort from './components/productManageSort.vue'

const active = ref<string>('1')
const productRef= ref()
const groupRef= ref()

const goProduct = (id) => {
  console.log(id,'且胡1')
  active.value = '2'
  nextTick(()=>{
    productRef.value.initData(id)
  })
}
const handlerTab = (val) => {
  if(val.props.name == '2'){
    productRef.value.initData()

  }
  if(val.props.name == '1'){
    groupRef.value.initData()

  }
}
</script>

<style scoped lang="less">
.product-group-sort {
  width: 100%;
  height: 100%;
  box-sizing: border-box;
  padding: 18px 28px;
  background-color: #fff;
  > header,
  > section,
  > main {
    width: 100%;
    height: 100%;
    box-sizing: border-box;
  }
  .header-title {
    color: #002858;
    font-size: 20px;
    height: 27px;
    box-sizing: border-box;
    margin: 0 0 27px;
  }
  .tips {
    padding: 10px;
    background-color: #f6f9fd;
    border-color: #c4d3e5;
    font-size: 12px;
    color: #333;
  }
  .sort-box-tab {
    padding-top: 15px;
  }
}
</style>
