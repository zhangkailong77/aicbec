/*
 * @Description:
 * @Author: M_Joe
 * @Date: 2024-01-08 17:01:58
 * @LastEditTime: 2024-03-25 17:29:41
 * @LastEditors: zuoben 1214237256@qq.com
 * @Reference:
 */
import { Layout, LayoutAliExpress, LayoutAliExpressNoSide } from '@/utils/routerHelper'
const { t } = useI18n()

export const menus = [
  {
    id: 1,
    title: '我的速卖通',
    route: 'mineAliExpress',
    children: [
      {
        path: '/smtAccount',
        component: LayoutAliExpress,
        redirect: '/smtAccount/index',
        name: 'SmtAccount',
        meta: { title: '账号及认证', hidden: true, activeRoute: 'mineAliExpress' },
        children: [
          {
            path: 'index',
            component: () => import('@/views/AliExpress/Account/Index.vue'),
            name: 'SmtAccountInfo',
            meta: {
              title: '账号信息',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'mineAliExpress',
              route: '/smtAccount/index'
            }
          }
        ]
      },
      {
        path: '/smtQentrance',
        component: LayoutAliExpress,
        redirect: '/smtQentrance/index',
        name: 'SmtQentrance',
        meta: { title: '快捷入口', hidden: true, activeRoute: 'mineAliExpress' },
        children: [
          {
            path: 'index',
            component: () => import('@/views/AliExpress/ExpressEntrance/Index.vue'),
            name: 'SmtQentrancePublish',
            meta: {
              title: '发布产品',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              // activeRoute: 'mineAliExpress',
              activeRoute: 'AliExpressProManage',
              activeMenu: '/smtPro/index',
              // route: '/smtQentrance/index'
              route: '/smtPro/index',
              target: '_blank'
            }
          },
          {
            path: 'manage',
            component: () => import('@/views/AliExpress/Account/Index.vue'),
            name: 'SmtQentranceMg',
            meta: {
              title: '管理产品',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              // activeRoute: 'mineAliExpress',
              activeRoute: 'AliExpressProManage',
              activeMenu: '/smtPro/productMg',
              // route: '/smtPro/index',
              route: '/smtPro/productMg',
              target: '_blank'
            }
          }
        ]
      }
    ]
  },
  {
    id: 2,
    title: '商品管理',
    route: 'AliExpressProManage',
    children: [
      {
        path: '/smtPro',
        component: LayoutAliExpress,
        redirect: '/smtPro/index',
        name: 'SmtPro',
        meta: { title: '产品信息', hidden: true, activeRoute: 'AliExpressProManage' },
        children: [
          {
            path: 'index',
            component: () => import('@/views/AliExpress/ProductInfo/publish.vue'),
            name: 'SmtProPublish',
            meta: {
              title: '发布产品',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'AliExpressProManage',
              route: '/smtPro/index',
              activeMenu: '/smtPro/index' // activeMenu作为左边菜单激活用, 一级二级复用高亮请保持该字段相同
            }
          },
          // 隐藏的菜单，路由可用
          {
            path: 'addProduct',
            component: () => import('@/views/AliExpress/ProductInfo/add.vue'),
            name: 'SmtProAdd',
            meta: {
              hideMenu: true, // !!菜单隐藏项目
              title: '添加产品',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'AliExpressProManage', // 顶部高亮用
              route: '/smtPro/addProduct',
              activeMenu: '/smtPro/index' // activeMenu作为左边菜单激活用
            }
          },
          {
            path: 'productMg',
            component: () => import('@/views/AliExpress/ProductInfo/manage.vue'),
            name: 'SmtProMg',
            meta: {
              title: '管理产品',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'AliExpressProManage',
              route: '/smtPro/productMg',
              activeMenu: '/smtPro/productMg' // activeMenu作为左边菜单激活用
            }
          },
          {
            path: 'productRecommend',
            component: () => import('@/views/AliExpress/ProductInfo/recommend.vue'),
            name: 'SmtProRec',
            meta: {
              title: '橱窗推荐商品',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'AliExpressProManage',
              route: '/smtPro/productRecommend',
              activeMenu: '/smtPro/productRecommend' // activeMenu作为左边菜单激活用
            }
          },
          {
            path: 'productPictures',
            component: () => import('@/views/AliExpress/ProductInfo/pictures.vue'),
            name: 'SmtProPictures',
            meta: {
              title: '管理图片银行',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'AliExpressProManage',
              route: '/smtPro/productPictures',
              activeMenu: '/smtPro/productPictures' // activeMenu作为左边菜单激活用
            }
          }
        ]
      },
      {
        path: '/smtMasMg',
        component: LayoutAliExpress,
        redirect: '/smtMasMg/index',
        name: 'SmtMasCarriagePlate',
        meta: { title: '模板管理',  hidden: true, activeRoute: 'AliExpressProManage' },
        children: [
          {
            path: 'index',
            component: () => import('@/views/AliExpress/ProductInfo/carriagePlate.vue'),
            name: 'SmtMasMgIndex',
            meta: {
              title: '运费模板',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'AliExpressProManage',
              route: '/smtMasMg/index'
            }
          },
          {
            path: 'add',
            component: () => import('@/views/AliExpress/ProductInfo/carriagePlateAdd.vue'),
            name: 'SmtMasMgAdd',
            meta: {
              hideMenu: true, // !!菜单隐藏项目
              title: '创建运费模板',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'AliExpressProManage',
              route: '/smtMasMg/add',
              activeMenu: '/smtMasMg/index'
            }
          }
        ]
      }
    ]
  },
  {
    id: 3,
    title: '交易订单',
    route: 'TradingOrder',
    children: [
      {
        path: '/smtTrading',
        component: LayoutAliExpress,
        redirect: '/smtTrading/index',
        name: 'SmtTradingOrder',
        meta: { title: '我的订单', hidden: true, activeRoute: 'TradingOrder' },
        children: [
          {
            path: 'index',
            component: () => import('@/views/AliExpress/Trad/Index.vue'),
            name: 'SmtTradingOrderMine',
            meta: {
              title: '所有订单',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'TradingOrder',
              route: '/smtTrading/index'
            }
          },
          {
            path: 'toPay',
            component: () => import('@/views/AliExpress/Trad/Index.vue'),
            name: 'SmtTradingOrderToPay',
            meta: {
              title: '待付款',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'TradingOrder',
              route: '/smtTrading/toPay'
            }
          },
          {
            path: 'toSend',
            component: () => import('@/views/AliExpress/Trad/Index.vue'),
            name: 'SmtTradingOrderToSend',
            meta: {
              title: '待发货',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'TradingOrder',
              route: '/smtTrading/toSend'
            }
          },
          {
            path: 'toReceive',
            component: () => import('@/views/AliExpress/Trad/Index.vue'),
            name: 'SmtTradingOrderToReceive',
            meta: {
              title: '待收货',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'TradingOrder',
              route: '/smtTrading/toReceive'
            }
          },
          {
            path: 'complete',
            component: () => import('@/views/AliExpress/Trad/Index.vue'),
            name: 'SmtTradingOrderComplete',
            meta: {
              title: '已完成',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'TradingOrder',
              route: '/smtTrading/complete'
            }
          },
          // 隐藏的菜单，路由可用
          {
            path: 'delivery',
            component: () => import('@/views/AliExpress/ProductInfo/delivery.vue'),
            name: 'SmtTradingOrderDelivery',
            meta: {
              hideMenu: true, // !!菜单隐藏项目
              title: '添加产品',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'TradingOrder', // 顶部高亮用
              route: '/smtTrading/delivery',
            }
          },
        ]
      },
      {
        path: '/smtTrading1',
        component: LayoutAliExpress,
        redirect: '/smtTrading1/index1',
        name: 'SmtTradingOrder1',
        meta: { title: '退货/退款订单', hidden: true, activeRoute: 'TradingOrder' },
        children: [
          {
            path: 'index1',
            component: () => import('@/views/AliExpress/Trad/Index1.vue'),
            name: 'SmtTradingOrderMine1',
            meta: {
              title: '所有订单',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'TradingOrder',
              route: '/smtTrading1/index1'
            }
          }
        ]
      },
      {
        path: '/smtTradingDetail',
        component: LayoutAliExpressNoSide,
        redirect: '/smtTradingDetail/index',
        name: 'SmtTradingOrderDetail',
        meta: { hideMenu: true, hidden: true, title: '订单详情', activeRoute: 'TradingOrder' },
        children: [
          {
            path: 'index',
            component: () => import('@/views/AliExpress/Trad/detail.vue'),
            name: 'SmtTradingOrderDetailPage',
            meta: {
              title: '订单详情',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'TradingOrder',
              route: '/smtTradingDetail/index'
            }
          }
        ]
      }
    ]
  },
  {
    id: 4,
    title: '店铺管理',
    route: 'smtShop',
    children: [
      {
        path: '/smtShopManage',
        component: LayoutAliExpress,
        redirect: '/smtShopManage/shopInforSail',
        name: 'SmtShopManage',
        meta: { title: '店铺管理', hidden: true, activeRoute: 'smtShop' },
        children: [
          {
            path: 'shopInforSail',
            component: () => import('@/views/AliExpress/Shop/shopInforSail.vue'),
            name: 'shopInforSail',
            meta: {
              title: '店铺信息',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'smtShop',
              route: '/smtShopManage/shopInforSail'
            }
          },
          {
            path: 'renovationSail',
            component: () => import('@/views/AliExpress/Shop/renovationSail.vue'),
            name: 'renovationSail',
            meta: {
              title: '店铺装修',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'smtShop',
              route: '/smtShopManage/renovationSail'
            }
          }
        ]
      }
    ]
  },
  {
    id: 5,
    title: '营销活动',
    route: 'marketing',
    children: [
      {
        path: '/smtMarketing',
        component: LayoutAliExpress,
        redirect: '/smtMarketing/limitList',
        name: 'smtMarketing',
        meta: { title: '店铺活动', hidden: true, activeRoute: 'marketing' },
        children: [
          {
            path: 'limitList',
            component: () => import('@/views/AliExpress/Marketing/Index.vue'),
            name: 'smtMarketing',
            meta: {
              title: '限时限量打折',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'marketing',
              route: '/smtMarketing/limitList'
            }
          },
          {
            path: 'shopDiscount',
            component: () => import('@/views/AliExpress/Marketing/Index.vue'),
            name: 'shopDiscount',
            meta: {
              title: '全店铺打折',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'marketing',
              route: '/smtMarketing/shopDiscount'
            }
          },
          {
            path: 'fullSubList',
            component: () => import('@/views/AliExpress/Marketing/Index.vue'),
            name: 'fullSubList',
            meta: {
              title: '店铺满立减',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'marketing',
              route: '/smtMarketing/fullSubList'
            }
          }
        ]
      },
      {
        path: '/smtCoupon',
        component: LayoutAliExpress,
        redirect: '/smtCoupon/getDiscountList',
        name: 'smtCoupon',
        meta: { title: '店铺优惠券', hidden: true, activeRoute: 'smtCoupon' },
        children: [
          {
            path: 'getDiscountList',
            component: () => import('@/views/AliExpress/Marketing/Index.vue'),
            name: 'smtCoupon',
            meta: {
              title: '领取型优惠券活动',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'smtCoupon',
              route: '/smtCoupon/getDiscountList'
            }
          },
          {
            path: 'issueDiscountList',
            component: () => import('@/views/AliExpress/Marketing/Index.vue'),
            name: 'issueDiscountList',
            meta: {
              title: '定向发放型优惠券活动',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'smtCoupon',
              route: '/smtCoupon/issueDiscountList'
            }
          },
          {
            path: 'secRobDiscountList',
            component: () => import('@/views/AliExpress/Marketing/Index.vue'),
            name: 'secRobDiscountList',
            meta: {
              title: '秒抢优惠券活动',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'smtCoupon',
              route: '/smtCoupon/secRobDiscountList'
            }
          },
          {
            path: 'personGasList',
            component: () => import('@/views/AliExpress/Marketing/Index.vue'),
            name: 'personGasList',
            meta: {
              title: '聚人气优惠券活动',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'smtCoupon',
              route: '/smtCoupon/personGasList'
            }
          }
        ]
      },
      {
        path: '/marketingDetail',
        component: LayoutAliExpress,
        redirect: '/marketingDetail/shopDiscDetail',
        name: 'marketingDetail',
        meta: { hideMenu: true, hidden: true, title: '详情', activeRoute: 'TradingOrder' },
        children: [
          {
            path: 'shopDiscDetail',
            component: () => import('@/views/AliExpress/Marketing/detail.vue'),
            name: 'marketingDetail',
            meta: {
              title: '详情',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'TradingOrder',
              route: '/marketingDetail/shopDiscDetail'
            }
          }
        ]
      },
      {
        path: '/marketingCreated',
        component: LayoutAliExpress,
        redirect: '/marketingCreated/shopDiscCreated',
        name: 'marketingCreated',
        meta: { hideMenu: true, hidden: true, title: '详情', activeRoute: 'TradingOrder' },
        children: [
          {
            path: 'shopDiscCreated',
            component: () => import('@/views/AliExpress/Marketing/add.vue'),
            name: 'marketingCreated',
            meta: {
              title: '新增',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'TradingOrder',
              route: '/marketingCreated/shopDiscCreated'
            }
          }
        ]
      }
    ]
  },
  {
    id: 6,
    title: '数据中心',
    route: '/dataCenter',
    children: [
      {
        path: '/dataOverview',
        component: LayoutAliExpress,
        redirect: '/dataOverview/dataRealTime',
        name: 'dataOverview',
        meta: { title: '数据概览', hidden: true, activeRoute: 'dataCenter' },
        children: [
          {
            path: 'dataRealTime',
            component: () => import('@/views/AliExpress/DataCenter/dataRealTime.vue'),
            name: 'dataRealTime',
            meta: {
              title: '实时概况',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'dataCenter',
              route: '/dataOverview/dataRealTime'
            }
          },
          {
            path: 'dataMakeBargain',
            component: () => import('@/views/AliExpress/DataCenter/dataMakeBargain.vue'),
            name: 'dataMakeBargain',
            meta: {
              title: '成交分析',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'dataCenter',
              route: '/dataOverview/dataMakeBargain'
            }
          },
          {
            path: 'dataTradeAnalyse',
            component: () => import('@/views/AliExpress/DataCenter/dataTradeAnalyse.vue'),
            name: 'dataTradeAnalyse',
            meta: {
              title: '行业分析',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'dataCenter',
              route: '/dataOverview/dataTradeAnalyse'
            }
          }
        ]
      }
    ]
  },
  {
    id: 7,
    title: '收款提现',
    route: '/accountWithdrawal',
    children: [
      {
        path: '/smtAccountMoney',
        component: LayoutAliExpress,
        redirect: '/smtAccountMoney/accountSail',
        name: 'smtAccountMoney',
        meta: { title: '我的账户', hidden: true, activeRoute: 'accountWithdrawal' },
        children: [
          {
            path: 'accountSail',
            component: () => import('@/views/AliExpress/Account/accountSail.vue'),
            name: 'accountSail',
            meta: {
              title: '速卖通账户',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'accountWithdrawal',
              route: '/smtAccountMoney/accountSail'
            }
          }
        ]
      },
      {
        path: '/smtAccountCreated',
        component: LayoutAliExpress,
        redirect: '/smtAccountCreated/addAccount',
        name: 'smtAccountCreated',
        meta: { hideMenu: true, hidden: true, title: '新增', activeRoute: 'TradingOrder' },
        children: [
          {
            path: 'addAccount',
            component: () => import('@/views/AliExpress/Account/addAccount.vue'),
            name: 'smtAccountCreated',
            meta: {
              title: '新增',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'accountWithdrawal',
              route: '/smtAccountCreated/addAccount'
            }
          }
        ]
      },
      {
        path: '/smtAccountCreatedUpd',
        component: LayoutAliExpress,
        redirect: '/smtAccountCreatedUpd/addEditAccountInfo',
        name: 'smtAccountCreatedUpd',
        meta: { hideMenu: true, hidden: true, title: '新增', activeRoute: 'TradingOrder' },
        children: [
          {
            path: 'addEditAccountInfo',
            component: () => import('@/views/AliExpress/Account/addEditAccountInfo.vue'),
            name: 'smtAccountCreatedUpd',
            meta: {
              title: '新增',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'accountWithdrawal',
              route: '/smtAccountCreatedUpd/addEditAccountInfo'
            }
          }
        ]
      }
    ]
  }
]

function flatten(arr) {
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
console.log('aliExpress routes', flatten([...transRoute]))

const aliRoutes = [
  ...flatten([...transRoute])
  // {
  //   path: '/mineAliExpress',
  //   component: LayoutAliExpress,
  //   redirect: '/mineAliExpress/index',
  //   name: 'MineAliExpress',
  //   meta: {},
  //   children: [
  //     {
  //       path: 'index',
  //       component: () => import('@/views/AliExpress/Account/Index.vue'),
  //       name: 'AliExpressAccountIndex',
  //       meta: {
  //         title: '账号信息',
  //         icon: 'ep:home-filled',
  //         noCache: false,
  //         affix: true
  //       }
  //     },
  //     {
  //       path: 'publishProducts',
  //       component: () => import('@/views/AliExpress/ExpressEntrance/Index.vue'),
  //       name: 'AliExpressPublishProducts',
  //       meta: {
  //         title: '发布产品',
  //         icon: 'ep:home-filled',
  //         noCache: false,
  //         affix: true
  //       }
  //     }
  //   ]
  // },
  // {
  //   path: '/aliExpressProMg',
  //   component: LayoutAliExpress,
  //   redirect: '/aliExpressProMg/index',
  //   name: 'AliExpressProMg',
  //   meta: {},
  //   children: [
  //     {
  //       path: 'index',
  //       component: () => import('@/views/AliExpress/Account/Index.vue'),
  //       name: 'AliExpressProMgIndex',
  //       meta: {
  //         title: '发布产品',
  //         icon: 'ep:home-filled',
  //         noCache: false,
  //         affix: true
  //       }
  //     },
  //     {
  //       path: 'publishProducts',
  //       component: () => import('@/views/AliExpress/ExpressEntrance/Index.vue'),
  //       name: 'AliExpressProMgIndexPublish',
  //       meta: {
  //         title: '管理产品',
  //         icon: 'ep:home-filled',
  //         noCache: false,
  //         affix: true
  //       }
  //     }
  //   ]
  // }
]

export default aliRoutes
