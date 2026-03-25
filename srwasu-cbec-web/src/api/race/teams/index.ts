/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-02-26 18:32:34
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-02-27 10:26:09
 * @FilePath: index.ts
 * @Descripttion: 
 */
import request from '@/config/axios'
// 团队分布
export const teamsChart = () => {
  return request.get({
    url:'/race/teams/getIndex'
  })
}


