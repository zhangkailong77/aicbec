/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-03-28 11:45:56
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-22 11:04:49
 * @FilePath: discount.ts
 * @Descripttion: 
 */
import request from '@/config/axios'

// 获取折扣分页列表
export const activityPage = (params) => {
  return request.get({ url: '/shopee/activity/page', params })
}

// 创建折扣
export const activityCreate = (data) => {
  return request.post({ url: '/shopee/activity/create', data })
}
// 修改折扣
export const activityUpdate = (data) => {
  return request.put({ url: '/shopee/activity/update', data })
}
// 查询商品信息
export const activityGoodsGet = (params) => {
  return request.get({ url: '/shopee/activity-goods/get', params })
}

// 创建关联商品信息
export const activityGoodsCreate = (data) => {
  return request.post({ url: '/shopee/activity-goods/create', data })
}
// // 修改关联商品信息
export const activityGoodsUpdate = (data) => {
  return request.put({ url: '/shopee/activity-goods/update', data })
}
// 删除关联商品信息
export const activityGoodsDelete = (params) => {
  return request.delete({ url: '/shopee/activity-goods/delete', params })
}
// 删除
export const activityDelete = (params) => {
  return request.delete({ url: '/shopee/activity/delete', params })
}

// 获取
export const activityGet = (params) => {
  return request.get({ url: '/shopee/activity/get', params })
}