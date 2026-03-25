/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-27 11:19:50
 * @LastEditors: lijiangdong
 * @LastEditTime: 2024-02-06 09:53:11
 * @FilePath: \srwasu-cbec-web\src\api\B2B\campaign\index.ts
 * @Descripttion: P4P外贸直通车
 */


import request from '@/config/axios'


export interface FormFace {  
  id?: number;  
  appTilt?: string;  
  autoUpdate?: string;  
  autoUpdateRule?: string;  
  bidType?: number;  
  bitGrabbingFlow?: string;  
  category?: string;  
  categoryId?: number;  
  clickRate?: number;  
  clickVolume?: number;  
  comId?: number;  
  dayBudget?: number | null;  
  dayBudgetSwitch?: string;  
  exposure?: number;  
  extendedMatch?: string;  
  isAdopt?: string;  
  isInner?: string;  
  isSpuWorkBench?: string;  
  keywordsNum?: number;  
  manualBidding?: string;  
  marketingType?: number;  
  multilingual?: string;  
  premiumCoefficient?: string;  
  productNum?: number;  
  promoteKeywordDos?: string;  
  promoteSpuDos?: string;  
  shieldingWords?: string;  
  smartImg?: string;  
  smartTitle?: string;  
  spend?: number;  
  spendAvg?: number;  
  spendReality?: number;  
  spuRange?: string;  
  state?: string;  
  targetRanking?: string;  
  title?: string;  
  type?: number;  
}
interface PageFace  {  
  pageNo: number;  
  pageSize: number;  
  appTilt?: string;  
  autoUpdate?: string[];  
  autoUpdateRule?: string;  
  bidType?: string;  
  bitGrabbingFlow?: string;  
  category?: string;  
  categoryId?: number;  
  clickRate?: number;  
  clickVolume?: number;  
  comId?: number;  
  dayBudget?: number;  
  dayBudgetSwitch?: string;  
  exposure?: number;  
  extendedMatch?: string;  
  isAdopt?: string;  
  isInner?: string;  
  isSpuWorkBench?: string;  
  keywordsNum?: number;  
  manualBidding?: string;  
  marketingType?: string;  
  multilingual?: string;  
  premiumCoefficient?: string;  
  productNum?: number;  
  promoteKeywordDos?: string;  
  promoteSpuDos?: string;  
  shieldingWords?: string;  
  smartImg?: string;  
  smartTitle?: string;  
  spend?: number;  
  spendAvg?: number;  
  spendReality?: number;  
  spuRange?: string;  
  state?: string;  
  targetRanking?: string;  
  title?: string;  
  type?: string;  
  createTime?: Date[];  
}
// 修改
export const update = (data: FormFace) => {
  return request.put({
    url: '/b2b/promotion/update',
    data
  })
}
//  创建
export const create = (data: FormFace) => {
  return request.post({
    url: '/b2b/promotion/create',
    data
  })
}
// 查询
export const get = (params: {id:number}) => {
  return request.get({
    url: '/b2b/promotion/get',
    params
  })
}
//  分页
export const page = (params: PageFace) => {
  return request.get({
    url: '/b2b/promotion/page',
    params
  })
}
//  导出认证
export const exportExcel = (params: PageFace) => {
  return request.get({
    url: '/b2b/promotion/export-excel',
    params
  })
}
//  删除认证
export const del = (params: {id:number}) => {
  return request.delete({
    url: '/b2b/promotion/delete',
    params
  })
}