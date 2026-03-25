/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-02-20 11:22:16
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-03-13 11:49:11
 * @FilePath: b2b.ts
 * @Descripttion: 
 */
import { defineStore } from 'pinia'
import { store } from '../index'
import {  page as groupPage} from '@/api/B2B/group/index'

export interface B2bViewState {
  productStore: Object,
  tableData:[],
  oldValue:string,
  editer:boolean,
  allIndustry:[],
  sellIndustry:[]
}
export const useB2bStore = defineStore('b2b', {

  state: (): B2bViewState => ({
    productStore: {},
    tableData:[],
    oldValue:'',
    editer:false,
    allIndustry:[],
    sellIndustry:[],
    sortRadio:true
  }),
  getters: {
    getProduct(){
      return this.productStore
    },
    getTableData(){
      return this.tableData
    }
     
},
  actions: {
    setSortRadio(value){
      this.sortRadio = value
    },
    setAllIndustry(value){
      this.allIndustry = value
    },
    setSellIndustry(value){
      this.sellIndustry = value
    },
    setProductStore(value: Object){
      this.productStore = value
    },
   async setGroupTable(){
      const res = await groupPage({ pageNo: 1, pageSize: 100 })
      const groups = (arr = [], obj = null) =>{
        if(arr?.length > 0){
          return arr.map((itc, index) => {
            return { children: groups(itc?.children, itc), name: itc.name, id: itc.id, sort: index, parentId: obj?.id }
          })
        }else{
          return []
        }
    }
      this.tableData = groups(res)
    },
  }
})

export const useB2bStoreWithOut = () => {
  return useB2bStore(store)
}
