<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-01-27 09:27:51
 * @FilePath: dropdownMenu.vue
 * @Descripttion: 
-->
<template>
  <el-dropdown :trigger="trigger">
    <el-button v-if="isButton">
      {{ text }} <el-icon class="el-icon--right"><ArrowDown /></el-icon
    ></el-button>
    <span v-else style="outline: none">
      {{ text }} <el-icon class="el-icon--right"><ArrowDown /></el-icon
    ></span>

    <template #dropdown>
      <el-dropdown-menu>
        <el-dropdown-item v-for="(item, index) in list" :key="index">{{
          item.label
        }}</el-dropdown-item>
      </el-dropdown-menu>
    </template>
  </el-dropdown>
</template>

<script lang="ts" setup>
import { ArrowDown } from '@element-plus/icons-vue'
const props = defineProps({
  isButton: {
    type: Boolean,
    default: true
  },
  text: {
    type: String,
    default: ''
  },
  list: {
    type: Array,
    default: () => []
  },
  trigger: {
    type: String,
    default: 'click'
  }
})
</script>

<style lang="less"></style>
