<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-02-26 16:47:42
 * @FilePath: Index.vue
 * @Descripttion: 
-->

<template>
  <keep-alive include="companyManageEditer,updateModel">
    <transition name="fade" mode="out-in">
      <component :is="viewComponent" @submit="submit" :list="checkboxList" v-model:view="view" v-model:value="selectValue" />
    </transition>
  </keep-alive>
</template>

<script lang="ts" setup>
import { ref } from 'vue'
import companyManageEditer from './components/companyManageEditer.vue'
import updateModel from './components/updateModel.vue'
// import {update} from '@/api/B2B/company/baseinfo'
const view = ref<string>('companyManageEditer')
const checkboxList = [
  {
  id:'1',
  text:'Manufacturer'
  },
  {
  id:'2',
  text:'Trading Company'
  },
  {
  id:'3',
  text:'Agent'
  },
  {
  id:'4',
  text:'Distributor/Wholesaler'
  },
  {
  id:'5',
  text:'Government ministry/Bureau/Commission'
  },
  {
  id:'6',
  text:'Association'
  },
  {
  id:'7',
  text:'Business Service (Transportation, finance, travel, Ads, etc)'
  },
  {
  id:'8',
  text:'Other'
  }
]
 let arrs = isJson(localStorage.getItem('B2BcompanyManageEditer'))
let idArr = arrs?.map(itc => itc.id)|| []
const selectValue = ref(idArr)

const viewComponent = computed({
  set: (val) => val,
  get: () => (view.value == 'companyManageEditer' ? companyManageEditer : updateModel)
})

// function
const submit = (data) => {
  console.log(selectValue,'data---submit')
  // const res = await update(formData.value)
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
</script>

<style scoped lang="less"></style>
