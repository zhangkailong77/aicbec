/*
 * @Author: Pear
 * @Date: 2025/2/6 16:34
 * @LastEditors: Pear
 * @LastEditTime: 2025/2/6 16:34
 * @FilePath: src\api\ozon\promotion\index.ts
 * @Descripttion: 广告活动相关接口
 */

import request from '@/config/axios'

/**
 * 接口定义
 */

// 广告活动相关接口
// 修改OzonAdvert接口定义
export interface OzonAdvert {
  id: number;
  name: string;
  weeklyBudget: number;  // 修改为驼峰式命名
  growthRate: number;    // 修改为驼峰式命名
  status: boolean;       // 类型改为boolean
  matchId: number;
  storeId: number;
  createTime: string | null;
  deleted:number;
}

export interface OzonAdvertData {
  id: number
  name: string
  weekly_budget: number
  growth_rate: number
  status: number
  statusText: string
  match_id: number
  store_id: number
  create_time: string
  paymentMethod: string
  startDate: string | null
  endDate: string | null
  autoAddPercentage: string
  autoAddBudget: string
  deleted: number
}

export interface OzonAdvertParams {
  id: any
  name: string;
  weekly_budget: number;
  growth_rate: number;
  status: number;
  match_id?: number;
  store_id?: number;
  paymentMethod?: string;
  startDate?: Date;
  endDate?: Date;
  autoAddPercentage?: number;
}

export interface OzonAdvertUpdateParams extends OzonAdvertParams {
  id: number;
}

export interface PageParam {
  page: number;
  size: number;
}

export interface PageResult<T> {
  total: number;
  pages: number;
  page: number;
  size: number;
  records: T[];
}

export interface CommonResult<T> {
  code: number;
  message: string;
  data: T;
}

// 商品相关接口
export interface ProductDO {
  id?: number;
  name: string;
  product: string;
  weeklyBudget: number;
  growthRate: number;
  autoAddBudget: number;
  status: boolean;
  matchId: number;
  storeId: number;
  createTime: string;
  paymentMethod?: string;
  startDate?: Date;
  endDate?: Date;
  autoAddPercentage?: number;
}

export type ProductData = ProductDO[];

export interface ProductListVO {
  detailId: number;
  img: string;
  sku: string;
  name: string;
  category: string;
  originalPrice: number;
  price: number;
  num: number;
}

export type ProductListVOData = ProductListVO[];


export interface AdvertGoodsRelation {
  advertId: number;
  productIds: number[];
}


/**
 * API 请求函数
 */
const teamInfo = JSON.parse(localStorage.getItem('TeamInfo') as string)
// 获取广告活动列表，支持分页和筛选
// 调整广告列表接口路径和参数映射
export const getOzonAdverts = (params: OzonAdvertParams & PageParam) => {
  return request.get<CommonResult<PageResult<OzonAdvert>>>({
    url: `/ozon/advert/page`, // 修改为后端对应的分页接口
    params: {
      search: params.search || '',
      status: params.status || [],
      weeklyBudget: params.weekly_budget || [],
      growthRate: params.growth_rate || [],
      matchId: params.match_id || [],
      storeId: params.store_id || [],
      startDate: params.startDate,
      endDate: params.endDate,
      sortField: 'createdAt', // 按照创建时间排序
      sortOrder: 'descending', // 倒序排列
    }
  })
}

// 创建广告活动
// 修改创建接口（保持前后端字段一致）
export const addOzonAdvert = (params: OzonAdvertParams) => {
  // 转换参数结构匹配后端实际接收格式
  const requestData = {
    name: params.name,
    weeklyBudget: params.weekly_budget,  // 根据实际后端字段调整
    growthRate: params.growth_rate,
    status: params.status,
    matchId: params.match_id,
    storeId: params.store_id,
    startDate: params.startDate
  }
  return request.post<CommonResult<OzonAdvert>>({
    url: `/ozon/advert/create`,
    data: requestData
  })
}

// 获取商品列表
export const getProductList = (query: string, storeId: number | undefined, matchId: number | undefined, status: number | 0) => {
  const teamInfo = JSON.parse(localStorage.getItem('TeamInfo') as string);

  // 检查 teamInfo 是否为 null 或 undefined
  if (!teamInfo) {
    console.error('TeamInfo is null or undefined');
    return Promise.reject('TeamInfo is not available');
  }

  // 清理和验证输入参数
  const cleanedQuery = query.replace(/\/+/g, '/').trim();

  // 如果 storeId 或 matchId 未提供，则从 teamInfo 中获取
  const cleanedStoreId = storeId !== undefined ? parseInt(storeId.toString(), 10) : parseInt(teamInfo.storeId, 10);
  const cleanedMatchId = matchId !== undefined ? parseInt(matchId.toString(), 10) : parseInt(teamInfo.matchId, 10);

  // 确保参数的有效性
  if (isNaN(cleanedStoreId) || isNaN(cleanedMatchId)) {
    console.error('Invalid storeId or matchId');
    return Promise.reject('Invalid input parameters');
  }

  return request.get<CommonResult<ProductListVOData>>({
    url: `/ozon/product`,
    params: {
      query: cleanedQuery,
      storeId: cleanedStoreId,
      matchId: cleanedMatchId,
      status: 0
    }
  }).then(response => {
    // 增加数据转换，将detailId映射为id
    if (response.data) {
      response.data = response.data.map(item => ({
        ...item,
        id: item.detailId  // 将接口返回的detailId映射为前端需要的id
      }));
    }
    console.log('转换后的商品数据:', response);
    return response;
  }).catch(error => {
    console.error('Request failed:', error);
    throw error;
  });
};


// 删除广告活动
export const deleteOzonAdvert = (id: number) => {
  return request.delete<CommonResult<void>>({
    url: `/ozon/advert/delete/${id}` // 根据后端接口路径调整
  })
}

// 归档广告活动
export const archiveOzonAdvert = (id: number) => {
  return request.put<CommonResult<void>>({
    url: `/ozon/advert/archive/${id}`
  })
}

// 获取广告活动关联的商品列表
export const getProductsByAdvertId = (advertId: number) => {
  return request.get<CommonResult<ProductDO[]>>({
    url: `/ozon/advertGoods/${advertId}/products`
  });
};

// 添加商品到广告活动
export const addProductsToAdvert = (advertId: number, productIds: number[]) => {
  return request.post<CommonResult<void>>({
    url: `/ozon/advertGoods/${advertId}/products`,
    data: productIds
  })
}


