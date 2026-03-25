/*
 * @Author: lijiangdong
 * @Date: 2024-02-26 09:30:09
 * @LastEditTime: 2024-02-27 15:55:41
 * @LastEditors: lijiangdong
 * @FilePath: \srwasu-cbec-web\src\api\race\jury\index.ts
 * @Description: 评委关联信息表
 */

import request from '@/config/axios'

export interface FormFace {
  id?: number;
  url: string;
}

export interface PageFace {  
  pageNo: number;  
  pageSize: number;  
}

export const juryPage = (params) => {
  return request.get({
    url:'/race/jury/page',
    params
  })
}
export const juryCreate = (data) => {
  return request.post({
    url:'/race/jury/create',
    data
  })
}
export const juryUpdate = (data) => {
  return request.put({
    url:'/race/jury/update',
    data
  })
}
export const juryDelete = (params) => {
  return request.delete({
    url:'/race/jury/delete',
    params
  })
}

export const getJuryInfo = () => {
  return request.get({
    url: '/race/jury/getJuryInfo'
  })
}
