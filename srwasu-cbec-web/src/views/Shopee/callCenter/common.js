import activeA from '@/assets/imgs/shopee/active-1.png'
import activeB from '@/assets/imgs/shopee/active-2.png'
import activeC from '@/assets/imgs/shopee/active-3.png'

import marketingA from '@/assets/imgs/shopee/marketing-1.png'
import marketingB from '@/assets/imgs/shopee/marketing-2.png'
import marketingC from '@/assets/imgs/shopee/marketing-3.png'

import marketingD from '@/assets/imgs/shopee/marketing-4.png'
import marketingE from '@/assets/imgs/shopee/marketing-5.png'
import marketingF from '@/assets/imgs/shopee/marketing-6.png'

import marketingG from '@/assets/imgs/shopee/marketing-7.png'
import marketingH from '@/assets/imgs/shopee/marketing-8.png'
import marketingJ from '@/assets/imgs/shopee/marketing-9.png'

import sayA from '@/assets/imgs/shopee/say-1.png'
import sayB from '@/assets/imgs/shopee/say-2.png'
import sayC from '@/assets/imgs/shopee/say-3.png'
import sayD from '@/assets/imgs/shopee/say-4.png'

import liuliangA from '@/assets/imgs/shopee/liuliang-1.png'
import liuliangB from '@/assets/imgs/shopee/liuliang-2.png'
import liuliangC from '@/assets/imgs/shopee/liuliang-3.png'
import liuliangD from '@/assets/imgs/shopee/liuliang-4.png'

import couponA from '@/assets/imgs/shopee/coupon-1.png'
import couponB from '@/assets/imgs/shopee/coupon-2.png'
import couponC from '@/assets/imgs/shopee/coupon-3.png'
import couponD from '@/assets/imgs/shopee/coupon-4.png'
import couponE from '@/assets/imgs/shopee/coupon-5.png'
import couponF from '@/assets/imgs/shopee/coupon-6.png'
import couponG from '@/assets/imgs/shopee/coupon-7.png'
import couponH from '@/assets/imgs/shopee/coupon-8.png'

import addA from '@/assets/imgs/shopee/buy.png'
import addB from '@/assets/imgs/shopee/gift.png'


const imgList = [
  'https://down-sg.img.susercontent.com/sg-11134213-7rce8-lsw44998kkuv48',
  'https://down-sg.img.susercontent.com/sg-11134213-7rce1-lsqtbjehwvq879',
  'https://down-sg.img.susercontent.com/sg-11134213-7rce8-lsw44998kkuv48'
]
const goodsList = [
  '	https://cf.shopee.com.my/file/my-11134207-7r98v-lnsfrgkl354s57',
  'https://cf.shopee.com.my/file/my-11134207-7r98v-lnsfrgkl354s57',
  'https://cf.shopee.com.my/file/my-11134207-7r991-lnsfrgkl4jp8ed',
  'https://cf.shopee.com.my/file/my-11134207-7r98y-lnsfgjn60fr026',
  'https://cf.shopee.com.my/file/my-11134207-7r990-lnsfgjn6a9q45e'
]
const activeList = [
  {
    title: ' Apr 15 Mid-Month Madness ',
    type: ' 优惠券活动 ',
    url: 'https://cf.shopee.com.my/file/my-11134004-7r992-lsuzsvlhns4k43'

  },
  {
    title: ' Low Price Deals - April 2024 ',
    type: '商品活动',
    url: 'https://cf.shopee.com.my/file/my-50009109-e392309fbcc59d16b01f82a83313c735'
  },
  {
    title: ' Shopee For Student April 2024 ',
    type: '优惠券活动',
    url: 'https://cf.shopee.com.my/file/my-11134004-7r98o-lsl4gb2h7in8b9'
  },

  {
    title: 'LTD RAYA 4.4',
    type: '商品活动',
    url: 'https://cf.shopee.com.my/file/my-50009109-d6e8188b30703dab723dfdebdf23d147'
  },
  {
    title: 'LTD RAYA 25.3',
    type: '商品活动',
    url: 'https://cf.shopee.com.my/file/my-50009109-d6e8188b30703dab723dfdebdf23d147'
  },
  {
    title: 'Shopee Home 5 Mar Campaign',
    type: '优惠券活动',
    url: 'https://cf.shopee.com.my/file/my-11134004-7r98x-lrwqij9r50xj97'
  },

  {
    title: ' LTD RAYA 15.3 ',
    type: '商品活动',
    url: 'https://cf.shopee.com.my/file/my-50009109-d6e8188b30703dab723dfdebdf23d147'
  },
  {
    title: ' Shopee For Student Mar 2024 ',
    type: '优惠券活动',
    url: 'https://cf.shopee.com.my/file/my-11134004-7r990-lrqusfg673ef8b'
  },
  {
    title: ' Low Price Deals - March 2024 ',
    type: '商品活动',
    url: 'https://cf.shopee.com.my/file/my-50009109-f3100b832a394c415827ede89f653998'
  }

]
const tableState = [{
  title: '进行中的活动',
  type: 1,
  status: 'success'
},
{
  title: '接下来的活动',
  type: 2,
  status: 'danger'
},
{
  title: '已过期',
  type: 3,
  status: 'default'
}]
const actionList = [
  {
    type: '1',
    text: '详情'
  },
  {
    type: '2',
    text: '订单'
  },
  {
    type: '3',
    text: '复制'
  },
  {
    type: '4',
    text: '分享'
  },
  {
    type: '5',
    text: '编辑'
  },
  {
    type: '6',
    text: '结束'
  },
  {
    type: '7',
    text: '删除'
  }
]
const joinList = [
  {
    title: '商品活动',
    desc: '加入Shopee官方活动以接触更多买家',
    url: activeA
  },
  {
    title: '优惠券活动',
    desc: '参与shopee官方活动，提升优惠券的曝光率',
    url: activeB
  },
  {
    title: 'Shopee直播',
    desc: '加入Shopee直播活动以增加曝光率',
    url: activeC
  },
]
const marketing = [
  {
    to: '/shopee/callCenter/coupon',
    title: '优惠券活动',
    desc: ' 在结账时给买家提供优惠券以更低的价格销售且提高订单 ',
    url: marketingA
  },
  {
    to: '/shopee/callCenter/discount',
    title: '我的折扣活动',
    desc: '  为您的商品设定折扣以提高销售  ',
    url: marketingB
  },
  {
    to: '/shopee/callCenter/suit',
    title: '套装优惠',
    desc: ' 通过提供商品套装折扣以提高每个订单的平均消费 ',
    url: marketingC
  },
  {
    to: '/shopee/callCenter/add',

    title: '加购优惠',
    desc: '  通过提供加购优惠或最低消费赠品以销售更多商品  ',
    url: marketingD
  },
  {
    to: '/shopee/callCenter/limited',

    title: '商店的限时选购',
    desc: '  创建限时折扣优惠以提高您商店的商品销售  ',
    url: marketingE
  },
  {
    to: '/shopee/callCenter/freight',

    title: '运费促销',
    desc: '  设定运费折扣以吸引买家下订单  ',
    url: marketingF
  },
  {
    to: '',

    title: '卖家金币',
    desc: '  充值卖家金币用作奖励以吸引买家参与商店活动  ',
    url: marketingG
  },
  {
    to: '',

    title: '联盟营销方案',
    desc: '  透过Shopee广泛的联盟伙伴网络来推广您的商店促销  ',
    url: marketingH
  },
  {
    to: '',

    title: '样品柜台促销活动',
    desc: '  自动派发给样品买家的回购优惠券  ',
    url: marketingJ
  },
]
const promotionsA = [
  {
    title: '商店游戏',
    desc: '  通过创建游戏以吸引买家到您的商店并赢取赠品  ',
    url: sayA
  },
  {
    title: '关注礼',
    desc: '   通过奖励新粉丝优惠券以吸引买家关注您的商店   ',
    url: sayB
  },
  {
    title: '直播',
    desc: ' 开启直播与观众互动并更轻松的回复买家 ',
    url: sayC
  },
  {
    title: '评论奖励',
    desc: '通过奖励Shope币吸引买家写下较好的评论 ',
    url: sayD
  }
]
const promotionsB = [
  {
    title: 'Shopee广告',
    desc: '通过使用广告，在Shopee上的高流量区提高曝光率和销售',
    url: liuliangA
  },
  {
    title: '站外广告',
    desc: '在Facebook和Google上推广您的商品包括Facebook, Instagram, Google Search 以及YouTube    ',
    url: liuliangB
  },
  {
    title: '热门精选',
    desc: '  通过在商品页面上显示所选商品以吸引流量 ',
    url: liuliangC
  },
  {
    title: 'UTM站外流量追踪',
    desc: ' 管理追踪代码以监控您的站外流量表现 ',
    url: liuliangD
  }
]
const tabsList = [
  {
    label: '全部',
    name: '0'
  }, {
    label: '进行中的活动',
    name: '1'
  }, {
    label: '接下来的活动',
    name: '2'
  }, {
    label: '已过期',
    name: '3'
  }
]

// 优惠券数据
const couponRecord = {
  indicatorsList: [
    {
      title: '销售',
      unit: 'RM',
      num: '2,013.92',
      text: 'vs 过去 7 天',
      rate: '-42.85%',
      tip: '在所选的期间内，使用卖家自设优惠券的所有已付款订单总金额，包括运费但不包括其他促销。'

    },
    {
      title: '订单量',
      unit: '',
      num: '7',
      text: 'vs 过去 7 天',
      rate: '-36.36%',
      tip: '在所选的期间内，所有已付款订单中已使用的卖家吸收优惠券总数。'
    },
    {
      title: '使用率',
      unit: '',
      num: '0',
      text: 'vs 过去 7 天',
      rate: '-1.55%',
      tip: '所选时间内，已付款订单中的总优惠券使用量除以优惠券领取总数。'

    },
    {
      title: '买家',
      unit: '',
      num: '7',
      text: 'vs 过去 7 天',
      rate: '-36.36%',
      tip: '在所选的期间内，所有已付款订单中已套用至少1张卖家吸收优惠券的买家总数。'

    }
  ],
  conversionType:[
    {
      label:'店铺优惠券',
      value:'3'
    },
    {
      label:'商品优惠券',
      value:'0'
    },
    {
      label:'新买家优惠券',
      value:'1'
    },
    {
      label:'回购买家优惠券',
      value:'2'
    }
  ],
  conversionRateList: [
    {
      title: '商店优惠券',
      url: couponA,
      desc: '适用于店内所有商品的优惠券可提高全店销售业绩',
      recommend: true,
      type: '3'
    },
    {
      title: '商品优惠券',
      url: couponB,
      desc: '适用于指定商品的优惠券可运行特定促销活动',
      recommend: false,
      type: '0'

    },
  ],
  conversionRateBList: [
    {
      title: '新买家优惠券',
      url: couponC,
      desc: '商店优惠券可吸引新的及潜在的买家',
      recommend: false,
      type: '1'

    }, {
      title: '回购买家优惠券',
      url: couponD,
      desc: '锁定近期在店内消费的买家的商店优惠券',
      recommend: false,
      type: '2'

    }, {
      title: '非公开优惠券',
      url: couponE,
      desc: '只可通过代码分享的优惠券可锁定目标买家',
      recommend: false,
      type: ''
    }, {
      title: '直播优惠券',
      url: couponF,
      desc: '适用于您的直播商品的独家优惠券可有效提高转化率',
      recommend: false,
      type: ''
    },
  ],
  teachingList: [
    {
      title: '如何创建优惠券',
      url: couponG
    },
    {
      title: '通过Shopee官方活动提高优惠券的曝光率',
      url: couponH
    }
  ],
  
  tableState: [
    {
      title: '进行中的活动',
      type: 1,
      status: 'success'
    },
    {
      title: '接下来的活动',
      type: 2,
      status: 'danger'
    },
    {
      title: '已过期',
      type: 3,
      status: 'default'
    }

  ],
  formState: [
    {
      title: '进行中',
      type: '1',
      status: 'success'
    },
    {
      title: '已结束',
      type: '3',
      status: 'default'
    },
  ]
}
// 商店的限时选购
const limitedRecord = {
  indicatorsList: [
    {
      title: '销售',
      unit: 'RM',
      num: '2,013.92',
      text: 'vs 过去 7 天',
      rate: '-42.85%',
      tip: '在所选时段内，订单中包含店内限时抢购商品的订单总额（商品小计+运费）。'

    },
    {
      title: '订单数',
      unit: '',
      num: '7',
      text: 'vs 过去 7 天',
      rate: '-36.36%',
      tip: '在所选时段内，订单中包含店内限时抢购商品的已付款订单总数。'
    },
    {
      title: '买家数',
      unit: '',
      num: '0',
      text: 'vs 过去 7 天',
      rate: '-1.55%',
      tip: '在所选时段内，订单中包含店内限时抢购商品的不重复买家总数。'

    },
    {
      title: '点击率（CTR）',
      unit: '',
      num: '7',
      text: 'vs 过去 7 天',
      rate: '-36.36%',
      tip: '在所选时段内，参与店内限时抢购商品的总点击率（商品点击次数/商品浏览次数）。'

    }
  ],
  tableState: [
    {
      title: '进行中的活动',
      type: '1',
      status: 'success'
    },
    {
      title: '接下来的活动',
      type: '2',
      status: 'danger'
    },
    {
      title: '已过期',
      type: '3',
      status: 'default'
    },

  ]
}
// 运费
const freightRecord = {
  tableState: [
    {
      title: '进行中的活动',
      type: '1',
      status: 'success'
    },
    {
      title: '接下来的活动',
      type: '2',
      status: 'danger'
    },
    {
      title: '已过期',
      type: '3',
      status: 'default'
    },

  ],
  
}
// 我的折扣活动
const discountRecord = {
  promotionType:[
    {
      title: '加购优惠',
      url: couponC,
      desc: '商店优惠券可吸引新的及潜在的买家',
      recommend: false,
      type: 2

    },
    {
      title: '赠品满最低消费',
      url: couponC,
      desc: '商店优惠券可吸引新的及潜在的买家',
      recommend: false,
      type: 3

    },
    {
      title: '套装优惠',
      url: couponC,
      desc: '商店优惠券可吸引新的及潜在的买家',
      recommend: false,
      type: 1

    },
    {
      title: '我的折扣活动',
      url: couponC,
      desc: '商店优惠券可吸引新的及潜在的买家',
      recommend: false,
      type: 0

    }
  ],
  tableState: [
    {
      title: '进行中的活动',
      type: '1',
      status: 'success'
    },
    {
      title: '接下来的活动',
      type: '2',
      status: 'danger'
    },
    {
      title: '已过期',
      type: '3',
      status: 'default'
    },

  ],
  formState: [
    {
      title: '进行中',
      type: '1',
      status: 'success'
    },
    {
      title: '已结束',
      type: '3',
      status: 'default'
    },
  ],
 
}
// 加购优惠
const addRecord = {
   sellTypeList:[
    {
      label:'加购折扣',
      value:0,
      url:addA
    },
    {
      label:'赠品满最低消费',
      value:1,
      url:addB
    }
  ]
}
export {
  imgList,
  activeList,
  joinList,
  marketing,
  promotionsA,
  promotionsB,
  couponRecord,
  limitedRecord,
  freightRecord,
  discountRecord,
  tabsList,
  goodsList,
  addRecord,
   actionList,
   tableState
}