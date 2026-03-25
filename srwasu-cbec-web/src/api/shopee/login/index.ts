/*
 * @Author: zuoben 1214237256@qq.com
 * @Date: 2024-01-25 09:55:29
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-22 16:19:02
 * @FilePath: index.ts
 * @Description: 店铺信息
 */
import request from '@/config/axios'

// 账号注册
export const loginCreate = (params) => {
  return request.post({ url: '/shopee/login/create', data: params })
}

// 账号登录
export const loginGet = (params) => {
  return request.get({ url: '/shopee/login/get', data: params })
}

// 店铺注册
export const sellerInfoCreate = (params) => {
  return request.post({ url: '/shopee/seller-info/create', data: params })
}

export const storeGet = () => {
  return request.get({ url: '/shopee/store/get' })
}
export const storePage = (params) => {
  return request.get({ url: '/shopee/store/page',params })
}
export const storeUpdate = (params) => {
  return request.put({ url: '/shopee/store/update', data: params })
}


// // 图片银行上传图片
// export const imageBankGroupCreate = (params) => {
//   return request.post({ url: '/aliexpress/image-bank-group/create', data: params })
// }

// // 图片银行上传图片
// export const imageBankInfoCreate = (params) => {
//   return request.post({ url: '/aliexpress/image-bank-info/create', data: params })
// }

// // 删除图片银行分组
// export const imageBankGroupDelete = (id) => {
//   return request.get({ url: '/aliexpress/image-bank-group/delete/' + id })
// }

// // 批量删除图片银行分组
// export const imageBankGroupDeleteBatch = (params) => {
//   return request.post({ url: '/aliexpress/image-bank-info/deleteBatch', data: params })
// }

// // 图片银行文件夹图片查询
// export const getImageBankInfoPage = (params) => {
//   return request.post({ url: '/aliexpress/image-bank-info/page', data: params })
// }

// // 附件上传
// export const uploadFile = (params, progress) => {
//   return request.upload({ url: '/infra/file/uploadFile', data: params, onUploadProgress: progress })
// }

// // TikTok
// export const queryProdectPage = (params) => {
//   return request.get({ url: '/tiktok/product/page', params })
// }

// export const queryProdecCreate = (params) => {
//   return request.post({ url: '/tiktok/product/create', data: params })
// }
// export const queryProdectUpdate = (params) => {
//   return request.post({ url: '/tiktok/product/Update', data: params })
// }
// export const queryProdectGet = (id) => {
//   return request.get({ url: '/tiktok/product/get/' + id })
// }
// export const queryProdectDelete = (params) => {
//   return request.delete({ url: '/tiktok/product/delete', params })
// }



// // 运费模板
// export const getTemplateQueryFreightTemplates = () => {
//   return request.get({ url: '/aliexpress/freight-template/queryFreightTemplates' })
// }

// // 运费模板删除
// export const templateDelete = (id) => {
//   return request.get({ url: '/aliexpress/freight-template/delete/' + id })
// }

// // 运费模板查询详情
// export const templateGet = (id) => {
//   return request.get({ url: '/aliexpress/freight-template/get/' + id })
// }

// // 运费模板设为默认
// export const freightSetDefault = (id, defaultStr) => {
//   return request.get({
//     url: '/aliexpress/freight-template/freightSetDefault/' + id + '/' + defaultStr
//   })
// }

// // 运费模板新增
// export const freightTemplateCreate = (params) => {
//   return request.post({ url: '/aliexpress/freight-template/create', data: params })
// }

// // 运费模板新增
// export const freightTemplateUpdate = (params) => {
//   return request.put({ url: '/aliexpress/freight-template/update', data: params })
// }

// // 查询产品分页
// export const getGoodsPage = (params) => {
//   return request.post({ url: '/aliexpress/goods/page', data: params })
// }

// // 获取产品详情
// export const goodsGet = (id) => {
//   return request.get({ url: '/aliexpress/goods/get/' + id })
// }

// // 产品单个删除
// export const goodsDelete = (id) => {
//   return request.get({ url: '/aliexpress/goods/delete/' + id })
// }
// // 产品批量删除
// export const goodsBatchDeleted = (params) => {
//   return request.post({ url: '/aliexpress/goods/batchDeleted/', data: params })
// }
// // 编辑产品
// export const goodsUpdate = (params) => {
//   return request.put({ url: '/aliexpress/goods/update', data: params })
// }

// // 发布产品
// export const goodsCreate = (params) => {
//   return request.post({ url: '/aliexpress/goods/create', data: params })
// }

// // 设置产品是否上架
// export const productOnOffShelf = (id, state) => {
//   return request.get({ url: '/aliexpress/goods/productOnOffShelf/' + id + '/' + state })
// }

// // 设置产品是否橱窗推荐
// export const productWindowRecommend = (id, state) => {
//   return request.get({ url: '/aliexpress/goods/productWindowRecommend/' + id + '/' + state })
// }

// // 获取商品类别树
// export const getTree = (params) => {
//   return request.get({ url: '/aliexpress/goods-category/getTree', params })
// }
