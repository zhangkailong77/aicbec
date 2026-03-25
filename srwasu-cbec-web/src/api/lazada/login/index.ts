/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-04-26 14:05:59
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-26 14:49:46
 * @FilePath: index.ts
 * @Descripttion: 
 */

import request from '@/config/axios'

// 账号注册
export const loginCreate = (data) => {
  return request.post({ url: '/lazada/login/create', data })
}

// 账号登录
export const loginGet = (params) => {
  return request.get({ url: '/lazada/login/get', params })
}

// 店铺注册
export const sellerInfoCreate = (data) => {
  return request.post({ url: '/lazada/seller-info/create', data })
}

// 店铺是否注册
export const sellerInfoPage = (params) => {
  return request.get({ url: '/lazada/seller-info/page', params })
}