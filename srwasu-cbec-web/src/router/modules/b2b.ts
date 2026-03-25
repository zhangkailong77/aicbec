/*
 * @Description:
 * @Author: M_Joe
 * @Date: 2024-01-08 17:01:58
 * @LastEditTime: 2024-02-23 18:12:35
 * @LastEditors: zuoben 1214237256@qq.com
 * @Reference:
 */
import { LayoutB2B } from '@/utils/routerHelper'
const { t } = useI18n()

const b2bRoutes = [
  {
    path: '/b2b/productPublish',
    component: () => import('@/views/B2B/productPublish/index.vue'),
    name: 'productPublish',
    meta: {
      hidden: true
    }
  },
  {
    path: '/b2b',
    component: LayoutB2B,
    redirect: '/b2b/index',
    name: 'b2b',
    meta: {
      hidden: true
    },
    children: [
      {
        path: 'index',
        component: () => import('@/views/B2B/attestationA&V/Index.vue'),
        name: 'indexList',
        meta: { 
          hidden: true,
          title: '',
          icon: 'ep:home-filled',
          noCache: false,
          affix: true
        }
      },
      {
        path: 'companyManage',
        component: () => import('@/views/B2B/companyManage/Index.vue'),
        name: 'companyManageList',
        meta: {
          title: '',
          icon: 'ep:home-filled',
          noCache: false,
          affix: true
        }
      },
      {
        path: 'productManage',
        component: () => import('@/views/B2B/productManage/Index.vue'),
        name: 'productManageList',
        meta: {
          title: '',
          icon: 'ep:home-filled',
          noCache: false,
          affix: true
        }
      },
      {
        path: 'productGroupSort',
        component: () => import('@/views/B2B/productGroupSort/Index.vue'),
        name: 'productGroupSortList',
        meta: {
          title: '',
          icon: 'ep:home-filled',
          noCache: false,
          affix: true
        }
      },
      {
        path: 'RFQMarket',
        component: () => import('@/views/B2B/RFQMarket/Index.vue'),
        name: 'RFQMarketList',
        meta: {
          title: '',
          icon: 'ep:home-filled',
          noCache: false,
          affix: true
        }
      },
      {
        path: 'inquiry',
        component: () => import('@/views/B2B/inquiry/Index.vue'),
        name: 'inquiryList',
        meta: {
          title: '',
          icon: 'ep:home-filled',
          noCache: false,
          affix: true
        }
      },
      {
        path: 'order',
        component: () => import('@/views/B2B/order/Index.vue'),
        name: 'orderList',
        meta: {
          title: '',
          icon: 'ep:home-filled',
          noCache: false,
          affix: true
        }
      },
      {
        path: 'campaign',
        component: () => import('@/views/B2B/campaign/Index.vue'),
        name: 'campaignList',
        meta: {
          title: '',
          icon: 'ep:home-filled',
          noCache: false,
          affix: true
        }
      },
      {
        path: 'createCampaign',
        component: () => import('@/views/B2B/campaign/createCampaign/index.vue'),
        name: 'createCampaign',
        meta: {
          title: '',
          icon: 'ep:home-filled',
          noCache: false,
          affix: true
        }
      },
      {
        path: 'marketingAudience',
        component: () => import('@/views/B2B/campaign/marketingAudience/index.vue'),
        name: 'marketingAudience',
        meta: {
          title: '',
          icon: 'ep:home-filled',
          noCache: false,
          affix: true
        }
      },
      {
        path: 'campaignDetails',
        component: () => import('@/views/B2B/campaign/campaignDetails/index.vue'),
        name: 'campaignDetails',
        meta: {
          title: '',
          icon: 'ep:home-filled',
          noCache: false,
          affix: true
        }
      },
      {
        path: 'subscribe',
        component: () => import('@/views/B2B/RFQMarket/subscribe/index.vue'),
        name: 'subscribe',
        meta: {
          title: '',
          icon: 'ep:home-filled',
          noCache: false,
          affix: true
        }
      },
      {
        path: 'RFQform',
        component: () => import('@/views/B2B/RFQMarket/RFQform/index.vue'),
        name: 'RFQform',
        meta: {
          title: '',
          icon: 'ep:home-filled',
          noCache: false,
          affix: true
        }
      }
    ]
  },
  {
    path: '/b2b/userInfo',
    component: () => import('@/views/B2B/RFQMarket/userInfo/index.vue'),
    name: 'userInfo',
    meta: {
      title: '',
      icon: 'ep:home-filled',
      noCache: false,
      hidden: true,
      affix: true
    }
  },
  {
    path: '/b2b/RFQDetail',
    component: () => import('@/views/B2B/RFQMarket/RFQDetail/index.vue'),
    name: 'RFQDetail',
    meta: {
      title: '',
      icon: 'ep:home-filled',
      noCache: false,
      hidden: true,
      affix: true
    }
  },
  {
    path: '/b2b/chatDetail',
    component: () => import('@/views/B2B/inquiry/chatDetail/index.vue'),
    name: 'chatDetail',
    meta: {
      title: '',
      icon: 'ep:home-filled',
      noCache: false,
      hidden: true,
      affix: true
    }
  }
  // {
  //   path: '/aliexpress',
  //   component: Layout,
  //   name: 'AliExpress',
  //   meta: { hidden: true },
  //   children: [
  //     {
  //       path: 'aliexpress/detail/:id',
  //       name: 'CrmCustomerDetail',
  //       meta: {
  //         title: '客户详情',
  //         noCache: true,
  //         hidden: true
  //       },
  //       component: () => import('@/views/crm/customer/detail/index.vue')
  //     },
  //     {
  //       path: 'contact/detail/:id',
  //       name: 'CrmContactDetail',
  //       meta: {
  //         title: '联系人详情',
  //         noCache: true,
  //         hidden: true
  //       },
  //       component: () => import('@/views/crm/contact/detail/index.vue')
  //     }
  //   ]
  // }
]

export default b2bRoutes
