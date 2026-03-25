/*
 * @Author: DaiJiaMing 852863600@qq.com
 * @Date: 2024-04-22 10:09:59
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-05-09 16:42:36
 * @FilePath: index.ts
 * @Descripttion: 订单信息（0待发货 1发货 99完成 10取消 11同意取消 20退款/退货中 21同意 22拒绝）
 */
import request from '@/config/axios'
const userInfo = localStorage.getItem('tiktok-userInfo')
const sellerId = userInfo ? JSON.parse(userInfo).id : ''

export const reqOrders = (params) => {
  return request.get({ url: `/tiktok/orders/page`, params: {sellerId, ...params} })
}

export const updateOrder = (params) => {
  return request.put({ url: `/tiktok/orders/update`, data: { sellerId: sellerId, ...params} })
}
export const exportExcel = (params) => {
  return request.download({ url: `/tiktok/orders/export-excel`, params: { sellerId: sellerId, ...params} })
}

