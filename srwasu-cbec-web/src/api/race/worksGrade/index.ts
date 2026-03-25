/*
 * @Author: lijiangdong
 * @Date: 2024-02-26 10:55:50
 * @LastEditTime: 2024-02-27 16:34:41
 * @LastEditors: lijiangdong
 * @FilePath: \srwasu-cbec-web\src\api\race\worksGrade\index.ts
 * @Description: 作品评分表
 */

import request from '@/config/axios'

export interface FormFace {
  id?: number;
  workId?: number;
  type?: number;
  teamName?: string;
  teamId?: number;
  url?: string;
  scheduleId?: number;
  name?: string;
  grade?: number;
  juryId?: number;
  gradePoint?: string;
  pdfScore?: string;
  comments?: string;
}

export interface PageFace {
  pageNo: number;
  pageSize: number;
  id?: number;
  workId?: number;
  teamName?: string;
  type?: number;
  teamId?: number;
  url?: string;
  scheduleId?: number;
  name?: string;
  grade?: number;
  juryId?: number;
  gradePoint?: string;
  pdfScore?: string;
}

// 修改
export const update = (data: FormFace) => {
  return request.put({
    url: '/race/works-grade/update',
    data
  })
}
//  创建
export const create = (data: FormFace) => {
  return request.post({
    url: '/race/works-grade/create',
    data
  })
}
// 查询
export const get = (params: {id:number}) => {
  return request.get({
    url: '/race/works-grade/get',
    params
  })
}

//  分页
export const page = (params: PageFace) => {
  return request.get({
    url: '/race/works-grade/page',
    params
  })
}
//  导出
export const exportExcel = (params: PageFace) => {
  return request.get({
    url: '/race/works-grade/export-excel',
    params
  })
}
//  删除
export const del = (params: {id:number}) => {
  return request.delete({
    url: '/race/works-grade/delete',
    params
  })
}
//  查询队伍分页
export const teamPage = (params: PageFace) => {
  return request.get({
    url: '/race/works-grade/teamPage',
    params
  })
}
