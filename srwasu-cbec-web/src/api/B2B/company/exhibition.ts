/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-27 11:19:50
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-01-31 17:22:29
 * @FilePath: exhibition.ts
 * @Descripttion: 公司展会
 */


import request from '@/config/axios'

export interface FormFace {  
  id?: number;  
  comid: number;  
  exhibitionName: string;  
  exhibitionYear: number;  
  exhibitionMonth: number;  
  exhibitionCountry: string;  
  exhibitionContent: string;  
  exhibitionImg: string;  
}
interface PageFace {  
  pageNo: number;  
  pageSize: number;  
  comid: number;  
  exhibitionName: string;  
  exhibitionYear: number;  
  exhibitionMonth: number;  
  exhibitionCountry: string;  
  exhibitionContent: string;  
  exhibitionImg: string;  
  createTime: string[];   
}
// 修改
export const update = (data: FormFace[]) => {
  return request.put({
    url: '/b2b/company-exhibition/update',
    data
  })
}
//  创建
export const create = (data: FormFace[]) => {
  return request.post({
    url: '/b2b/company-exhibition/create',
    data
  })
}
// 查询
export const get = (params: {ids:string}) => {
  return request.get({
    url: '/b2b/company-exhibition/get',
    params
  })
}
//  分页
export const page = (params: PageFace) => {
  return request.get({
    url: '/b2b/company-exhibition/page',
    params
  })
}
//  导出认证
export const exportExcel = (params: PageFace) => {
  return request.get({
    url: '/b2b/company-exhibition/export-excel',
    params
  })
}
//  删除认证
export const del = (params: {id:number}) => {
  return request.delete({
    url: '/b2b/company-exhibition/delete',
    params
  })
}