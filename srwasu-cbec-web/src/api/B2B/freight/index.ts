/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-27 11:08:02
 * @LastEditors: lijiangdong
 * @LastEditTime: 2024-01-31 11:06:08
 * @FilePath: \srwasu-cbec-web\src\api\B2B\freight\index.ts
 * @Descripttion: 运费模板
 */


import request from '@/config/axios'


export interface FormFace  {  
  id?: number;  
  templeteName: string;  
  shippingLocation: string;  
  shippingCode: string;  
  solution: string; 
  rate: number;
}
interface PageFace   {  
  pageNo: number;  
  pageSize: number;  
  templeteName?: string;  
  shippingLocation?: string;  
  shippingCode?: string;  
  solution?: string;  
  rate?: string;  
}
// 修改
export const update = (data: FormFace) => {
  return request.put({
    url: '/b2b/freight-template/update',
    data
  })
}
//  创建
export const create = (data: FormFace) => {
  return request.post({
    url: '/b2b/freight-template/create',
    data
  })
}
// 查询
export const get = (params: {id:number}) => {
  return request.get({
    url: '/b2b/freight-template/get',
    params
  })
}
//  分页
export const page = (params: PageFace) => {
  return request.get({
    url: '/b2b/freight-template/page',
    params
  })
}
//  导出认证
export const exportExcel = (params: PageFace) => {
  return request.get({
    url: '/b2b/freight-template/export-excel',
    params
  })
}
//  删除认证
export const del = (params: {id:number}) => {
  return request.delete({
    url: '/b2b/freight-template/delete',
    params
  })
}