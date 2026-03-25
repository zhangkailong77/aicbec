<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-10 09:55:00
 * @LastEditTime: 2024-03-28 10:33:27
 * @LastEditors: maxing m1785110838@163.com
 * @Reference: 
-->
<template>
  <el-menu 
  v-if="defaultOpens?.length > 0" :key="activeMenu" :collapse="false" :default-openeds="defaultOpens"
    :default-active="activeMenu">
    <!-- @select="handleSelect" -->
    <template v-for="menuItem in menuItems">
      <template v-if="menuItem.children && menuItem.children.length > 0 && !menuItem.meta?.hideChild">
        <el-sub-menu v-if="!menuItem.meta?.hideMenu" :index="`${menuItem.name}`" :key="menuItem.name">
          <template #title>
            <span>{{ menuItem.meta.title }}</span>
          </template>
          <MenuList :menuItems="menuItem.children" />
        </el-sub-menu>
      </template>
      <template v-else>
        <el-menu-item 
        v-if="!menuItem.meta.hideMenu" :index="menuItem.meta.route" :key="menuItem.name"
          @click="handleNav(menuItem)">
          <span>{{ menuItem.meta.title }}</span>
        </el-menu-item>
      </template>
    </template>
  </el-menu>
</template>

<script lang="ts" setup>
import { PropType, computed } from 'vue'
import bus from 'vue3-eventbus'

defineOptions({ name: 'MenuList' })

const emits = defineEmits(['nanvToTarget'])

const props = defineProps({
  menuItems: {
    type: Array as PropType<any[]>,
    default: () => []
  }
})
const defaultOpens = computed(() => {
  return props.menuItems?.map((it) => `${it.name}`) ?? []
})
const { push, currentRoute } = useRouter()
const activeMenu = computed(() => {
  const { meta, path } = unref(currentRoute)
  // if set path, the sidebar will highlight the path you set
  if (meta.activeMenu) {
    return meta.activeMenu as string
  }
  return path
})

// const handleSelect = (key: string, indexPath, item, routeResult) => {
//   console.log(key, indexPath, item, routeResult)
//   push({
//     path: key
//     // query: {
//     //   modelId: row.id
//     // }
//   })
// }

const handleNav = (menuItem: any) => {
  console.log(menuItem,'menuItem')
  if (menuItem?.meta?.target) {
    // emits('nanvToTarget', menuItem?.meta)
    bus.emit('sideMenuChange', { metaMenu: menuItem?.meta })
  } else {
    console.log(menuItem?.meta?.route)
    push({
      path: menuItem?.meta?.route
      // query: {
      //   modelId: row.id
      // }
    })
  }
}
</script>

<style lang="less" scoped>
:deep(.el-menu-item.is-active) {
  color: #000;
  border-left: 3px solid #ff5a59;
  background-color: #f0f1f5;
}

:deep(.el-menu-item:hover) {
  background-color: #f0f1f5;
}

:deep(.el-sub-menu__title:hover) {
  background-color: rgba(255, 255, 255, 0);
}

:deep(.el-sub-menu .el-menu-item) {
  padding-left: 40px !important;
  height: 34px;
  line-height: 34px;
  min-width: 158px;
}

:deep(.el-menu) {
  font-weight: 700;
}

.layout-border__right > ul {
  /* 样式规则 */
  margin-bottom: 20px;
}
</style>
