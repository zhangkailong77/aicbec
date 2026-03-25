/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-04-09 14:56:00
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-09 16:29:34
 * @FilePath: bankAccount.ts
 * @Descripttion: 
 */
import request from '@/config/axios'

// 创建银行卡
export const bankCreate = (data) => {
  return request.post({ url: '/shopee/bank/create', data })
}
// 银行卡分页
export const bankPage = (params) => {
  return request.get({ url: '/shopee/bank/page', params })
}
// 银行卡修改
export const bankUpdate = (data) => {
  return request.put({ url: '/shopee/bank/update', data })
}

// 银行卡删除
export const bankDelete = (params) => {
  return request.delete({ url: '/shopee/bank/delete', params })
}