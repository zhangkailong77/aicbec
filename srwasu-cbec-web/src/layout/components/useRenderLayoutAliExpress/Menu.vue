<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2023-12-29 23:06:04
 * @LastEditTime: 2024-01-12 10:03:14
 * @LastEditors: Please set LastEditors
 * @Reference: 
-->
<template>
  <div style="width: 216px" :class="'h-[100%] overflow-hidden flex-col w-bg-color'">
    <MenuList :menuItems="menuLists"/>
    <!-- <el-menu
      :default-active="activeMenu"
      class="el-menu-demo"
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
    </el-menu> -->
  </div>
</template>

<script lang="ts" setup>
import { watchEffect, computed } from 'vue'
import MenuList from './MenuList.vue'

defineOptions({
  name: 'SideMenu'
})


const props = defineProps({
  menuData: {
    type: Array,
    default: () => []
  }
})

const menuLists = computed(() => props.menuData)

const { push, currentRoute } = useRouter()
// const activeMenu = computed(() => {
//   const { meta, path } = unref(currentRoute)
//   // if set path, the sidebar will highlight the path you set
//   if (meta.activeMenu) {
//     return meta.activeMenu as string
//   }
//   return path
// })

// console.log('activeMenu', activeMenu.value)

// const activeIndex = ref('/index')
// const handleSelect = (key: string, keyPath: string[]) => {
//   // push({
//   //   path: key
//   //   // query: {
//   //   //   modelId: row.id
//   //   // }
//   // })
// }

watchEffect(() => {
  // console.log('side menu changes', props.menuData)
  // if (props.menuData?.length > 0) {
  //   const firstC: any = props.menuData[0]
  //   if (firstC?.route && !firstC?.children) {
  //     push({
  //       path: firstC.route
  //     })
  //   }
  //   if (!firstC?.route && firstC?.children?.length > 0) {
  //     push({
  //       path: firstC?.children[0]?.route ?? ''
  //     })
  //   }
  // }
})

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
.w-bg-color {
  background: #fff;
}
</style>
