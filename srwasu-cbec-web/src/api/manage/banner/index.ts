import request from '@/config/axios'

// 查询Banner管理列表
export const getBannerPage = async (params) => {
  return await request.get({ url: `/race/banners/page`, params })
}

// 查询Banner管理详情
export const getBanner = async (id: number) => {
  return await request.get({ url: `/race/banners/get?id=` + id })
}

// 新增Banner管理
export const createBanner = async (params) => {
  return await request.post({ url: `/race/banners/create`, data: params })
}

// 修改Banner管理
export const updateBanner = async (params) => {
  return await request.put({ url: `/race/banners/update`, params })
}

// 删除Banner管理
export const deleteBanner = async (id: number) => {
  return await request.delete({ url: `/race/banners/delete?id=` + id })
}

export const uploadFile = (params, progress) => {
  return request.upload({ url: '/infra/file/uploadFile', data: params, onUploadProgress: progress })
}

//获得赛程分页 /race/schedules/page
export const getCoursePage = async (params) => {
  return await request.get({ url: `/race/schedules/page`, params })
}

//获得赛程 /admin-api/race/schedules/get
export const getCourseDetail = async (params) => {
  return await request.get({ url: `/race/schedules/get`, params })
}

//获得分数列表 /admin-api/race/schedules/getListPage
export const getListPage = async (params) => {
  return await request.get({ url: `/race/schedules/getListPage`, params })
}

//获得详细分数列表 /admin-api/race/schedules/getDetailListPage
export const getDetailListPage = async (params) => {
  return await request.get({ url: `/race/schedules/getDetailListPage`, params })
}

//评分进度列表 /admin-api/race/schedules/getGradingProgressList
export const getGradingProgressList = async (params) => {
  return await request.get({ url: `/race/schedules/getGradingProgressList`, params })
}

//修改详细分数列表 /admin-api/race/schedules/updateDetailList
export const updateDetailList = async (data) => {
  return await request.put({ url: `/race/schedules/updateDetailList`, data })
}

//删除赛程 /admin-api/race/schedules/delete
export const schedulesDelete = async (params) => {
  return await request.delete({ url: `/race/schedules/delete`, params })
}

//添加赛程  /admin-api/race/schedules/create
export const createCourse = async (data) => {
  return await request.post({ url: `/race/schedules/create`, data })
}

//获得评委分页  
export const juryPage = (params) => {
  return request.get({ url: `/race/jury/page`, params })
}

// 查询Teams管理列表
export const getTeamsPage = async (params) => {
  return await request.get({ url: `/race/teams/page`, params })
}

//添加赛事省份筛选 /admin-api/race/schedules/getP
export const provinceScreen = async (params) => {
  return await request.get({ url: `/race/schedules/getP`, params })
}

//修改赛程 /admin-api/race/schedules/update
export const schedulesUpdate = async (data) => {
  return await request.put({ url: `/race/schedules/update`, data })
}

//导出团队详细分数 /admin-api/race/schedules/export-excel
export const exportExcel = async (data) => {
  return await request.download({ method: 'POST', url: `/race/schedules/export-excel`, data })
}