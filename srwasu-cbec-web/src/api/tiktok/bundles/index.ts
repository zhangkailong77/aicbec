/*
 * @Author: DaiJiaMing 852863600@qq.com
 * @Date: 2024-04-25 09:28:11
 * @LastEditors: DaiJiaMing 852863600@qq.com
 * @LastEditTime: 2024-04-25 12:08:10
 * @FilePath: index.ts
 * @Descripttion: 
 */
import request from '@/config/axios'
const userInfo = localStorage.getItem('tiktok-userInfo')
const sellerId = userInfo ? JSON.parse(userInfo).id : ''

export const addBundles = (params) => {
  return request.post({ url: `/tiktok/product-bundles/create`, data: { sellerId, ...params} })
}

export const reqBundle = (id) => {
  return request.get({ url: `/tiktok/product-bundles/get`, params: { sellerId, id} })
}
export const reqBundlePage = (params) => {
  return request.get({ url: `/tiktok/product-bundles/page`, params: { sellerId, ...params} })
}

export const updateBundles = (params) => {
  return request.put({ url: `/tiktok/product-bundles/update`, data: { sellerId, ...params} })
}

export const deleteBundles = (id) => {
  return request.delete({ url: `/tiktok/product-bundles/delete?sellerId=${sellerId}&id=${id}` })
}
