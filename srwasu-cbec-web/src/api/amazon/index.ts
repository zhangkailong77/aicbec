import request from '@/config/axios'

export function getSellerId(){
  const amazonInfo = localStorage.getItem('amazonInfo')
  if(amazonInfo){
    const amazonInfoJSON = JSON.parse(amazonInfo)
    return amazonInfoJSON.id
  }else {
    return ''
  }
}

export function getUserId(){
  const amazonInfo = localStorage.getItem('amazonInfo')
  if(amazonInfo){
    const amazonInfoJSON = JSON.parse(amazonInfo)
    return amazonInfoJSON.uid
  }else {
    return ''
  }
}

//注册上传身份证图片
export const registerIdentityUpload = async (data) => {
  return await request.upload({
    url: '/infra/file/upload',
    data
  })
}

//注册创建卖家信息
export const createSellerInfo = async (data) => {
  return await request.post({
    url: '/amazon/sellers/create',
    data
  })
}

//首页
export  const accountInfo = async (params) => {
  return await request.get({
    url: '/amazon/sellers/getSellerInfo',
    params
  })
}

//更新信息
export const updateInfo = async (data) => {
  return await request.put({
    url: '/amazon/sellers/update',
    data
  })
}

//公告
export  const noticesInfo = async (params) => {
  return await request.get({
    url: '/amazon/notices/get',
    params
  })
}

//获取国家分页 
export  const nationalColumn = async (params) => {
  return await request.get({
    url: '/amazon/country/page',
    params
  })
}

//获得地址分页 
export const addressesPaging = async (params) => {
  return await request.get({
    url: '/amazon/addresses/page',
    params
  })
}

//添加地址
export const addAddress = async (data) => {
  return await request.post({
    url: '/amazon/addresses/create',
    data
  })
}

//更新办公地址
export const companyUpdate = async (params) => {
  return await request.put({
    url: '/amazon/addresses/companyUpdate',
    params
  })
}

//删除办公地址
export const deleteCompany = async (params) => {
  return await request.delete({
    url: '/amazon/addresses/delete',
    params
  })
}

//单独查询地址
export const getCompany = async (params) => {
  return await request.get({
    url: '/amazon/addresses/get',
    params
  })
}

export const registUpdate = async (params) => {
  return await request.put({
    url: '/amazon/addresses/registUpdate',
    params
  })
}

//更新退货地址
export const returnUpdate = async (params) => {
  return await request.put({
    url: '/amazon/addresses/returnUpdate',
    params
  })
}

//获得退货信息设置
export const getreturnInfo = async (params) => {
  return await request.get({
    url: '/amazon/return-policy/get',
    params
  })
}

//更新退货信息设置
export const returnUpdateSet = async (data) => {
  return await request.put({
    url: '/amazon/return-policy/update',
    data
  })
}

//创建退货信息设置
export const createUpdateSet = async (data) => {
  return await request.post({
    url: '/amazon/return-policy/create',
    data
  })
}
//创建税务信息 
export const caeateTaxInfo = async (data) => {
  return await request.post({
    url: '/amazon/tax-info/create',
    data
  })
}

//更新税务信息 
export const updateTaxInfo = async (data) => {
  return await request.put({
    url: '/amazon/tax-info/update',
    data
  })
}

//获得税务信息  
export const getTaxInfo = async (params) => {
  return await request.get({
    url: '/amazon/tax-info/get',
    params
  })
}

//更新地址 type: 地址类型，0公司地址，1亚马逊账单地址，2正式注册公司地址，3退货地址，4发货地址 ，5办公地址
export const updateAdres = async (data) => {
  return await request.put({
    url: '/amazon/addresses/update',
    data
  })
}

//更新发货地址
export const sendUpdate = async (params) => {
  return await request.put({
    url: '/amazon/addresses/sendUpdate',
    params
  })
}

//获取库存商品分页
export const goodsPage = async (params) => {
  return await request.get({
    url: '/amazon/goods/page',
    params
  })
}

//获取库存商品
export const finishedGoods = async (params) => {
  return await request.get({
    url: '/amazon/goods/get',
    params
  })
}
//获得亚马逊库存商品分页
export const getPageIdsGoods = async (params) => {
  return await request.get({
    url: '/amazon/goods/getPageIds',
    params
  })
}


//删除亚马逊库存商品 
export const goodsDelete = async (params) => {
  return await request.delete({
    url: '/amazon/goods/delete',
    params
  })
}

//批量删除亚马逊库存商品 
export const batchDelete = async (data) => {
  return await request.delete({
    url: `/amazon/goods/deleteIds?${data}`,
  })
}

//获取商品分类树
export const getTree = async (params) => {
  return await request.get({
    url: '/amazon/goods-category/getTree',
    params
  })
}

//获取运送模板
export const getMoBan = async (params) => {
  return await request.get({
    url: '/amazon/freight-template/page',
    params
  })
}

//获取广告分页
export const advertisesPage = async (params) => {
  return await request.get({
    url: '/amazon/advertises/page',
    params
  })
}

//获取广告
export const advertisesGet = async (params) => {
  return await request.get({
    url: '/amazon/advertises/get',
    params
  })
}

//删除广告 
export const advertisesDelete = async (params) => {
  return await request.delete({
    url: '/amazon/advertises/delete',
    params
  })
}

//批量删除广告
export const advertisesIdsDelete = async (data) => {
  return await request.delete({
    url: `/amazon/advertises/deleteIds?${data}`,
  })
}

//创建广告活动 
export const createActivity = async (data) => {
  return await request.post({
    url: `/amazon/advertises/create`,
    data
  })
}

//创建广告活动商品关联分页 
export const activityPage = async (params) => {
  return await request.get({
    url: `/amazon/goods-advertises/page`,
    params
  })
}


//获取优惠券分页
export const couponsPage = async (params) => {
  return await request.get({
    url: '/amazon/coupons/page',
    params
  })
}

//优惠券删除 
export const couponDelete = async (params) => {
  return await request.delete({
    url: '/amazon/coupons/delete',
    params
  })
}

//优惠券批量删除 
export const couponsDelete = async (data) => {
  return await request.delete({
    url: `/amazon/coupons/deleteIds?${data}`,
  })
}

//优惠券详情 
export const couponsDetail = async (params) => {
  return await request.get({
    url: `/amazon/coupons/get`,
    params
  })
}


//创建优惠券  
export const createCoupons = async (data) => {
  return await request.post({
    url: `/amazon/coupons/create`,
    data
  })
}

//卖家自发 
export const ordersCreate = async (data) => {
  return await request.post({
    url: `/amazon/orders/create`,
    data
  })
}

//获得亚马逊仓库分页
export const warehousesPage = async (params) => {
  return await request.get({
    url: `/amazon/warehouses/get`,
    params
  })
}

//获得(除了当前id，并是自己配送)亚马逊库存商品分页  
export const getPageExceptId = async (params) => {
  return await request.get({
    url: `/amazon/goods/getPageExceptId`,
    params
  })
}

// 获得亚马逊库存商品 amazon/goods/get
export const getGoods = async (params) => {
  return await request.get({
    url: `/amazon/goods/get`,
    params
  })
}

// 编辑更新亚马逊库存商品 http://192.168.10.102:48080/admin-api/amazon/goods/update
export const updateGoods = async (data) => {
  return await request.put({
    url: `/amazon/goods/update`,
    data
  })
}

//卖家自发 http://192.168.10.102:48080/admin-api/amazon/goods/updateAgreement
export const updateAgreement = async (params) => {
  return await request.put({
    url: `/amazon/goods/updateAgreement`,
    params
  })
}

//获得物流订单分页 
export const ordersPage = async (params) => {
  return await request.get({
    url: `/amazon/orders/page`,
    params
  })
}

//更新物流订单 http://192.168.10.102:48080/admin-api/amazon/orders/update
export const ordersUpdate = async (data) => {
  return await request.put({
    url: `/amazon/orders/update`,
    data
  })
}

// 删除物流订单 http://192.168.10.102:48080/admin-api/amazon/orders/delete
export const ordersDelete = async (data) => {
  return await request.delete({
    url: `/amazon/orders/delete?id=${data.id}`,
  })
}

//创建亚马逊库存商品  
export const createGoods = async (data) => {
  return await request.post({
    url: `/amazon/goods/create`,
    data
  })
}

//运费模板分页 amazon/freight-template/page
export const templatePage = async (params) => {
  return await request.get({
    url: `/amazon/freight-template/page`,
    params
  })
}

//删除运费模板 http://192.168.10.102:48080/admin-api/amazon/freight-template/delete
export const templateDelete = async (params) => {
  return await request.delete({
    url: `/amazon/freight-template/delete`,
    params
  })
}


// 获得运费模板 amazon/freight-template/get
export const getTemplate = async (params) => {
  return await request.get({
    url: `/amazon/freight-template/get`,
    params
  })
}

//删除运费模板
export const deleteTemplate = async (params) => {
  return await request.delete({
    url: `/amazon/freight-template/delete`,
    params
  })
}
//创建运费模板 amazon/freight-template/create
export const templateCreate = async (data) => {
  return await request.post({
    url: `/amazon/freight-template/create`,
    data
  })
}

//更新运费模板 http://192.168.10.102:48080/admin-api/amazon/freight-template/update
export const templateUpdate = async (data) => {
  return await request.put({
    url: `/amazon/freight-template/update`,
    data
  })
}

//获得地址分页 
export const sellersPage = async (params) => {
  return await request.get({
    url: '/amazon/sellers/page',
    params
  })
}
export const getAllScore = async () => {
  return await request.get({
    url: '/amazon/goods/getAllScore'
  })
}