<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2023-12-29 23:06:04
 * @LastEditTime: 2024-03-28 10:57:41
 * @LastEditors: maxing m1785110838@163.com
 * @Reference: 
-->
<template>
  <div style="width: 270px;overflow: auto;" :class="'h-[100%] overflow-hidden flex-col w-bg-color'" >
    <MenuList :menuItems="menuLists"/>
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
