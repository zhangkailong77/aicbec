<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2023-12-29 23:06:04
 * @LastEditTime: 2024-03-01 14:08:29
 * @LastEditors: maxing m1785110838@163.com
 * @Reference: 
-->
<template>
  <div style="width: 240px" class="'h-[100%] overflow-hidden flex-col bg-[var(--left-menu-bg-color)]'" v-if="show">
    <el-menu :default-active="activeMenu" class="el-menu-demo" background-color="#001529" text-color="#fff" active-text-color="#ffd04b" @select="handleSelect">
      <el-menu-item :index="item.url" v-for="(item, index) in menuList" :key="index">
        <el-icon>
          <component :is="item.icon" />
        </el-icon>
        {{ item.title }}</el-menu-item>
    </el-menu>
  </div>
</template>

<script lang="ts" setup>
const { push, currentRoute } = useRouter()
const { meta, path } = unref(currentRoute)
const show = ref<boolean>(true)

import { useUserStoreWithOut } from '@/store/modules/user'
import { contestantMenuList, judgesMenuList, manageMenuList } from './roleMenu'


const activeMenu = computed(() => {
  // if set path, the sidebar will highlight the path you set

  if (meta.activeMenu) {
    return meta.activeMenu as string
  }
  return path
})

const userStore = useUserStoreWithOut()
const roles = userStore.getRoles

const menuList = ref<any[]>([])

for (let i = 0; i < roles.length; i++) {
  if (roles[i] === 'duiyuan') {
    menuList.value = contestantMenuList
    break
  }

  if (roles[i] === 'pingwei') {
    menuList.value = judgesMenuList
    break
  }

  if (roles[i] === 'super_admin') {
    menuList.value = manageMenuList
    break
  }
}

const handleSelect = (key: string) => {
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