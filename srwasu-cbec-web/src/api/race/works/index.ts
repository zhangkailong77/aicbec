/*
 * @Author: lijiangdong
 * @Date: 2024-02-26 10:55:50
 * @LastEditTime: 2024-02-26 18:14:00
 * @LastEditors: lijiangdong
 * @FilePath: \srwasu-cbec-web\src\api\race\works\index.ts
 * @Description: 作品
 */

import request from '@/config/axios'

export interface FormFace {
  id?: number;
  type: number;
  teamId: number;
  url: string;
  scheduleId: number;
  name: string;
}

export interface PageFace {  
  pageNo: number;  
  pageSize: number;
  id?: number;
  type?: number;
  teamId?: number;
  url?: string;
  scheduleId?: number;
  name?: string;
}

// 修改
export const update = (data: FormFace) => {
  return request.put({
    url: '/race/works/update',
    data
  })
}
//  创建
export const create = (data: FormFace) => {
  return request.post({
    url: '/race/works/create',
    data
  })
}
// 查询
export const get = (params: {id:number}) => {
  return request.get({
    url: '/race/works/get',
    params
  })
}

//  分页
export const page = (params: PageFace) => {
  return request.get({
    url: '/race/works/page',
    params
  })
}
//  导出
export const exportExcel = (params: PageFace) => {
  return request.get({
    url: '/race/works/export-excel',
    params
  })
}
//  删除
export const del = (params: {id:number}) => {
  return request.delete({
    url: '/race/works/delete',
    params
  })
}