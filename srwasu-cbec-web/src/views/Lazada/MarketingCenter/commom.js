/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-04-25 12:00:01
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-28 18:24:04
 * @FilePath: commom.js
 * @Descripttion: 
 */








const toolCollection = [
  {
    title:'多件多折',
    desc:'多买多省',
    tag:'Increase Basket Size',
    type:'1',
    url:'https://gcp-img.slatic.net/lazada/83453b8f-8a93-4355-bbc9-51df583f0703_SG-60-60.svg',
    img:'https://gcp-img.slatic.net/lazada/5ee4d676-59f0-485e-9a7d-a98c88e57afe_SG-300-300.png',
    subtitle:'结合礼品和样品提供折扣，最终增加订单商品件数',
    btnlist:[
      {
        label:'管理多件多折',
        value:'0'
      },
      {
        label:'创建多件多折',
        value:'1'
      }
    ]
  },
  {
    title:'店铺闪购',
    desc:'在您的商店中创建限时优惠',
    tag:'Improve Conversion',
    type:'0',

    url:'https://gcp-img.slatic.net/lazada/516c5e28-db91-4b47-acef-5c6d447f9b7f_SG-60-60.svg',
    img:'https://gcp-img.slatic.net/lazada/0966c6dd-619c-4ddc-aac8-0330a3f2e116_SG-300-300.png',
    subtitle:'在您店铺的页面上运行您自己的闪购特卖，以提升您的销量！',
    btnlist:[
      {
        label:'管理闪购',
        value:'0'
      },
      {
        label:'创建闪购',
        value:'1'
      }
    ]
  },
  {
    title:'常规优惠券',
    desc:'提升流量，带动销量',
    type:'0',

    tag:'Increase Conversion',
    url:'https://gcp-img.slatic.net/lazada/302b4701-ad43-425a-8659-3cacf6a6bf21_SG-60-60.svg',
    img:'https://gcp-img.slatic.net/lazada/25b155c0-513a-4157-82be-bb438a909ced_SG-300-300.png',
    subtitle:'可以在您的产品页面找到并兑换常规优惠券',
    btnlist:[
      {
        label:'管理优惠券',
        value:'0'
      },
      {
        label:'创建优惠券',
        value:'1'
      }
    ]
  },
]

const toolList = [
  {
    title:'新用户优惠券',
    desc:'吸引新的和潜在的买家',
    tag:'Increase Conversion',
    type:'0',

    url:'https://gcp-img.slatic.net/lazada/700459a6-112c-411f-b164-b50ce93e6ee1_SG-60-60.svg',
    img:'https://gcp-img.slatic.net/lazada/2986bf7e-bb70-474d-b025-42b7662c3c3d_SG-300-300.png',
    subtitle:'一种仅适用于店铺新买家的优惠券类型',
    btnlist:[
      {
        label:'管理优惠券',
        value:'0'
      },
      {
        label:'创建优惠券',
        value:'1'
      }
    ]

  },
  {
    title:'店铺粉丝优惠券',
    desc:'创建以提升您的粉丝数量',
    tag:'Repeat Order',
    type:'2',

    url:'https://gcp-img.slatic.net/lazada/347ecb72-9802-45a9-9e1c-f2610997461c_SG-60-60.svg',
    img:'https://gcp-img.slatic.net/lazada/62d078e4-9192-4471-842b-b3ed4f5c2648_SG-300-300.png',
    subtitle:'通过奖励新粉丝优惠券来鼓励买家关注您的店铺',
    btnlist:[
      {
        label:'管理优惠券',
        value:'0'
      },
      {
        label:'创建优惠券',
        value:'1'
      }
    ]
  },
  {
    title:'包邮',
    desc:'平均曝光率提升 40%，访问量提升 30%',
    tag:'Increase Conversion',
    type:'0',

    url:'https://gcp-img.slatic.net/lazada/472fabf0-ade2-4299-934e-9fc80fd37ad1_SG-60-60.svg',
    img:'https://gcp-img.slatic.net/lazada/ae170afe-83fe-4f77-b53a-8a3ce420236b_SG-300-300.png',
    subtitle:'允许卖家向消费者提供包邮折扣的一个描述性模块',
    btnlist:[
      {
        label:'管理优惠券',
        value:'0'
      },
      {
        label:'创建优惠券',
        value:'1'
      }
    ]
  },
  {
    title:'加购优惠',
    desc:'创建加购优惠提升销量',
    tag:'Increase Basket Size',
    type:'1',

    url:'https://gcp-img.slatic.net/lazada/2516cf29-5a42-4537-8fe5-a89ee895d944_SG-60-60.svg',
    img:'https://gcp-img.slatic.net/lazada/04af9700-756f-47e0-95ba-2bf8de6cec65_SG-300-300.png',
    subtitle:'通过在主产品和子产品之间创建加购优惠来提升客单价 (AOV)',
    btnlist:[
      {
        label:'管理加购优惠',
        value:'0'
      },
      {
        label:'创建加购优惠',
        value:'1'
      }
    ]
  },
  {
    title:'其他优惠券',
    desc:'用于直播或者离线',
    tag:'Increase Conversion',
    type:'0',

    url:'https://gcp-img.slatic.net/lazada/fffa6a85-eaf5-422f-a99b-cf6a7f677209_SG-60-60.svg',
    img:'https://img.alicdn.com/imgextra/i1/O1CN01aH6r1F1vKaHvMuaPb_!!6000000006154-2-tps-300-300.png',
    subtitle:'根据您的需要创建其他高级优惠券',
    btnlist:[
      {
        label:'管理优惠券',
        value:'0'
      },
      {
        label:'创建优惠券',
        value:'1'
      }
    ]
  },
  {
    title:'批发价',
    desc:'为不同的购买数量设置价格阶梯',
    tag:'Increase Basket Size',
    type:'1',

    url:'https://gcp-img.slatic.net/lazada/ae49ceac-e662-46a5-9aad-3dc7ab5855f6_TH-60-60.svg',
    img:'https://gcp-img.slatic.net/lazada/a9ea83dc-b537-4e91-8da2-1bc77ee9c34e_TH-302-300.png',
    subtitle:'设定批发价格可以鼓励买家购买更多的数量',
    btnlist:[
      {
        label:'管理批发价',
        value:'0'
      },
      {
        label:'创建批发价',
        value:'1'
      }
    ]
  },
  {
    title:'早鸟价',
    desc:'帮助新品快速破零',
    type:'0',

    tag:'Increase Conversion',
    url:'https://gcp-img.slatic.net/lazada/c4e19bb2-50f7-4f10-a1d9-ba8af07b8f6d_ID-60-60.svg',
    img:'https://gcp-img.slatic.net/lazada/ebbefef2-7f1c-419d-beeb-9986a9ef9646_PH-300-304.png',
    subtitle:'为您的近60天新品设置限量专属优惠',
    btnlist:[
      {
        label:'管理',
        value:'0'
      },
      {
        label:'立即创建',
        value:'1'
      }
    ]
  },
]

const actionlist = [
  {
    label:'热门工具',
    value:'0'
  },
  {
    label:'提高店铺转化',
    value:'1'
  },
  {
    label:'提高客单价',
    value:'2'
  },
  {
    label:'其他',
    value:'3'
  }
]

const actionData = [
  {
    label:'优惠券',
    value:'0'
  },
  {
    label:'Flexi Combo/满减、多件优惠',
    value:'1'
  },
  {
    label:'商家包邮活动',
    value:'2'
  },
  {
    label:'批发价格',
    value:'3'
  }
]

const sellerGuide = [
  {
    url:'https://img-ovs.alicdn.com/other/common/ca0341325a114c7492f05ea71a157972.jpeg',
    tags:'เพิ่มอัตราการสั่งซื้อ',
    title:'คู่มือการสร้างคูปองส่วนลดร้านค้า',
    num:'1834'
  },
  {
    url:'https://img-ovs.alicdn.com/other/common/ca0341325a114c7492f05ea71a157972.jpeg',
    tags:'เพิ่มอัตราการสั่งซื้อ',
    title:'คู่มือการสร้างคูปองส่วนลดร้านค้า',
    num:'4068'
  },
  {
    url:'https://img-ovs.alicdn.com/other/common/ca0341325a114c7492f05ea71a157972.jpeg',
    tags:'เพิ่มอัตราการสั่งซื้อ',
    title:'คู่มือการสร้างคูปองสำหรับผู้ติดตามร้านค้า',
    num:'1624'
  },
  {
    url:'https://img-ovs.alicdn.com/other/common/ca0341325a114c7492f05ea71a157972.jpeg',
    tags:'เพิ่มยอดเข้าชม',
    title:'คู่มือการสร้างโปรโมชั่นฟรีค่าจัดส่ง',
    num:'22871'
  },
  {
    url:'https://img-ovs.alicdn.com/other/common/ca0341325a114c7492f05ea71a157972.jpeg',
    tags:'เพิ่มขนาดตะกร้า',
    title:'คู่มือการสร้างโปรโมชั่นยิ่งซื้อ ยิ่งลด',
    num:'32016'
  }
]









export {
  toolCollection,
  toolList,
  actionlist,
  actionData,
  sellerGuide
}