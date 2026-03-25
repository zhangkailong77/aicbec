/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-02-27 14:20:03
 * @LastEditors: lijiangdong
 * @LastEditTime: 2024-02-28 11:25:49
 * @FilePath: \srwasu-cbec-web\src\api\race\counts\index.ts
 * @Descripttion: 
 */
import request from '@/config/axios'

// 获得每日练习选手数量
export const countsGet2 = () => {
  return request.get({
    url: '/race/counts/get2'

  })
}
// 获得每月练习选手数量
export const countsGet1 = () => {
  return request.get({
    url: '/race/counts/get1'

  })
}

// 参赛选手练习时间分页
export const countsPage = (params) => {
  return request.get({
    url: '/race/counts/page',
    params
  })
}

// 参赛选手练习时间分页
export const countsCreate = (data) => {
  return request.post({
    url: '/race/counts/create',
    data
  })
}