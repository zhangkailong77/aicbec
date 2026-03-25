/*
 * @Author: liangkai 971484265@qq.com
 * @Date: 2024-04-22 11:23:16
 * @LastEditors: liangkai 971484265@qq.com
 * @LastEditTime: 2024-04-28 14:19:45
 * @FilePath: index.ts
 * @Descripttion: 
 */
import request from '@/config/axios'

// 创建Lazada商品
export const lazadaCreate = (data) => {
  return request.post({ url: 'lazada/product/create', data })
}
// 更新商品
export const lazadaUpdate = (params) => {
  return request.put({ url: 'lazada/product/update', data: params })
}
// 获取商品分页
export const lazadapage = (params) => {
  return request.get({ url: 'lazada/product/page', params })
}
// 获取商品详情
export const lazadaget = (params) => {
  return request.get({ url: 'lazada/product/get', params })
}
// 删除商品
export const lazadadelete = (params) => {
  return request.delete({ url: 'lazada/product/delete', params })
}
// 导出商品
export const lazadaexportexcel = (params) => {
  return request.get({ url: 'lazada/product/export-excel', params })
}
// 获取订单列表
export const lazadaorderpage = (params) => {
  return request.get({ url: 'lazada/order/page', params })
}
// 获取订单更新状态
export const lazadaorderUpdte = (data) => {
  return request.put({ url: 'lazada/order/update', data })
}
//获得优惠卷分页
export const lazadacouponpage = (params) => {
  return request.get({ url: 'lazada/coupon/page', params })
}
// 创建Lazada优惠卷
export const lazadaCouponCreate = (data) => {
  return request.post({ url: 'lazada/coupon/create', data })
}
// 创建Lazada多见多买优惠卷
export const lazadaFlexiComboCreate = (data) => {
  return request.post({ url: 'lazada/FlexiCombo/create', data })
}
// 创建Lazada其他优惠卷
export const lazadaothercouponCreate = (data) => {
  return request.post({ url: 'lazada/othercoupon/create', data })
}
// 获得新客优惠卷分页
export const lazadanewcustomerpage = (params) => {
  return request.get({ url: 'lazada/newcustomer-coupon/page', params })
}

// 创建Lazada新客优惠卷
export const lazadanewcustomerCreate = (data) => {
  return request.post({ url: 'lazada/newcustomer-coupon/create', data })
}

// 更新Lazada新客优惠卷
export const lazadanewcustomerUpdate = (data) => {
  return request.put({ url: 'lazada/newcustomer-coupon/update', data })
}

// 删除Lazada新客优惠卷
export const lazadanewcustomerDelete = (id) => {
  return request.delete({ url: `lazada/newcustomer-coupon/delete`, params: { id } })
}
// 修改Lazada新客优惠卷状态
export const toggleNewCustomerCouponStatus = (params) => {
  return request.put({ url: 'lazada/newcustomer-coupon/toggle-status', params })
}
// 获得粉丝优惠卷分页
export const lazadafancouponpage = (params) => {
  return request.get({ url: 'lazada/fan-coupon/page', params })
}

// 创建粉丝优惠卷
export const lazadafancouponCreate = (data) => {
  return request.post({ url: 'lazada/fan-coupon/create', data })
}

// 更新粉丝优惠卷
export const lazadafancouponUpdate = (data) => {
  return request.put({ url: 'lazada/fan-coupon/update', data })
}

// 删除粉丝优惠卷
export const lazadafancouponDelete = (id) => {
  return request.delete({ url: `lazada/fan-coupon/delete`, params: { id } })
}
// 修改粉丝优惠卷状态
export const togglefanCouponStatus = (params) => {
  return request.put({ url: 'lazada/fan-coupon/toggle-status', params })
}
// 获得包邮活动分页
export const lazadaFreeShippingPage = (params) => {
  return request.get({ url: 'lazada/free-shipping/page', params });
};

// 创建包邮活动
export const lazadaFreeShippingCreate = (data) => {
  return request.post({ url: 'lazada/free-shipping/create', data });
};

// 更新包邮活动
export const lazadaFreeShippingUpdate = (data) => {
  return request.put({ url: 'lazada/free-shipping/update', data });
};

// 删除包邮活动
export const lazadaFreeShippingDelete = (id) => {
  return request.delete({ url: `lazada/free-shipping/delete`, params: { id } });
};

// 修改包邮活动状态
export const toggleFreeShippingStatus = (params) => {
  return request.put({ url: 'lazada/free-shipping/toggle-status', params });
};
// 获得批发价格活动分页
export const lazadaWholesalePricePage = (params) => {
  return request.get({ url: 'lazada/wholesale-price/page', params });
};

// 创建批发价格活动
export const lazadaWholesalePriceCreate = (data) => {
  return request.post({ url: 'lazada/wholesale-price/create', data });
};

// 更新批发价格活动
export const lazadaWholesalePriceUpdate = (data) => {
  return request.put({ url: 'lazada/wholesale-price/update', data });
};

// 删除批发价格活动
export const lazadaWholesalePriceDelete = (id) => {
  return request.delete({ url: `lazada/wholesale-price/delete`, params: { id } });
};
// 获得加购优惠活动分页
export const lazadaAddToCartDiscountPage = (params) => {
  return request.get({ url: 'lazada/addtocart-discount/page', params });
};

// 创建加购优惠活动
export const lazadaAddToCartDiscountCreate = (data) => {
  return request.post({ url: 'lazada/addtocart-discount/create', data });
};

// 更新加购优惠活动
export const lazadaAddToCartDiscountUpdate = (data) => {
  return request.put({ url: 'lazada/addtocart-discount/update', data });
};

// 删除加购优惠活动
export const lazadaAddToCartDiscountDelete = (id) => {
  return request.delete({ url: `lazada/addtocart-discount/delete`, params: { id } });
};
// 获取早鸟价活动分页
export const lazadaEarlyBirdPricePage = (params) => {
  return request.get({ url: 'lazada/early-bird-price/page', params })
}

// 创建早鸟价活动
export const lazadaEarlyBirdPriceCreate = (data) => {
  return request.post({ url: 'lazada/early-bird-price/create', data })
}

// 更新早鸟价活动
export const lazadaEarlyBirdPriceUpdate = (data) => {
  return request.put({ url: 'lazada/early-bird-price/update', data })
}

// 删除早鸟价活动
export const lazadaEarlyBirdPriceDelete = (id) => {
  return request.delete({ url: `lazada/early-bird-price/delete`, params: { id } })
}