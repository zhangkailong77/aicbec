/*
 * @Author: lijiangdong
 * @Date: 2024-01-27 14:17:02
 * @LastEditTime: 2024-04-26 16:16:32
 * @LastEditors: maxing m1785110838@163.com
 * @FilePath: permission.ts
 * @Description: new js file
 */
import router from './router'
import type { RouteRecordRaw } from 'vue-router'
import { isRelogin } from '@/config/axios/service'
import { getAccessToken } from '@/utils/auth'
import { useTitle } from '@/hooks/web/useTitle'
import { useNProgress } from '@/hooks/web/useNProgress'
import { usePageLoading } from '@/hooks/web/usePageLoading'
import { useDictStoreWithOut } from '@/store/modules/dict'
import { useUserStoreWithOut } from '@/store/modules/user'
import { usePermissionStoreWithOut } from '@/store/modules/permission'
import { useUserStore } from '@/store/modules/user'

const { start, done } = useNProgress()

const { loadStart, loadDone } = usePageLoading()
// 路由不重定向白名单
const whiteList = [
  '/login',
  '/social-login',
  '/auth-redirect',
  '/bind',
  '/register',
  '/oauthLogin/gitee',
  '/ssologin'
]

// 路由加载前
router.beforeEach(async (to, from, next) => {
  start()
  loadStart()
  if (getAccessToken()) {
    if (to.path === '/login') {
      next({ path: '/' })
    } else {
      // 获取所有字典
      const dictStore = useDictStoreWithOut()
      const userStore = useUserStoreWithOut()
      const permissionStore = usePermissionStoreWithOut()
      if (!dictStore.getIsSetDict) {
        await dictStore.setDictMap()
      }
      if (!userStore.getIsSetUser) {
        isRelogin.show = true
        await userStore.setUserInfoAction()
        isRelogin.show = false
        // 后端过滤菜单
        await permissionStore.generateRoutes()
        permissionStore.getAddRouters.forEach((route) => {
          router.addRoute(route as unknown as RouteRecordRaw) // 动态添加可访问路由表
        })
        const redirectPath = from.query.redirect || to.path
        const redirect = decodeURIComponent(redirectPath as string)
        const nextData = to.path === redirect ? { ...to, replace: true } : { path: redirect }
        next(nextData)
      } else {
        if(to.path === '/index' || to.path === '/'){
          const userInfo = localStorage.getItem('user')
          console.log('router*************************************', to)
          if(userInfo){
            const user = JSON.parse(userInfo)
            const userV = JSON.parse(user.v)
            const roles = userV.roles
            for (let i = 0; i < roles.length; i++) {
              if (roles[i] === 'duiyuan') {
                next('/contestant/practice')
                break
              }
              if (roles[i] === 'pingwei') {
                next('/judges/competition')
                break
              }
              if (roles[i] === 'super_admin' || roles[i] === 'admin') {
                next('/manage/index')
                break
              }
              if(roles[i] === 'trialUsers') {
                next('/contestant/practice')
                break
              }
              if(roles[i] === 'teatest') {
                next('/contestant/practice')
                break
              }
            }
          }
        }else {
          next()
        }

      }
    }
  } else {
    if (whiteList.indexOf(to.path) !== -1) {
      next()
    } else {
      next(`/login?redirect=${to.fullPath}`) // 否则全部重定向到登录页
    }
  }
})


router.afterEach((to) => {
  useTitle(to?.meta?.title as string)
  done() // 结束Progress
  loadDone()
})
