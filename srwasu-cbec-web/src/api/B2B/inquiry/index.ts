/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-27 11:08:02
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-02-26 09:56:42
 * @FilePath: index.ts
 * @Descripttion: 询盘数据
 */


import request from '@/config/axios'


export interface FormFace  {  
  id: number;  
  inquiryNum: number;  
  countryName: string;  
  headPersonId: number;  
  flags: number;  
  sellMessage: string;  
  status: number;  
  groupId: number;  
}
export interface PageFace  {  
  pageNo: number;  
  pageSize: number;  
  inquiryNum?: number;  
  countryName?: string;  
  headPersonId?: number;  
  flags?: number;  
  sellMessage?: string;  
  status?: number | string;  
  groupId?: number;  
  createTime?: Date[];  
}
// 修改
export const update = (data: FormFace) => {
  return request.put({
    url: '/b2b/inquiry/update',
    data
  })
}
//  创建
export const create = (data: FormFace) => {
  return request.post({
    url: '/b2b/inquiry/create',
    data
  })
}
// 查询
export const get = (params) => {
  return request.get({
    url: '/b2b/inquiry/get',
    params
  })
}
//  分页
export const page = (params: PageFace) => {
  return request.get({
    url: '/b2b/inquiry/page',
    params
  })
}
//  导出认证
export const exportExcel = (params: PageFace) => {
  return request.get({
    url: '/b2b/inquiry/export-excel',
    params
  })
}
//  删除认证
export const del = (params: {id:string}) => {
  return request.delete({
    url: '/b2b/inquiry/delete',
    params
  })
}