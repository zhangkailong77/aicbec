/*
 * @Author: zuoben 1214237256@qq.com
 * @Date: 2024-01-25 09:55:29
 * @LastEditors: zuoben 1214237256@qq.com
 * @LastEditTime: 2024-04-18 15:00:38
 * @Description: 店铺信息
 */
import request from '@/config/axios'

// 获取地址
export const reqAddress = (params) => {
  return request.get({ url: '/shopee/address/page', params  })
}

// 添加地址
export const reqAddAddress = (params) => {
  return request.post({ url: '/shopee/address/create', data: params  })
}

// 更新地址
export const reqUpdateAddress = (params) => {
  return request.put({ url: '/shopee/address/update', data: params  })
}

// 删除地址
export const reqDeleteAddress = (id) => {
  return request.delete({ url: `/shopee/address/delete?id=${id}` })
}

// 删除地址
export const reqGetAddress = (id) => {
  return request.get({ url: `/shopee/address/get?id=${id}` })
}
