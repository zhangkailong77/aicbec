<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-02-04 15:49:26
 * @FilePath: listCardHeader.vue
 * @Descripttion: 
-->
<template>
  <div class="list-header">
    <div class="menu-list" v-if="menuList.length">
      <el-breadcrumb :separator-icon="ArrowRight">
        <el-breadcrumb-item :to="item.path" @click="handlerData(item)" :key="index" v-for="(item, index) in menuList">
          {{ item.title}}
        </el-breadcrumb-item>
         <el-breadcrumb-item><span style="padding: 0 20px">"{{ search }}"</span></el-breadcrumb-item>
      </el-breadcrumb>
      <el-button :icon="Plus" size="small" @click="handlerAdd(0)" v-if="btnForm.dingzhi === 0">加入我的定制搜索</el-button>
      <el-button :icon="Plus" size="small" @click="handlerAdd(1)" :disabled="btnForm.dingyue > 0">添加到商机订阅</el-button>
    </div>

    <div class="search-all" v-else>
      <span class="tip">若系统向您推荐的RFQ不准确, </span>
      <el-button type="text" color="#1686cc" @click="handlerNavTo">请前往商机订阅设置</el-button>
    </div>
  </div>
  <slot></slot>
</template>

<script lang="ts" setup>

import { ArrowRight,Plus } from '@element-plus/icons-vue'
defineExpose({
  searchMenu,
  updateBtnForm
})
const emits = defineEmits(['add','clear'])
const search = ref<string | number>()
const router = useRouter()
const menuList = ref<{ title: string; path: string }[]>([])
const btnForm = reactive({
  dingzhi:0,
  dingyue:0
})
const handlerNavTo = () => {
  router.push('/b2b/subscribe')
}

function searchMenu(val, type = 'search') {
  btnForm.dingzhi = 0
  btnForm.dingyue = 0

  if (type == 'search') {
    search.value = val

    menuList.value = [{ title: '采购直达', path: '/b2b/RFQMarket' },{ title: '所有RFQ', path: '/b2b/RFQMarket' }]
  } else {
    search.value = val
    menuList.value = []
  }

}
const handlerAdd = (type) => {
    emits('add',type)
}
const handlerData =(item)=>{
  if(item.path == '/b2b/RFQMarket'){
    emits('clear',true)
  }
}
function updateBtnForm(type){
  if(type == 0){
  btnForm.dingzhi = 1

  }else
  if(type == 1){
  btnForm.dingyue = 1

  }

}
</script>

<style lang="less" scoped>
.list-header {
  width: 100%;
  height: 40px;
  line-height: 40px;
  box-sizing: border-box;
  padding-left: 20px;
  .menu-list{
    display: flex;
    align-items: center;
  }
  .search-all {
    width: 100%;
    display: flex;
    align-items: center;
    font-size: 14px;
    font-weight: 400;

    .tip {
      padding-right: 19px;
      color: #999;
    }
  }
}</style>
