<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-02-06 14:49:30
 * @FilePath: Index.vue
 * @Descripttion: 
-->

<template>
  <div class="rfq-market">
    <header class="market-header">
      <div class="market-title"> 海量采购商机，高效达成交易 </div>
      <div class="market-search">
        <div class="market-dropdown">
          <el-dropdown
max-height="382px" placement="bottom-start" popper-class="popper-position"
            @command="handlerSelect">
            <el-button size="large">
              <span class="el-dropdown-link">
                <el-icon class="el-icon--left">
                  <img
                    src="data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAABQAAAANCAYAAACpUE5eAAAAy0lEQVQ4T2Osrq6+zsDAwMrIyDj39+/fm5iZmRuAbEOgGMng////XxmBBmYBdTL9+/fvPJC+BcT2TExMEiSbBtQANOM3Izka8ekZAgampaWxgrzw/v37f6tXr/7X0NDA/OzZM7JcLiUl9Z+xpqamBxg7zEAzDwBj+SwwlkOAkSJPTtgCzfkJiuUdQM0sQLwGmFz2/v37Nw9ooCY5BgL1fGcsKyuTYWVlZfz69evnb9++fRURERECGsxGjoFAH/4nK6zom2yonlOonZcB5uhdTPEp9NIAAAAASUVORK5CYII="
                    alt="" />
                </el-icon>
                Categories
                <el-icon class="el-icon--right">
                  <ArrowDown />
                </el-icon>
              </span>
            </el-button>
            <template #dropdown>
              <el-dropdown-menu>
                <div style="display: flex; width: 900px; flex-wrap: wrap; min-height: 382px">
                  <el-dropdown-item :command="item" v-for="item in menuList" :key="item.id" style="width: 29%">{{
                    item.title
                  }}</el-dropdown-item>
                </div>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
        <el-input v-model="searchForm.productName" placeholder="Please input" class="input-with-select">
          <template #append>
            <div class="search-btn-style"><el-button :icon="Search" size="large" @click="handlerSearch" />
              <span style="padding-left: 5px">搜索</span>
            </div>
          </template>
        </el-input>
        <div class="market-dropdown">
          <el-dropdown placement="bottom-end" max-height="382px" @command="handlerMySelect">
            <el-button size="large">
              <span class="el-dropdown-link">
                我定制的搜索({{ mySearchList.length }})
                <el-icon class="el-icon--right">
                  <ArrowDown />
                </el-icon>
              </span>
            </el-button>
            <template #dropdown>
              <el-dropdown-menu>
                <div style="display: flex; width: 540px; flex-direction: column; min-height: 382px">
                  <el-dropdown-item
:command="item"
v-for="(item, index) in mySearchList" :key="index" style="width: 100%;"
                    class="searchitem">
                    <div class="dropdown-box" style="display: flex;width: 100%;" v-hover>

                      <span
                        style="width: calc(100% - 80px);overflow: hidden;text-overflow: ellipsis; white-space: nowrap;">{{
                          item.value }}</span>
                      <span
style="display: none; width: 80px;" class="btn-cll"
                        @click="handlerDel(item, index)">Delete</span>
                    </div>
                  </el-dropdown-item>
                </div>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </div>
    </header>
    <main class="market-main">
      <list-card-header ref="listHeaderRef" @add="handlerAdd" @clear="handlerClear">
        <list-table-card ref="listTableRef" />
      </list-card-header>
    </main>
  </div>
</template>

<script lang="ts" setup>
import { ArrowDown, Search } from '@element-plus/icons-vue'
import listTableCard from './components/listTableCard.vue'
import { ElMessage } from 'element-plus'
import { page } from '@/api/B2B/inquiry/category'
import { create as wordCreate, page as wordPage, del as wordDel } from '@/api/B2B/rfq/wordSubscribe'

import { ref } from 'vue'
import listCardHeader from './components/listCardHeader.vue'
import { useUserStore } from '@/store/modules/user'
const store = useUserStore()
const {currentRoute} = useRouter()
const listHeaderRef = ref()
const listTableRef = ref()
const searchForm = reactive({
  productName: '',
  productCode: ''
})
const data = {
  pageNo: 1,
  pageSize: 30,
  level: 2
}
const mySearchList = ref([])
const menuList = ref<Array<{ title: string; id: number; englishName: string }>>([])
const vHover = {
  mounted: (el, binding, vnode) => {
    el.onmouseover = () => {
      el.children[1].style = 'display:block;'
    }
    el.onmouseleave = () => {
      el.children[1].style = 'display:none;'
    }
  }
}
const handlerMySelect = (val) => {
  searchForm.productName = val.value
}
const handlerSelect = (val) => {
  searchForm.productName = val.englishName
  searchForm.productCode = val.id

}

const handlerSearch = () => {
  listHeaderRef.value.searchMenu(searchForm.productName)
  listTableRef.value.offerList(searchForm)
}

const menuData = async () => {
  const res = await page(data)
  res.list.map(itc => {
    menuList.value.push({ title: itc.title, id: itc.id, englishName: itc.englishName })
  })

}
// 我的定制 列表
const mySearch = async () => {
  const res = await wordPage({
    pageNo: 1,
    pageSize: 30,
    type: 0
  })
  mySearchList.value = res.list
}
// 我的定制删除
const handlerDel = async (record) => {
  await wordDel({ id: record.id })
  ElMessage({
    message: '操作成功',
    type: 'success'
  })
  await mySearch()
}
const handlerClear = (flag) => {
  console.log(flag)
  if (flag) {
    searchForm.productName = ''
    searchForm.productCode = ''
    listHeaderRef.value.searchMenu('', 'clear')
    listTableRef.value.offerList(searchForm)
  }
}
const handlerAdd = async (type) => {
  if (!searchForm.productName) {
    return ElMessage({
      type: 'warning',
      message: '添加内容不能为空'
    })
  }
  if (type == 0) {
    if (mySearchList.value.some(itc => itc.value == searchForm.productName)) {
      return ElMessage({
        type: 'warning',
        message: '该内容已存在'
      })
    }
  }

  const res = await wordCreate({ value: searchForm.productName, type, userId: store.$state.user.id })
  if (type == 0) {
    mySearchList.value.push({ id: res, value: searchForm.productName, type, userId: store.$state.user.id })
  }
  await listHeaderRef.value.updateBtnForm(type)
  ElMessage({
    message: '操作成功',
    type: 'success'
  })
}
function initData() {
  menuData()
  mySearch()

}
onMounted(()=>{
  if(currentRoute.value.query.search){
    searchForm.productName = currentRoute.value.query.search || ''
    handlerSearch()
  }
 
})
initData()
</script>

<style scoped lang="less">
.rfq-market {
  width: 100%;

  .market-header {
    box-sizing: border-box;
    overflow: hidden;
    position: relative;
    width: 100%;
    height: 285px;
    background-image: url('@/assets/imgs/b2b/RFQ.png');
    background-repeat: no-repeat;
    background-size: 100% 100%;

    .market-title {
      box-sizing: border-box;
      font-size: 38px;
      color: #fff;
      text-align: center;
      margin: 52px 0 14px;
    }

    .market-search {
      margin: 45px auto 0 auto;
      height: 41px;
      width: 1026px;
      min-width: 1200px;
      display: flex;
      line-height: 41px;

      :deep(.el-input) {
        --el-input-focus-border-color: #ff6a00;
        --el-input-border: #ff6a00;

      }

      .search-btn-style {
        position: relative;
        width: 111px;
        height: 100%;
        background-color: #ff6a00;
        color: #fff;
        display: flex;
        justify-content: center;
        align-items: center;

        :deep(.el-button) {
          &::before {
            position: absolute;
            content: '';
            left: 0;
            right: 0;
            bottom: 0;
            top: 0;
          }
        }
      }

      :deep(.el-input-group__append) {
        padding: 0;
      }


    }
  }

  .dropdown-box {
    width: 100%;
    display: flex;

    &>span {
      &:first-of-type {
        width: 80%;
        overflow: hidden;
        white-space: no-wrap;
        text-overflow: ellipsis;
      }

      &:last-of-type {
        width: 20%;
      }
    }
  }

  .searchitem {}

  .market-main {
    width: 1026px;
    min-width: 1200px;
    margin: 45px auto auto;
    background-color: #fff;
  }
}
</style>
