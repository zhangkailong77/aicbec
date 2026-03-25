import request from '@/config/axios'

// 查询Teams管理列表
export const getTeamsPage = async (params) => {
  return await request.get({ url: `/race/teams/page`, params })
}

// 查询Teams管理详情
export const getTeams = async (id: number) => {
  return await request.get({ url: `/race/teams/get?id=` + id })
}

// 新增Teams管理
export const createTeams = async (params) => {
  return await request.post({ url: `/race/teams/create`, data: params })
}

// 修改Teams管理
export const updateTeams = async (params) => {
  return await request.put({ url: `/race/teams/update`, data: params })
}

// 删除Teams管理
export const deleteTeams = async (id: number) => {
  return await request.delete({ url: `/race/teams/delete?id=` + id })
}

// 导入
export const importTeams = async (params, progress) => {
  return await request.upload({ url: `/race/teams/import`, data: params, onUploadProgress: progress })
}

export const uploadFile = (params, progress) => {
  return request.upload({ url: '/infra/file/uploadFile', data: params, onUploadProgress: progress })
}

export const downloadTeams = async () => {
  return await request.download({ url: `/race/teams/export-excel` })
}
