/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-04-10 11:46:50
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-10 15:21:21
 * @FilePath: index.ts
 * @Descripttion: 
 */
import request from '@/config/axios'

// 修改
export const messageUpdate = (data) => {
  return request.put({ url: '/shopee/message/update', data })
}
export const messageCreate = (data) => {
  return request.post({ url: '/shopee/message/create', data })
}
export const messagePage = (params) => {
  return request.get({ url: '/shopee/message/page', params })
}
export const messageGet = (params) => {
  return request.get({ url: '/shopee/message/get', params })
}