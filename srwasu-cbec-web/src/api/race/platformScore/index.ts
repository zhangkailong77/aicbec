/*
 * @Author: lijiangdong
 * @Date: 2024-02-26 10:55:50
 * @LastEditTime: 2024-02-27 09:56:29
 * @LastEditors: lijiangdong
 * @FilePath: \srwasu-cbec-web\src\api\race\platformScore\index.ts
 * @Description: 平台操作得分
 */

import request from '@/config/axios'

export interface FormFace {
  id?: number;
  type?: number;
  teamId: number;
  grade?: number;
  scheduleId: number;
}

export interface PageFace {  
  pageNo: number;  
  pageSize: number;
  id?: number;
  type?: number;
  teamId?: number;
  grade?: number;
  scheduleId?: number;
}

// 修改
export const update = (data: FormFace) => {
  return request.put({
    url: '/race/platform-score/update',
    data
  })
}
//  创建
export const create = (data: FormFace) => {
  return request.post({
    url: '/race/platform-score/create',
    data
  })
}
//  更新平台得分
export const updateStatus = (data: FormFace) => {
  return request.post({
    url: '/race/platform-score/updateStatus',
    data
  })
}
export const evaluateAI = (data: { teamId: number; scheduleId: number }) => {
  return request.post({
    url: "/race/platform-score/evaluate-ai",
    data
  });
};
// 查询
export const get = (params: {id:number}) => {
  return request.get({
    url: '/race/platform-score/get',
    params
  })
}

//  分页
export const page = (params: PageFace) => {
  return request.get({
    url: '/race/platform-score/page',
    params
  })
}
//  导出
export const exportExcel = (params: PageFace) => {
  return request.get({
    url: '/race/platform-score/export-excel',
    params
  })
}
//  删除
export const del = (params: {id:number}) => {
  return request.delete({
    url: '/race/platform-score/delete',
    params
  })
}