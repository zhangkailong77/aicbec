/*
 * @Author: lijiangdong
 * @Date: 2024-02-26 09:30:09
 * @LastEditTime: 2024-02-26 09:33:03
 * @LastEditors: lijiangdong
 * @FilePath: \srwasu-cbec-web\src\api\race\banner\index.ts
 * @Description: banner
 */

import request from '@/config/axios'

export interface FormFace {
  id?: number;
  url: string;
}

export interface PageFace {  
  pageNo: number;  
  pageSize: number;  
}

// 修改
export const update = (data: FormFace) => {
  return request.put({
    url: '/race/banners/update',
    data
  })
}
//  创建
export const create = (data: FormFace) => {
  return request.post({
    url: '/race/banners/create',
    data
  })
}
// 查询
export const get = (params: {id:number}) => {
  return request.get({
    url: '/race/banners/get',
    params
  })
}
//  分页认证
export const page = (params: PageFace) => {
  return request.get({
    url: '/race/banners/page',
    params
  })
}
//  导出认证
export const exportExcel = (params: PageFace) => {
  return request.get({
    url: '/race/banners/export-excel',
    params
  })
}
//  删除认证
export const del = (params: {id:number}) => {
  return request.delete({
    url: '/race/banners/delete',
    params
  })
}