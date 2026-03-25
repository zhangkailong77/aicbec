/*
 * @Author: lijiangdong
 * @Date: 2024-02-26 10:55:50
 * @LastEditTime: 2024-02-26 11:49:26
 * @LastEditors: lijiangdong
 * @FilePath: \srwasu-cbec-web\src\api\race\teamMenbers\index.ts
 * @Description: 参赛队员关联表
 */



import request from '@/config/axios'

export interface FormFace {
  id?: number;
  uid?: number;
  phone: string;
  nickname: string;
  type: number;
  classes: string;
}

export interface PageFace {  
  pageNo: number;  
  pageSize: number;
  id?: number;
  uid?: number;
  phone?: string;
  nickname?: string;
  type?: number;
  classes?: string;
}


// 修改
export const update = (data: FormFace) => {
  return request.put({
    url: '/race/team-menbers/update',
    data
  })
}
//  创建
export const create = (data: FormFace) => {
  return request.post({
    url: '/race/team-menbers/create',
    data
  })
}
// 查询
export const get = (params: {id:number}) => {
  return request.get({
    url: '/race/team-menbers/get',
    params
  })
}

// 查询详细信息
export const getTeamInfo = () => {
  return request.get({
    url: '/race/team-menbers/getTeamInfo'
  })
}

//  分页
export const page = (params: PageFace) => {
  return request.get({
    url: '/race/team-menbers/page',
    params
  })
}
//  导出
export const exportExcel = (params: PageFace) => {
  return request.get({
    url: '/race/team-menbers/export-excel',
    params
  })
}
//  删除
export const del = (params: {id:number}) => {
  return request.delete({
    url: '/race/team-menbers/delete',
    params
  })
}