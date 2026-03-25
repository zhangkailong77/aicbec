/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-27 11:08:02
 * @LastEditors: lijiangdong
 * @LastEditTime: 2024-02-19 10:41:21
 * @FilePath: \srwasu-cbec-web\src\api\B2B\inquiry\category.ts
 * @Descripttion: 类目数据
 */


import request from '@/config/axios'

export interface FormFace   {  
  id: number;  
  keywords: string;  
  startTime: string;  
  endTime: string;  
  comid: number;  
  title: string;  
  englishName: string;  
  parentId: number;  
  iconUrl: string;  
  picUrl: string;  
  level: number;  
  sortId: number;  
  isRecommend: number;  
  description: string;  
  gmtUpdate: Date;  
  gmtCreate: Date;  
  children: string;  
  spuList: string;  
}
interface PageFace   {  
  pageNo: number;  
  pageSize: number;  
  keywords: string;  
  startTime: string;  
  endTime: string;  
  comid: number;  
  title: string;  
  englishName: string;  
  parentId: number;  
  iconUrl: string;  
  picUrl: string;  
  level: number;  
  sortId: number;  
  isRecommend: number;  
  description: string;  
  gmtUpdate: Date;  
  gmtCreate: Date;  
  children: string;  
  spuList: string;  
}



// 修改
export const update = (data: FormFace) => {
  return request.put({
    url: '/b2b/industry-info/update',
    data
  })
}
//  创建
export const create = (data: FormFace) => {
  return request.post({
    url: '/b2b/industry-info/create',
    data
  })
}
// 查询
export const get = (params) => {
  return request.get({
    url: '/b2b/industry-info/get',
    params
  })
}
//  分页
export const page = (params: PageFace) => {
  return request.get({
    url: '/b2b/industry-info/page',
    params
  })
}
//  导出认证
export const exportExcel = (params: PageFace) => {
  return request.get({
    url: '/b2b/industry-info/export-excel',
    params
  })
}
//  删除认证
export const del = (params: {id:number}) => {
  return request.delete({
    url: '/b2b/industry-info/delete',
    params
  })
}

// 经常使用的类目
export const getRecommendCategory = () => {
  return request.get({
    url: '/b2b/industry-info/getRecommendCategory'
  })
}

// 获取类目及父类目详情
export const getIndustry = (params: {id:string}) => {
  return request.get({
    url: '/b2b/industry-info/getIndustry',
    params
  })
}