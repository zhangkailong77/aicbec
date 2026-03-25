/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-27 11:42:14
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-02-02 16:37:12
 * @FilePath: index.ts
 * @Descripttion: 交易订单
 */
import request from '@/config/axios'


export interface FormFace  {  
  id: number;  
  sellInfo: number;  
  productId: number;  
  orderMoney: number;  
  transFlag: number;  
  status: number;  
}
export interface PageFace {  
  pageNo: number;  
  pageSize: number;  
  orderNo: string;  
  num?: number;  
  sellerId?: number;  
  amountPrice?: number;  
  status: string;  
  freightPrice?: number;  
  discountedPrice?: number;  
  actualPrice?: number;  
  createName?: string;  
  createTime?: Date[];  
}
// 修改
export const update = (data: FormFace) => {
  return request.put({
    url: '/b2b/order/update',
    data
  })
}
//  创建
export const create = (data: FormFace) => {
  return request.post({
    url: '/b2b/order/create',
    data
  })
}
// 查询
export const get = (params: {id:number}) => {
  return request.get({
    url: '/b2b/order/get',
    params
  })
}
//  分页
export const page = (params: PageFace) => {
  return request.get({
    url: '/b2b/order/page',
    params
  })
}
//  导出认证
export const exportExcel = (params: PageFace) => {
  return request.get({
    url: '/b2b/order/export-excel',
    params
  })
}
//  删除认证
export const del = (params: {id:number}) => {
  return request.delete({
    url: '/b2b/order/delete',
    params
  })
}

// 获取订单类型数量统计
export const count = () => {
  return request.get({
    url: '/b2b/order/count'
  })
}