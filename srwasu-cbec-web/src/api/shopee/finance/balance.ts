/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-04-09 14:55:44
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-10 11:21:21
 * @FilePath: balance.ts
 * @Descripttion: 
 */
import request from '@/config/axios'

// 获取优惠券列表
export const freightPage = (params) => {
  return request.get({ url: '/shopee/freight/page', params })
}

// 获取用户账号信息 
export const accoutInfo = () => {
  return request.get({ url: '/shopee/login/get' })
}
// 修改用户账号信息 
export const accoutUpdate = (data) => {
  return request.put({ url: '/shopee/login/update',data })
}
