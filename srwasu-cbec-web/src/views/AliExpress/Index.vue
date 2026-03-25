<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-09 09:50:29
 * @LastEditTime: 2024-03-01 14:29:44
 * @LastEditors: zuoben 1214237256@qq.com
 * @Reference: 
-->
<template>
  <div>{{ name }}</div>
</template>

<script lang="ts" setup>
import { ref } from 'vue'

const name = ref<string>('我的速卖通')
</script>

<style scoped lang="less">
.wrap {
  background: #fff;
}
</style>
