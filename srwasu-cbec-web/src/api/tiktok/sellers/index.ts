/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-04-16 16:32:26
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-29 11:50:42
 * @FilePath: index.ts
 * @Descripttion: 
 */
import request from '@/config/axios'
import {useTiktokStore} from '@/store/modules/tiktok'
const store = useTiktokStore()
const sellerId = store.getUserinfo?.id
// 创建卖家信息
export const sellersCreate = (data) => {
  return request.post({ url: '/tiktok/sellers/create', data })
}

export const uploadImgs = (data) => {
  return request.upload({
    url: '/infra/file/upload',
    data,
    request_timeout: 2*60*1000
  })
  
}
export const sellersLogin = (params) => {
  return request.get({ url: '/tiktok/sellers/login', params })
}
// 修改卖家信息
export const sellersUpdate = (data) => {
  console.log(store.getUserinfo,'store.getUserinfo')
  const id = store.getUserinfo?.id
  
  
  return request.put({ url: '/tiktok/sellers/update', data: {sellerId,...data,id}})
}

export const sellersPage = (params) => {
  return request.get({ url: '/tiktok/sellers/page', params })
}