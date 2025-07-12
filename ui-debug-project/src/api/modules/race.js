import api from '../index.js'

// 创建社会赛赛道队伍
export const createSocialTeam = (data) => {
  return api.post('/admin-api/race/tracks/social/create', data)
}

// 创建校赛赛道队伍
export const createSchoolTeam = (data) => {
  return api.post('/admin-api/race/tracks/school/create', data)
}

// 获取国家列表
export const getCountryList = async () => {
  return await api.get('/admin-api/race/country/list')
}


export default {
  createSocialTeam,
  createSchoolTeam,
} 