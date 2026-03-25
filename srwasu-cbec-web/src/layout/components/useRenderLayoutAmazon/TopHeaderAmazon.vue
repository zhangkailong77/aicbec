<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-08 17:50:04
 * @LastEditTime: 2024-03-21 16:44:16
 * @LastEditors: maxing m1785110838@163.com
 * @Reference: 
-->
<template>
  <div class="top-header-cls">
    <div class="top-header-menu-cls">
      <div class="top-header-logo">
        <img src="@/assets/imgs/amaz/logo.png" />
        <span class="top-line">seller centeal</span>
      </div>
      <div class="top-header-navbox">
        <el-menu
:default-active="activeMenu" :ellipsis="false" class="el-menu-demo" mode="horizontal"
          text-color="#2d2d2d" @select="handleSelect">
          <el-menu-item v-for="(item, index) in headerNavList" :index="item.path" :key="index">
            {{ item.title }}
          </el-menu-item>
        </el-menu>
        <div class="top-header-search">
          <el-input placeholder-class="place" class="input" v-model="searchVal" placeholder="搜索物品名称" />
          <div class="search">
            <img class="searchImg" @click="sousuo" src="@/assets/imgs/amaz/search.png" />
          </div>
        </div>
      </div>
    </div>
    
    <el-button class="top-btn1" @click="handlerBack">保存并返回</el-button>
    <el-button class="top-btn" @click="handlerBack">完成</el-button>
    <!-- <ToolHeader /> -->
    <UserInfo />
  </div>
</template>

<script lang="ts" setup>
import { useAppStore } from '@/store/modules/app'
// import { Menu } from '@/layout/components/Menu'
// import ToolHeader from './ToolHeader.vue'
import { UserInfo } from '@/layout/components/UserInfo'
import { goodsPage,getAllScore } from '@/api/amazon/index.ts'
import { ElNotification } from 'element-plus'

defineOptions({ name: 'TopHeader' })

const input = "";
const router = useRouter()
const searchVal = ref()
const currentPage = ref(1)
const pageSize = ref(10)
const appStore = useAppStore()
// logo
const logo = computed(() => appStore.logo)
// title
const title = computed(() => appStore.getTitle)

const { push, currentRoute,replace } = useRouter()
const activeMenu = computed(() => {
  const { meta, path } = unref(currentRoute)
  // if set path, the sidebar will highlight the path you set
  if (meta.activeMenu) {
    return meta.activeMenu as string
  }
  return path
})

console.log('activeMenu', activeMenu.value)

const activeIndex = ref('/index')

const headerNavList = [{
  title: '首页',
  path: '/amazon/index',
}, {
  title: '库存',
  path: '/amazon/inventory',
}, {
  title: '广告',
  path: '/amazon/advertisement',
}, {
  title: '数据报告',
  path: '/amazon/datareport',
}, {
  title: '付款',
  path: '/amazon/payment',
}, {
  title: '税务文件',
  path: '/amazon/file',
}]


// async function init(val) {
//   try {
//     const result = await goodsPage({
//       pageNo: currentPage.value,
//       pageSize: pageSize.value,
//       // agreement: 0
//       title: val || ''
//     })
//     tableData.value = result.list
//     total.value = result.total
//   } catch (error) {
//     console.error('Error fetching data:', error)
//   }
// }
const handlerBack =async()=> {
  const url = localStorage.getItem('gourl')
  if(url){
  //  await getAllScore()
    localStorage.removeItem('gourl')
    replace({name:url})
  }else{
    replace('/index')
  }
}
//搜索物品名称
const sousuo = async () => {
  console.log(searchVal.value)
  const result = await goodsPage({
    pageNo: currentPage.value,
    pageSize: pageSize.value,
    // agreement: 0
    title: searchVal.value
  })
  if (result.list == '') {
    ElNotification.warning({ title: '未搜到该商品信息' })
    return
  } else {
    let agreement = result.list[0].agreement
    if (agreement == 0) {
      router.push({
        path: '/amazon/inventory/inventoryManagement',
        query: { title: searchVal.value }
      })
    } else {
      router.push({
        path: '/amazon/inventory/inventoryFba',
        query: { title: searchVal.value }
      })
    }
  }
}


const handleSelect = (key: string, keyPath: string[]) => {
  push({
    path: key
  })
}
</script>

<style scoped lang="less">
.top-header-cls {
  background: #002f36;
  color: #000;
  width: 100%;
  height: 90px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 20px;
  position: relative;

.top-btn{
  position: absolute;
  top: 50%;
  transform: translateY(-50%);
  right: 170px;
  background-color: rgb(255, 96, 0);
  color: #fff;
}
.top-btn1{
  position: absolute;
  top: 50%;
  transform: translateY(-50%);
  right: 250px;
  background-color: rgb(255, 96, 0);
  color: #fff;
}
  .top-header-menu-cls {
    display: flex;
    flex-direction: column;
  }
}

.top-header-logo {
  color: #000;
  display: flex;
  flex-direction: row;
  align-items: center;
  font-size: 18px;
  font-weight: bold;
  margin-right: 100px;
  margin-top: 10px;

  >img {
    width: 40px;
    height: 20px;
    margin-right: 10px;
  }

  .top-line {
    margin: 0px 0px;
    color: #fff;
    font-size: 15px;
  }

  .top-header-title {
    font-size: 24px;
  }
}

.top-header-navbox {
  display: flex;
  align-items: center;
}

:deep(.el-menu--horizontal.el-menu) {
  background: #002f36;
  font-weight: 700;
}

.top-header-search {
  overflow: hidden;
  width: 280px;
  height: 30px;
  background: #006170;
  display: flex;
}

.top-header-search ::v-deep .input {
  width: 200px;
  line-height: 25px;

  border: none;
  border-color: transparent;
  border-radius: 0;
}

.top-header-search .input ::v-deep .el-input__wrapper {
  padding: 0;
}

.top-header-search .input ::v-deep .el-input__wrapper .el-input__inner {
  padding: 0 10px;
  color: #fff;
  background: #006170 !important;
}

.top-header-search .input ::v-deep .el-input__wrapper .place {
  color: #fff !important;
}

.top-header-search .place {
  color: #fff;
}

.top-header-search .search {
  font-size: 15px;
  background: #008296;
  flex: 1;
  display: flex;
  flex-direction: row;
  align-items: center;
  justify-content: center;
}

.top-header-search .search .searchImg {
  width: 25px;
  height: 25px;

}

:deep(.el-menu--horizontal) {
  height: 40px;
}

:deep(.el-menu--horizontal.el-menu) {
  border-bottom: none;
  margin-top: 5px;
}

:deep(.el-menu--horizontal .el-menu-item:not(.is-disabled)) {
  background: rgba(0, 0, 0, 0);
  color: #fff;
  font-weight: 300;
}

:deep(.el-menu--horizontal .el-menu-item:not(.is-disabled):hover) {
  background: rgba(0, 0, 0, 0);
  color: #fff;
}

:deep(.el-menu--horizontal .el-menu-item:not(.is-disabled):focus) {
  background: rgba(0, 0, 0, 0);
}

:deep(.el-menu--horizontal > .el-menu-item.is-active) {
  color: #fff !important;
  font-weight: bold;
  border-bottom: 2px solid #fff;
}

:deep(.items-center > span:nth-child(2)) {
  color: #000 !important;
}

:deep(.el-menu--horizontal > .el-menu-item) {
  padding: 0;
  margin: 0 var(--el-menu-base-level-padding);
  border-bottom-width: 3px;
}
</style>
