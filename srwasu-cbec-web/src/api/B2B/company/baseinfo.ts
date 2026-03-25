/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-27 11:19:50
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-02-29 14:25:43
 * @FilePath: baseinfo.ts
 * @Descripttion: 公司基本信息
 */

import request from '@/config/axios'


export interface FormFace  {  
  id?: number;  
  companyName: string;  
  country: string;  
  address: string;  
  area: string;  
  businessModel: string;  
  mainBusiness: string;  
  businessProduct: string;  
  companyRegYear: string;  
  staffNum: string;  
  companyWebsite: string;  
  englishName: string;  
  officeSpace: string;  
  advantages: string;  
  status: number;  
  teamFactoryId: string;  
  customerCase: string;  
  overseasBranch: string;  
  companyLogo: string;  
  companyDetails: string;  
  companyDisplayImage: string;  
  companyExhibition: string;  
  managementModel: string;   
  factorySaveReqVOList?: FactorySaveReqVOList[]; // 使用了可选链，表示此字段可能不存在或为undefined。如果不需要可选，可以移除"?"。  
  companyCustomsCaseSaveReqVOS?: CompanyCustomsCaseSaveReqVO[]; // 使用了可选链，表示此字段可能不存在或为undefined。如果不需要可选，可以移除"?"。  
  overseasBranchSaveReqVOS?: OverseasBranchSaveReqVO[]; // 使用了可选链，表示此字段可能不存在或为undefined。如果不需要可选，可以移除"?"。  
  exhibitionSaveReqVOS?: ExhibitionSaveReqVO[]; // 使用了可选链，表示此字段可能不存在或为undefined。如果不需要可选，可以移除"?"。  
  createTime?: string; // 使用了可选链，表示此字段可能不存在或为undefined。如果不需要可选，可以移除"?"。如果需要非空验证，可以使用非空断言运算符(!)来移除可选链。例如：createTime!。这样如果createTime未定义，TypeScript将会报错。确保在使用前进行非空验证，避免运行时错误。另外，还可以使用TypeScript的类型定义功能来定义复杂类型，例如对象、枚举等。这有助于增强代码的可读性和可维护性。
}

export interface FactorySaveReqVOList {  
  id?: number;  
  comid: number;  
  factoryName: string;  
  contract: string;  
  cooperationYears: number;  
  cooperationAmount: string;  
  detail: string;  
  createTime: string;  
}  
  
interface CompanyCustomsCaseSaveReqVO {  
  createTime: string;  
  updateTime: string;  
  creator: string;  
  updater: string;  
  deleted: boolean;  
  id?: number;  
  comid: number;  
  exportCapacityId: number;  
  customerName: string;  
  country: string;  
  productName: string;  
  yearAmount: string;  
  cooperationImg: string;  
  transactionReceipt: string;  
}  
  
interface OverseasBranchSaveReqVO {  
  createTime: string;  
  updateTime: string;  
  creator: string;  
  updater: string;  
  deleted: boolean;  
  id: number;  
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
  
interface ExhibitionSaveReqVO {  
  createTime: string;  
  updateTime: string;  
  creator: string;  
  updater: string;  
  deleted: boolean;  
  id: number;  
  comid: number;  
  exhibitionName: string;  
  exhibitionYear: number;  
  exhibitionMonth: number;  
  exhibitionCountry: string;  
  exhibitionContent: string;  
  exhibitionImg: string;  
}  
  

interface PageFace {  
  pageNo: number;  
  pageSize: number;  
  companyName: string;  
  country: string;  
  address: string;  
  area: string;  
  businessModel: string;  
  mainBusiness: string;  
  businessProduct: string;  
  companyRegYear: string;  
  staffNum: string;  
  companyWebsite: string;  
  englishName: string;  
  officeSpace: string;  
  advantages: string;  
  status: number;  
  teamFactoryId: string;  
  customerCase: string;  
  overseasBranch: string;  
  companyLogo: string;  
  companyDetails: string;  
  companyDisplayImage: string;  
  companyExhibition: string;  
  managementModel: string;  
  createTime: string; 
}
// 修改
export const update = (data: FormFace) => {
  return request.put({
    url: '/b2b/company/update',
    data
  })
}
//  创建
export const create = (data: FormFace) => {
  return request.post({
    url: '/b2b/company/create',
    data
  })
}
// 查询
export const get = (params: {id:number}) => {
  return request.get({
    url: '/b2b/company/get',
    params
  })
}
//  分页
export const page = (params: PageFace) => {
  return request.get({
    url: '/b2b/company/page',
    params
  })
}
//  导出认证
export const exportExcel = (params: PageFace) => {
  return request.get({
    url: '/b2b/company/export-excel',
    params
  })
}
//  删除认证
export const del = (params: {id:number}) => {
  return request.delete({
    url: '/b2b/company/delete',
    params
  })
}