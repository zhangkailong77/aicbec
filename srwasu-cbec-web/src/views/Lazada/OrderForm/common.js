import imgA from '@/assets/imgs/screenshot-20240511-095318.png'
import imgB from '@/assets/imgs/screenshot-20240511-095341.png'
import imgC from '@/assets/imgs/screenshot-20240511-095357.png'

const ActionStatus = (status = [], disabledArr = []) => {
  const orderStatus = [
    {
      label: '重新打包',
      value: '0',
      disabled: false
    },
    {
      label: '申请延长发货',
      value: '1',
      disabled: false
    },
    {
      label: '物流状态',
      value: '3',
      disabled: false
    },
    {
      label: '打印AWB',
      value: '4',
      disabled: false
    },
    {
      label: '打印发票',
      value: '5',
      disabled: false
    },
    {
      label: '打印拣货清单',
      value: '6',
      disabled: false
    },
    {
      label: '打印清单',
      value: '7',
      disabled: false
    },
    {
      label: '打印全部',
      value: '8',
      disabled: false
    },
    {
      label: '发票编号',
      value: '9',
      disabled: false
    },
    {
      label: '卖家备注',
      value: '10',
      disabled: false
    },
    {
      label: '取消订单',
      value: '11',
      disabled: false
    }
  ]
  let arr = []
  if (status.length == 0) {
    arr = orderStatus
  } else {
    // 过滤
    let newArr = orderStatus.filter(itc => status.includes(itc.value))
    // 排序
    status.map(itc => {
      let index = newArr.findIndex(itn => itn.value == itc)
      arr.push(newArr[index])
    })
  }
  // 设置禁用
  arr.map(itf => {
    itf.disabled = disabledArr.includes(itf.value)
  })
  return arr
}
const statusBtn = [
  {
    status: '-4',
    list: ActionStatus([], ['1'])
  },
  {
    status: '1',
    list: ActionStatus(['5','4','6','7','8','9','10'], [])
  },
  {
    status: '-5',
    list: ActionStatus(['5','4','6','7','8','9','10'], [])
  },
  {
    status: '-6',
    list: ActionStatus(['1', '6', '9', '10', '11'], ['1'])
  },
  {
    status: '-3',
    list: ActionStatus(['5','4','6','7','8','9','10'], [])
  },
  {
    status: '200',
    list: ActionStatus(['5','4','6','7','8','9','10'], [])
  },
  {
    status: '600',
    list: ActionStatus(['5','4','6','7','8','9','10'], [])
  },
  {
    status: '400',
    list: ActionStatus(['5','4','6','7','8','9','10'], [])
  }
]

const tablist = [
  {
    label:'打包',
    value:'0',
    num:0,
    icon:imgA,
  },
  {
    label:'安排发货',
    value:'1',
    num:0,
    icon:imgB,
  },
  {
    label:'待交付物流',
    value:'2',
    num:0,
    icon:imgC,
  }
]

const sla = [
  {
    label:'即将超期订单',
    value:'0',
    num:0
  },
  {
    label:'已超期订单',
    value:'1',
    num:0
  }
]
const peisong = [
  {
    label:'优先配送',
    value:'0',
  },
]

const printList = [
  {
    label:'AWB未打印',
    value:'0',
  },
  {
    label:'AWB已打印',
    value:'1',
  },
  {
    label:'发票未打印',
    value:'2',
  },
  {
    label:'发票已打印',
    value:'3',
  },
  {
    label:'拣货单未打印',
    value:'4',
  },
  {
    label:'拣货单已打印',
    value:'5',
  },
]

const datelist = [
  {
    label:'今天',
    value:'0',
  },
  {
    label:'昨天',
    value:'1',
  },
  {
    label:'过去7天',
    value:'2',
  },
  {
    label:'过去30天',
    value:'3',
  },
  {
    label:'自定义',
    value:'4',
  },
]


const wuliuList = [
  "LEX TH",
  "Flash Express",
  "ThaiPost",
  "Giztix",
  "Cainiao",
  "J&T",
  "BEST",
  "Thai Parcel"
]
 const jiaohuo = [
  {
    label:'标准',
    value:'0'
  },
  {
    label:'经济',
    value:'1'
  }, {
    label:'极速发货',
    value:'2'
  }, {
    label:'特快',
    value:'3'
  }, {
    label:'已由卖家妥投',
    value:'4'
  }, {
    label:'数字商品',
    value:'5'
  }, {
    label:'店内取货',
    value:'6'
  }

 ]
const orderList = [
  {
    label:'普通',
    value:'0'
  },
  {
    label:'预付款订单',
    value:'1'
  },
  {
    label:'优惠券',
    value:'2'
  },
  {
    label:'O2O',
    value:'3'
  },
  {
    label:'InStore O2O',
    value:'4'
  },
  {
    label:'预售订单',
    value:'5'
  }
]
const payList = [
  "Ayutthaya Bank Va",
  "Alfamart Otc",
  "Ayutthaya Bank Online",
  "Bangkok Bank Va",
  "Bangkok Bank Online",
  "Bca Va"
]
const shixiao = [
  {
    label:'时效保证',
    value:'0'
  },
  {
    label:'无时效保证',
    value:'1'
  }
]
export {
  statusBtn,
  tablist,
  sla,
  peisong,
  printList,
  wuliuList,
  jiaohuo,
  orderList,
  payList,
  shixiao,
  datelist
}