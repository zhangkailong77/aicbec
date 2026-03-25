/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-27 11:19:50
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-02-29 14:26:35
 * @FilePath: capacity.ts
 * @Descripttion: 公司外贸出口能力
 */


import request from '@/config/axios'

export interface FormFace  {  
  id?: number;  
  comid: number;  
  salesAmount: string;  
  exportRatio: string;  
  topProportion: string;  
  proportion: string;  
  exportYears: number;  
  isAddCaseCustomers: number;  
  departmentStaff: string;  
  isCross: number;  
  researchNum: string;  
  qualityTestingNum: string;  
  exportType: number;  
  registrationNo: string;  
  registrationCompanyEnglishName: string;  
  registrationImg: string;  
  exportPort: string;  
  leadTime: number;  
  isOverseasBranch: number;  
  deliveryTerms: string;  
  paymentCurrency: string;  
  payType: string; // 注意这里是字符串类型，不是数字类型  
  language: string;   
}
interface PageFace {  
  pageNo: number;  
  pageSize: number;  
  comid: number;  
  salesAmount: string;  
  exportRatio: string;  
  topProportion: string;  
  proportion: string;  
  exportYears: number;  
  isAddCaseCustomers: number;  
  departmentStaff: string;  
  isCross: number;  
  researchNum: string;  
  qualityTestingNum: string;  
  exportType: number;  
  registrationNo: string;  
  registrationCompanyEnglishName: string;  
  registrationImg: string;  
  exportPort: string;  
  leadTime: number[]; // 注意这里是数字数组  
  isOverseasBranch: number;  
  deliveryTerms: string;  
  paymentCurrency: string;  
  payType: string; // 注意这里是字符串类型，不是数字类型  
  language: string;  
  createTime: string; // 注意这里是字符串类型，不是字符串数组  
}
// 修改
export const update = (data: FormFace[]) => {
  return request.put({
    url: '/b2b/company-export-capacity/update',
    data
  })
}
//  创建
export const create = (data: FormFace) => {
  return request.post({
    url: '/b2b/company-export-capacity/create',
    data
  })
}
// 查询
export const get = (params: {ids:string}) => {
  return request.get({
    url: '/b2b/company-export-capacity/get',
    params
  })
}
//  分页
export const page = (params: PageFace) => {
  return request.get({
    url: '/b2b/company-export-capacity/page',
    params
  })
}
//  导出认证
export const exportExcel = (params: PageFace) => {
  return request.get({
    url: '/b2b/company-export-capacity/export-excel',
    params
  })
}
//  删除认证
export const del = (params: {id:number}) => {
  return request.delete({
    url: '/b2b/company-export-capacity/delete',
    params
  })
}