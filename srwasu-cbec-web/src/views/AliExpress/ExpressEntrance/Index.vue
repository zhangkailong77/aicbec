<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-09 09:50:29
 * @LastEditTime: 2024-01-10 11:05:33
 * @LastEditors: Please set LastEditors
 * @Reference: 
-->
<template>
  <div>{{ name }}</div>
</template>

<script lang="ts" setup>
import { ref, reactive, onMounted } from 'vue'

defineOptions({ name: 'PublishProducts' })

const name = ref<string>('发布产品')
</script>

<style scoped lang="less">
.wrap {
  background: #fff;
}
</style>
