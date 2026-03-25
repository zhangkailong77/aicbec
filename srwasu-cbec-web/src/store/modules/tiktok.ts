/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-02-20 11:22:16
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-23 11:20:36
 * @FilePath: tiktok.ts
 * @Descripttion:
 */
import { defineStore } from 'pinia'
import { store } from '../index'

const getData = () => {
  let value = undefined
  try {
    value = localStorage.getItem('tiktok-userInfo') && JSON.parse(localStorage.getItem('tiktok-userInfo'))
  } catch {
    value = undefined
  } finally {
    return value
  }
}
export const useTiktokStore = defineStore('tiktok', {
  state: () => ({
    // tiktok 登录信息
    userInfo: getData()
  }),
  getters: {
    getUserinfo(state) {
      return state.userInfo
    }
  },
  actions: {
    setUserinfo(value) {
      this.userInfo = value
      localStorage.removeItem('tiktok-userInfo')
      localStorage.setItem('tiktok-userInfo', JSON.stringify(this.userInfo))
    }
  }
})

export const useTiktokStoreWithOut = () => {
  return useTiktokStore(store)
}
