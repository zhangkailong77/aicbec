/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-27 11:24:58
 * @LastEditors: lijiangdong
 * @LastEditTime: 2024-02-06 17:05:24
 * @FilePath: \srwasu-cbec-web\src\api\B2B\campaign\keyword.ts
 * @Descripttion: P4P外贸直通车关键字
 */



import request from '@/config/axios'

export interface FormFace {  
  id: number;  
  clickRate: number;  
  competitivePower: number;  
  cost: number;  
  exposure: number;  
  heat: number;  
  hits: number;  
  keyword: string;  
  offer: number;  
  offerAvg: number;  
  promoteId: number;  
  ranking: number;  
  rankingAvg: number;  
  score: number;  
  spuNum: number;  
  state: number;  
}
interface PageFace {  
  pageNo: number;  
  pageSize: number;  
  id?: number[];  
  clickRate?: number;  
  competitivePower?: number;  
  cost?: number;  
  exposure?: number;  
  heat?: number;  
  hits?: number;  
  keyword?: string;  
  offer?: number;  
  offerAvg?: number;  
  promoteId?: number;  
  ranking?: number;  
  rankingAvg?: number;  
  score?: number;  
  spuNum?: number;  
  state?: number;  
  createTime?: Date[];  
}
// 修改
export const update = (data: FormFace) => {
  return request.put({
    url: '/b2b/promotion-keywords/update',
    data
  })
}
//  创建
export const create = (data: FormFace) => {
  return request.post({
    url: '/b2b/promotion-keywords/create',
    data
  })
}
// 查询
export const get = (params: {id:number}) => {
  return request.get({
    url: '/b2b/promotion-keywords/get',
    params
  })
}
//  分页
export const page = (params: PageFace) => {
  return request.get({
    url: '/b2b/keywords-data/page',
    params
  })
}
//  导出认证
export const exportExcel = (params: PageFace) => {
  return request.get({
    url: '/b2b/promotion-keywords/export-excel',
    params
  })
}
//  删除认证
export const del = (params: {id:number}) => {
  return request.delete({
    url: '/b2b/promotion-keywords/delete',
    params
  })
}