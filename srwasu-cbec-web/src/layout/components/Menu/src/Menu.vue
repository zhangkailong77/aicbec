<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2023-12-29 23:06:04
 * @LastEditTime: 2024-01-05 15:31:57
 * @LastEditors: Please set LastEditors
 * @Reference: 
-->
<template>
  <div>
    <el-menu
      :default-active="activeMenu"
      class="el-menu-demo"
      mode="horizontal"
      background-color="#050505"
      text-color="#fff"
      active-text-color="#ffd04b"
      @select="handleSelect"
    >
      <el-menu-item index="/index">首页</el-menu-item>
      <el-menu-item index="/system/tenant/list">实训</el-menu-item>
      <el-menu-item index="/user">课程</el-menu-item>
      <el-menu-item index="4">考试</el-menu-item>
      <el-menu-item index="5">技能认证</el-menu-item>
      <el-menu-item index="6">关于我们</el-menu-item>
    </el-menu>
  </div>
</template>

<script lang="ts" setup>
import { ref } from 'vue'

const { push, currentRoute } = useRouter()
const activeMenu = computed(() => {
  const { meta, path } = unref(currentRoute)
  // if set path, the sidebar will highlight the path you set
  if (meta.activeMenu) {
    return meta.activeMenu as string
  }
  return path
})

const activeIndex = ref('/index')
const handleSelect = (key: string, keyPath: string[]) => {
  // console.log(key, keyPath, item, routeResult)
  push({
    path: key
    // query: {
    //   modelId: row.id
    // }
  })
}
</script>

<style scoped lang="less">
.wrap {
  background: #fff;
}
:deep(.el-menu--horizontal) {
  height: 55px;
}
:deep(.el-menu--horizontal.el-menu) {
  border-bottom: none;
}
</style>
