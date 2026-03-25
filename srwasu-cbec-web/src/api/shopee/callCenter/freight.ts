/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-04-01 14:47:28
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-03 10:13:20
 * @FilePath: freight.ts
 * @Descripttion: 
 */
import request from '@/config/axios'

// 获取优惠券列表
export const freightPage = (params) => {
  return request.get({ url: '/shopee/freight/page', params })
}

export const freightCreate = (data) => {
  return request.post({ url: '/shopee/freight/create', data })
}
export const freightDelete = (params) => {
  return request.delete({ url: '/shopee/freight/delete', params })
}
export const freightGet = (params) => {
  return request.get({ url: '/shopee/freight/get', params })
}