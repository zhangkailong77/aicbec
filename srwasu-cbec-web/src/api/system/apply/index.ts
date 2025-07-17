import request from '@/config/axios'

export interface getSocialContestVO {
  id: number
  companyName: string //公司名称
  country: string //国家
  projectName: string //项目名称
  projectLeader: string //项目负责人
  phone: string //联系方式
  email: string //邮箱
  registrationFormUrl: string //报名表，是一个文件路径，表格中提供下载按钮，点击下载
  certificateUrl: string //企业授权证明书，是一个 图片文件展示缩略图，点击弹出预览
  updateTime: string //申请时间
  status: number //0未审核，1审核通过，2拒绝
}


// 院校赛道
export interface getSchoolContestVO {
  id: number
  schoolName: string //学校名称
  country: string //国家
  schoolLeaderName: string //学校负责人姓名
  schoolLeaderOffice: string //学校负责人职务
  phone: string //联系方式
  registrationFormUrl: string //报名表，是一个文件路径，表格中提供下载按钮，点击下载
  certificateUrl: string //参赛知情证明书，是一个 图片文件展示缩略图，点击弹出预览
  updateTime: string //申请时间
  status: number //0未审核，1审核通过，2拒绝
}

// 获取国家列表
export const getCountryList = async () => {
  return await request.get({ url: '/race/country/list' })
}

// 查询社会赛道队伍分页列表
export const getSocialContestPage = async (params: PageParam) => {
  return await request.get({ url: '/race/tracks/social/page', params })
}

// 查询社会赛道队伍报名详情
export const getSocialContestDetail = async (id: number) => {
  return await request.get({ url: `/race/tracks/social/get?id=${id}` })
}

// 修改社会赛道队伍信息
export const updateSocialContest = async (data: any) => {
  return await request.put({ url: '/race/tracks/social/update', data })
}

// 删除社会赛道队伍报名信息
export const deleteSocialContest = async (id: number) => {
  return await request.delete({ url: `/race/tracks/social/delete?id=${id}` })
}

// 审核社会赛道队伍报名信息
export const reviewSocialContest = async (data: any) => {
  return await request.post({ url: '/race/tracks/social/review', data })
}

// 获取院校赛道队伍分页列表
export const getSchoolContestPage = async (params: PageParam) => {
  return await request.get({ url: '/race/tracks/school/page', params })
}

// 更新院校赛道队伍信息
export const updateSchoolContest = async (data: any) => {
  return await request.put({ url: '/race/tracks/school/update', data })
}

// 审核院校赛道队伍信息
export const reviewSchoolContest = async (data: any) => {
  return await request.post({ url: '/race/tracks/school/review', data })
}

// 删除院校赛道队伍报名信息
export const deleteSchoolContest = async (id: number) => {
  return await request.delete({ url: `/race/tracks/school/delete?id=${id}` })
}
