/*
 * @Author: 这货不是酷盖
 * @Date: 2025/1/12 14:23
 * @LastEditors: 这货不是酷盖
 * @LastEditTime: 2025/1/12 14:23
 * @FilePath: ozon.ts
 * @Description:
 */

import { component } from '@/components/DiyEditor/components/mobile/NavigationBar/config';
import { LayoutOzon } from '@/utils/routerHelper';

export const menus = [
  {
    id: 1,
    title: '首页',
    route: 'ozonHome',
    children: [
      {
        path: '/ozonHome',
        component: LayoutOzon,
        redirect: '/ozonHome/homePage',
        name: 'ozonHome',
        meta: { title: '首页', hiddenMenu: true, hidden: true, activeRoute: 'ozonHome' },
        children: [
          {
            path: 'homePage',
            component: () => import('@/views/Ozon/home/HomePage.vue'),
            name: 'HomeDashboard',
            meta: {
              title: '首页',
              noCache: false,
              affix: true,
              activeRoute: 'ozonHome',
              route: '/ozonHome/homePage',
            }
          }
        ]
      }
    ]
  },
  {
    id: 2,
    title: '商品',
    route: 'ozonProduct',
    useDropDown: true,
    children: [
      {
        path: '/ozonProduct',
        component: LayoutOzon,
        redirect: '/ozonProduct/commoditylist',
        name: 'ozonProduct',
        meta: { title: '商品管理', hiddenMenu: true, hidden: true, activeRoute: 'ozonProduct' },
        children: [
          {

            path: 'commoditylist',
            component: () => import('@/views/Ozon/commodity/CommodityListPage.vue'),
            name: 'commoditylist',
            meta: {
              title: '商品列表',
              noCache: false,
              affix: true,
              activeRoute: 'ozonProduct',
              route: '/ozonProduct/commoditylist'
            }
          },
          {
            path: 'commodityAdd',
            component: () => import('@/views/Ozon/commodity/CommodityAddPage.vue'),
            name: 'CommodityAdd',
            meta: {
              title: '添加商品',
              noCache: false,
              affix: true,
              activeRoute: 'ozonProduct',
              route: '/ozonProduct/commodityAdd'
            }
          },
          {
            path: 'commodityCreate',
            component: () => import('@/views/Ozon/commodity/CommodityCreatePage.vue'),
            name: 'CommodityCreate',
            meta: {
              title: '创建商品',
              noCache: false,
              affix: true,
              activeRoute: 'ozonProduct',
              route: '/ozonProduct/CommodityCreate'
            }
          },
          {
            path: 'CommodityUpdate',
            component: () => import('@/views/Ozon/commodity/CommodityUpdatePage.vue'),
            name: 'CommodityUpdate',
            meta: {
              title: '编辑商品',
              hiddenMenu: true,
              activeRoute: 'ozonProduct',
              route: '/ozonProduct/CommodityUpdate'
            }
          },
          {
            path: 'certificates',
            component: () => import('@/views/Ozon/commodity/CertificatesPage.vue'),
            name: 'Certificates',
            meta: {
              title: '质量证书',
              activeRoute: 'ozonProduct',
              route: '/ozonProduct/certificates'
            }
          }, {
            path: 'mybrands',
            component: () => import('@/views/Ozon/commodity/MybrandsPage.vue'),
            name: 'Mybrands',
            meta: {
              title: '品牌',
              noCache: false,
              affix: true,
              activeRoute: 'ozonProduct',
              route: '/ozonProduct/mybrands'
            }
          }, {
            path: 'mybrandsFile',
            component: () => import('@/views/Ozon/commodity/MyBrandsFilePage.vue'),
            name: 'MybrandsFile',
            meta: {
              title: '品牌文件',
              noCache: false,
              affix: true,
              activeRoute: 'ozonProduct',
              route: '/ozonProduct/mybrandsFile'
            },
          }
        ]
      }
    ]
  },
  {
    id: 3,
    title: '价格和促销活动',
    route: 'ozonPricePromotion',
    useDropDown: true,
    children: [
      {
        path: '/ozonPricePromotion',
        component: LayoutOzon,
        redirect: '/ozonPricePromotion/discount',
        name: 'PricePromotion',
        meta: { title: '价格和促销活动', hiddenMenu: true, hidden: true, activeRoute: 'ozonPricePromotion' },
        children: [
          {
            path: 'discount',
            component: () => import('@/views/Ozon/discount/index.vue'),
            name: 'PricePromotionDiscount',
            meta: {
              title: '折扣活动',
              noCache: false,
              affix: true,
              activeRoute: 'ozonPricePromotion',
              route: '/ozonPricePromotion/discount'
            }
          },
          // 新增创建促销活动路由
          {
            path: 'create',
            component: () => import('@/views/Ozon/discount/components/DiscountCreate.vue'),
            name: 'DiscountCreate',
            meta: {
              title: '创建促销活动',
              activeRoute: 'ozonPricePromotion',
              route: '/ozonPricePromotion/create'
            }
          },
          // 促销活动详情路由
          {
            path: 'detail/:id',
            component: () => import('@/views/Ozon/discount/components/DiscountDetail.vue'),
            name: 'DiscountDetail',
            meta: {
              hiddenMenu: true,
              title: '促销活动详情',
              activeRoute: 'ozonPricePromotion',
              route: '/ozonPricePromotion/detail/:id'
            }
          }
        ]
      }
    ]
  },
  {
    id: 4,
    route: 'ozonFBP',
    title: 'FBP',
    meta: { title: 'FBP', },
    children: []
  },
  {
    id: 5,
    title: '物流',
    route: 'ozonLogistics',
    useDropDown: true,
    children: [
      {
        path: '/ozonLogistics',
        component: LayoutOzon,
        redirect: '/ozonLogistics/warehouse',
        name: 'Logistics',
        meta: { title: '仓库和方式', hiddenMenu: true, hidden: true, activeRoute: 'ozonLogistics' },
        children: [
          {
            path: 'orders',
            component: () => import('@/views/Ozon/order/index.vue'),
            name: 'OrdersFromMyWarehouse',
            meta: {
              title: '来自我的仓库的订单',
              noCache: false,
              affix: true,
              activeRoute: 'ozonLogistics',
              route: '/ozonLogistics/orders'
            }
          },
          {
            path: 'warehouse',
            component: () => import('@/views/Ozon/warehouse/index.vue'),
            name: 'WarehousesAndMethods',
            meta: {
              title: '仓库和方式',
              noCache: false,
              affix: true,
              activeRoute: 'ozonLogistics',
              route: '/ozonLogistics/warehouse'
            },

          }
        ]
      }
    ]
  },
  {
    id: 6,
    route: 'ozonFinance',
    title: '财务',
    meta: { title: '财务', },
    children: []
  },
  {
    id: 7,
    route: 'ozonAnalysis',
    title: '分析',
    meta: { title: '分析', },
    children: []
  },
  {
    id: 8,
    title: '推广',
    route: 'ozonPromotion',
    children: [
      {
        path: '/ozonPromotion',
        component: LayoutOzon,
        redirect: '/ozonPromotion/ad',
        name: 'Promotion',
        meta: { title: '推广管理', hiddenMenu: true, hidden: true, activeRoute: 'ozonPromotion' },
        children: [
          {
            path: 'ad',
            component: () => import('@/views/Ozon/promotion/index.vue'),
            name: 'PromotionAd',
            meta: {
              title: '广告推广',
              noCache: false,
              affix: true,
              activeRoute: 'ozonPromotion',
              route: '/ozonPromotion/ad'
            }
          }
        ]
      }
    ]
  }

];

function flatten(arr: any) {
  let result = []
  for (let i = 0; i < arr.length; i++) {
    if (Array.isArray(arr[i])) {
      result = result.concat(flatten(arr[i]))
    } else {
      result.push(arr[i])
    }
  }
  return result
}
const transRoute = menus.map((menu) => menu.children)
console.log('ozon routes', flatten([...transRoute]))

const ozonRoutes = [
  {
    path: '/',
    component: LayoutOzon,
    name: 'LayoutOzon',
    meta: { hiddenMenu: true, hidden: true },
    children: [

      // 新建仓库页面
      {
        path: '/ozonLogistics/warehouse/create',
        name: 'WarehouseCreate',
        component: () => import('@/views/Ozon/warehouseCreate/index.vue'),
        meta: { title: '新建仓库', activeRoute: 'ozonLogistics' },
      },
      // 编辑仓库页面
      {
        path: '/ozonLogistics/warehouse/:id/edit',
        name: 'WarehouseEdit',
        component: () => import('@/views/Ozon/warehouseCreate/index.vue'),
        props: true,
        meta: { title: '编辑仓库', activeRoute: 'ozonLogistics' },
      },
      // 添加方式页面
      {
        path: '/ozonLogistics/warehouse/:warehouseId/method/create',
        name: 'MethodCreate',
        component: () => import('@/views/Ozon/deliveryMethod/index.vue'),
        props: true,
        meta: { title: '添加方式', activeRoute: 'ozonLogistics' },
      },
      // 编辑方式页面
      {
        path: '/ozonLogistics/warehouse/:warehouseId/method/:methodId/edit',
        name: 'MethodEdit',
        component: () => import('@/views/Ozon/deliveryMethod/index.vue'),
        props: true,
        meta: { title: '编辑方式', activeRoute: 'ozonLogistics' },
      },
      // 仓库库存页面
      {
        path: '/ozonLogistics/warehouse/:warehouseId/stocks',
        name: 'Stocks',
        component: () => import('@/views/Ozon/stock/index.vue'),
        props: true,
        meta: { title: '库存商品', activeRoute: 'ozonLogistics' },
      },
      // 仓库订单页面
      {
        path: '/ozonLogistics/orders',
        name: 'OrdersFromMyWarehouse',
        component: () => import('@/views/Ozon/order/index.vue'),
        props: true,
        meta: { activeRoute: 'ozonLogistics' },
      },
    ],
  },
  {
    path: '/ozonUser',
    component: LayoutOzon,
    name: 'ozonUser',
    meta: { hiddenMenu: true, hidden: true },
    children: [
      {
        path: 'setting',
        name: 'userSetting',
        component: () => import('@/views/Ozon/user/UserPage.vue'),
        redirect: '/ozonUser/setting/accunt',
        children: [{
          path: 'accunt',
          name: 'userAccunt',
          component: () => import('@/views/Ozon/user/components/AccuntPage.vue'),
        },
        {
          path: 'company',
          name: 'userCompany',
          component: () => import('@/views/Ozon/user/components/CompanyPage.vue'),
        },
        {
          path: 'commodity',
          name: 'userCommodity',
          component: () => import('@/views/Ozon/user/components/CommodityPage.vue'),
        },
        ]
      },
    ],
  },
  {
    path: '/ozonProduct',
    component: LayoutOzon,
    meta: { hiddenMenu: true, hidden: true },
    children: [{
      path: 'mybrandsFile/add',
      name: 'AddBrandFile',
      component: () => import('@/views/Ozon/commodity/AddBrandFilePage.vue')
    }
    ]

  },
  {
    path: '/ozonLogin',
    component: () => import('@/views/Ozon/ozonLogin/index.vue'),
    redirect: '/ozonLogin/login',
    meta: { hiddenMenu: true, hidden: true },
    children: [
      {
        path: 'login',
        component: () => import('@/views/Ozon/ozonLogin/login.vue'),
      },
      {
        path: 'phone',
        name: 'phoneLogin',
        component: () => import('@/views/Ozon/ozonLogin/phone.vue'),
      },
      {
        path: 'email',
        name: 'emailLogin',
        component: () => import('@/views/Ozon/ozonLogin/email.vue'),
      },
      {
        path: 'code',
        name: 'codeLogin',
        component: () => import('@/views/Ozon/ozonLogin/code.vue')
      },
      {
        path: 'name',
        name: 'nameLogin',
        component: () => import('@/views/Ozon/ozonLogin/name.vue')
      },
      {
        path: 'corporation',
        name: 'corporationLogin',
        component: () => import('@/views/Ozon/ozonLogin/corporation.vue')
      }, {
        path: 'userMes',
        name: 'userMes',
        component: () => import('@/views/Ozon/ozonLogin/UserMesPage.vue')
      }
    ]
  },



  ...flatten([...transRoute])
];

export default ozonRoutes;
