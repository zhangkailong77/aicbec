/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-27 11:42:14
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-01-27 14:10:10
 * @FilePath: index.ts
 * @Descripttion: 商机-报价单关系
 */
import request from '@/config/axios'


export interface FormFace  {  
  id: number;  
  rfqPriceQuotationIds: string;  
  businessOpportunityId: number;  
  createDate: Date;  
}
interface PageFace {  
  pageNo: number;  
  pageSize: number;  
  rfqPriceQuotationIds: string;  
  businessOpportunityId: number;  
  createDate: Date[];  
}
// 修改
export const update = (data: FormFace) => {
  return request.put({
    url: '/b2b/opportunity-quotation/update',
    data
  })
}
//  创建
export const create = (data: FormFace) => {
  return request.post({
    url: '/b2b/opportunity-quotation/create',
    data
  })
}
// 查询
export const get = (params: {id:number}) => {
  return request.get({
    url: '/b2b/opportunity-quotation/get',
    params
  })
}
//  分页
export const page = (params: PageFace) => {
  return request.get({
    url: '/b2b/opportunity-quotation/page',
    params
  })
}
//  导出认证
export const exportExcel = (params: PageFace) => {
  return request.get({
    url: '/b2b/opportunity-quotation/export-excel',
    params
  })
}
//  删除认证
export const del = (params: {id:number}) => {
  return request.delete({
    url: '/b2b/opportunity-quotation/delete',
    params
  })
}