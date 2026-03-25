<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2023-12-29 23:06:04
 * @LastEditTime: 2024-01-09 09:30:26
 * @LastEditors: Please set LastEditors
 * @Reference: 
-->
<template>
  <div
    style="width: 240px"
    class="'h-[100%] overflow-hidden flex-col bg-[var(--left-menu-bg-color)]'"
    v-if="show"
  >
    <el-menu
      :default-active="activeMenu"
      class="el-menu-demo"
      background-color="#050505"
      text-color="#fff"
      active-text-color="#ffd04b"
      @select="handleSelect"
    >
      <el-menu-item :index="item.url" v-for="(item, index) in menuList" :key="index">
        <el-icon><component :is="item.icon" /></el-icon>
        {{ item.title }}</el-menu-item
      >
    </el-menu>
  </div>
</template>

<script lang="ts" setup>
import { markRaw } from 'vue'
import {
  UserFilled,
  HomeFilled,
  Menu,
  Comment,
  Share,
  List,
  Shop,
  Management
} from '@element-plus/icons-vue'
const { push, currentRoute } = useRouter()
const { meta, path } = unref(currentRoute)
const show = ref<boolean>(true)

const activeMenu = computed(() => {
  // if set path, the sidebar will highlight the path you set

  if (meta.activeMenu) {
    return meta.activeMenu as string
  }
  return path
})

// data
const menuList = markRaw([
  {
    title: 'A&V认证',
    url: '/b2b/index',
    icon: HomeFilled
  },
  {
    title: '管理公司信息',
    url: '/b2b/companyManage',
    icon: UserFilled
  },
  {
    title: '产品管理',
    url: '/b2b/productManage',
    icon: Management
  },
  {
    title: '产品分组与排序',
    url: '/b2b/productGroupSort',
    icon: Menu
  },
  {
    title: 'RFQ市场',
    url: '/b2b/RFQMarket',
    icon: Shop
  },
  {
    title: '询盘',
    url: '/b2b/inquiry',
    icon: Comment
  },
  {
    title: '交易订单',
    url: '/b2b/order',
    icon: List
  },
  {
    title: 'P4P外贸直通车',
    url: '/b2b/campaign',
    icon: Share
  }
])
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
