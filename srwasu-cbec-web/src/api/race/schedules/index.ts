/*
 * @Author: lijiangdong
 * @Date: 2024-02-26 10:55:50
 * @LastEditTime: 2024-03-01 14:33:21
 * @LastEditors: lijiangdong
 * @FilePath: \srwasu-cbec-web\src\api\race\schedules\index.ts
 * @Description: 赛程
 */

import request from '@/config/axios'

export interface FormFace {
  id?: number;
  name: string;
  type: number;
  startTime: string;
  endTime: string;
  pstartTime: string;
  pendTime: string;
  teamIds: string;
  juryIds: string;
}

export interface PageFace {  
  pageNo: number;  
  pageSize: number;
  id?: number;
  name?: string;
  type?: number;
  startTime?: string;
  endTime?: string;
  pstartTime?: string;
  pendTime?: string;
  teamIds?: string;
  juryIds?: string;
}

// 修改
export const update = (data: FormFace) => {
  return request.put({
    url: '/race/schedules/update',
    data
  })
}
//  创建
export const create = (data: FormFace) => {
  return request.post({
    url: '/race/schedules/create',
    data
  })
}
// 查询
export const get = (params: {id:number}) => {
  return request.get({
    url: '/race/schedules/get',
    params
  })
}

//  分页
export const page = (params: PageFace) => {
  return request.get({
    url: '/race/schedules/page',
    params
  })
}
//  导出
export const exportExcel = (params: PageFace) => {
  return request.get({
    url: '/race/schedules/export-excel',
    params
  })
}
//  删除
export const del = (params: {id:number}) => {
  return request.delete({
    url: '/race/schedules/delete',
    params
  })
}
//  八个数量
export const getIndexAll = () => {
  return request.get({
    url: '/race/schedules/getIndexAll'
  })
}

export const isExists = (params) => {
  return request.get({
    url: '/race/schedules/isExists',
    params
  })
}

