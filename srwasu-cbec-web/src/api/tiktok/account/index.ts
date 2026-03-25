/*
 * @Author: DaiJiaMing 852863600@qq.com
 * @Date: 2024-04-23 11:29:09
 * @LastEditors: DaiJiaMing 852863600@qq.com
 * @LastEditTime: 2024-04-24 17:29:11
 * @FilePath: index.ts
 * @Descripttion: 
 */
import request from '@/config/axios'
const userInfo = localStorage.getItem('tiktok-userInfo')
const sellerId = userInfo ? JSON.parse(userInfo).id : ''

// 商家信息
export const reqUserInfo = () => {
  return request.get({ url: `/tiktok/sellers/get?id=${sellerId}`})
}

export const updateUserInfo = (params) => {
  return request.put({ url: `/tiktok/sellers/update`, data: { sellerId, ...params} })
}

// 地址管理
export const reqAddRess = (params) => {
  return request.get({ url: `/tiktok/warehouses/page`, params: { sellerId, ...params} })
}

export const addAddRess = (params) => {
  return request.post({ url: `/tiktok/warehouses/create`, data: { sellerId, ...params} })
}

export const updateAddRess = (params) => {
  return request.put({ url: `/tiktok/warehouses/update`, data: { sellerId, ...params} })
}

// 卖方资格
export const addSeller = (params) => {
  return request.post({ url: `/tiktok/seller-application/create`, data: { sellerId, ...params} })
}

export const reqSellerPage = (params) => {
  return request.get({ url: `/tiktok/seller-application/page`, params: { sellerId, ...params} })
}

export const updateSeller = (params) => {
  return request.put({ url: `/tiktok/seller-application/update`, data: { sellerId, ...params} })
}

// 品牌资格
export const addBrand = (params) => {
  return request.post({ url: `/tiktok/brand-application/create`, data: { sellerId, ...params} })
}

export const reqBrandPage = (params) => {
  return request.get({ url: `/tiktok/brand-application/page`, params: { sellerId, ...params} })
}

export const updateBrand = (params) => {
  return request.put({ url: `/tiktok/brand-application/update`, data: { sellerId, ...params} })
}

export const deleteBrand = (id) => {
  return request.delete({ url: `/tiktok/brand-application/delete?id=${id}` })
}

// 类别资格
export const addCategory = (data) => {
  return request.post({ url: `/tiktok/category-application/create`, data: { sellerId, categoryApplicationDetailDOList: data} })
}

export const reqCategoryPage = (params) => {
  return request.get({ url: `/tiktok/category-application/page`, params: { sellerId, ...params} })
}

export const updateCategory = (params) => {
  return request.put({ url: `/tiktok/category-application/update`, data: { sellerId, ...params} })
}

export const deleteCategory = (id) => {
  return request.delete({ url: `/tiktok/category-application/delete?id=${id}` })
}
