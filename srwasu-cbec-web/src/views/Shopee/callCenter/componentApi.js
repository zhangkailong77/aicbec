/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-04-12 10:54:25
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-17 18:21:25
 * @FilePath: componentApi.js
 * @Descripttion: 
 */
export const tableDataComApi = computed(() => {
  return (arr) => {
    let arrs = []
    let newArr = arr ? JSON.parse(arr) : []
    if (newArr?.length > 0) {
      let currentList = newArr[0]
      let argsList = newArr.filter((itc, index) => index > 0)

      currentList.list.map((itv, index) => {
        if (itv.value) {
          if (itv.objList?.length > 0) {
            argsList.map((itu) => {
              itu.list.map((ito) => {
                let str = ''
                if (ito.value) {
                  str = itv.value + `+${ito.value}`
                  const price = itv.objList[index]?.price || 0
                  const amount = itv.objList[index]?.num || 0
                  arrs.push({
                    color: str,
                    price: price,
                    amount: amount,
                    actualPrice: itv.objList[index].price,
                    rate: 0,
                    promotionAmount: '',
                    flag: 0,
                    buyFlag: 0,
                    buyLimit: 0,
                    specifications: '',
                    rateMoney: '',
                    promotionAmountLimit:''

                  })
                }
              })
            })
          } else {
            arrs.push({
              color: itv.value,
              price: itv.price,
              amount: itv.num,
              actualPrice: itv.price,
              rate: 0,
              promotionAmount: '',
              flag: 0,
              buyFlag: 0,
              buyLimit: 0,
              specifications: '',
              rateMoney: '',
              promotionAmountLimit:''

            })
          }
        }
      })
      return arrs
    } else {
      return []
    }
  }
})