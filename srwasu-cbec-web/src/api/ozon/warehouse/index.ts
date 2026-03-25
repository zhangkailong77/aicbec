/*
 * @Author: 这货不是酷盖 
 * @Date: 2025/1/14 16:57
 * @LastEditors: 这货不是酷盖 
 * @LastEditTime: 2025/1/14 16:57
 * @FilePath: index.ts
 * @Description: 
 */


import request from '@/config/axios'

/************************************/
//
// 长、宽、高 单位默认为：mm
// 价格 单位默认为：卢布
// 质量 单位默认为：g
//
/************************************/

export interface OzonAddressVO {
  country: string;
  city: string;
  street: string;
  zipcode: string;
  floor: string;
  building: string;
  apartment: string;
}

export interface OzonDay {
  month: string;
  date: string;
}

export interface OzonWarehouseVO {
  id: number;
  name: string;
  phone: string;
  address: OzonAddressVO;
  status: string;  // draft,archived,active
  preparationTime: number;
  workDays: OzonDay[];
  returnHandling: string;  // destroy,return
  returnLogistics: string; // IML,TFS
  returnAddress: OzonAddressVO;
  returnPhone: string;
  returnAddressee: string;
  ozonProductCount?: number;  // 库存中具有唯一 Ozon ID的商品数量
  soldOutCount?: number;    // 其中已断货的商品数量
  stock?: number;
  deliveryMethods?: OzonDeliveryMethodVO[];
  isError?: boolean;
  errorStock?: number;
}


export interface OzonDeliveryMethodVO {
  id: number;
  name: string;
  status: string;
  orderCount: number;
  deliveryServiceId: number;
  deliveryServiceProvider: string; // provider_name
  shippingPointName: string;  // 发运地点
  shippingPointAddress: string;  // 发运地点
  shippingPointId: number;
  shippingTime: string;  // 时间24小时
}

export interface OzonDeliveryProviderVO {
  id: number;
  name: string;
  carriers: string[];
  contract: string;
  fileHandler: string;
  paymentMethod: string;
}

export interface OzonPostalServiceCategoryVO {
  category_id: number;
  category_name: string;
  weight_min: {
    value: number;
    valid: boolean;
  };
  weight_max: {
    value: number;
    valid: boolean;
  };
  price_min: {
    currency_code: string;
    units: number;
  };
  price_max: {
    currency_code: string;
    units: number | null; // 允许为 null
  };
  category_list_number: number;
}

export interface OzonProviderTemplateVO {
  template_id: number;
  template_name: string;
  provider_name: string;
  is_postal_service: boolean;
  active_drop_off: boolean;
  drop_off_in_your_city?: boolean;
  has_battery?: boolean;
  weight_type?: number; // 1为体积重量 2为物理重量
  delivery_days_min: {
    value: number;
    valid: boolean;
  };
  delivery_days_max: {
    value: number;
    valid: boolean;
  };
  max_weight: {
    value: number;
    valid: boolean;
  };
  min_weight: {
    value: number;
    valid: boolean;
  };
  max_length: {
    value: number;
    valid: boolean;
  };
  min_length: {
    value: number;
    valid: boolean;
  };
  max_height: {
    value: number;
    valid: boolean;
  };
  min_height: {
    value: number;
    valid: boolean;
  };
  max_width: {
    value: number;
    valid: boolean;
  };
  min_width: {
    value: number;
    valid: boolean;
  };
  max_price: {
    value: number;
    valid: boolean;
  };
  min_price: {
    value: number;
    valid: boolean;
  };
  longest_side_limit: {
    value: number;
    valid: boolean;
  };
  categories: {
    category_id: number;
    tender_position: number;
  }[];
}

export interface OzonStockVO {
  productId: number;
  photo: string; // 商品图片 URL
  name: string; // 商品名称
  catalogNumber: string; // 商品目录编号
  status: string; // 商品状态（OnSale,Sellout）
  sellingPrice: number; // 商品售价
  IsError: boolean; // 是否存在错误
  ownerWarehouses: [
    {
      warehouseId: number;// 所属仓库的 ID
      warehouseName: string;// 所属仓库的名称
      quantity: number; // 在仓库中的数量
    }
  ]
}

export interface OzonOrderVO {
  shipmentId: string; // 货件编号
  status: string; // 状态 (e.g., "Pending", "Shipped", "Delivered")
  shippingTime: Date | string; // 发运时间（支持 Date 对象或日期字符串）
  quantity: number; // 数量（货号、数量）
  price: number; // 价格
  traceNumber: string; // 追踪号码 *
  warehouseName: string; // 仓库名称
  deliveryServiceProvider: string; // provider_name
  receivedDate: Date | string; // 订单接收时间
  catalogNumber: string,
  productName: string,
  deliveryMethodName: string,  // OzonDeliveryMethodVO.name
}

const teamInfo = JSON.parse(localStorage.getItem('TeamInfo') as string)
// ------------------------ 用户管理------------------------
// 登录验证手机号
export const ozonLoginApi = (params) => {
  return request.get({ url: `/ozon/login/phone?storeId=${params.storeId}&matchId=${params.matchId}&phone=${params.phone}` })
}
// 登录注册
export const ozonUserLoginApi = (params) => {
  return request.post({ url: `/ozon/login/login`, data: params })
}
// 获取团队已创建的用户信息
export const getOzonUserApi = (params) => {
  return request.get({ url: `/ozon/login/getOzonUser?storeId=${params.storeId}&matchId=${params.matchId}` })
}
// 更改店铺名称
export const updateStoreNameApi = (params) => {
  return request.post({ url: `/ozon/login/updateStoreName`, data: params })
}
// 补充其余信息
export const addCompanyInfoApi = (params) => {
  return request.put({ url: `/ozon/login/addCompanyInfo`, data: params })
}
// ------------------------ 商品管理 ------------------------

// 获取商品分类信息
export const getproductCategoryListApi = () => {
  return request.get({ url: `/ozon/productCategory/list` })
}
// 获取商品列表
export const getProductListApi = (params) => {
  return request.get({ url: `/ozon/product`, params: params })
}
//添加商品
export const addProductApi = (params) => {
  return request.put({ url: `/ozon/product`, data: params })
}
// 更新商品
export const updateProductApi = (params) => {
  return request.post({ url: `/ozon/product`, data: params })
}
// 商品归档
export const deleteProductApi = (detailId: number) => {
  return request.delete({ url: `/ozon/product/${detailId}` })
}
// 商品上架
export const putProductApi = (detailId: number) => {
  return request.put({ url: `/ozon/product/${detailId}` })
}
// 根据ID获取商品信息
export const getProductByIdApi = (id: number) => {
  return request.get({ url: `/ozon/product/${id}` })
}
// 获取商品列表（简易信息）
export const getProductListSimpleApi = (params) => {
  return request.get({ url: `/ozon/product/getProductList?storeId=${params.storeId}&matchId=${params.matchId}&query=${params.query}` })
}
// ------------------------ 质量证书管理 ------------------------
//获取质量证书
export const getProductCertificateApi = (params) => {
  return request.get({ url: `/ozon/productCertificate/page`, params: params })
}
// 添加证书
export const addProductCertificateApi = (params) => {
  return request.put({ url: `/ozon/productCertificate`, data: params })
}
// 修改质量证书
export const updateProductCertificateApi = (params) => {
  return request.post({ url: `/ozon/productCertificate`, data: params })
}
// 删除质量证书
export const deleteProductCertificateApi = (id: number) => {
  return request.delete({ url: `/ozon/productCertificate/${id}` })
}
// 获取证书下的商品集
export const getProductCertificateProductApi = (cerId: number) => {
  return request.get({ url: `/ozon/productCertificate/getProductCertificateProdu?ctcerId=${cerId}` })
}
// 根据ID查询证书详情
export const getProductCertificateByIdApi = (id: number) => {
  return request.get({ url: `/ozon/productCertificate/${id}` })
}
// 获取证书分类
export const getCertificateCategoryApi = () => {
  return request.get({ url: `/ozon/certificateCategory/list` })
}
// ------------------------ 品牌管理 ------------------------

// 查询品牌列表
export const getProductBrandListApi = (params) => {
  return request.get({ url: `/ozon/productBrand?storeId=${params.storeId}&matchId=${params.matchId}` })
}
// 修改品牌信息
export const updateProductBrandApi = (params) => {
  return request.post({ url: '/ozon/productBrand', data: params })
}
// 添加品牌列表
export const addProductBrandApi = (params) => {
  return request.put({ url: '/ozon/productBrand', data: params })
}
// 删除品牌
export const deleteProductBrandApi = (id: number) => {
  return request.delete({ url: `/ozon/productBrand/${id}` })
}
// 查询品牌文件列表
export const getBrandFileListApi = (params) => {
  return request.get({ url: `/ozon/productBrand/getBrandFileList?storeId=${params.storeId}&matchId=${params.matchId}` })
}
// 添加品牌列表
export const addProductBrandFlieApi = (params) => {
  return request.put({ url: 'ozon/productBrand/addFile', data: params })
}
// 更新品牌文件
export const updateProductBrandFileApi = (params) => {
  return request.post({ url: 'ozon/productBrand/updateFile', data: params })
}
// 删除品牌文件
export const deleteProductBrandFileApi = (id: number) => {
  return request.delete({ url: `/ozon/productBrand/brandFile/${id}` })
}
// 查询品牌下拉列表
export const getBreadListApi = (params) => {
  return request.get({ url: `/ozon/productBrand/getBreadList?storeId=${params.storeId}&matchId=${params.matchId}` })
}
// 查询未被添加文件的下拉列表
export const getNoBreadListApi = (params) => {
  return request.get({ url: `/ozon/productBrand/getNoBreadList?storeId=${params.storeId}&matchId=${params.matchId}` })
}
// 根据分类ID查询品牌列表
export const getBrandIdByCategoryIdApi = (params) => {
  return request.get({ url: `/ozon/productBrand/getBrandIdByCategoryId/${params.categoryId}`, params: params })
}
// ------------------------ 仓库管理 ------------------------

// 获取所有仓库
export const getWarehouses = () => {
  return request.get({ url: `/ozon/warehouses?storeId=${teamInfo.storeId}&matchId=${teamInfo.matchId}` })
}

// 获取指定仓库的信息
export const getWarehouseById = (id) => {
  return request.get({ url: `/ozon/warehouses/${id}?storeId=${teamInfo.storeId}&matchId=${teamInfo.matchId}` })
}

// 创建仓库
export const createWarehouse = (newData) => {
  newData.storeId = teamInfo.storeId;
  newData.matchId = teamInfo.matchId;
  return request.post({ url: '/ozon/warehouses', data: newData })
}

// 更新指定仓库
export const updateWarehouse = (id, newData) => {
  newData.storeId = teamInfo.storeId;
  newData.matchId = teamInfo.matchId;
  return request.put({ url: `/ozon/warehouses/${id}`, data: newData })
}

// 删除指定仓库
export const deleteWarehouse = (id) => {
  return request.delete({ url: `/ozon/warehouses/${id}?storeId=${teamInfo.storeId}&matchId=${teamInfo.matchId}` })
}

// 归档指定仓库
export const archiveWarehouse = (id) => {
  return request.put({ url: `/ozon/warehouses/${id}/archive?storeId=${teamInfo.storeId}&matchId=${teamInfo.matchId}` })
}

// 从归档中恢复指定仓库
export const activeWarehouse = (id) => {
  return request.put({ url: `/ozon/warehouses/${id}/active?storeId=${teamInfo.storeId}&matchId=${teamInfo.matchId}` })
}

// ------------------------ 配送方式管理 ------------------------

// 创建配送方式
export const createDeliveryMethod = (newData) => {
  newData.storeId = teamInfo.storeId;
  newData.matchId = teamInfo.matchId;
  return request.post({ url: '/ozon/delivery-methods', data: newData })
}

// 更新指定配送方式
export const updateDeliveryMethod = (id, newData) => {
  newData.storeId = teamInfo.storeId;
  newData.matchId = teamInfo.matchId;
  return request.put({ url: `/ozon/delivery-methods/${id}`, data: newData })
}

// 删除指定配送方式
export const deleteDeliveryMethod = (id) => {
  return request.delete({ url: `/ozon/delivery-methods/${id}?storeId=${teamInfo.storeId}&matchId=${teamInfo.matchId}` })
}

// 检查配送方式名称是否唯一
export const checkMethodNameUnique = (name, id) => {
  const storeId = teamInfo.storeId;
  const matchId = teamInfo.matchId;
  return request.post({
    url: '/ozon/delivery-methods/check-unique',
    data: { name, id, storeId, matchId }
  })
}

// 归档指定配送方式
export const archiveDeliveryMethod = (id) => {
  return request.put({ url: `/ozon/delivery-methods/${id}/archive?storeId=${teamInfo.storeId}&matchId=${teamInfo.matchId}` })
}

// 导出所有配送方式信息
export const exportDeliveryMethodExcel = () => {
  return request.download({ url: '/ozon/delivery-methods/export', responseType: 'blob' })
}

// 获取指定仓库的配送方式
export const getWarehouseDeliveryMethods = (warehouseId) => {
  return request.get({ url: `/ozon/delivery-methods/warehouse/${warehouseId}?storeId=${teamInfo.storeId}&matchId=${teamInfo.matchId}` })
}

// ------------------------ 库存管理 ------------------------

// 更新库存
export const updateStock = (newData) => {
  newData.storeId = teamInfo.storeId;
  newData.matchId = teamInfo.matchId;
  return request.put({ url: '/ozon/stocks', data: newData })
}

// 获取指定仓库的库存
export const getWarehouseStocks = (warehouseId) => {
  return request.get({ url: `/ozon/stocks/warehouse/${warehouseId}?storeId=${teamInfo.storeId}&matchId=${teamInfo.matchId}` })
}

// 获取指定商品的库存
export const getProductStocks = (productDetailId) => {
  return request.get({ url: `/ozon/stocks/product/${productDetailId}?storeId=${teamInfo.storeId}&matchId=${teamInfo.matchId}` })
}

// 获取所有商品的库存信息
export const getProductsStocks = () => {
  return request.get({
    url: `ozon/stocks/products?storeId=${teamInfo.storeId}&matchId=${teamInfo.matchId}`,
  })
}

// 导出库存信息
export const exportStockExcel = () => {
  return request.download({ url: '/ozon/stocks/export', responseType: 'blob' })
}

// ------------------------ 订单管理 ------------------------

// 获取订单过滤选项
export const getOrderFilterOptions = () => {
  return request.get({
    url: `/ozon/orders/filter-options?storeId=${teamInfo.storeId}&matchId=${teamInfo.matchId}`
  })
}

// 获取所有订单
export const getOrders = () => {
  return request.get({ url: `/ozon/orders?storeId=${teamInfo.storeId}&matchId=${teamInfo.matchId}` })
}

// 获取指定订单的信息
export const getOrderById = (id) => {
  return request.get({ url: `/ozon/orders/${id}?storeId=${teamInfo.storeId}&matchId=${teamInfo.matchId}` })
}

// 创建配送方式
export const createOrder = (newData) => {
  newData.storeId = teamInfo.storeId;
  newData.matchId = teamInfo.matchId;
  return request.post({ url: '/ozon/orders', data: newData })
}

// 指定订单追踪号码
export const assignTraceNumber = (id, traceNumber) => {
  const storeId = teamInfo.storeId;
  const matchId = teamInfo.matchId;
  return request.put(
    {
      url: `/ozon/orders/${id}/track`,
      data: { traceNumber, storeId, matchId }
    })
}

// 导出所有订单信息
export const exportOrderExcel = () => {
  return request.download({ url: '/ozon/orders/export', responseType: 'blob' })
}

// ------------------------ 仓库选项 ------------------------

// 获取所有仓库选项
export const getWarehouseOptions = () => {
  return request.get({ url: `/ozon/warehouses/options?storeId=${teamInfo.storeId}&matchId=${teamInfo.matchId}` })
}

