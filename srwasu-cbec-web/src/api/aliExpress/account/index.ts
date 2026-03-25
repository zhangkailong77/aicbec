/*
 * @Author: zuoben 1214237256@qq.com
 * @Date: 2024-01-25 09:55:29
 * @LastEditors: zuoben 1214237256@qq.com
 * @LastEditTime: 2024-03-01 15:38:38
 * @FilePath: \srwasu-cbec-web\src\api\aliExpress\account\index.ts
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
import request from '@/config/axios'

export interface AccountRespVo {
  id: number
  swiftCode: string
  accountName: string
  bankAccount: string
}

// 收款提现-获取当前用户所有账户信息
export const getAccount = () => {
  return request.get({ url: '/aliexpress/account/getAccount' })
}

// 收款提现-获取不同种类具体账户
export const getAccountList = (type) => {
  return request.get({ url: 'aliexpress/account/getAccountList/' + type })
}

// 收款提前-创建账户
export const accountCreated = (params) => {
  return request.post({ url: '/aliexpress/account/create', data: params })
}

// 收款提现-修改账户
export const accountUpdate = (params) => {
  return request.put({ url: '/aliexpress/account/update', data: params })
}

// 收款提现-删除账户
export const accountDelete = (id) => {
  return request.get({ url: '/aliexpress/account/delete/' + id })
}

// 收款提现-获取详情
export const accountGet = (params) => {
  return request.get({ url: '/aliexpress/account/get', params })
}

// 收款提现-提现
export const accountWithdraw = (id, amount) => {
  return request.get({ url: '/aliexpress/account/accountWithdraw/' + id + '/' + amount })
}


// 获得速卖通-获取当前登录的卖家信息
export const getStoreInfo = () => {
  return request.get({ url: '/aliexpress/seller-info/storeInfo' })
}

export const updateStoreInfo = (params) => {
  return request.put({ url: '/aliexpress/seller-info/update', data: params})
}
export const createStoreInfo = (params) => {
  return request.post({ url: '/aliexpress/seller-info/create', data: params})
}