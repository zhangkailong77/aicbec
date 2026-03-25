import { LayoutAmazon } from '@/utils/routerHelper'
import { accountInfo } from '@/api/amazon/index.ts'
import { useUserStore } from '@/store/modules/user'
// const store = useUserStore()
const { t } = useI18n()
const amazonRoutes = [
  {
    path: '/amazon',
    component: LayoutAmazon,
    redirect: '/amazon/index',
    name: 'amazon',
    meta: {
      hidden: true
    },
    children: [
      {
        path: 'index',
        component: () => import('@/views/Amazon/index/index.vue'),
        name: 'AmazonIndex',
        meta: {
          hidden: true
        },
      },{
        path: 'advertisement',
        component: () => import("@/views/Amazon/advertisement/advertisement.vue"),
        meta: {
          hidden: true
        },
      },{
        path: 'advert',
        component: () => import("@/views/Amazon/advert/advert.vue"),
        meta: {
          hidden: true
        },
      },{
        path: 'advertCoupon',
        component: () => import("@/views/Amazon/advertCoupon/advertCoupon.vue"),
        meta: {
          hidden: true
        },
      },{
        path: 'datareport',
        component: () => import("@/views/Amazon/datareport/datareport.vue"),
        redirect: '/amazon/datareport/dataper',
        meta: {
          hidden: true
        },
        children:[{
          path: 'dataper',
          component: () => import('@/views/Amazon/dataper/dataper.vue'),
          meta: {
            hidden: true
          },
        },{
          path: 'dataVisuali',
          component: () => import('@/views/Amazon/dataVisuali/dataVisuali.vue'),
          meta: {
            hidden: true
          },
        },{
          path: 'dataanalysis',
          component: () => import('@/views/Amazon/dataanalysis/dataanalysis.vue'),
          meta: {
            hidden: true
          },
        }]
      },{
        path: 'file', 
        component: () => import("@/views/Amazon/file/file.vue"),
        meta: {
          hidden: true
        },
      },{
        path: 'inventory', 
        component: () => import("@/views/Amazon/inventory/inventory.vue"),
        redirect: '/amazon/inventory/inventoryManagement',
        meta: {
          hidden: true
        },
        children:[{
          path: 'inventoryManagement',
          component: () => import("@/views/Amazon/inventoryManagement/inventoryManagement.vue"),
          meta: {
            hidden: true
          },
        },{
          path: 'inventoryFba', 
          component: () => import("@/views/Amazon/inventoryFba/inventoryFba.vue"),
          meta: {
            hidden: true
          },
        },{
          path: 'inventoryLogistics', 
          component: () => import("@/views/Amazon/inventoryLogistics/inventoryLogistics.vue"),
          meta: {
            hidden: true
          },
        },{
          path: 'inventoryCommodity', 
          component: () => import("@/views/Amazon/inventoryCommodity/inventoryCommodity.vue"),
          meta: {
            hidden: true
          },
        },{
          path: 'inventoryFreight',
          component: () => import("@/views/Amazon/inventoryFreight/inventoryFreight.vue"),
          meta: {
            hidden: true
          },
        },{
          path: 'inventSearch', 
          component: () => import("@/views/Amazon/inventSearch/inventSearch.vue"),
          meta: {
            hidden: true
          },
        },{
          path: 'inventoryAddGoods',
          component: () => import("@/views/Amazon/inventoryAddGoods/inventoryAddGoods.vue"),
          meta: {
            hidden: true
          },
        }]
      },{
        path: 'inventoryDelivery',
        component: () => import("@/views/Amazon/inventoryDelivery/inventoryDelivery.vue"),
        meta: {
          hidden: true
        },
      },{
        path: 'inventoryAddress',
        component: () => import("@/views/Amazon/inventoryAddress/inventoryAddress.vue"),
        meta: {
          hidden: true
        },
      },{
        path: 'payment', 
        component: () => import("@/views/Amazon/payment/payment.vue"),
        meta: {
          hidden: true
        },
      },{
        path: 'accountInfo',
        component: () => import("@/views/Amazon/accountInfo/accountInfo.vue"),
        meta: {
          hidden: true
        },
      },{
        path: 'paymentway',
        component: () => import("@/views/Amazon/paymentway/paymentway.vue"),
        meta: {
          hidden: true
        },
      },{
        path: 'officeAdres',
        component: () => import("@/views/Amazon/officeAdres/officeAdres.vue"),
        meta: {
          hidden: true
        },
      },{
        path: 'RegisterAddress',
        component: () => import("@/views/Amazon/RegisterAddress/RegisterAddress.vue"),
        meta: {
          hidden: true
        },
      },{
        path: 'ReturnGoods',
        component: () => import("@/views/Amazon/ReturnGoods/ReturnGoods.vue"),
        meta: {
          hidden: true
        },
      },{
        path: 'Distribution',
        component: () => import("@/views/Amazon/Distribution/Distribution.vue"),
        meta: {
          hidden: true
        },
      },{
        path: 'TaxInformation',   
        component: () => import("@/views/Amazon/TaxInformation/TaxInformation.vue"),
        meta: {
          hidden: true
        },
      },{
        path: 'LandingPage',  
        component: () => import("@/views/Amazon/LandingPage/LandingPage.vue"),
        meta: {
          hidden: true
        },
      },{
        path: 'question',
        component: () => import("@/views/Amazon/question/question.vue"),
        meta: {
          hidden: true
        },
      },{
        path: 'vacation',
        component: () => import("@/views/Amazon/vacation/vacation.vue"),
        meta: {
          hidden: true
        },
      },{
        path: 'inventoryTemplate',
        component: () => import("@/views/Amazon/inventoryTemplate/inventoryTemplate.vue"),
        meta: {
          hidden: true
        },
      },{
        path: 'inventoryTemplateA',
        component: () => import("@/views/Amazon/inventoryTemplate/inventoryTemplateA.vue"),
        meta: {
          hidden: true
        },
      },{
        path: 'myServices',
        component: () => import("@/views//Amazon/myServices/myServices.vue"),
        meta: {
          hidden: true
        },
      },{
        path: 'sellerDelivery',
        component: () => import("@/views//Amazon/sellerDelivery/sellerDelivery.vue"),
        meta: {
          hidden: true
        },
      },{
        path: 'createAnAd',
        component: () => import("@/views//Amazon/createAnAd/createAnAd.vue"),
        meta: {
          hidden: true
        },
      },{
        path: 'createCoupons',
        component: () => import("@/views//Amazon/createCoupons/createCoupons.vue"),
        meta: {
          hidden: true
        },
      }
    ]
  },{
    path: '/register',
    component: () => import("@/views/Amazon/register/register.vue"),
    meta: {
      hidden: true
    },
  },{
    path: '/registerEmail',
    component: () => import("@/views/Amazon/registerEmail/registerEmail.vue"),
    meta: {
      hidden: true
    },
  },{
    path: '/registerSuccess',
    component: () => import("@/views/Amazon/registerSuccess/registerSuccess.vue"),
    meta: {
      hidden: true
    },
  },{
    path: '/registerIdentity',
    component: () => import("@/views/Amazon/registerIdentity/registerIdentity.vue"),
    meta: {
      hidden: true
    },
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
  //         
  //         noCache: true,
  //         hidden: true
  //       },
  //       component: () => import('@/views/crm/contact/detail/index.vue')
  //     }
  //   ]
  // }
]

export default amazonRoutes
