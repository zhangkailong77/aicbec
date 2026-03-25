/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-27 11:08:02
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-01-27 14:09:53
 * @FilePath: index.ts
 * @Descripttion: 关键字
 */


import request from '@/config/axios'


export interface FormFace  {  
  id: number;  
  inclination: number;  
  inclinationProposal: number;  
  potentialQuantity: string;  
  promoteId: number;  
  recommendationReasons: string;  
  title: string;  
  isSelect: number;  
  type: number;  
  section: string;  
}
interface PageFace  {  
  pageNo: number;  
  pageSize: number;  
  id: string;  
  inclination: number;  
  inclinationProposal: number;  
  potentialQuantity: string;  
  promoteId: number;  
  recommendationReasons: string;  
  title: string;  
  isSelect: number;  
  type: number;  
  section: string;  
  createTime: Date[];  
}
// 修改
export const update = (data: FormFace) => {
  return request.put({
    url: '/b2b/keywords/update',
    data
  })
}
//  创建
export const create = (data: FormFace) => {
  return request.post({
    url: '/b2b/keywords/create',
    data
  })
}
// 查询
export const get = (params: {id:number}) => {
  return request.get({
    url: '/b2b/keywords/get',
    params
  })
}
//  分页
export const page = (params: PageFace) => {
  return request.get({
    url: '/b2b/keywords/page',
    params
  })
}
//  导出认证
export const exportExcel = (params: PageFace) => {
  return request.get({
    url: '/b2b/keywords/export-excel',
    params
  })
}
//  删除认证
export const del = (params: {id:number}) => {
  return request.delete({
    url: '/b2b/keywords/delete',
    params
  })
}