import request from '@/config/axios'

export interface getSocialContestVO {
  id: number
  companyName: string //公司名称
  country: string //国家
  projectName: string //项目名称
  projectLeader: string //项目负责人
  phone: string //联系方式
  email: string //邮箱
  certificateUrl: string //佐证材料链接
  teamCommitmentUrl?: string //团队承诺书链接
  updateTime: string //申请时间
  status: number //0未审核，1审核通过，2拒绝
  members?: Array<{
    name: string //成员姓名
    country: string //成员国家
  }> //成员列表
}


// 院校赛道
export interface getSchoolContestVO {
  id: number
  schoolName: string //学校名称
  teamName: string //团队名称
  leaderName: string //队长姓名
  leaderCountry: string //队长国家
  leaderPhone: string //队长手机号码
  leaderEmail: string //队长邮箱
  memberName1: string //队员1姓名
  memberCountry1: string //队员1国家
  memberSchool1: string //队员1
  memberName2: string //队员2姓名
  memberCountry2: string //队员2国家
  memberSchool2: string //队员2
  memberName3: string //队员3姓名
  memberCountry3: string //队员3国家
  memberSchool3: string //队员3
  memberName4: string //队员4姓名
  memberCountry4: string //队员4国家
  memberSchool4: string //队员4学校
  teacherName1: string //指导老师1姓名
  teacherPhone1: string //指导老师1电话
  teacherCollege1: string //指导老师1学院
  teacherOffice1: string //指导老师1职务
  teacherName2: string //指导老师2姓名
  teacherPhone2: string //指导老师2电话
  teacherCollege2: string //指导老师2学院
  teacherOffice2: string //指导老师2职务
  certificateUrl: string //佐证材料链接
  teamPhotoUrl?: string //团队形象照
  teamCommitmentUrl?: string //团队承诺书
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

// 上传院校赛道附件资料
export const uploadSchoolAttachment = async (data: any) => {
  return await request.post({ url: '/race/tracks/school/attachment', data })
}
// 上传社会赛道附件资料
export const uploadSocialAttachment = async (data: any) => {
  return await request.post({ url: '/race/tracks/social/attachment', data })
}
// 上传社会赛道视频
export const uploadSocialVideo = async (data: any) => {
  return await request.post({ url: '/race/works/attachment', data })
}

// 获取社会赛道附件状态
export const getSocialAttachmentStatus = async (data: any) => {
  return await request.get({ url: '/race/tracks/social/attchmentStatus', params: data })
}

// 获取院校赛道附件状态
export const getSchoolAttachmentStatus = async (data: any) => {
  return await request.get({ url: '/race/tracks/school/attchmentStatus', params: data })
}

