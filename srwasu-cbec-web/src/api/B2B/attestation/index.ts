/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-27 09:59:29
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-05-07 15:13:27
 * @FilePath: index.ts
 * @Descripttion: AV认证
 */
import request from '@/config/axios'


export interface FormFace {  
  id?: number;  
  email: string;  
  comid: number;  
  enterpriseRegName: string;  
  enterpriseRegEnglishName: string;  
  regCountry: string;  
  address: string;  
  addressEnglish: string;  
  regCapitalMoneyType: string;  
  regCapitalMoney: number;  
  legalPerson: string;  
  legalPersonEnglish: string;  
  licenseStartTime: string;  
  licenseEnTime: string;  
  businessLicenseImg: string;  
  businessCountry: string;  
  businessAddress: string;  
  businessAddressEnglish: string;  
  uploadBusinessSiteCertificate: string;  
  lessor: number;  
  tenantry: number;  
  leaseCertificate: string;  
  certifierName: string;  
  certifierNameEnglish: string;  
  certifierSex: number;  
  cardType: string;  
  cardNumber: string;  
  certifierPhone: string;  
  certifierTel: string;  
  certifierEmail: string;  
  certifierPosition: string;  
  department: string;  
  certifierPositionEnglish: string;  
  departmentEnglish: string;  
  companyType:string;
}
export interface PageFace {  
  pageNo: number;  
  pageSize: number;  
  email: string;  
  comid: number;  
  enterpriseRegName: string;  
  enterpriseRegEnglishName: string;  
  regCountry: string;  
  address: string;  
  addressEnglish: string;  
  regCapitalMoneyType: string;  
  regCapitalMoney: number;  
  legalPerson: string;  
  legalPersonEnglish: string;  
  licenseStartTime: string;  
  licenseEnTime: string;  
  businessLicenseImg: string;  
  businessCountry: string;  
  businessAddress: string;  
  businessAddressEnglish: string;  
  uploadBusinessSiteCertificate: string;  
  lessor: number;  
  tenantry: number;  
  leaseCertificate: string;  
  certifierName: string;  
  certifierNameEnglish: string;  
  certifierSex: number;  
  cardType: string;  
  cardNumber: string;  
  certifierPhone: string;  
  certifierTel: string;  
  certifierEmail: string;  
  certifierPosition: string;  
  department: string;  
  certifierPositionEnglish: string;  
  departmentEnglish: string;  
  createTime: string;  
}
//  b2b-AV认证
// 修改
export const update = (data: FormFace) => {
  return request.put({
    url: '/b2b/registration-info/update',
    data
  })
}
//  创建
export const create = (data: FormFace) => {
  return request.post({
    url: '/b2b/registration-info/create',
    data
  })
}
// 查询
export const get = () => {
  return request.get({
    url: '/b2b/registration-info/get'
  })
}
//  分页认证
export const page = (params: PageFace) => {
  return request.get({
    url: '/b2b/registration-info/page',
    params
  })
}
//  导出认证
export const exportExcel = (params: PageFace) => {
  return request.get({
    url: '/b2b/registration-info/export-excel',
    params
  })
}
//  删除认证
export const del = (params: {id:number}) => {
  return request.delete({
    url: '/b2b/registration-info/delete',
    params
  })
}

export const uploadImgs = (data,caballck) => {
  return request.upload({
    url: '/infra/file/upload',
    data,
    onUploadProgress: (e) => {
      caballck && caballck(e)
    }
  })
  
}

export const sellerInfoGet = () => {
  return request.get({
    url: '/shopee/seller-info/page'
  })
}
export const sellerAmazonInfoGet = () => {
  return request.get({
    url: '/amazon/seller-info/page'
  })
}
export const sellerOzonInfoGet = () => {
  return request.get({
    url: '/shopee/seller-info/page'
  })
}
export const sellerInfoDeleted = (id) => {
  return request.get({
    url: '/shopee/seller-info/page',
     params: { id }
  })
}
export const sellerInfoAmazonDeleted = (id) => {
  return request.get({
    url: '/shopee/seller-info/page',
    params: { id }
  })
}
export const sellerInfoOzonDeleted = (id) => {
  return request.get({
    url: '/shopee/seller-info/page',
    params: { id }
  })
}