/*
 * @Author: star
 * @Date: 2024-01-19 14:15:11
 * @LastEditors: zuoben 1214237256@qq.com
 * @LastEditTime: 2024-03-25 14:52:39
 * @FilePath: \srwasu-cbec-web\src\views\AliExpress\Marketing\add.vue
 * @Description: 创建营销活动和优惠卷
 */
import request from '@/config/axios'

// 获取交易订单分页
export const orderPage = async (params) => {
    const orderList = localStorage.getItem("orderList");
    console.log(orderList)
    if(orderList) {
        let list:any = JSON.parse(orderList);
        if(params.status.toString() != "") {
            list = list.filter((item)=> {
                return params.status == item.status;
            })
        }
        return {list:list, total: list.length}
    }
    else {
        const data = await request.post({url: '/aliexpress/order/page', data: params})
        localStorage.setItem("orderList", data ? JSON.stringify(data.list) : [])
        return data
    }
}
// 获取物流模板
export const queryFreightTemplates =()=>{
    return request.get({url:'/aliexpress/freight-template/queryFreightTemplates'})
}
// 提醒发货
export const reminderDelivery=(id,templateId) =>{
    return request.get({url:`/aliexpress/order/reminderDelivery/${id}/${templateId}`})
}

// 提醒收货
export const reminderReceive=(id) =>{
    return request.get({url:`/aliexpress/order/reminderReceive/${id}`})
}
// 获取交易订单详情
export const getDetail=(id)=>{
    return request.get({url:`/aliexpress/order/get/${id}`})
}

// 退货计分
export const tuihuojifen=(type, num)=>{
    let params = {}
    if(type == 1) {
        params = {tscore: num};
    }
    if(type == 2) {
        params = {tscore1: num};
    }
    if(type == 3) {
        params = {tscore2: num};
    }
    
    return request.post({url:'/aliexpress/scores/create', data: params})
}

// 发货计分
export const fahuojifen=(num)=>{
    const params = {fscore: num};
    return request.post({url:'/aliexpress/scores/create', data: params})
}
