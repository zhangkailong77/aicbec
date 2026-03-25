<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-09 09:50:29
 * @LastEditTime: 2024-01-09 09:50:48
 * @LastEditors: 
 * @Reference: 
-->
<template>
  <div>{{ name }}</div>
</template>

<script lang="ts" setup>
import { ref, reactive, onMounted } from 'vue'

const name = ref<string>('我的速卖通')
</script>

<style scoped lang="less">
.wrap {
  background: #fff;
}
</style>
