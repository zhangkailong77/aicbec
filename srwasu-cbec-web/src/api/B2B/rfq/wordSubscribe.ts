/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-27 10:49:18
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-02-21 18:24:51
 * @FilePath: wordSubscribe.ts
 * @Descripttion: 个人定制关键词和商机订阅
 */

import request from '@/config/axios'


export interface FormFace {  
  id: number;  
  type: number;  
  value: string;  
  userId: number;  
  createDate: string;  
  updateDate: string;  
}
interface PageFace {  
  pageNo: number;  
  pageSize: number;  
  type: number;  
  value: string;  
  userId: number;  
  createDate: string[];  
  updateDate: string[];  
}
//   RFQ-个人定制关键词和商机订阅
// 修改
export const update = (data) => {
  return request.put({
    url: '/b2b/rfq-keywords/update',
    data
  })
}
//  创建
export const create = (data) => {
  return request.post({
    url: '/b2b/rfq-keywords/create',
    data
  })
}
// 查询
export const get = (params: {id:number}) => {
  return request.get({
    url: '/b2b/rfq-keywords/get',
    params
  })
}
//  分页
export const page = (params) => {
  return request.get({
    url: '/b2b/rfq-keywords/page',
    params
  })
}
//  导出认证
export const exportExcel = (params: PageFace) => {
  return request.get({
    url: '/b2b/rfq-keywords/export-excel',
    params
  })
}
//  删除认证
export const del = (params: {id:number}) => {
  return request.delete({
    url: '/b2b/rfq-keywords/delete',
    params
  })
}

