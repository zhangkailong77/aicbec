/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-05-08 09:46:29
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-05-08 09:46:50
 * @FilePath: index.ts
 * @Descripttion: 
 */
import request from '@/config/axios'


export const uploadImgs = (data) => {
  return request.upload({
    url: '/infra/file/upload',
    data,
    request_timeout: 2*60*1000
  })
  
}