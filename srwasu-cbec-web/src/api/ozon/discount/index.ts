/*
 * @Author: Pear
 * @Date: 2025/2/6 17:18
 * @LastEditors: Pear
 * @LastEditTime: 2025/2/6 17:18
 * @FilePath: src\api\ozon\discount\index.ts
 * @Description: 促销活动相关接口
 */

import request from '@/config/axios';


/**
 * 接口定义
 */

// 促销活动相关接口
export interface Discount {
  id: number;
  name: string;
  startDate: string;
  endDate: string;
  type: string; // 促销类型：discount, full-reduction, gift
  discount: number; // 折扣比例 (1-100%)
  discountAmount: number; // 折扣金额
  startAmount: number; // 开始折扣的金额
  promotionCode: string; // 促销码
  audienceType: string; // 受众类型：all, specific
  warehouseType: string; // 仓库类型：all, specific
  cityType: string; // 城市类型：all, specific
  createdAt: string;
  updatedAt: string;
  duration: number; // 持续天数
  storeId: number;
  matchId: number;
  currency: string; // 货币单位：ruble, cny, gbp, usd
  count: number;
}

export type DiscountData = Discount[];

export interface CommonResult<T> {
  code: number;
  message: string;
  data: T;
}

/**
 * API 请求函数
 */

// 获取促销列表
export const getPromotionList = () => {
  const teamInfo = JSON.parse(localStorage.getItem('TeamInfo') as string);
  return request.get<CommonResult<DiscountData>>({
    url: '/ozon/discount/list',
    params: { // 添加 storeId 和 matchId 参数
      storeId: teamInfo.storeId,
      matchId: teamInfo.matchId
    }
  }).then(response => {
    console.log('API response data:', response);
    return response;
  }).catch(error => {
    console.error('Request failed:', error);
    throw error;
  });
};

// 创建促销活动
export const createPromotion = async (promotion: Omit<Discount, 'id'>) => {
  const teamInfo = JSON.parse(localStorage.getItem('TeamInfo') as string);
  console.log('teamInfo:', teamInfo);
  // 确保参数有效性
  if (teamInfo?.storeId == null || teamInfo?.matchId == null) {
    return Promise.reject(new Error('缺少店铺或比赛信息'));
  }
  

  const response = await request.post<CommonResult<Discount>>({
    url: '/ozon/discount',
    data: {
      ...promotion,
      storeId: teamInfo.storeId,
      matchId: teamInfo.matchId
    }
  });
  console.log('API response data:', response);
  return response.id;
};

JSON.parse(localStorage.getItem('TeamInfo') as string);
export interface DiscountDO {
  id: number;
  products: Product[];
  // 其他促销详情字段...
}

// 获取促销详情
export const getPromotionDetail = (id: number) => {
  const teamInfo = JSON.parse(localStorage.getItem('TeamInfo') as string);
  // 检查 teamInfo 是否为 null 或 undefined
  if (!teamInfo) {
    console.error('TeamInfo is null or undefined');
    return Promise.reject('TeamInfo is not available');
  }
  // 确保 storeId 和 matchId 是数字类型
  const storeId = typeof teamInfo.storeId === 'number' ? teamInfo.storeId : Number(teamInfo.storeId);
  const matchId = typeof teamInfo.matchId === 'number' ? teamInfo.matchId : Number(teamInfo.matchId);

  // 确保参数的有效性
  if (isNaN(storeId) || isNaN(matchId)) {
    console.error('Invalid storeId or matchId');
    return Promise.reject('Invalid input parameters');
  }

  return request
    .get<CommonResult<DiscountDO>>({
      url: `/ozon/discount/detail/${id}`,
      params: {
        storeId: storeId,
        matchId: matchId
      }
    })
    .then((response) => {
      console.log('API response data:', response)
      return response
    })
};


interface Product {
  id: number;
  name: string;
  price: number;
  imageUrl: string;
  quantity: number;
  totalPrice: number;
  createdAt: string;
  updatedAt: string;
}

// 添加商品到促销活动
export const addProductsToPromotion = async (
  promotionId: number,
  productIds: number[]
): Promise<CommonResult<{ products: Product[] }>> => {
  const teamInfo = JSON.parse(localStorage.getItem('TeamInfo') as string);
  try {
    return await request.post({
      url: `/ozon/discount/${promotionId}/products`,
      data: {
        productIds,
        storeId: teamInfo.storeId,
        matchId: teamInfo.matchId
      }
    });
  } catch (error) {
    console.error('添加商品失败:', error);
    throw error;
  }
};

// 删除商品从促销活动
export const deleteProductsFromPromotion = async (
  promotionId: number,
  productIds: number[]
): Promise<CommonResult<boolean>> => {
  const response = await request.post({
    url: `/ozon/discount/${promotionId}/products/delete`,
    data: productIds
  });
  return response;
};



// 删除促销活动
export const deletePromotion = (id: number, storeId: number, matchId: number) => {
  return request.put<CommonResult<boolean>>({ // 使用 put 方法代替 delete
    url: `/ozon/discount/${id}`,
    params: {
      storeId: storeId,
      matchId: matchId
    },
    data: { deleted: 1 } // 设置 deleted 字段为 1
  });
};

