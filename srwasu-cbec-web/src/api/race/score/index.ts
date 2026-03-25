/*
 * @Author: lijiangdong
 * @Date: 2024-02-26 10:55:50
 * @LastEditTime: 2024-02-28 14:08:12
 * @LastEditors: lijiangdong
 * @FilePath: \srwasu-cbec-web\src\api\race\score\index.ts
 * @Description: 成绩
 */

import request from '@/config/axios'

export interface FormFace {
  id?: number;
  score: number;
  teamId: number;
  mediaScore: number;
  totalScore: number;
  scheduleId?:number;
}

export interface PageFace {  
  pageNo: number;  
  pageSize: number;
  id?: number;
  score?: number;
  teamId?: number;
  mediaScore?: number;
  totalScore?: number;
  scheduleId?:number;
}

interface GetFace {
  id?: number;
  teamId?: number;
  scheduleId?:number;
}

// 修改
export const update = (data: FormFace) => {
  return request.put({
    url: '/race/score/update',
    data
  })
}
//  创建
export const create = (data: FormFace) => {
  return request.post({
    url: '/race/score/create',
    data
  })
}
// 查询
export const get = (params: GetFace) => {
  return request.get({
    url: '/race/score/get',
    params
  })
}

//  分页
export const page = (params: PageFace) => {
  return request.get({
    url: '/race/score/page',
    params
  })
}
//  导出
export const exportExcel = (params: PageFace) => {
  return request.get({
    url: '/race/score/export-excel',
    params
  })
}
//  删除
export const del = (params: {id:number}) => {
  return request.delete({
    url: '/race/score/delete',
    params
  })
}