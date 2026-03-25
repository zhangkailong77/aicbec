import request from '@/config/axios'

// 查询Notices管理列表
export const getNoticesPage = async (params) => {
  return await request.get({ url: `/race/notices/page`, params })
}

// 查询Notices管理详情
export const getNotices = async (id: number) => {
  return await request.get({ url: `/race/notices/get?id=` + id })
}

// 新增Notices管理
export const createNotices = async (params) => {
  return await request.post({ url: `/race/notices/create`, data: params })
}

// 修改Notices管理
export const updateNotices = async (params) => {
  return await request.put({ url: `/race/notices/update`, data: params })
}

// 删除Notices管理
export const deleteNotices = async (id: number) => {
  return await request.delete({ url: `/race/notices/delete?id=` + id })
}

export const uploadFile = (params, progress) => {
  return request.upload({ url: '/infra/file/uploadFile', data: params, onUploadProgress: progress })
}

export const uploadFiles = (params) => {
  return request.upload({ url: '/infra/file/uploadFile', data: params })
}