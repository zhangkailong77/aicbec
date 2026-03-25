/*
 * @Author: DaiJiaMing 852863600@qq.com
 * @Date: 2024-04-22 10:09:59
 * @LastEditors: DaiJiaMing 852863600@qq.com
 * @LastEditTime: 2024-04-28 16:11:26
 * @FilePath: index.ts
 * @Descripttion: 订单信息（0待发货 1发货 99完成 10取消 11同意取消 20退款/退货中 21同意 22拒绝）
 */
import request from '@/config/axios'
const userInfo = localStorage.getItem('tiktok-userInfo')
const sellerId = userInfo ? JSON.parse(userInfo).id : ''

export const addPromotions = (params) => {
  return request.post({ url: `/tiktok/activity/create`, data: {sellerId, ...params} })
}

export const reqPromotions = (params) => {
  return request.get({ url: `/tiktok/activity/page`, params: {sellerId, ...params} })
}

export const reqPromotionById = (id) => {
  return request.get({ url: `/tiktok/activity/get?sellerId=${sellerId}&id=${id}` })
}

export const updatePromotion = (params) => {
  return request.put({ url: `/tiktok/activity/update`, data: {sellerId, ...params} })
}

export const deletePromotions = (id) => {
  return request.delete({ url: `/tiktok/activity/delete?sellerId=${sellerId}&id=${id}` })
}

