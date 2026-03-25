/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-27 11:19:50
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-01-27 14:08:52
 * @FilePath: index.ts
 * @Descripttion: rfq商机信息
 */


import request from '@/config/axios'


export interface FormFace {  
  id: number;  
  comid: number;  
  productName: string;  
  content: string;  
  quotationSeat: number;  
  surplusQuotationSeat: number;  
  categoryIds: string;  
  categoryNames: string;  
  purchaseType: string;  
  purchaseTypeOrther: string;  
  purchaseTypeCustomized: string;  
  purchaseTypeCustomizedOrther: string;  
  purchaseObjective: string;  
  purchaseObjectiveOrther: string;  
  num: number;  
  pieces: string;  
  tradeTerms: string;  
  maxBudget: number;  
  priceType: number;  
  details: string;  
  files: string;  
  filesTwo: string;  
  mail: string;  
  destinationCountryId: number;  
  destinationCountry: string;  
  destinationCountryImg: string;  
  deliveryDay: number;  
  status: number;  
  integrity: number;  
  payType: number;  
  whiteNo: string;  
  companyName: string;  
  email: string;  
  companyTel: string;  
  personCharge: string;  
  personImg: string;  
  sign: number;  
  isExist: number;  
  overTime: Date; // Assuming the overTime is a date. Adjust accordingly if not.  
  personalName: string;  
  avatar: string;  
}
interface PageFace {  
  pageNo: number;  
  pageSize: number;  
  comid: number;  
  productName: string;  
  content: string;  
  quotationSeat: number;  
  surplusQuotationSeat: number;  
  categoryIds: string;  
  categoryNames: string;  
  purchaseType: string;  
  purchaseTypeOrther: string;  
  purchaseTypeCustomized: string;  
  purchaseTypeCustomizedOrther: string;  
  purchaseObjective: string;  
  purchaseObjectiveOrther: string;  
  num: number;  
  pieces: string;  
  tradeTerms: string;  
  maxBudget: number;  
  priceType: number;  
  details: string;  
  files: string;  
  filesTwo: string;  
  mail: string;  
  destinationCountryId: number;  
  destinationCountry: string;  
  destinationCountryImg: string;  
  deliveryDay: number;  
  status: number;  
  integrity: number;  
  payType: number;  
  whiteNo: string;  
  companyName: string;  
  email: string;  
  companyTel: string;  
  personCharge: string;  
  personImg: string;  
  sign: number;  
  isExist: number;  
  createTime: Date[]; // Assuming the createTime and overTime are arrays of dates. Adjust accordingly if not.  
  overTime: Date[]; // Assuming the createTime and overTime are arrays of dates. Adjust accordingly if not.  
  personalName: string;  
  avatar: string;  
}
// 修改
export const update = (data: FormFace) => {
  return request.put({
    url: '/b2b/business-opportunity/update',
    data
  })
}
//  创建
export const create = (data: FormFace) => {
  return request.post({
    url: '/b2b/business-opportunity/create',
    data
  })
}
// 查询
export const get = (params: {id:number}) => {
  return request.get({
    url: '/b2b/business-opportunity/get',
    params
  })
}
//  分页
export const page = (params: PageFace) => {
  return request.get({
    url: '/b2b/business-opportunity/page',
    params
  })
}
//  导出认证
export const exportExcel = (params: PageFace) => {
  return request.get({
    url: '/b2b/business-opportunity/export-excel',
    params
  })
}
//  删除认证
export const del = (params: {id:number}) => {
  return request.delete({
    url: '/b2b/business-opportunity/delete',
    params
  })
}