<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-02-29 12:08:36
 * @FilePath: Index.vue
 * @Descripttion: 
-->

<template>
  <div :class="`form-box ${view == 'forms' ? '' : 'form-editer-box'}`">
    <forms  v-model:view="view" v-if="view == 'forms'"/>
    <formEditer v-model:view="view"  v-else/>
  </div>
</template>

<script lang="ts" setup>
import forms from './components/forms.vue'
import formEditer from './components/formEditer.vue'
const view = ref<string>('forms')

</script>

<style scoped lang="less">
.form-box {
  width: 100%;
  background-color: #f4f4f4;
  box-sizing: border-box;
  padding: 60px 198px 30px 198px;
}
.form-editer-box {
  background-color: #fff;
}
</style>
