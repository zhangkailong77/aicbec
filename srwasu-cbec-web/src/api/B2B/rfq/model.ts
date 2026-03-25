/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-27 11:08:02
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-02-05 10:58:26
 * @FilePath: model.ts
 * @Descripttion: rfq市场模板
 */


import request from '@/config/axios'


export interface FormFace {  
  id: number;  
  productPriceInfoId: string;  
  provideFlag: number;  
  message: string;  
  provideFreeFlag: number;  
  freightPayer: number;  
  days: number;  
  addedServicesFlag: number;  
  createUser: number;  
}
interface PageFace {  
  pageNo: number;  
  pageSize: number;  
  productPriceInfoId?: string;  
  provideFlag?: number;  
  message?: string;  
  provideFreeFlag?: number;  
  freightPayer?: number;  
  days?: number;  
  addedServicesFlag?: number;  
  createUser?: number;  
}
// 修改
export const update = (data: FormFace) => {
  return request.put({
    url: '/b2b/rfq-maket-templete/update',
    data
  })
}
//  创建
export const create = (data: FormFace) => {
  return request.post({
    url: '/b2b/rfq-maket-templete/create',
    data
  })
}
// 查询
export const get = (params: {id:number}) => {
  return request.get({
    url: '/b2b/rfq-maket-templete/get',
    params
  })
}
//  分页
export const page = (params: PageFace) => {
  return request.get({
    url: '/b2b/rfq-maket-templete/page',
    params
  })
}
//  导出认证
export const exportExcel = (params: PageFace) => {
  return request.get({
    url: '/b2b/rfq-maket-templete/export-excel',
    params
  })
}
//  删除认证
export const del = (params: {id:number}) => {
  return request.delete({
    url: '/b2b/rfq-maket-templete/delete',
    params
  })
}