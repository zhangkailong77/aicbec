/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-03-28 11:45:56
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-03 15:05:05
 * @FilePath: coupon.ts
 * @Descripttion: 
 */
import request from '@/config/axios'
import { url } from 'inspector'

// 获取优惠券列表
export const couponPage = (params) => {
  return request.get({ url: '/shopee/coupon/page', params })
}

// 创建优惠券
export const couponCreate = (data) => {
  return request.post({ url: '/shopee/coupon/create', data })
}
// 删除优惠券
export const couponDelete = (params) => {
  return request.delete({url: '/shopee/coupon/delete',  params });
}
// 删除优惠券
export const couponGet = (params) => {
  return request.get({ url: '/shopee/coupon/get', params })
}