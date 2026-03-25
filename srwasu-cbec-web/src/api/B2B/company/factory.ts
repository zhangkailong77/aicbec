/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-27 11:19:50
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-01-31 17:07:20
 * @FilePath: factory.ts
 * @Descripttion: 公司合作厂家
 */


import request from '@/config/axios'

export interface FormFace  {  
  id?: number;  
  comid: number;  
  factoryName: string;  
  contract: string;  
  cooperationYears: number;  
  cooperationAmount: string;  
  detail: string;    
}
interface PageFace {  
  pageNo: number;  
  pageSize: number;  
  comid: number;  
  factoryName: string;  
  contract: string;  
  cooperationYears: number;  
  cooperationAmount: string;  
  detail: string | {chanpin:string;num:number;unit:string}[];  
  createTime: string[]; // 注意这里是字符串数组
}
// 修改
export const update = (data: FormFace[]) => {
  return request.put({
    url: '/b2b/company-factory/update',
    data
  })
}
//  创建
export const create = (data: FormFace[]) => {
  return request.post({
    url: '/b2b/company-factory/create',
    data
  })
}
// 查询
export const get = (params: {id:number,ids:string}) => {
  return request.get({
    url: '/b2b/company-factory/get',
    params
  })
}
//  分页
export const page = (params: PageFace) => {
  return request.get({
    url: '/b2b/company-factory/page',
    params
  })
}
//  导出认证
export const exportExcel = (params: PageFace) => {
  return request.get({
    url: '/b2b/company-factory/export-excel',
    params
  })
}
//  删除认证
export const del = (params: {id:number}) => {
  return request.delete({
    url: '/b2b/company-factory/delete',
    params
  })
}