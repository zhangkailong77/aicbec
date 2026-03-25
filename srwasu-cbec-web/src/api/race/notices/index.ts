/*
 * @Author: lijiangdong
 * @Date: 2024-02-26 10:55:50
 * @LastEditTime: 2024-02-26 10:58:35
 * @LastEditors: lijiangdong
 * @FilePath: \srwasu-cbec-web\src\api\race\notices\index.ts
 * @Description: 通知
 */


import request from '@/config/axios'

export interface FormFace {
  id?: number;
  name: string;
  content: string;
  imgs: string;
  createTime?: string;
}

export interface PageFace {  
  pageNo: number;  
  pageSize: number;
  id?: number;
  name?: string;
  content?: string;
  imgs?: string;
  createTime?: string;
}

// 修改
export const update = (data: FormFace) => {
  return request.put({
    url: '/race/notices/update',
    data
  })
}
//  创建
export const create = (data: FormFace) => {
  return request.post({
    url: '/race/notices/create',
    data
  })
}
// 查询
export const get = (params: {id:number}) => {
  return request.get({
    url: '/race/notices/get',
    params
  })
}
//  分页认证
export const page = (params: PageFace) => {
  return request.get({
    url: '/race/notices/page',
    params
  })
}
//  导出认证
export const exportExcel = (params: PageFace) => {
  return request.get({
    url: '/race/notices/export-excel',
    params
  })
}
//  删除认证
export const del = (params: {id:number}) => {
  return request.delete({
    url: '/race/notices/delete',
    params
  })
}