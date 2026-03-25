<template>
  <div class="top-header-cls">
    <div class="top-header-row">
      <div class="top-header-logo">
        <img src="@/assets/svgs/ozon/logo.svg" alt="Ozon Logo" />
      </div>
      <div class="ctl-btn">
        <div class="ctl-title" >{{ userInfo.storeName }} <img
class="ctl-icon"
            src="@/assets/svgs/ozon/header/drop-down.svg" /></div>
        <div class="ctl-title">CH <img class="ctl-icon" src="@/assets/svgs/ozon/header/drop-down.svg" /></div>
        <div class="ctl-user" @mouseenter="userCardShow = true" @mouseleave="userCardShow = false"><img
class="ctl-icon"
            src="@/assets/svgs/ozon/header/user.svg" />
          <div class="user-card" v-show="userCardShow">
            <div class="user-info">
              <p class="user-name">{{ userInfo.nickName }}</p>
              <p class="user-email">{{ userInfo.email }}</p>
              <p class="user-role">主管</p>
            </div>
            <div class="actions">
              <div  class="setting-link" @click="goSetting">
                <span class="icon">⚙️</span>
                <span class="text">设置</span>
              </div>
              <div class="logout-link" @click="backLogin">
                <span class="icon">🔑</span>
                <span class="text">退出</span>
              </div>
            </div>
          </div>
        </div>
        <img class="ctl-icon" src="@/assets/svgs/ozon/header/mes.svg" />
        <img class="ctl-icon" src="@/assets/svgs/ozon/header/help.svg" />
        <img class="ctl-icon" src="@/assets/svgs/ozon/header/out.svg" />
      </div>
    </div>
    <div class="top-header-menu-row">
      <OzonUnderlineTabsBar
v-model:selected-tab="currentParentMenu" :tabs="menusData" label-field="title"
        value-field="route" :style="{ width: '100%', margin: '0 10px' }" :handle-change="handleChangeMenu"
        :use-dropdown="true">
        <template #dropdown-menu="{ tab }">
          <div class="menus-card">
            <div v-for="child in tab.children[0].children" :key="child.route">
              <div
v-if="!child.meta.hiddenMenu" class="child-menu" @click="handleChangeMenu(child)" :class="{
                'is-active': child.name === currentChildMenu
              }">
                {{ child.meta.title }}
              </div>
            </div>
          </div>

        </template>
      </OzonUnderlineTabsBar>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ref, watch, onMounted, onUnmounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { menus as menusData } from '@/router/modules/ozon'
import OzonUnderlineTabsBar from '@/views/Ozon/order/components/OzonUnderlineTabsBar.vue'

defineOptions({ name: 'TopHeader' })
const userInfo = ref(JSON.parse(localStorage.getItem('userInfo') as string))
// const userInfo = ref({
//   storeName: 'Ozon',
//   nickName: 'Ozon',
//   email: 'Ozon',
//   role: 'Ozon'
// })

const { currentRoute } = useRouter()
const router = useRouter()
const route = useRoute()
const currentChildMenu = ref()
const currentParentMenu = ref()

// 控制user弹窗
const userCardShow = ref(false)
const backLogin = async () => {
  console.log(1)
  localStorage.removeItem('userInfo')
  try {
    await router.push({ 
      path: '/contestant/practice',
      replace: true  // 使用replace避免历史记录堆栈问题
    })
    userCardShow.value = false
  } catch (error) {
    console.error('Navigation failed:', error)
  }
}

const initSideMenu = () => {
  const currentItem: any = menusData.find((it) => it.route == currentRoute.value.meta.activeRoute)
  currentParentMenu.value = currentItem?.route;
  currentChildMenu.value = currentRoute.value?.name;
}
// 使用 watch 监听路由变化
watch(
  () => currentRoute.value,
  () => {
    initSideMenu()
  },
  { immediate: true }
)

// 监听用户信息更新事件
const handleUserInfoUpdate = () => {
  userInfo.value = JSON.parse(localStorage.getItem('userInfo') as string)
}

// 组件挂载时添加事件监听
onMounted(() => {
  window.addEventListener('userInfoUpdated', handleUserInfoUpdate)
})

// 组件卸载时移除事件监听
onUnmounted(() => {
  window.removeEventListener('userInfoUpdated', handleUserInfoUpdate)
})

// 处理菜单项点击事件
const handleSelect = (menu) => {
  if (!menu) {
    router.push({ path: '/404' })
    return
  }

  // 路由跳转逻辑
  if (menu?.children && menu.children.length > 0) {
    const childItem = menu.children[0]
    if (childItem?.redirect) {
      router.push({ path: childItem.redirect })
    } else if (childItem?.meta?.route) {
      router.push({ path: childItem.meta.route })
    }
  } else if (menu?.redirect) {
    router.push({ path: menu.redirect })
  } else if (menu?.meta?.route) {
    router.push({ path: menu.meta.route })
  }
}

function handleChangeMenu(menu) {
  handleSelect(menu)
}

// 跳转个人信息页面
const goSetting = async () => {
  if (route.path === '/ozonUser/setting/accunt') {
    return
  }
  try {
    await router.push({ 
      name: 'userAccunt',
      replace: true
    })
    userCardShow.value = false
  } catch (error) {
    console.error('Navigation failed:', error)
  }
}
</script>

<style scoped lang="less">
.top-header-cls {
  display: flex;
  flex-direction: column;
  align-items: center;
  width: 100%;
  margin: 0 auto;
  background-color: #ffffff;
  box-sizing: border-box;
  padding: 0 20px;
}

.top-header-row {
  display: flex;
  align-items: center;
  justify-content: space-between;
  width: 1400px;
  height: 60px;
}

.top-header-logo {
  display: flex;
  align-items: center;
  padding-top: 20px;
  padding-left: 10px;

  img {
    width: 133.2px;
    height: 18px;
    margin-right: 8px;
  }
}

.top-header-menu-row {
  position: relative;
  display: flex;
  align-items: center;
  justify-content: flex-start;
  width: 1400px;
  padding-top: 20px;
}

.ctl-user {
  position: relative;
}

.user-card {
  position: absolute;
  top: 30px;
  left: -20px;
  z-index: 1000;
  background-color: #fff;
  border-radius: 10px;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
  width: 200px;
  padding: 10px;
  text-align: left;
  color: #333;

  .user-info {
    margin-bottom: 10px;
  }

  .user-name {
    font-size: 18px;
    font-weight: bold;
    margin: 0 0 5px;
  }

  .user-email {
    font-size: 14px;
    color: #666;
    margin-bottom: 5px;
  }

  .user-role {
    color: #2f9bf9;
    margin: 0;
    font-size: 12px;
  }

  .actions {
    display: flex;
    flex-direction: column;
  }

  .actions a {
    text-decoration: none;
    color: #333;
    font-size: 14px;
    display: flex;
    align-items: center;
    padding: 8px 0;
    transition: background-color 0.3s ease;
  }

  .actions a:hover {
    background-color: #f1f1f1;
  }

  .icon {
    margin-right: 10px;
  }

  .logout-link {
    margin-top: 10px;
    color: #f44336;
  }
}

.ctl-btn {
  display: flex;
  justify-content: space-between;
  align-items: center;
  color: #b2b7bc;
  width: 350px;
  cursor: pointer;

  .ctl-title {
    display: flex;
    justify-content: space-between;
    align-items: center;
    color: #27292c;

    .ctl-icon {
      margin-left: 10px;
      height: 15px;
      width: 15px;
    }
  }

  .ctl-icon {
    height: 25px;
    width: 25px;
  }
}

.menus-card {
  padding: 20px 15px;
  border-radius: 15px;
  border: 1px solid rgba(133, 133, 133, 0.21);
}

.child-menu {
  cursor: pointer;
  padding: 10px 15px;
  background: transparent;
}

.child-menu.is-active {
  position: relative;
}

.child-menu.is-active::after {
  content: '';
  position: absolute;
  top: 50%;
  left: 0;
  transform: translateY(-50%);
  width: 4px;
  height: 25px;
  border-radius: 10px;
  background-color: #002aff;
}

.child-menu:hover {
  display: flex;
  background: rgba(113, 111, 111, 0.1);
  align-items: center;
  border-radius: 8px;
}
</style>
