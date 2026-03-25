/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-03-15 16:14:59
 * @LastEditors: DaiJiaMing 852863600@qq.com
 * @LastEditTime: 2024-04-11 16:12:29
 * @FilePath: shopee.ts
 * @Descripttion:
 */
import { LayoutShopee, LayoutShopeeNoSide } from '@/utils/routerHelper'
const { t } = useI18n()

export const menus = [
  {
    path: '/shopee',

    title: 'Seller Center',
    redirect: '/shopee/index',
    component: LayoutShopee,
    name: 'shopee',
    meta: { hidden: true, title: '首页' },
    children: [
      {
        path: 'index',
        name: 'shopeeIndex',
        component: () => import('@/views/Shopee/products/Index.vue'),
        meta: {
          hidden: true,
          hideMenu: true,
          title: '首页',
          icon: 'ep:home-filled',
          noCache: false,
          affix: true,
          route: '/shopee/index'
        }
      },
      {
        path: 'order',
        name: 'shopeeOrder',
        meta: { title: '订单' },
        children: [
          {
            path: 'index',
            component: () => import('@/views/Shopee/products/orderList.vue'),
            name: 'shopeeOrderIndex',
            meta: {
              title: '我的订单',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '/shopee/order/index'

            }
          },
          {
            path: '#',
            meta: {
              title: '批次出货',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#1'
            }
          },
          {
            path: '#',
            meta: {
              title: '取消',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#2'
            }
          },
          {
            path: 'returnsRefunds',
            component: () => import('@/views/Shopee/products/success.vue'),
            meta: {
              title: '退货/退款',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '/shopee/order/returnsRefunds'

            }
          },
          {
            path: '#',
            meta: {
              title: '物流设置',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#3'
            }
          }
        ]
      },
      {
        path: 'goods',
        name: 'shopeeGoods',
        meta: { title: '商品' },
        children: [
          {
            path: 'mine',
            name: 'shopeeGoodsMine',
            component: () => import('@/views/Shopee/products/list.vue'),
            meta: {
              title: '我的商品',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '/shopee/goods/mine'

            }
          },
          {
            path: 'add',
            name: 'shopeeGoodsAdd',
            component: () => import('@/views/Shopee/products/add.vue'),
            meta: {
              title: '添加商品',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '/shopee/goods/add'

            }
          },
          {
            path: '#',
            meta: {
              title: '商品违规',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#21'
            }
          },
          {
            path: '#',
            meta: {
              title: '商品设置',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#22'
            }
          }
        ]
      },
      {
        path: 'callCenter',
        name: 'callCenter',
        meta: { hidden: false, title: '营销中心',breadcrumbTitle:'我的行销中心' },
        redirect: '/shopee/callCenter/index',
        children: [
          {
            path: 'index',
            name: 'shopeeCallCenter',
            component: () => import('@/views/Shopee/callCenter/index.vue'),
            meta: {
              title: '营销中心',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '/shopee/callCenter/index'

            }
          },
          {
            path: 'coupon',
            name: 'shopeeCallCenterCoupon',
            meta: {
              title: '优惠券',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              hideChild:true,
              route: '/shopee/callCenter/coupon/index'

            },
            redirect: '/shopee/callCenter/coupon/index',
            children: [
              {
                path: 'index',
                component: () => import('@/views/Shopee/callCenter/coupon/index.vue'),
                name: 'shopeeCallCenterCouponIndex',
                meta: {
                  title: '优惠卷',
                  icon: 'ep:home-filled',
                  noCache: false,
                  affix: true,
                  hideMenu: true,
                  route: '/shopee/callCenter/coupon/index'
                
                },
              },
              {
                path: 'couponEditer',
                component: () => import('@/views/Shopee/callCenter/coupon/editer.vue'),
                name: 'shopeeOutCallCenterCouponEditer',
                meta: {
                  title: '创建优惠卷',
                  icon: 'ep:home-filled',
                  noCache: false,
                  affix: true,
                  hideMenu: true,
                  route: '/shopee/callCenter/coupon/couponEditer',
                  outPage:true

                }
              },
            ]
          },
          {
            path: 'discount',
            name: 'shopeeCallCenterDiscount',
            meta: {
              title: '我的折扣活动',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              hideMenu:true

            },
            redirect: '/shopee/callCenter/discount/index',
            children: [
              {
                path: 'index',
                component: () => import('@/views/Shopee/callCenter/discount/index.vue'),
                name: 'shopeeCallCenterDiscountIndex',
                meta: {
                  title: '我的折扣活动',
                  icon: 'ep:home-filled',
                  noCache: false,
                  affix: true,
                  hideMenu: true,
                  route: '/shopee/callCenter/discount/index'
                
                },
              },
              {
                path: 'discountEditer',
                component: () => import('@/views/Shopee/callCenter/discount/editer.vue'),
                name: 'shopeeOutCallCenterDiscountEditer',
                meta: {
                  title: '创建新的折扣促销',
                  icon: 'ep:home-filled',
                  noCache: false,
                  affix: true,
                  hideMenu: true,
                  route: '/shopee/callCenter/discount/discountEditer',
                  outPage:true

                }
              }
            ]
          },
          {
            path: 'add',
            name: 'shopeeCallCenterAdd',
            meta: {
              title: '加购优惠',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              hideMenu:true

            },
            redirect: '/shopee/callCenter/add/index',

            children: [
              {
                path: 'index',
                component: () => import('@/views/Shopee/callCenter/add/index.vue'),
                name: 'shopeeCallCenterAddIndex',
                meta: {
                  title: '加购优惠',
                  icon: 'ep:home-filled',
                  noCache: false,
                  affix: true,
                  hideMenu: true,
                  route: '/shopee/callCenter/add/index'
                
                },
              },
              {
                path: 'addEditer',
                component: () => import('@/views/Shopee/callCenter/add/editer.vue'),
                name: 'shopeeOutCallCenterAddEditer',
                meta: {
                  title: '创建新的加购优惠',
                  icon: 'ep:home-filled',
                  noCache: false,
                  affix: true,
                  hideMenu: true,
                  route: '/shopee/callCenter/add/addEditer',
                  outPage:true

                }
              },
            ]
          }, {
            path: 'freight',
            name: 'shopeeCallCenterFreight',
            meta: {
              title: '运费促销',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              hideMenu:true

            },
            redirect: '/shopee/callCenter/freight/index',

            children: [
              {
                path: 'index',
                component: () => import('@/views/Shopee/callCenter/freight/index.vue'),
                name: 'shopeeCallCenterFreightIndex',
                meta: {
                  title: '运费促销',
                  icon: 'ep:home-filled',
                  noCache: false,
                  affix: true,
                  hideMenu: true,
                  route: '/shopee/callCenter/freight/index',

                },
              },
              {
                path: 'freightEditer',
                component: () => import('@/views/Shopee/callCenter/freight/editer.vue'),
                name: 'shopeeOutCallCenterFreightEditer',
                meta: {
                  title: '创建新的运费促销',
                  icon: 'ep:home-filled',
                  noCache: false,
                  affix: true,
                  hideMenu: true,
                  route: '/shopee/callCenter/freight/freightEditer',
                  outPage:true

                }
              },
            ]
          }, {
            path: 'limited',
            name: 'shopeeCallCenterLimited',
            meta: {
              title: '商店的限时选购',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              hideMenu:true

            },
            redirect: '/shopee/callCenter/limited/index',

            children: [
              {
                path: 'index',
                component: () => import('@/views/Shopee/callCenter/limited/index.vue'),
                name: 'shopeeCallCenterLimitedIndex',
                meta: {
                  title: '商店的限时选购',
                  icon: 'ep:home-filled',
                  noCache: false,
                  affix: true,
                  hideMenu: true,
                  route: '/shopee/callCenter/limited/index'
                
                },
              },
              {
                path: 'limitedEditer',
                component: () => import('@/views/Shopee/callCenter/limited/editer.vue'),
                name: 'shopeeOutCallCenterLimitedEditer',
                meta: {
                  title: '创建新的我的店内限时选购',
                  icon: 'ep:home-filled',
                  noCache: false,
                  affix: true,
                  hideMenu: true,
                  route: '/shopee/callCenter/limited/limitedEditer',
                  outPage:true

                }
              }
            ]
          }, {
            path: 'suit',
            name: 'shopeeCallCenterSuit',
            meta: {
              title: '套装优惠',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              hideMenu:true

            },
            redirect: '/shopee/callCenter/suit/index',

            children: [
              {
                path: 'index',
                component: () => import('@/views/Shopee/callCenter/suit/index.vue'),
                name: 'shopeeCallCenterSuitIndex',
                meta: {
                  title: '套装优惠',
                  icon: 'ep:home-filled',
                  noCache: false,
                  affix: true,
                  hideMenu: true,
                  route: '/shopee/callCenter/suit/index'
                
                },
              },
              {
                path: 'suitEditer',
                component: () => import('@/views/Shopee/callCenter/suit/editer.vue'),
                name: 'shopeeOutCallCenterSuitEditer',
                meta: {
                  title: '创建套装优惠',
                  icon: 'ep:home-filled',
                  noCache: false,
                  affix: true,
                  hideMenu: true,
                  route: '/shopee/callCenter/suit/suitEditer',
                  outPage:true
                
                }
              },
            ]
          },

          {
            path: '#',
            meta: {
              title: 'Shopee广告',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#a12'
            }
          },

          {
            path: '#',
            meta: {
              title: '联盟营销',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#a11'
            }
          },
          {
            path: '#',
            meta: {
              title: '平台外广告',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#a10'
            }
          },
          {
            path: '#',
            meta: {
              title: '直播数据中心',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#a9'
            }
          }
        ]
      },
      {
        path: 'bank',
        name: 'shopeeBank',
        meta: { hidden: true, title: '财务', breadcrumbTitle: '我的余额' },
        redirect: '/shopee/bank/balance',

        children: [
          {
            path: '#',
            meta: {
              title: '我的收入',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#a8'
            }
          },
          {
            path: 'balance',
            name: 'shopeeBankBalance',
            meta: {
              title: '我的余额',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              hideChild: true,
              route: '/shopee/bank/balance/index'
            },
            redirect: '/shopee/bank/balance/index',
            children:[
              {
                path: 'index',
                name: 'shopeeBankBalance',
                component: () => import('@/views/Shopee/finance/balance/index.vue'),
                meta: {
                  title: '我的余额',
                  icon: 'ep:home-filled',
                  noCache: false,
                  affix: true,
                  hideMenu: true,
                  route: '/shopee/bank/balance/index'
                },
              },
              {
                path: 'drawing',
                component: () => import('@/views/Shopee/finance/balance/drawing.vue'),
                name: 'shopeeBankBalanceDrawing',
                meta: {
                  title: '提款',
                  icon: 'ep:home-filled',
                  noCache: false,
                  affix: true,
                  hideMenu: true,
                  route: '/shopee/bank/balance/drawing',
                  outPage: true
                }
              }
            ]
          },

          {
            path: '#',
            meta: {
              title: 'Quick Funds',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#a7'
            }
          },
          {
            path: 'account',
            name: 'shopeeBankAccount',
            meta: {
              title: '银行账户',
              breadcrumbTitle: 'Payment Services',
              hideChild: true,
              route: '/shopee/bank/account/index'
            },
            redirect: '/shopee/bank/account/index',
            children: [
              {
                path: 'index',
                name: 'shopeeBankAccountIndex',
                component: () => import('@/views/Shopee/finance/bankAccount/index.vue'),
                meta: {
                  title: '银行账户',
                  icon: 'ep:home-filled',
                  noCache: false,
                  affix: true,
                  route: '/shopee/bank/account/index'
                }
              }
            ]
          },

          {
            path: '#',
            meta: {
              title: '付款设置',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#a6'
            }
          }
        ]
      },
      {
        path: '/#',
        name: 'Shop',
        meta: { hidden: true, title: '数据', activeRoute: 'mineShopee' },
        children: [
          {
            path: '#',
            meta: {
              title: '商业分析',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#a5'
            }
          },
          {
            path: '#',
            meta: {
              title: '账户健康状态',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#a4'
            }
          }
        ]
      },
      {
        path: '/#',
        name: 'Finance',
        meta: { hidden: true, title: '成长', activeRoute: 'mineShopee' },
        children: [
          {
            path: '#',
            meta: {
              title: '优选卖家',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#a3'
            }
          },
          {
            path: '#',
            meta: {
              title: 'International Platform',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#a2'
            }
          }
        ]
      },
      {
        path: '/#',
        name: 'Growth',
        meta: { hidden: true, title: '卖家计划', activeRoute: 'mineShopee' },
        children: [
          {
            path: '#',
            meta: {
              title: '卖家计划',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#a1'
            }
          }
        ]
      },
      {
        path: 'customer',
        name: 'customerService',
        meta: { hidden: true,title: '客服', breadcrumbTitle: '聊天助理'},
        redirect: '/shopee/customer/chatAssistant',
        children: [
          {
            path: 'chatAssistant',
            name: 'customerServiceChatAssistant',
            meta: {
              title: '聊天助理',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              hideChild: true,
              route: '/shopee/customer/chatAssistant/index'
            },
              redirect: '/shopee/customer/chatAssistant/index',

            children:[
              {
                path: 'index',
                name: 'customerService',
                component: () => import('@/views/Shopee/customerService/chatAssistant/index.vue'),
                meta: {
                  title: '聊天助理',
                  icon: 'ep:home-filled',
                  noCache: false,
                  affix: true,
                  hideMenu: true,
                  route: '/shopee/customer/chatAssistant/index'
                },
              },
              {
                path: 'editerDefault',
                component: () => import('@/views/Shopee/customerService/chatAssistant/editer.vue'),
                name: 'customerChatAssistantEditerDefault',
                meta: {
                  title: '编辑商店默认自动回复',
                  icon: 'ep:home-filled',
                  noCache: false,
                  affix: true,
                  hideMenu: true,
                  route: '/shopee/customer/chatAssistant/editerDefault',
                  outPage: true
                }
              },
              {
                path: 'editerTime',
                component: () => import('@/views/Shopee/customerService/chatAssistant/editer.vue'),
                name: 'customerChatAssistantEditerTime',
                meta: {
                  title: '编辑商店下班时间自动回复',
                  icon: 'ep:home-filled',
                  noCache: false,
                  affix: true,
                  hideMenu: true,
                  route: '/shopee/customer/chatAssistant/editerTime',
                  outPage: true
                }
              }
            ]
          },
          {
            path: '#',
            meta: {
              title: '问答小助手',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#81'
            }
          },
          {
            path: '#',
            meta: {
              title: '主动更新',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#82'
            }
          }
        ]
      },
      {
        path: 'shop',
        name: 'Health',
        meta: { title: '商店' },
        children: [
          {
            path: '#',
            meta: {
              title: '商店评价',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#80'
            }
          },
          {
            path: 'profile',
component: () => import('@/views/Shopee/shop/Index.vue'),
            meta: {
              title: '商店介绍',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '/shopee/shop/profile'
            }
          },
          {
            path: '#',
            meta: {
              title: '商店装饰',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#81'
            }
          },
          {
            path: '#',
            meta: {
              title: '商店分类',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#82'
            }
          },
          {
            path: '#',
            meta: {
              title: '媒体空间',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#83'
            }
          },
          {
            path: '#',
            meta: {
              title: '我的报告',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#84'
            }
          }
        ]
      },
      {
        path: 'setting',
        name: 'shopeeSetting',
        meta: { title: '设置' },
        children: [
          {
            path: 'address',
            name: 'shopeeAddress',
            component: () => import('@/views/Shopee/setting/address/index.vue'),
            meta: {
              title: '我的地址',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '/shopee/setting/address'
            }
          },
          {
            path: '#',
            meta: {
              title: '商店设定',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#92'
            }
          },
          {
            path: '#',
            meta: {
              title: '账户',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#93'
            }
          },
          {
            path: '#',
            meta: {
              title: '合作伙伴平台',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#94'
            }
          },
          {
            path: '#',
            meta: {
              title: '安全保护',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#95'
            }
          }
        ]
      },
      {
        path: '/#',
        name: 'Help',
        meta: { hidden: true, title: '帮助', activeRoute: 'mineShopee' },
        children: [
          {
            path: '#',
            meta: {
              title: '卖家服务站点',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#101'
            }
          }
        ]
      },
      // {
      //   path: '',
      //   meta: {
      //     hidden: true,
      //     title: ' ',
      //     icon: 'ep:home-filled',
      //     route: '#'
      //   }
      // },
      // {
      //   path: '/shopee',
      //   component: LayoutShopee,
      //   redirect: '/shopee/index',
      //   name: 'shopee',
      //   meta: { hidden: true, hideMenu: true, title: 'HomePage', activeRoute: 'mineShopee' },
      //   children: [
      //     {
      //       path: 'index',
      //       component: () => import('@/views/Shopee/products/Index.vue'),
      //       name: 'shopee',
      //       meta: {
      //         title: 'HomePage',
      //         icon: 'ep:home-filled',
      //         noCache: false,
      //         affix: true,
      //         activeRoute: 'mineShopee',
      //         route: '/shopee/index'
      //       }
      //     }
      //   ]
      // },
      // {
      //   path: '/addProduct',
      //   component: LayoutShopeeNoSide,
      //   redirect: '/addProduct/index',
      //   name: 'addProduct',
      //   meta: { hidden: true, hideMenu: true, title: 'AddProduct', activeRoute: 'mineShopee' },
      //   children: [
      //     {
      //       path: 'index',
      //       component: () => import('@/views/Shopee/products/add.vue'),
      //       name: 'addProduct',
      //       meta: {
      //         title: 'AddProduct',
      //         icon: 'ep:home-filled',
      //         noCache: false,
      //         affix: true,
      //         activeRoute: 'mineShopee',
      //         route: '/addProduct/index'
      //       }
      //     }
      //   ]
      // },

      {
        path: '/success',
        component: LayoutShopeeNoSide,
        redirect: '/success/index',
        name: 'success',
        meta: { hidden: true, hideMenu: true, title: 'success', activeRoute: 'mineShopee' },
        children: [
          {
            path: 'index',
            component: () => import('@/views/Shopee/products/success.vue'),
            name: 'success',
            meta: {
              title: 'success',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'mineShopee',
              route: '/success/index'
            }
          }
        ]
      },
    ]
  },


  {
    id: 2,
    title: 'Data Compass',
    route: 'mineShopee',
    meta: { hidden: true },
    children: []
  },
  {
    id: 3,
    title: 'Affiliate Marketing',
    route: 'mineShopee',
    meta: { hidden: true },
    children: []
  },
  {
    id: 4,
    title: 'Academy',
    route: 'mineShopee',
    meta: { hidden: true },
    children: []
  },

  {
    path: '/shopeeLogin',
    redirect: '/shopeeLogin/index',
    name: 'shopeeLogin',
    meta: { hidden: true, hideMenu: true, title: 'shopeeLogin', activeRoute: 'mineShopee' },
    children: [
      {
        path: 'index',
        component: () => import('@/views/Shopee/Login/Login.vue'),
        name: 'shopeeLogin',
        meta: {
          title: 'shopeeLogin',
          icon: 'ep:home-filled',
          noCache: false,
          affix: true,
          activeRoute: 'mineShopee',
          route: '/shopeeLogin/index'
        }
      }
    ]
  },

  {
    path: '/shopeeMerchant',
    component: LayoutShopeeNoSide,
    redirect: '/shopeeMerchant/index',
    name: 'shopeeMerchant',
    meta: { hidden: true, hideMenu: true, title: 'shopeeMerchant', activeRoute: 'mineShopee' },
    children: [
      {
        path: 'index',
        component: () => import('@/views/Shopee/Login/Merchant.vue'),
        name: 'shopeeMerchant',
        meta: {
          title: 'shopeeMerchant',
          icon: 'ep:home-filled',
          noCache: false,
          affix: true,
          activeRoute: 'mineShopee',
          route: '/shopeeMerchant/index'
        }
      }
    ]
  },
]

// function flatten(arr) {
//   let result:any = []
//   for (let i = 0; i < arr.length; i++) {
//     if (Array.isArray(arr[i])) {
//       result = result.concat(flatten(arr[i]))
//     } else {
//       result.push(arr[i])
//     }
//   }
//   return result
// }

// const transRoute = menus.map((menu) => menu.children)
// console.log('shopee', flatten([...transRoute]))

// const aliRoutes = [
//   ...flatten([...transRoute])
// ]

export default menus
