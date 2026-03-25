<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-04-17 15:01:59
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-22 15:44:37
 * @FilePath: imgPrivew.vue
 * @Descripttion: 
-->
<template>
  <div class="img-box">
    <el-image
    v-for="(item, index) in listCom(false)" :key="index"
      style="width: 34px; height: 34px"
      :zoom-rate="1.2"
      :z-index="999999999"
      :initial-index="index"
      :preview-teleported="true"
    
      :src="item"
      fit="cover"
    />
    <!-- <div class="img-plus" v-if="listSizeCom() > 0">
      <el-icon size="14px">
        <Plus />
      </el-icon>
      <span>{{listSizeCom()}}</span>
    </div> -->
  </div>
</template>

<script setup lang="ts">
import {Plus} from '@element-plus/icons-vue'
const props = defineProps({
  url: {
    type: String,
    default: ''
  },
  max: {
    type: Number,
    default: 1
  }
})
const listCom = computed(() => {
  return (limit) => {
    if (props.url) {
      return props.url.split(',').filter((itc,index) =>( index < props.max || limit))
    } else {
      return []
    }
  }
})
const listSizeCom =  computed(() => {
  return () => {
  let urllist = props.url.split(',')
  return urllist.length - props.max
  }
})
</script>

<style lang="scss" scoped>
.img-box {
  z-index: 99999;
  display: flex;
  gap: 10px;

  .img-plus{
    display: flex;
    width: 34px;
    height: 34px;
    font-size: 14px;
    color: #ccc;
    cursor: pointer;
    border-radius: 4px;
    align-items: center;
    justify-content: center;
  }
}
</style>
