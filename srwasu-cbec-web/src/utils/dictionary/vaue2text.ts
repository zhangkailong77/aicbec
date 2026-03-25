// 速卖通 订单状态字典
export const ALIEXPRESS_ORDER_STATUS = [
    {
        value: '0',
        text: '待付款'
    },
    {
        value: '1',
        text: '待发货'
    },
    {
        value: '2',
        text: '待收货'
    },
    {
        value: '3',
        text: '已完成'
    }
]

// 速卖通 销售方式状态字典
export const ALIEXPRESS_SALE_TYPE = [
    {
        value: '0',
        text: '按件出售'
    },
    {
        value: '1',
        text: '打包出售'
    }
]
// 速卖通 库存减少方式
export const ALIEXPRESS_INVENTORY_REDUCE_TYPE = [
    {
        value: '0',
        text: '下单减库存'
    },
    {
        value: '1',
        text: '付款减库存'
    }
]


export const getTextByValue = (dicList, value) => {
    if (dicList instanceof Array) {
        return (dicList.filter(item => item.value == value)[0] || {text: "--"}).text
    }
    return '--'
}
