/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-02-07 11:45:59
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-02-07 11:47:33
 * @FilePath: product.ts
 * @Descripttion: 
 */
import request from '@/config/axios'
// 修改
export const update = (data) => {
  return request.put({
    url: '/b2b/promotion-product/update',
    data
  })
}
//  创建
export const create = (data) => {
  return request.post({
    url: '/b2b/promotion-product/create',
    data
  })
}
// 查询
export const get = (params) => {
  return request.get({
    url: '/b2b/promotion-product/get',
    params
  })
}
//  分页
export const page = (params) => {
  return request.get({
    url: '/b2b/promotion-product/page',
    params
  })
}
//  导出认证
export const exportExcel = (params) => {
  return request.get({
    url: '/b2b/promotion-product/export-excel',
    params
  })
}
//  删除认证
export const del = (params) => {
  return request.delete({
    url: '/b2b/promotion-product/delete',
    params
  })
}