<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-01-27 09:29:02
 * @FilePath: tabHeaderButton.vue
 * @Descripttion: 
-->
<template>
  <div class="btn-header">
    <header class="btn-box">
      <el-button v-for="item in list" :key="item.id" @click="handlerClick(item)">{{
        item.text
      }}</el-button>
    </header>
  </div>
</template>

<script setup lang="ts">
const emits = defineEmits(['select'])
const props = defineProps({
  list: {
    type: Array,
    default: () => []
  }
})
// const btnList: { text: string; id: string }[] = [
//   { text: '添加一及分组', id: '1' },
//   { text: '重命名', id: '2' },
//   { text: '保存', id: '3' },
//   { text: '产品排序设置', id: '4' }
// ]
const handlerClick = (item) => {
  emits('select', item)
}
</script>

<style lang="less">
.btn-header {
  width: 100%;
  .btn-box {
    width: 100%;
    height: 45%;
    padding: 8px 5px;
    :deep(.el-button) {
      margin-left: 10px;
    }
  }
}
</style>
