/*
 * @Author: zuoben 1214237256@qq.com
 * @Date: 2024-01-19 14:15:11
 * @LastEditors: zuoben 1214237256@qq.com
 * @LastEditTime: 2024-01-26 14:44:26
 * @FilePath: \srwasu-cbec-web\src\views\AliExpress\Marketing\add.vue
 * @Description: 创建营销活动和优惠卷
 */
import request from '@/config/axios'

// 查询产品分页
export const goodsPage = (params) => {
  return request.post({ url: '/aliexpress/goods/page', data: params })
}

// 营销管理-创建活动
export const activityCreate = (params) => {
  return request.post({ url: '/aliexpress/activity/create', data: params })
}

// 获取活动分页
export const activityPage = (params) => {
  return request.post({ url: '/aliexpress/activity/page', data: params })
}

// 获取活动详情
export const getActivityById = (id) => {
  return request.get({ url: '/aliexpress/activity/get/' + id })
}

// 获取活动对应商品
export const getActivityGoods = (params) => {
  return request.post({ url: '/aliexpress/activity/getActivityGoods', data: params })
}
// 获取优惠券对应商品
export const getCouponGoods = (params) => {
  return request.post({ url: '/aliexpress/coupon/getCouponGoods', data: params })
}
// 获取优惠券对应用户
export const getCouponUsers = (params) => {
  return request.post({ url: '/aliexpress/coupon/getCouponUsers', data: params })
}

// 添加优惠券
export const couponCreate = (params) => {
  return request.post({ url: '/aliexpress/coupon/create', data: params })
}

// 获取优惠券分页
export const couponPage = (params) => {
  return request.post({ url: '/aliexpress/coupon/page', data: params })
}

// 获取优惠券详情
export const couponGet = (id) => {
  return request.get({ url: '/aliexpress/coupon/get/' + id })
}

export const buyerInfoPage = (params) => {
  return request.post({ url: '/aliexpress/buyer-info/page', data: params })
}
export const couponDelete = (id) => {
  return request.delete({ url: '/aliexpress/coupon/delete/' + id })
}
export const activityDelete = (id) => {
  return request.delete({ url: '/aliexpress/activity/delete/' + id })
}
