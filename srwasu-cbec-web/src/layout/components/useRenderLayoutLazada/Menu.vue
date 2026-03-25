<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2023-12-29 23:06:04
 * @LastEditTime: 2024-04-15 17:11:13
 * @LastEditors: liangkai 971484265@qq.com
 * @Reference: 
-->
<template>
  <div style="width: 270px;overflow: auto;" :class="'h-[100%] overflow-hidden flex-col w-bg-color'" >
    <div class="a-l-logo">
      <a href="/" class="log-wrapper">
        <img src="https://img.alicdn.com/imgextra/i4/O1CN0188kHoc1afYHhgTjQ6_!!6000000003357-55-tps-48-40.svg" class="logo-left"/>
        <img src="https://img.alicdn.com/imgextra/i3/O1CN01SKF3LQ1ziAwgdSvAd_!!6000000006747-55-tps-132-52.svg" class="logo-right lazada-logo"/>
      </a>
    </div>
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
.a-l-logo {
    height: 84px;
    display: flex;
    align-items: center
}

.a-l-logo .back-mini {
    position: absolute;
    top: 50px;
    left: 10px;
    cursor: pointer
}

.a-l-logo .log-wrapper {
    height: 100%;
    width: 100%;
    padding-top: 14px;
    display: inline-flex
}

.a-l-logo .log-wrapper img {
    display: inline-block
}

.a-l-logo .log-wrapper .logo-left {
    width: 48px;
    height: 40px;
    margin-left: 13px
}

.a-l-logo .log-wrapper .logo-right {
    width: 132px;
    margin: 0 0 0 10px
}

.a-l-logo .log-wrapper .lazada-logo {
    height: 52px
}

.a-l-logo .log-wrapper .redmart-logo {
    height: 70px
}
</style>
