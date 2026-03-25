/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-03-28 11:45:56
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-03-28 16:05:56
 * @FilePath: goods.ts
 * @Descripttion: 
 */
import request from '@/config/axios'

// 获取商品列表
export const productPage = (params) => {
  return request.get({ url: '/shopee/product/page', params })
}

