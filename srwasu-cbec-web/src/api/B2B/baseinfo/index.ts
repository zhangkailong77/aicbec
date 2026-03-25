/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-27 11:19:50
 * @LastEditors: lijiangdong
 * @LastEditTime: 2024-02-19 09:55:12
 * @FilePath: \srwasu-cbec-web\src\api\B2B\baseinfo\index.ts
 * @Descripttion: 产品基本信息
 */


import request from '@/config/axios'


export interface FormFace {  
  id?: number;  
  productCategory?: string;  
  productType?: number;  
  productName?: string;  
  productKeyword?: string;  
  productGroup?: string;  
  productOrigin?: string;  
  productBrand?: string;  
  productSpecificationsType?: number;  
  productSpecificationsColor?: string;  
  productSpecificationsSize?: string;  
  productSpecificationsImg?: string;  
  productDescription?: string;  
  priceUnit?: string;  
  fobPrice?: string;  
  oneBatchPrice?: number;  
  lessQty?: number;  
  paymentType?: number;  
  saleNumber?: number;  
  priceCountry?: string;  
  nationalPricing?: number;  
  priceSaleColor?: string;  
  metalType?: number;  
  color?: string;  
  model?: string;  
  beadColor?: string;  
  otherColor?: string;  
  attribute?: string;  
  projectDiameter?: string;  
  length?: string;  
  width?: string;  
  height?: string;  
  grossWeight?: string;  
  productDelivery?: string;  
  freightTemplate?: number;  
  productPackage?: string;  
  packageImg?: string;  
  sampleServiceSettings?: number;  
  maxSearchNumber?: number;  
  sampleDescription?: string;  
  productTraceability?: number;  
  downstreamPlatforms?: string;  
  downstreamCode?: string;  
  supportFlag?: number;  
  supportContent?: string;  
  privateFlag?: number;  
  targetCountry?: string;  
  status?: number;  
  marketingStatus?: number;  
  productHeadName?: string;  
  productHeadId?: string;  
  productLayering?: number;  
  groundingFlag?: number;  
  monthlyExposure?: string;  
  freightId?: number;  
  maketId?: number;  
  groupId?: number;  
  updateUser?: string;  
  createUser?: string;  
  deleted?: number;
  priceSet?: number;
  nationalFloatPrice?: string;
  samplePrice?: number;
  productCategoryId?: number;
}

export interface PageFace {
  pageNo: number;
  pageSize: number;
  productGroup: string;
  productKeyword: string;
  model: string;
  marketingStatus: number;
  status?: number;
  productCategory: string;

  targetCountry?: string;
  productName?: string;
  productType?: string;
  productOrigin?: string;
  productBrand?: string;
  productSpecificationsType?: string;
  productSpecificationsColor?: string;
  productSpecificationsSize?: string;
  productSpecificationsImg?: string;
  productDescription?: string;
  priceUnit?: string;
  fobPrice?: string;
  oneBatchPrice?: number;
  lessQty?: number;
  paymentType?: string;
  saleNumber?: number;
  priceCountry?: string;
  nationalPricing?: number;
  priceSaleColor?: string;
  metalType?: string;
  color?: string;
  beadColor?: string;
  otherColor?: string;
  attribute?: string;
  projectDiameter?: string;
  length?: string;
  width?: string;
  height?: string;
  grossWeight?: string;
  productDelivery?: string;
  freightTemplate?: number;
  productPackage?: string;
  packageImg?: string;
  sampleServiceSettings?: number;
  maxSearchNumber?: number;
  sampleDescription?: string;
  productTraceability?: number;
  downstreamPlatforms?: string;
  downstreamCode?: string;
  supportFlag?: number;
  supportContent?: string;
  privateFlag?: number;
  productHeadName?: string;
  productHeadId?: string;
  productLayering?: number;
  groundingFlag?: number;
  monthlyExposure?: string;
  freightId?: number;
  maketId?: number;
  groupId?: number;
  createTime?: Date[];
  updateUser?: string;
  createUser?: string;
  productCategoryId?: number;

}
// 修改
export const update = (data: FormFace) => {
  return request.put({
    url: '/b2b/product-info/update',
    data
  })
}
//  创建
export const create = (data: FormFace) => {
  return request.post({
    url: '/b2b/product-info/create',
    data
  })
}
// 查询
export const get = (params: {id:number}) => {
  return request.get({
    url: '/b2b/product-info/get',
    params
  })
}
//  分页
export const page = (params: PageFace) => {
  return request.get({
    url: '/b2b/product-info/page',
    params
  })
}
//  导出认证
export const exportExcel = (params: PageFace) => {
  return request.get({
    url: '/b2b/product-info/export-excel',
    params
  })
}
//  删除认证
export const del = (params: {id:number}) => {
  return request.delete({
    url: '/b2b/product-info/delete',
    params
  })
}
export const batchUpdate = (data: FormFace[]) => {
  return request.put({
    url: '/b2b/product-info/batchUpdate',
    data
  })
}

// 获取产品各种状态统计
export const count = () => {
  return request.get({
    url: '/b2b/product-info/count'
  })
}
