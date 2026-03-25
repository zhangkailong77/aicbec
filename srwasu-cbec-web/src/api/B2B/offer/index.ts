/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-27 11:08:02
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-01-27 14:10:04
 * @FilePath: index.ts
 * @Descripttion: rfq市场报价价格信息
 */


import request from '@/config/axios'


export interface FormFace {  
  id: number;  
  productName: string;  
  productCode: string;  
  productInfo: string;  
  productImgUrl: string;  
  shippingTerms: string;  
  port: string;  
  period: string;  
  unit: string;  
  numberUnit: string;  
  payType: number;  
  intervalPrice: number;  
  createDate: string;  
}
interface PageFace {  
  pageNo: number;  
  pageSize: number;  
  productName: string;  
  productCode: string;  
  productInfo: string;  
  productImgUrl: string;  
  shippingTerms: string;  
  port: string;  
  period: string;  
  unit: string;  
  numberUnit: string;  
  payType: string; // 修改了 payType 的类型为 string  
  intervalPrice: string; // 修改了 intervalPrice 的类型为 string  
  createDate: string[]; // 保持不变，表示创建日期的字符串数组  
}
// 修改
export const update = (data: FormFace) => {
  return request.put({
    url: '/b2b/rfq-maket-price/update',
    data
  })
}
//  创建
export const create = (data: FormFace) => {
  return request.post({
    url: '/b2b/rfq-maket-price/create',
    data
  })
}
// 查询
export const get = (params: {id:number}) => {
  return request.get({
    url: '/b2b/rfq-maket-price/get',
    params
  })
}
//  分页
export const page = (params: PageFace) => {
  return request.get({
    url: '/b2b/rfq-maket-price/page',
    params
  })
}
//  导出认证
export const exportExcel = (params: PageFace) => {
  return request.get({
    url: '/b2b/rfq-maket-price/export-excel',
    params
  })
}
//  删除认证
export const del = (params: {id:number}) => {
  return request.delete({
    url: '/b2b/rfq-maket-price/delete',
    params
  })
}