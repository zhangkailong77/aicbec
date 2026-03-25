/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-27 11:08:02
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-02-20 16:03:16
 * @FilePath: index.ts
 * @Descripttion: 分组类别
 */


import request from '@/config/axios'


export interface FormFace  {  
  id?: number;  
  name: string;  
  parentId?: number;  
  sort?: number;  
  status?: boolean;  
  level?: boolean;  
  url?: string;  
  childNodes?: string;  
  createName?: string;  
}
interface PageFace   {  
  pageNo: number;  
  pageSize: number;  
  name?: string;  
  parentId?: number;  
  sort?: number;  
  status?: boolean;  
  level?: boolean;  
  url?: string;  
  childNodes?: string;  
  createName?: string;  
  createTime?: Date[];  
}
// 修改
export const update = (data: FormFace) => {
  return request.put({
    url: '/b2b/group-category/update',
    data
  })
}
// 批量修改
export const batchUpdate = (data) => {
  return request.put({
    url: '/b2b/group-category/batchUpdate',
    data
  })
}
//  创建
export const create = (data: FormFace) => {
  return request.post({
    url: '/b2b/group-category/create',
    data
  })
}
// 查询
export const get = (params: {id:number}) => {
  return request.get({
    url: '/b2b/group-category/get',
    params
  })
}
//  分页
export const page = (params: PageFace) => {
  return request.get({
    url: '/b2b/group-category/page',
    params
  })
}
//  导出认证
export const exportExcel = (params: PageFace) => {
  return request.get({
    url: '/b2b/group-category/export-excel',
    params
  })
}
//  删除认证
export const del = (params: {id:number}) => {
  return request.delete({
    url: '/b2b/group-category/delete',
    params
  })
}

