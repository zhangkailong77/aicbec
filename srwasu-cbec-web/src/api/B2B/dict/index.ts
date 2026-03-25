/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-27 11:08:02
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-01-29 16:57:49
 * @FilePath: index.ts
 * @Descripttion: 字典值
 */


import request from '@/config/axios'


export interface FormFace {  
  id: number;  
  name: string;  
  englishName: string;  
  type: number;  
  addTime: Date;  
}
interface PageFace  {  
  pageNo: number;  
  pageSize: number;  
  name?: string;  
  englishName?: string;  
  type: number;  
  addTime?: Date;  
}
// 修改
export const update = (data: FormFace) => {
  return request.put({
    url: '/b2b/dict-info/update',
    data
  })
}
//  创建
export const create = (data: FormFace) => {
  return request.post({
    url: '/b2b/dict-info/create',
    data
  })
}
// 查询
export const get = (params: {id:number}) => {
  return request.get({
    url: '/b2b/dict-info/get',
    params
  })
}
//  分页
export const page = (params: PageFace) => {
  return request.get({
    url: '/b2b/dict-info/page',
    params
  })
}
//  导出认证
export const exportExcel = (params: PageFace) => {
  return request.get({
    url: '/b2b/dict-info/export-excel',
    params
  })
}
//  删除认证
export const del = (params: {id:number}) => {
  return request.delete({
    url: '/b2b/dict-info/delete',
    params
  })
}