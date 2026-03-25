<template>
  <div class="page">
    <div class="main">
      <div class="nav">
        <div class="menus" v-for="menu in menuList" :key="menu.item">
          <div class="headline">
            <div class="headline-text">{{ menu.item }}</div>
          </div>
          <div class="menu-item" v-for="item in menu.children" :key="item" @click="getTodoPage(item)">
            <div class="blue-sel" v-show="selBlueBar(item)"></div>
            <div class="item">{{ item }}</div>
          </div>
          <div class="line"></div>
        </div>

      </div>
      <div class="contain">
        <router-view />
      </div>
    </div>

  </div>
</template>

<script setup lang="ts">
import { ref, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'

const route = useRoute()
const router = useRouter()
// 获取当前路径
const currentRoutePath = ref(route.path)
// 监听路由变化，更新 currentRoutePath
watch(() => route.path, (newPath) => {
  currentRoutePath.value = newPath
})
const routeList = {
  '账户': '/ozonUser/setting/accunt',
  '公司信息': '/ozonUser/setting/company',
  '商品信息': '/ozonUser/setting/commodity',
}
const selBlueBar = (item: string) => {

  return routeList[item] == currentRoutePath.value
}
const getTodoPage = (item: string) => {
  if (routeList[item]) {
    router.push({
      path: routeList[item],
      query: {
        item: item
      }
    })
  }
}
const menuList = [
  {
    item: '账户管理',
    children: [
      '账户', '员工', '使用联系人', '我的通知'
    ]
  },
  {
    item: 'API集成',
    children: [
      '卖家 API', 'Performance API', '通知'
    ]
  },
  {
    item: '付款资料和合同',
    children: [
      '公司信息', '合同', '品牌'
    ]
  },
  {
    item: '商店设置',
    children: [
      '商品信息', '橱窗'
    ]
  }
]

</script>

<style scoped lang="less">
div {
  box-sizing: border-box;
}

.page {
  padding-top: 30px;
  width: 100%;
  background-color: #FFF;


  .main {
    width: 1200px;
    margin: 0 auto;
    display: flex;
    margin-bottom: 20px;
  }
}

.contain {
  width: calc(100% - 285px);
  margin-left: 50px;
}

.nav {
  width: 285px;
  display: flex;
  flex-direction: column;
  justify-content: space-between;

  .menus {
    .headline {
      height: 32px;
      width: 256px;
      display: flex;
      align-items: center;

      .headline-text {
        padding: 4px 16px;
        height: 32px;
        font-size: 14px;
        font-weight: 400;
        line-height: 16px;
        color: rgb(72, 85, 110);
      }

    }

    .menu-item {
      height: 44px;
      width: 256px;
      display: flex;
      align-items: center;
      cursor: pointer;

      .blue-sel {
        width: 4px;
        height: 28px;
        background-color: #005bff;
        border-radius: 2px;
      }

      .item {
        padding: 12px 12px;
        width: calc(100% - 4px);
        border-radius: 10px;
      }

      &:hover .item {
        background-color: #eff2f6;
      }
    }

    .line {
      margin: 10px 0;
      height: 1px;
      background-color: #e6ebf0;
      border: none;

    }
  }

}
</style>