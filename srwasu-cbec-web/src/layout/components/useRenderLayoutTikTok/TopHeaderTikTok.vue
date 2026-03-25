<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-08 17:50:04
 * @LastEditTime: 2024-03-03 10:57:53
 * @LastEditors: maxing m1785110838@163.com
 * @Reference: 
-->
<template>
  <div class="top-header-cls">
    <div class="top-header-menu-cls">
      <div class="top-header-logo">
        <img src="@/assets/imgs/tiktok/logo.png" />
      </div>
      <el-menu
:default-active="activeMenu" :ellipsis="false" class="el-menu-demo" mode="horizontal"
        background-color="#fff" text-color="#2d2d2d" active-text-color="#ff5a59" @select="handleSelect">
        <el-menu-item v-for="me in menusData" :key="me.id" :index="me.route">
          {{ me.title }}
        </el-menu-item>
      </el-menu>
    </div>
    <div class="ctl-btn">
      <el-button type="danger" @click="backHome">完成</el-button>
      <UserInfo />
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ref } from 'vue'
import { UserInfo } from '@/layout/components/UserInfo'
import { menus as menusData } from '@/router/modules/tiktok'
import bus from 'vue3-eventbus'

defineOptions({ name: 'TopHeader' })

const emits = defineEmits(['change'])

const { push, replace, currentRoute } = useRouter()
console.log('currentRoute', currentRoute.value)
// const activeMenu = computed(() => {
//   const { meta, path } = unref(currentRoute)
//   // if set path, the sidebar will highlight the path you set
//   if (meta.activeMenu) {
//     return meta.activeMenu as string
//   }
//   return path
// })

const backHome = () => {
 
  const url = localStorage.getItem('gourl')
  if(url){
    localStorage.removeItem('gourl')
    replace({name:url})
  }else{
    replace('/index')
  }
}

const activeMenu = ref('')

// console.log('activeMenu', activeMenu.value)

// const initSideMenu = () => {
//   const cuPath = currentRoute.value.fullPath
//   const startText = cuPath.split('/')[1]
//   const currentItem: any = menusData.find((it) => it.route == startText)
//   activeMenu.value = currentItem?.route
//   emits('change', currentItem?.children)
// }
const initSideMenu = () => {
  const currentItem: any = menusData.find((it) => it.route == currentRoute.value.meta.activeRoute)
  activeMenu.value = currentRoute.value.meta.activeRoute as string
  emits('change', currentItem?.children)
}
initSideMenu()

// const handleSelect = (key: string) => {
//   const currentItem: any = menusData.find((it) => it.route == key)
//   activeMenu.value = currentItem?.route
//   if (currentItem?.children?.length > 0) {
//     const childItem = currentItem?.children[0]
//     if (childItem?.route && (!childItem?.children || childItem?.children?.length == 0)) {
//       push({
//         path: childItem.route
//       })
//     }
//     if (childItem?.children?.length > 0) {
//       push({
//         path: childItem?.children[0]?.route ?? ''
//       })
//     }
//   }
//   emits('change', currentItem?.children)
// }
const handleSelect = (key: string) => {
  const currentItem: any = menusData.find((it) => it.route == key)
  activeMenu.value = currentItem?.route
  if (currentItem?.children?.length > 0) {
    const childItem = currentItem?.children[0]
    if (childItem?.redirect) {
      push({
        path: childItem.redirect
      })
    }
    if (childItem?.children?.length > 0) {
      push({
        path: childItem?.children[0]?.meta.route ?? ''
      })
    }
  } else {
    push({
      path: '/404'
    })
    return
  }
  emits('change', currentItem?.children)
}

bus.on('sideMenuChange', e => {
  // if(e?.metaMenu?.activeRoute) {
  //   handleSelect(e?.metaMenu?.activeRoute)
  // }
  if (e?.metaMenu?.activeRoute && e?.metaMenu?.route) {
    activeMenu.value = e?.metaMenu?.activeRoute
    const currentItem: any = menusData.find((it) => it.route == activeMenu.value)
    emits('change', currentItem?.children)
    push({
      path: e?.metaMenu?.route ?? ''
    })
  }
})
</script>

<style scoped lang="less">
.top-header-cls {
  background: #121212;
  color: #000;
  width: 100%;
  height: 62px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 20px;

  .top-header-menu-cls {
    display: flex;
  }
}

.top-header-logo {
  color: #000;
  display: flex;
  align-items: center;
  font-size: 18px;
  font-weight: bold;
  margin-right: 100px;

  >img {
    // width: 128px;
    // height: 50px;
    height: 38px;
    margin-right: 10px;
  }
}

:deep(.el-menu--horizontal.el-menu) {
  font-weight: 700;
}

:deep(.el-menu--horizontal) {
  height: 50px;
}

:deep(.el-menu--horizontal.el-menu) {
  border-bottom: none;
}

:deep(.el-menu--horizontal .el-menu-item:not(.is-disabled):hover) {
  background: rgba(0, 0, 0, 0);
  color: #000;
}

:deep(.el-menu--horizontal .el-menu-item:not(.is-disabled):focus) {
  background: rgba(0, 0, 0, 0);
}

:deep(.el-menu--horizontal > .el-menu-item.is-active) {
  font-weight: bold;
}

:deep(.items-center > span:nth-child(2)) {
  // color: #000 !important;
}

:deep(.el-menu--horizontal > .el-menu-item) {
  padding: 0;
  margin: 0 var(--el-menu-base-level-padding);
  border-bottom-width: 3px;
}

.ctl-btn {
  display: flex;
  align-items: center;

  >button {
    margin-right: 40px;
    background: #ff6000;
  }
}

.el-menu-demo,
.el-menu-item {
  background: #121212;
  color: #8e8e8e;
}

.el-menu-item.is-active {
  color: #ffffff !important;
  border-bottom: 0px;
}

.el-menu-item:hover {
  color: #ffffff !important;
}
</style>
