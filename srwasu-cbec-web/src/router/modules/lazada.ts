/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-04-23 10:08:01
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-05-07 17:30:44
 * @FilePath: lazada.ts
 * @Descripttion: 
 */
/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-04-23 10:08:01
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-25 16:14:03
 * @FilePath: lazada.ts
 * @Descripttion: 
 */
/*
 * @Author: liangkai 971484265@qq.com
 * @Date: 2024-04-11 17:12:17
 * @LastEditors: liangkai 971484265@qq.com
 * @LastEditTime: 2024-04-19 16:28:12
 * @FilePath: lazada.ts
 * @Descripttion: 
 */
import { component } from '@/components/DiyEditor/components/mobile/PageConfig/config'
import { LayoutLazada } from '@/utils/routerHelper'
const { t } = useI18n()
export const menus = [
  {
    path: '/lazada',
    title: 'Seller Center',
    redirect: '/lazada/lazadaorder/index',
    component: LayoutLazada,
    name: 'lazada',
    meta: { hidden: true, title: '首页' },
    children: [
      {
        path: 'login',
        redirect: '/lazada/login/index',
        name: 'lazadaLogin',
        meta: { hidden: true, hideMenu: true, title: 'lazadaLogin'},
        children: [
          {
            path: 'index',
            component: () => import('@/views/Lazada/Login/Login.vue'),
            name: 'lazadaLoginIndex',
            meta: {
              title: 'lazadaLogin',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '/lazada/login/index',
              outPage:true
            }
          }
        ]
      },
      {
        path: 'registerShop',
        redirect: '/lazada/registerShop/index',
        name: 'registerShop',
        meta: { hidden: true, hideMenu: true, title: 'lazadaRegisterShop'},
        children: [
          {
            path: 'index',
            component: () => import('@/views/Lazada/RegisterShop/index.vue'),
            name: 'lazadaRegisterShop',
            meta: {
              title: 'lazadaLogin',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '/lazada/registerShop/index',
              outPage:true
            }
          }
        ]
      },
      {
        path: 'lazadaorder',
        name: 'lazadaIndex',
        meta: { title: '商品' },
        redirect:'/lazada/lazadaorder/index',
        children: [
          {
            path: 'index',
            component: () => import('@/views/Lazada/ProductManagement/index.vue'),
            name: 'lazadaOrderIndex',
            meta: {
              title: '商品管理',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '/lazada/lazadaorder/index'
            }
          },
          {
            path: 'newcommodity',
            component: () => import('@/views/Lazada/NewCommodity/index.vue'),
            name:'lazadaNewCommodity',
            meta: {
              title: '新增商品',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '/lazada/lazadaorder/NewCommodity'
            }
          },
          {
            path: 'decorate',
            component: () => import('@/views/Lazada/Decorate/index.vue'),
            name:'lazadaDecorate',
            meta: {
              title: '装饰商品',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '/lazada/lazadaorder/Decorate'
            }
          },
          {
            path: '#',
            meta: {
              title: '由Lazada履约',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#1'
            }
          },
        ]
      },
      {
        path: '/#',
        name: 'Shop1',
        meta: { hidden: true, title: '商品成长', activeRoute: 'mineShopee' },
        children: [
          {
            path: '#',
            meta: {
              title: 'Best Price Champion',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#a5'
            }
          },
          {
            path: '#',
            meta: {
              title: '商机洞察',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#a4'
            }
          }
        ]
      },
      {
        path: 'orderform',
        name: 'orderformName',
        meta: { title: '订单' },
        children: [
          {
            path: 'mine',
            name: 'lazadaOrderForm',
            component: () => import('@/views/Lazada/OrderForm/index.vue'),
            meta: {
              title: '订单管理',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '/lazada/orderform/mine'

            }
          },
          {
            path: 'logistics',
            name: 'lazadaOrderlogistics',
            component: () => import('@/views/Lazada/Logistics/index.vue'),
            meta: {
              title: '物流中心',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '/lazada/orderform/logistics'

            }
          },
          {
            path: 'return',
            name: 'returnorder',
            component: () => import('@/views/Lazada/Return/index.vue'),
            meta: {
              title: '退回订单',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '/lazada/orderform/return'

            }
          },
          {
            path: 'comment',
            name:'commentorder',
            component: () => import('@/views/Lazada/Comment/index.vue'),
            meta: {
              title: '评论',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '/lazada/orderform/comment'
            }
          }
        ]
      },
      {
        path: 'marketing',
        name: 'marketingCenter',
        meta: { hidden: true, title: '营销中心'},
        children: [
          {
            path: '#',
            meta: {
              title: '活动报名',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#a5'
            }
          },
          {
            path: 'lazflash',
            name:'lazflash',
            component: () => import('@/views/Lazada/MarketingCenter/lazflash.vue'),
            meta: {
              title: 'LazFlash',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '/lazada/marketing/lazflash'
            }
          },
          {
            path: 'marketingTools',
            name:'marketingTools',
            component: () => import('@/views/Lazada/MarketingCenter/marketingTools.vue'),
            meta: {
              title: '营销工具',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '/lazada/marketing/marketingTools'
            }
          },   
           {
            path: '#',
            meta: {
              title: 'Traffic Tools',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#a4'
            }
          },
          {
            path: '#',
            meta: {
              title: '超级推广',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#a4'
            }
          },
          {
            path: '#',
            meta: {
              title: '金币抵扣工具',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#a4'
            }
          },
          {
            path: '#',
            meta: {
              title: '直播',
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
        name: 'Shop3',
        meta: { hidden: true, title: '数据洞察', activeRoute: 'mineShopee' },
        children: [
          {
            path: '#',
            meta: {
              title: '生意参谋',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#a5'
            }
          },
          {
            path: '#',
            meta: {
              title: '店铺健康中心',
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
        name: 'Shop4',
        meta: { hidden: true, title: '商家权益', activeRoute: 'mineShopee' },
        children: [
          {
            path: '#',
            meta: {
              title: 'Lazada项目',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#a5'
            }
          },
          {
            path: '#',
            meta: {
              title: 'Priority Delivery',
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
        name: 'Shop5',
        meta: { hidden: true, title: 'Lazada项目', activeRoute: 'mineShopee' },
        children: [
          {
            path: '#',
            meta: {
              title: 'Lazada项目',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#a5'
            }
          },
        ]
      },
      {
        path: '/#',
        name: 'Shop6',
        meta: { hidden: true, title: '学习和成长', activeRoute: 'mineShopee' },
        children: [
          {
            path: '#',
            meta: {
              title: '在线学习',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#a5'
            }
          },
          {
            path: '#',
            meta: {
              title: '成长中心',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#a4'
            }
          },
          {
            path: '#',
            meta: {
              title: '卖家规则',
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
        name: 'Shop7',
        meta: { hidden: true, title: '运营中心', activeRoute: 'mineShopee' },
        children: [
          {
            path: '#',
            meta: {
              title: 'Like(Feed)',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#a5'
            }
          },
          {
            path: '#',
            meta: {
              title: '消费者运营工具',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#a4'
            }
          }
        ]
      },
      {
        path: 'shop',
        name: 'Lazadashop',
        meta: { title: '店铺' },
        children: [
          {
            path: 'shopsettings',
            name: 'Lazadashopsettings',
            component: () => import('@/views/Lazada/ShopSettings/index.vue'),
            meta: {
              title: '店铺设置',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '/lazada/shop/shopsettings'

            }
          }
        ]
      },
      {
        path: '/#',
        name: 'Shop9',
        meta: { hidden: true, title: '财务', activeRoute: 'mineShopee' },
        children: [
          {
            path: '#',
            meta: {
              title: '我的收入',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#a5'
            }
          },
          {
            path: '#',
            meta: {
              title: '我的余额',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#a4'
            }
          },
          {
            path: '#',
            meta: {
              title: '物流费用',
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
        name: 'Shop10',
        meta: { hidden: true, title: '商家支持', activeRoute: 'mineShopee' },
        children: [
          {
            path: '#',
            meta: {
              title: '帮助中心',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#a5'
            }
          },
          {
            path: '#',
            meta: {
              title: '服务市场',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#a4'
            }
          },
          {
            path: '#',
            meta: {
              title: '第三方应用',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#a4'
            }
          },{
            path: '#',
            meta: {
              title: '我的案例',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#a4'
            }
          }
        ]
      },
      {
        path: 'account',
        name: 'Lazadaaccount',
        meta: { title: '我的账户' },
        children: [
          {
            path: 'accountsettings',
            name: 'Lazadaaccountsettings',
            component: () => import('@/views/Lazada/Account/index.vue'),
            meta: {
              title: '设置',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '/lazada/account/accountsettings'

            }
          },
          {
            path: 'Chat',
            name: 'LazadaChat',
            component: () => import('@/views/Lazada/Chat/index.vue'),
            meta: {
              title: '设置CHAT',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '/lazada/account/Chat'

            }
          },
          {
            path: 'goodsInfo',
            name: 'GoodsInfo',
            component: () => import('@/views/Lazada/GoodsInfo/index.vue'),
            meta: {
              title: '商业信息',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '/lazada/account/goodsInfo',
              hideMenu:true
            }
          }
        ]
      },
      {
        path: 'Flashpurchase',
        name: 'Flashpurchase',
        meta: {
          title: '我的闪购列表',
          icon: 'ep:home-filled',
          noCache: false,
          affix: true,
          hideMenu:true

        },
        redirect: '/Lazada/Flashpurchase/list',
        children: [
          {
            path: 'list',
            component: () => import('@/views/Lazada/Flashpurchase/list.vue'),
            name: 'FlashpurchaseList',
            meta: {
              title: '马上创建',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              hideMenu: true,
              route: '/Lazada/Flashpurchase/list'
            }
          },
          {
            path: 'add',
            component: () => import('@/views/Lazada/Flashpurchase/add.vue'),
            name: 'FlashpurchaseAdd',
            meta: {
              title: '马上创建',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              hideMenu: true,
              route: '/Lazada/Flashpurchase/add'
            },
          },
        ]
      },
      {
        path: 'Coupon',
        name: 'Coupon',
        meta: {
          title: '优惠卷',
          icon: 'ep:home-filled',
          noCache: false,
          affix: true,
          hideMenu:true

        },
        redirect: '/Lazada/Coupon/list',
        children: [
          {
            path: 'list',
            component: () => import('@/views/Lazada/Coupon/list.vue'),
            name: 'CouponList',
            meta: {
              title: '马上创建',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              hideMenu: true,
              route: '/Lazada/Coupon/list'
            }
          },
          {
            path: 'add',
            component: () => import('@/views/Lazada/Coupon/add.vue'),
            name: 'CouponAdd',
            meta: {
              title: '马上创建',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              hideMenu: true,
              route: '/Lazada/Coupon/add'
            },
          },
        ]
      },
      {
        path: 'FlexiCombo',
        name: 'FlexiCombo',
        meta: {
          title: '多买多省',
          icon: 'ep:home-filled',
          noCache: false,
          affix: true,
          hideMenu: true
        },
        redirect: '/lazada/FlexiCombo/list',
        children: [
          {
            path: 'list',
            component: () => import('@/views/Lazada/FlexiCombo/list.vue'),
            name: 'FlexiComboList',
            meta: {
              title: '马上创建',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              hideMenu: true,
              route: '/lazada/FlexiCombo/list'
            }
          },
          {
            path: 'add',
            component: () => import('@/views/Lazada/FlexiCombo/add.vue'),
            name: 'FlexiComboAdd',
            meta: {
              title: '马上创建',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              hideMenu: true,
              route: '/lazada/FlexiCombo/add'
            },
          },
        ]
      },
      {
        path: 'AddtoCartDiscount',
        name: 'AddtoCartDiscount',
        meta: {
          title: '加购优惠',
          icon: 'ep:home-filled',
          noCache: false,
          affix: true,
          hideMenu: true
        },
        redirect: '/lazada/AddtoCartDiscount/list',
        children: [
          {
            path: 'list',
            component: () => import('@/views/Lazada/AddtoCartDiscount/list.vue'),
            name: 'AddtoCartDiscountList',
            meta: {
              title: '马上创建',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              hideMenu: true,
              route: '/lazada/AddtoCartDiscount/list'
            }
          },
          {
            path: 'add',
            component: () => import('@/views/Lazada/AddtoCartDiscount/add.vue'),
            name: 'AddtoCartDiscountAdd',
            meta: {
              title: '马上创建',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              hideMenu: true,
              route: '/lazada/AddtoCartDiscount/add'
            },
          },
        ]
      },
      {
        path: 'NewCustomer',
        name: 'NewCustomer',
        meta: {
          title: '新用户优惠卷',
          icon: 'ep:home-filled',
          noCache: false,
          affix: true,
          hideMenu: true
        },
        redirect: '/lazada/NewCustomer/list',
        children: [
          {
            path: 'list',
            component: () => import('@/views/Lazada/NewCustomer/list.vue'),
            name: 'NewCustomerList',
            meta: {
              title: '马上创建',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              hideMenu: true,
              route: '/lazada/NewCustomer/list'
            }
          },
          {
            path: 'add',
            component: () => import('@/views/Lazada/NewCustomer/add.vue'),
            name: 'NewCustomerAdd',
            meta: {
              title: '马上创建',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              hideMenu: true,
              route: '/lazada/NewCustomer/add'
            },
          },
        ]
      },
      {
        path: 'FanCoupons',
        name: 'FanCoupons',
        meta: {
          title: '新用户优惠卷',
          icon: 'ep:home-filled',
          noCache: false,
          affix: true,
          hideMenu: true
        },
        redirect: '/lazada/FanCoupons/list',
        children: [
          {
            path: 'list',
            component: () => import('@/views/Lazada/FanCoupons/list.vue'),
            name: 'FanCouponsList',
            meta: {
              title: '马上创建',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              hideMenu: true,
              route: '/lazada/FanCoupons/list'
            }
          },
          {
            path: 'add',
            component: () => import('@/views/Lazada/FanCoupons/add.vue'),
            name: 'FanCouponsAdd',
            meta: {
              title: '马上创建',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              hideMenu: true,
              route: '/lazada/FanCoupons/add'
            },
          },
        ]
      },
      {
        path: 'FreeShipping',
        name: 'FreeShipping',
        meta: {
          title: '包邮',
          icon: 'ep:home-filled',
          noCache: false,
          affix: true,
          hideMenu: true
        },
        redirect: '/lazada/FreeShipping/list',
        children: [
          {
            path: 'list',
            component: () => import('@/views/Lazada/FreeShipping/list.vue'),
            name: 'FreeShippingList',
            meta: {
              title: '马上创建',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              hideMenu: true,
              route: '/lazada/FreeShipping/list'
            }
          },
          {
            path: 'add',
            component: () => import('@/views/Lazada/FreeShipping/add.vue'),
            name: 'FreeShippingAdd',
            meta: {
              title: '马上创建',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              hideMenu: true,
              route: '/lazada/FreeShipping/add'
            },
          },
        ]
      },
      {
        path: 'OtherCoupons',
        name: 'OtherCoupons',
        meta: {
          title: '其他优惠卷',
          icon: 'ep:home-filled',
          noCache: false,
          affix: true,
          hideMenu: true
        },
        redirect: '/lazada/OtherCoupons/list',
        children: [
          {
            path: 'list',
            component: () => import('@/views/Lazada/OtherCoupons/list.vue'),
            name: 'OtherCouponsList',
            meta: {
              title: '马上创建',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              hideMenu: true,
              route: '/lazada/OtherCoupons/list'
            }
          },
          {
            path: 'add',
            component: () => import('@/views/Lazada/OtherCoupons/add.vue'),
            name: 'OtherCouponsAdd',
            meta: {
              title: '马上创建',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              hideMenu: true,
              route: '/lazada/OtherCoupons/add'
            },
          },
        ]
      },
      {
        path: 'WholesalePrice',
        name: 'WholesalePrice',
        meta: {
          title: '批发价',
          icon: 'ep:home-filled',
          noCache: false,
          affix: true,
          hideMenu: true
        },
        redirect: '/lazada/WholesalePrice/list',
        children: [
          {
            path: 'list',
            component: () => import('@/views/Lazada/WholesalePrice/list.vue'),
            name: 'WholesalePriceList',
            meta: {
              title: '马上创建',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              hideMenu: true,
              route: '/lazada/WholesalePrice/list'
            }
          },
          {
            path: 'add',
            component: () => import('@/views/Lazada/WholesalePrice/add.vue'),
            name: 'WholesalePriceAdd',
            meta: {
              title: '马上创建',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              hideMenu: true,
              route: '/lazada/WholesalePrice/add'
            },
          },
        ]
      },
      {
        path: 'EarlyBirdPrice',
        name: 'EarlyBirdPrice',
        meta: {
          title: '早鸟价',
          icon: 'ep:home-filled',
          noCache: false,
          affix: true,
          hideMenu: true
        },
        redirect: '/lazada/EarlyBirdPrice/list',
        children: [
          {
            path: 'list',
            component: () => import('@/views/Lazada/EarlyBirdPrice/list.vue'),
            name: 'EarlyBirdPriceList',
            meta: {
              title: '马上创建',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              hideMenu: true,
              route: '/lazada/EarlyBirdPrice/list'
            }
          },
          {
            path: 'add',
            component: () => import('@/views/Lazada/EarlyBirdPrice/add.vue'),
            name: 'EarlyBirdPriceAdd',
            meta: {
              title: '马上创建',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              hideMenu: true,
              route: '/lazada/EarlyBirdPrice/add'
            },
          },
        ]
      },
    ]
  },
]
export default menus
