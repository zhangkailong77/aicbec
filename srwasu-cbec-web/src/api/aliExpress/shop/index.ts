/*
 * @Author: zuoben 1214237256@qq.com
 * @Date: 2024-01-25 09:55:29
 * @LastEditors: zuoben 1214237256@qq.com
 * @LastEditTime: 2024-01-27 10:09:20
 * @FilePath: \srwasu-cbec-web\src\api\aliExpress\account\index.ts
 * @Description: 店铺信息
 */
import request from '@/config/axios'

// 店铺信息-获取当前登录用户的店铺信息
export const getStoreInfo = () => {
  return request.get({ url: '/aliexpress/seller-info/storeInfo' })
}

// 店铺信息-保存店铺信息
export const sellerCreate = (params) => {
  return request.post({ url: '/aliexpress/seller-info/create', data: params })
}
export const uploadFile = (params) => {
  return request.upload({ url: '/infra/file/uploadFile', data: params })
}
