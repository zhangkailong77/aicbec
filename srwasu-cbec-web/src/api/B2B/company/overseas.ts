/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-27 11:19:50
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-02-01 10:04:40
 * @FilePath: overseas.ts
 * @Descripttion: 海外办事处
 */

import request from '@/config/axios'


export interface FormFace  {  
  id?: number;  
  comid: number;  
  exportCapacityId: number;  
  country: string;  
  province: string;  
  city: string;  
  streetAddress: string;  
  contactTel: string;  
  functional: string;  
  personInCharge: string;  
  workPersonNum: number;  
  leaseCertificateImg: string;  
  officeImg: string;  
}
interface PageFace {  
  pageNo: number;  
  pageSize: number;  
  comid: number;  
  exportCapacityId: number;  
  country: string;  
  province: string;  
  city: string;  
  streetAddress: string;  
  contactTel: string;  
  functional: string;  
  personInCharge: string;  
  workPersonNum: number;  
  leaseCertificateImg: string;  
  officeImg: string;  
  createTime: string[]; // 注意这里是字符串数组 
}
// 修改
export const update = (data: FormFace[]) => {
  return request.put({
    url: '/b2b/company-overseas-branch/update',
    data
  })
}
//  创建
export const create = (data: FormFace[]) => {
  return request.post({
    url: '/b2b/company-overseas-branch/create',
    data
  })
}
// 查询
export const get = (params: {ids:string}) => {
  return request.get({
    url: '/b2b/company-overseas-branch/get',
    params
  })
}
//  分页
export const page = (params: PageFace) => {
  return request.get({
    url: '/b2b/company-overseas-branch/page',
    params
  })
}
//  导出认证
export const exportExcel = (params: PageFace) => {
  return request.get({
    url: '/b2b/company-overseas-branch/export-excel',
    params
  })
}
//  删除认证
export const del = (params: {id:number}) => {
  return request.delete({
    url: '/b2b/company-overseas-branch/delete',
    params
  })
}