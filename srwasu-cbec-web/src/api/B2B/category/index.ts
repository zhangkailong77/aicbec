/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-27 11:19:50
 * @LastEditors: lijiangdong
 * @LastEditTime: 2024-01-29 18:05:56
 * @FilePath: \srwasu-cbec-web\src\api\B2B\category\index.ts
 * @Descripttion: 产品类目
 */


import request from '@/config/axios'


export interface FormFace  {  
  id: number;  
  name: string;  
  parentId: number;  
  sort: number;  
  status: boolean;  
  level: boolean;  
  url: string;  
  childNodes: string;  
  createName: string;
}
interface PageFace {  
  pageNo: number;  
  pageSize: number;  
  name: string;  
  parentId: number;  
  sort: number;  
  status: boolean;  
  level: boolean;  
  url: string;  
  childNodes: string;  
  createName: string;  
  createTime: Date[];  
}
// 修改
export const update = (data: FormFace) => {
  return request.put({
    url: '/b2b/product-category/update',
    data
  })
}
//  创建
export const create = (data: FormFace) => {
  return request.post({
    url: '/b2b/product-category/create',
    data
  })
}
// 查询
export const get = (params: {id:number}) => {
  return request.get({
    url: '/b2b/product-category/get',
    params
  })
}
//  分页
export const page = (params: PageFace) => {
  return request.get({
    url: '/b2b/product-category/page',
    params
  })
}
//  导出认证
export const exportExcel = (params: PageFace) => {
  return request.get({
    url: '/b2b/product-category/export-excel',
    params
  })
}
//  删除认证
export const del = (params: {id:number}) => {
  return request.delete({
    url: '/b2b/product-category/delete',
    params
  })
}