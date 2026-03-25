import imgA from '@/assets/imgs/shopee/buyer.png'
import imgB from '@/assets/imgs/shopee/order.png'
import imgC from '@/assets/imgs/shopee/money.png'
import dayjs from 'dayjs'

const shortcuts = [
  {
    text: '本周',
    value: () => {
      const weekday = dayjs().day()      
      const we = weekday === 0 ? -1 : 0
      let startTime = dayjs(dayjs().add(we, 'week').startOf('week').valueOf()+24*60*60*1000)
      let endTime = dayjs(dayjs().add(we, 'week').endOf('week').valueOf()+24*60*60*1000)
      return [startTime, endTime]
    },
  },
  {
    text: '在本月',
    value: () => {

      return [dayjs().startOf('month'), dayjs().endOf('month')]
    },
  },
  {
    text: '在过去三个月',
    value: () => {

      return [dayjs().subtract(3, 'month').startOf('day'), dayjs()]
    },
  },
]
const balance = {
   tablist:[
    {
      name:0,
      label:'全部'
    },
    {
      name:1,
      label:'订单收入',
      img:imgB
    },
    {
      name:2,
      label:'提款',
      img:imgC

    },
    {
      name:3,
      label:'订单退款',
      img:''

    },
    {
      name:4,
      label:'账款调整',
      img:imgA

    },
    {
      name:5,
      label:'卖家余额支付',
      img:imgA

    },
    {
      name:6,
      label:'Quick Funds',
      img:''

    },
    {
      name:7,
      label:'卖家贷款',
      img:''

    }
  ]
}
const tableDataA = [
  {
    date:'2024-04-02',
    img:'',
    type:2,
    title:'提款',
    desc:'至账号： UNITED OVERSEAS BANK MALAYSIA BHD (9717)',
    order:'',
    total:'95.54',
    status:'Completed'
  },
  {
    date:'2024-04-02',
    img:'',
    type:2,
    title:'提款',
    desc:'至账号： UNITED OVERSEAS BANK MALAYSIA BHD (9717)',
    order:'',
    total:'95.54',
    status:'Completed'
  },
  {
    date:'2024-04-02',
    img:'',
    type:2,
    title:'提款',
    desc:'至账号： UNITED OVERSEAS BANK MALAYSIA BHD (9717)',
    order:'',
    total:'95.54',
    status:'Completed'
  },
  {
    date:'2024-04-02',
    img:'',
    type:2,
    title:'提款',
    desc:'至账号： UNITED OVERSEAS BANK MALAYSIA BHD (9717)',
    order:'',
    total:'95.54',
    status:'Completed'
  },
  {
    date:'2024-04-02',
    img:'',
    type:1,
    title:'#240319G18R47VY订单收入',
    desc:'nurqalishah | 24H Record 1080P WIFI Dashcam 3 Car Camera Dashcam for Car Front + Interior + Rear Dash Cam Night Vision Parking',
    order:'',
    total:'-95.54',
    status:'Completed'
  },
  {
    date:'2024-04-02',
    img:'',
    type:1,
    title:'#240319G18R47VY订单收入',
    desc:'nurqalishah | 24H Record 1080P WIFI Dashcam 3 Car Camera Dashcam for Car Front + Interior + Rear Dash Cam Night Vision Parking',
    order:'',
    total:'-95.54',
    status:'Completed'
  },
  {
    date:'2024-04-02',
    img:'',
    type:1,
    title:'#240319G18R47VY订单收入',
    desc:'nurqalishah | 24H Record 1080P WIFI Dashcam 3 Car Camera Dashcam for Car Front + Interior + Rear Dash Cam Night Vision Parking',
    order:'',
    total:'-95.54',
    status:'Completed'
  },
  {
    date:'2024-04-02',
    img:'',
    type:1,
    title:'#240319G18R47VY订单收入',
    desc:'nurqalishah | 24H Record 1080P WIFI Dashcam 3 Car Camera Dashcam for Car Front + Interior + Rear Dash Cam Night Vision Parking',
    order:'',
    total:'-95.54',
    status:'Completed'
  },
  {
    date:'2024-04-02',
    img:'',
    type:4,
    title:'由Shopee调整的账款',
    desc:'Wallet Adjustment due to Undercharged SST | Seller ID 303359898',
    order:'',
    total:'-95.54',
    status:'Completed'
  },
  {
    date:'2024-04-02',
    img:'',
    type:4,
    title:'由Shopee调整的账款',
    desc:'Wallet Adjustment due to Undercharged SST | Seller ID 303359898',
    order:'',
    total:'-95.54',
    status:'Completed'
  },
  {
    date:'2024-04-02',
    img:'',
    type:5,
    title:'卖家余额支付 - Top up to Buyer Wallet',
    desc:'|',
    order:'',
    total:'-95.54',
    status:'Completed'
  },
  {
    date:'2024-04-02',
    img:'',
    type:5,
    title:'卖家余额支付 - Top up to Buyer Wallet',
    desc:'|',
    order:'',
    total:'-95.54',
    status:'Completed'
  },
  {
    date:'2024-04-02',
    img:'',
    type:5,
    title:'卖家余额支付 - Top up to Buyer Wallet',
    desc:'|',
    order:'',
    total:'-95.54',
    status:'Completed'
  }
]
const banckList = [
  " AFFIN BANK  ",
  " AL Rajhi Bank  ",
  " ALLIANCE BANK MALAYSIA BERHAD   ",
  " AMBANK BHD  ",
  " BANK ISLAM MALAYSIA BERHAD  ",
  " BANK KERJASAMA RAKYAT MALAYSIA  ",
  " BANK MUAMALAT  ",
  " BANK OF AMERICA  ",
  " BANK OF CHINA (MALAYSIA) BERHAD  ",
  " BANK PERTANIAN MALAYSIA BERHAD (AGROBANK)  ",
  " BANK SIMPANAN NASIONAL  ",
  " CIMB BANK BHD  ",
  " CITIBANK BHD  ",
  " DEUTSCHE BANK  ",
  " HONG LEONG BANK BHD  ",
  " HSBC BANK MALAYSIA BHD  ",
  " INDUSTRIAL AND COMMERCIAL BANK OF CHINA  ",
  " J.P. MORGAN CHASE BANK BERHAD  ",
  " KUWAIT FINANCE HOUSE (MALAYSIA) BHD  ",
  " MALAYAN BANKING BHD (MAYBANK)  ",
  " MBSB Bank Berhad  ",
  " OCBC BANK MALAYSIA BHD  ",
  " PUBLIC BANK BHD  ",
  " RHB BANK BHD  ",
  " STANDARD CHARTERED BANK BHD  ",
  " UNITED OVERSEAS BANK MALAYSIA BHD  "
]
export {
  balance,
  shortcuts,
  tableDataA,
  banckList
}