/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-02-06 15:45:08
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-05-07 14:31:00
 * @FilePath: tiktok.ts
 * @Descripttion: 
 */
/*
 * @Author: zuoben 1214237256@qq.com
 * @Date: 2024-01-20 09:55:20
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-16 15:05:58
 * @FilePath: tiktok.ts
 * @Description: 
 */
import { component } from '@/components/DiyEditor/components/mobile/PageConfig/config'
import { LayoutTikTok, LayoutTikTokNoSide } from '@/utils/routerHelper'
const { t } = useI18n()

export const menus = [
  {
    id: 1,
    title: 'Seller Center',
    route: 'mineTikTok',
    meta: { hidden: true },
    children: [
      {
        path: '/',
        name: 'homepage',
        meta: {
          hidden: true,
          title: 'HomePage',
          icon: 'ep:home-filled',
          noCache: false,
          affix: true,
          activeRoute: 'mineTikTok',
          route: '/homepage/index'
        }
      },
      {
        path: '/tiktokLogin',
        redirect: '/tiktokLogin/index',
        name: 'tiktokLogin',
        meta: { hidden: true, hideMenu: true, title: 'TikTokLogin'},
        children: [
          {
            path: 'index',
            component: () => import('@/views/TikTok/Login/Login.vue'),
            name: 'tiktokLoginIndex',
            meta: {
              title: 'TikTokLogin',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '/tiktokLogin/index'
            }
          }
        ]
      },
      {
        path: '/storeEntry',
        redirect: '/storeEntry/stepRun',
        component:LayoutTikTokNoSide,
        name: 'storeEntry',
        meta: { hidden: true, hideMenu: true, title: 'TikTokLogin'},
        children: [
          {
            path: 'register',
            component: () => import('@/views/TikTok/storeEntry/register.vue'),
            name: 'storeEntryRegister',
            meta: {
              title: 'storeEntryRegister',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '/storeEntry/register',
              outPage:true
            }
          },
          {
            path: 'stepRun',
            component: () => import('@/views/TikTok/storeEntry/stepRun.vue'),
            name: 'storeEntryStepRun',
            meta: {
              title: 'storeEntryStepRun',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '/storeEntry/stepRun',
              outPage:true
            }
          }
        ]
      },
      {
        path: '/products',
        component: LayoutTikTok,
        redirect: '/products/index',
        name: 'products',
        meta: { hidden: true, title: 'Products', activeRoute: 'mineTikTok' },
        children: [
          {
            path: 'index',
            component: () => import('@/views/TikTok/products/list.vue'),
            name: 'products',
            meta: {
              title: 'Manage Products',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'mineTikTok',
              route: '/products/index'
            }
          },
          {
            path: 'bundles',
            name: 'productsBundles',
            component: () => import('@/views/TikTok/products/bundles/index.vue'),
            meta: {
              title: 'Product Bundles',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'mineTikTok',
              route: '/products/bundles',
            },
          },
          {
            path: 'bundles/create',
            name: 'bundlesCreate',
            component: () => import('@/views/TikTok/products/bundles/create.vue'),
            meta: {
              title: 'Bundles Create',
              icon: 'ep:home-filled',
              noCache: true,
              affix: false,
              activeRoute: 'mineTikTok',
              route: '/products/bundles/create',
              hideMenu: true
            },
          },
          {
            path: 'bundles/setPromotion',
            name: 'bundlesSetPromotion',
            component: () => import('@/views/TikTok/products/bundles/setPromotion.vue'),
            meta: {
              title: 'Bundles SetPromotion',
              icon: 'ep:home-filled',
              noCache: true,
              affix: false,
              activeRoute: 'mineTikTok',
              route: '/products/bundles/setPromotion',
              hideMenu: true,
              outPage: true
            },
          },
          {
            path: '#',
            meta: {
              title: 'Product Optimizer',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#'
            }
          },
          {
            path: 'addProduct/index',
            component: () => import('@/views/TikTok/products/add.vue'),
            meta: {
              title: 'Add New Product',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '/products/addProduct/index',
              query: {
                from: 'add'
              }
              
            }
          },
          {
            path: '#',
            meta: {
              title: 'Product Rating',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#'
            }
          },
          {
            path: '#',
            meta: {
              title: 'Batch Tool',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#'
            }
          },
          {
            path: '#',
            meta: {
              title: 'Media Center',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#'
            }
          },
          {
            path: '#',
            meta: {
              title: 'Opportunity Center',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#'
            }
          },
          {
            path: '#',
            meta: {
              title: 'Manage Stock',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#'
            }
          },
        ]
      },
      {
        path: '/orders',
        name: 'Orders',
        redirect: '/orders/index',
        component: LayoutTikTok,
        meta: { hidden: true, title: 'Orders', activeRoute: 'mineTikTok' },
        children: [
          {
            path: 'index',
            name: 'ordersIndex',
            component: () => import('@/views/TikTok/orders/index.vue'),
            meta: {
              title: 'Manage Orders',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'mineTikTok',
              route: '/orders/index',
            }
          },
          {
            path: 'labels',
            name: 'ordersLabels',
            component: () => import('@/views/TikTok/orders/labels/index.vue'),
            meta: {
              title: 'Manage labels',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '/orders/labels',
              hideMenu: true,
              outPage: false
            }
          },
          {
            path: 'cancellations',
            name: 'ordersCancellations',
            component: () => import('@/views/TikTok/orders/cancellations/index.vue'),
            meta: {
              title: 'Manage Cancellations',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '/orders/cancellations',
            }
          },
          {
            path: 'returns',
            name: 'ordersReturns',
            component: () => import('@/views/TikTok/orders/returns/index.vue'),
            meta: {
              title: 'Manage Returns',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '/orders/returns',
            }
          }
        ]
      },
      {
        path: '/delivery',
        name: 'Shipping',
        component: LayoutTikTok,
        meta: { hidden: true, title: 'Shipping', activeRoute: 'mineTikTok' },
        children: [
          {
            path: 'index',
            component: () => import('@/views/TikTok/shipping/index.vue'),
            meta: {
              title: 'Shipping Options',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '/delivery/index'
            }
          }
        ]
      },
      {
        path: '/promotions',
        name: 'Promotions',
        component: LayoutTikTok,
        meta: { hidden: true, title: 'Promotions', activeRoute: 'mineTikTok' },
        children: [
          {
            path: '#',
            meta: {
              title: 'Campaigns',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#'
            }
          },
          {
            path: 'tools',
            name: 'promotionsTools',
            component: () => import('@/views/TikTok/promotions/tools/index.vue'),
            meta: {
              title: 'Promotional Tools',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '/promotions/tools'
            }
          },
          {
            path: 'tools/fashDeal/create',
            name: 'toolsFashDealCreate',
            component: () => import('@/views/TikTok/promotions/tools/fashDeal/create.vue'),
            meta: {
              title: 'Tools FashDeal Create',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '/promotions/tools/fashDeal/create',
              hideMenu: true,
              outPage: true
            }
          },
          {
            path: 'tools/feeDiscount/create',
            name: 'toolsFeeDiscountCreate',
            component: () => import('@/views/TikTok/promotions/tools/feeDiscount/create.vue'),
            meta: {
              title: 'Tools FeeDiscount Create',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '/promotions/tools/feeDiscount/create',
              hideMenu: true,
              outPage: true
            }
          },
          
        ]
      },
      {
        path: '/#',
        name: 'Shop',
        meta: { hidden: true, title: 'Shop Tab', activeRoute: 'mineTikTok' },
        children: [
          {
            path: '#',
            meta: {
              title: 'Search Operation',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#'
            }
          },
          {
            path: '#',
            meta: {
              title: 'Shop Page Builder',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#'
            }
          },
          {
            path: '#',
            meta: {
              title: 'FlashSale Reglstration',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#'
            }
          },
          {
            path: '#',
            meta: {
              title: 'Product Shopping Ads',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#'
            }
          }
        ]
      },
      {
        path: '',
        meta: {
          hidden: true,
          title: 'Shop Ads',
          icon: 'ep:home-filled',
          route: '#'
        }
      },
      {
        path: '',
        meta: {
          hidden: true,
          title: 'Shoppable videos',
          icon: 'ep:home-filled',
          route: '#'
        }
      },
      {
        path: '/#',
        name: 'Finance',
        meta: { hidden: true, title: 'Finance', activeRoute: 'mineTikTok' },
        children: [
          {
            path: '#',
            meta: {
              title: 'Withdrawals',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#'
            }
          },
          {
            path: '#',
            meta: {
              title: 'Transactions',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#'
            }
          },
          {
            path: '#',
            meta: {
              title: 'Invoice Center',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#'
            }
          }
        ]
      },
      {
        path: '/#',
        name: 'Growth',
        meta: { hidden: true, title: 'Growth Center', activeRoute: 'mineTikTok' },
        children: [
          {
            path: '#',
            meta: {
              title: 'My Missions',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#'
            }
          },
          {
            path: '#',
            meta: {
              title: 'My Rewards',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#'
            }
          }
        ]
      },
      {
        path: '/account',
        name: 'Account',
        redirect: '/account/seller',
        component: LayoutTikTok,
        meta: { hidden: true, title: 'My Account', activeRoute: 'mineTikTok' },
        children: [
          {
            path: 'seller',
            name: 'accountSeller',
            component: () => import('@/views/TikTok/account/index.vue'),
            meta: {
              title: 'Seller Profile',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'mineTikTok',
              route: '/account/seller',
              hideMenu: false,
              outPage: false
            }
          },
          {
            path: 'settings',
            name: 'accountSettings',
            component: () => import('@/views/TikTok/account/settings/index.vue'),
            meta: {
              title: 'Account Settings',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'mineTikTok',
              route: '/account/settings',
              hideMenu: false,
              outPage: false
            }
          },
          {
            path: 'settings/qualification',
            name: 'settingsQualification',
            component: () => import('@/views/TikTok/account/settings/qualification.vue'),
            meta: {
              title: 'Qualification Center',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'mineTikTok',
              route: '/account/settings/qualification',
              hideMenu: true,
              outPage: false
            }
          },
          {
            path: 'settings/qualification/edit',
            name: 'sellerEdit',
            component: () => import('@/views/TikTok/account/settings/editSeller.vue'),
            meta: {
              title: 'Seller Edit',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'mineTikTok',
              route: '/account/settings/qualification/edit',
              hideMenu: true,
              outPage: false
            }
          },
          {
            path: 'settings/qualification/addBrand',
            name: 'addBrand',
            component: () => import('@/views/TikTok/account/settings/addBrand.vue'),
            meta: {
              title: 'Add Brand',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'mineTikTok',
              route: '/account/settings/qualification/addBrand',
              hideMenu: true,
              outPage: false
            }
          },
          {
            path: 'settings/qualification/addCategory',
            name: 'addCategory',
            component: () => import('@/views/TikTok/account/settings/addCategory.vue'),
            meta: {
              title: 'Add Category',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'mineTikTok',
              route: '/account/settings/qualification/addCategory',
              hideMenu: true,
              outPage: false
            }
          },
          {
            path: 'settings/warehouse',
            name: 'settingsWarehouse',
            component: () => import('@/views/TikTok/account/settings/warehouse.vue'),
            meta: {
              title: 'Warehouse Settings',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'mineTikTok',
              route: '/account/settings/warehouse',
              hideMenu: true,
              outPage: false
            }
          },
        ]
      },
      {
        path: '/#',
        name: 'Health',
        meta: { hidden: true, title: 'Account Health', activeRoute: 'mineTikTok' },
        children: [
          {
            path: '#',
            meta: {
              title: 'Shop Health',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#'
            }
          },
          {
            path: '#',
            meta: {
              title: 'TikTok Account Heaith',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#'
            }
          },
          {
            path: '#',
            meta: {
              title: 'Store Rating',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              route: '#'
            }
          }
        ]
      },
      {
        path: '',
        meta: {
          hidden: true,
          title: 'Help Center',
          icon: 'ep:home-filled',
          route: '#'
        }
      },
      {
        path: '/homepage',
        component: LayoutTikTok,
        redirect: '/homepage/index',
        name: 'homepage',
        meta: { hidden: true, hideMenu: true, title: 'HomePage', activeRoute: 'mineTikTok' },
        children: [
          {
            path: 'index',
            component: () => import('@/views/TikTok/products/Index.vue'),
            name: 'homepage',
            meta: {
              title: 'HomePage',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'mineTikTok',
              route: '/homepage/index'
            }
          }
        ]
      },
      {
        path: '/addProduct',
        component: LayoutTikTokNoSide,
        redirect: '/addProduct/index',
        name: 'addProduct',
        meta: { hidden: true, hideMenu: true, title: 'AddProduct', activeRoute: 'mineTikTok' },
        children: [
          {
            path: 'index',
            component: () => import('@/views/TikTok/products/add.vue'),
            name: 'addProduct',
            meta: {
              title: 'AddProduct',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'mineTikTok',
              route: '/addProduct/index'
            }
          }
        ]
      },
      {
        path: '/successTikTok',
        component: LayoutTikTokNoSide,
        redirect: '/successTikTok/index',
        name: 'successTikTok',
        meta: { hidden: true, hideMenu: true, title: 'successTikTok', activeRoute: 'mineTikTok' },
        children: [
          {
            path: 'index',
            component: () => import('@/views/TikTok/products/success.vue'),
            name: 'successTikTok',
            meta: {
              title: 'successTikTok',
              icon: 'ep:home-filled',
              noCache: false,
              affix: true,
              activeRoute: 'mineTikTok',
              route: '/successTikTok/index'
            }
          }
        ]
      }
    ]
  },
  {
    id: 2,
    title: 'Data Compass',
    route: 'mineTikTok',
    meta: { hidden: true },
    children: []
  },
  {
    id: 3,
    title: 'Affiliate Marketing',
    route: 'mineTikTok',
    meta: { hidden: true },
    children: []
  },
  {
    id: 4,
    title: 'Academy',
    route: 'mineTikTok',
    meta: { hidden: true },
    children: []
  }
]

function flatten(arr) {
  let result:any = []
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
]

export default aliRoutes
