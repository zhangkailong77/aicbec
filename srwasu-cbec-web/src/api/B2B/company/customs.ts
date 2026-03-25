/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-27 11:19:50
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-01-31 17:10:08
 * @FilePath: customs.ts
 * @Descripttion: 公司外贸出口能力--用户案例
 */


import request from '@/config/axios'
export interface FormFace {  
  id?: number;  
  comid: number;  
  exportCapacityId: number;  
  customerName: string;  
  country: string;  
  productName: string;  
  yearAmount: string;  
  cooperationImg: string;  
  transactionReceipt: string;  
}
interface PageFace {  
  pageNo: number;  
  pageSize: number;  
  comid: number;  
  exportCapacityId: number;  
  customerName: string;  
  country: string;  
  productName: string;  
  yearAmount: string;  
  cooperationImg: string;  
  transactionReceipt: string;  
  createTime: string[];  
}
// 修改
export const update = (data: FormFace[]) => {
  console.log(data)
  return request.put({
    url: '/b2b/company-customs-case/update',
    data
  })
}
//  创建
export const create = (data: FormFace) => {
  return request.post({
    url: '/b2b/company-customs-case/create',
    data
  })
}
// 查询
export const get = (params: {ids:string}) => {
  return request.get({
    url: '/b2b/company-customs-case/get',
    params
  })
}
//  分页
export const page = (params: PageFace) => {
  return request.get({
    url: '/b2b/company-customs-case/page',
    params
  })
}
//  导出认证
export const exportExcel = (params: PageFace) => {
  return request.get({
    url: '/b2b/company-customs-case/export-excel',
    params
  })
}
//  删除认证
export const del = (params: {id:number}) => {
  return request.delete({
    url: '/b2b/company-customs-case/delete',
    params
  })
}