<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-03-05 10:56:35
 * @FilePath: inquiryTable.vue
 * @Descripttion: 
-->
<template>
  <div class="table-box">
    <header class="table-title"> 询盘列表 </header>
    <section class="tabs-header">
      <span class="btn-item">
        <el-button>
          <el-checkbox v-model="checkAll" @change="handlerSelecrtAll" />
        </el-button>
        <el-button :icon="RefreshRight" :loading="loadingRefsh" :loading-icon="RefreshRight" @click="getTableData" />
      </span>
      <span class="menu-item-btn">
        <dropdown-menu text="分配给" :list="allocationList" />
      </span>
      <span class="menu-item-btn">
        <dropdown-menu text="移动到" :list="moveList" />
      </span>
      <span class="btn-item-no">
        <el-button @click="handlerDelete"> 删除 </el-button>
        <el-button @click="handlerAddPrice"> 添加垃圾询价 </el-button>
      </span>
      <span class="menu-item-left">
        <dropdown-menu text="更多" :list="moreList" @command="handlerDelete" />
      </span>
      <span class="noread">
        <el-checkbox v-model="noRead">未读询盘</el-checkbox>
      </span>
    </section>
    <section class="table-header">
      <div class="tabs">
        <div class="tab">
          <ul>
            <li
v-for="item in tabList" :key="item.id" :class="{ active: active == item.id }"
              @click="handlerActive(item)">{{ item.text }}</li>
          </ul>
        </div>
        <div class="search">
          <el-select v-model="selectTime" class="m-2" placeholder="Select" style="width: 240px"  @change="handlerSort">
            <el-option v-for="item in timeList" :key="item.label" :label="item.label" :value="item.label" />
          </el-select>
          <span style="min-width: max-content;padding-right: 5px; padding-left: 20px; font-size: 12px">
            共{{ total }}条记录</span>
          <el-input v-model="search" placeholder="搜索发件人" style="width: 240px" class="input-with-select">
            <template #append>
              <el-button :icon="Search" />
            </template>
          </el-input>
          <el-button-group style="min-width: fit-content;">
            <el-button :icon="ArrowLeft" />
            <el-button>
              <el-icon class="el-icon--right">
                <ArrowRight />
              </el-icon>
            </el-button>
          </el-button-group>
        </div>
      </div>
      <el-table
ref="tableRef" @selection-change="selectionChange" v-loading="loadingRefsh" row-key="id" :data="tableData"
        style="width: 100%; height: 450px" :header-row-style="{ height: '50px', backgroundColor: '#f5f7fa' }"
        :header-cell-style="{ height: '50px', backgroundColor: '#f5f7fa' }">
        <el-table-column type="selection" width="55" />
        <el-table-column prop="flags" label="旗标">
          <template #header="{ column }">
            <el-dropdown @command="flagChange">
              <span style="outline: none">
                {{ column.label }} <el-icon class="el-icon--right">
                  <ArrowDown />
                </el-icon>
              </span>

              <template #dropdown>
                <el-dropdown-menu>
                  <el-dropdown-item v-for="(item, index) in flagsList" :key="index" :command="item.value">
                    <span v-if="item.label">{{ item.label }}</span>
                    <span v-else>
                      <img :src="item.icon" />
                    </span>
                  </el-dropdown-item>
                </el-dropdown-menu>
              </template>
            </el-dropdown>
          </template>
          <template #default="{ row }">
            <div class="flags">
              <div class="column-item">
                <span class="tubiao"></span>
                <span>询价单号：{{ row.inquiryNum }}</span>
              </div>
              <div class="flags-box">
                <div class="img">
                  <img :src="row.productImgUrl" />
                </div>
                <span class="flags-title">
                  <img :src="flagsimg(row.flags)" />
                </span>
              </div>
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="date" label="日期" width="235px">
          <template #header="{ column }">
            <el-dropdown @command="filterChange">
              <span>
                {{ column.label }}
                <el-icon class="el-icon--right">
                  <arrow-down />
                </el-icon>
              </span>
              <template #dropdown>
                <el-dropdown-menu>
                  <el-dropdown-item v-for="item in dateList" :key="item.value" :command="item.value">{{ item.label }}</el-dropdown-item>
                </el-dropdown-menu>
              </template>
            </el-dropdown>
          </template>
          <template #default="{ row }">
            <div class="date">
              <div class="date-item">
                <span>更新日期：{{ row.updateTime }}</span>
              </div>
              <div class="date-item">
                <span>创建日期：{{ row.createTime }}</span>
              </div>

            </div>
          </template>
        </el-table-column>
        <el-table-column prop="country" label="国家/地区">
          <template #header="{ column }">
            <el-dropdown trigger="click" ref="countryRef">
              <span style="outline: none">
                {{ column.label }} <el-icon class="el-icon--right">
                  <ArrowDown />
                </el-icon>
              </span>

              <template #dropdown>
                <el-dropdown-menu>
                  <div class="menu-box" style="width: 250px; height: 400px; padding: 10px; box-sizing: border-box">
                    <div class="menu-search" style="width: 100%; height: 50px">
                      <el-input v-model="countrySeach" placeholder="Country/Region Name" />
                    </div>
                    <div class="menu-main" style="width: 100%; height: calc(100% - 100px); overflow-y: scroll">
                      <el-checkbox-group v-model="chekckedCountry">
                        <div v-for="item in countryList" :key="item.id">
                          <el-checkbox :label="item.id" style="height: auto">
                            <div
style="
                                position: relative;
                                display: flex;
                                width: 100%;
                                padding: 10px 0;
                                box-sizing: border-box;
                                align-items: center;
                              ">
                              <span
style="
                                  position: absolute;
                                  top: 50%;
                                  left: 50%;
                                  transform: translate(-50%, 50%);
                                ">{{ item.text }}</span>
                              <img src="@/assets/imgs/b2b/china.png" alt="" style="width: 100%" />
                            </div>
                          </el-checkbox>
                        </div>
                      </el-checkbox-group>
                    </div>
                    <div
class="menu-footer" style="
                        display: flex;
                        width: 100%;
                        height: 50px;
                        align-items: center;
                        justify-content: space-between;
                      ">
                      <el-button size="small" type="warning" @click="handlerOk">确认</el-button>
                      <el-button size="small" type="text" @click="handlerClear">Clear All</el-button>
                    </div>
                  </div>
                </el-dropdown-menu>
              </template>
            </el-dropdown>
          </template>
          <template #default="{ row }">
            <div class="country">
              <div class="country-top">
                <span>{{ row.countryName }}</span>
                <span>{{ row.countryName }}</span>
              </div>
              <div class="country-bottom">
                <span></span>
                <span>
                  <img src="@/assets/imgs/b2b/china.png" />
                </span>
              </div>
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="person" label="负责人">
          <template #header="{ column }">
            <dropdown-menu trigger="hover" :text="column.label" :list="personList" :is-button="false" />
          </template>
        </el-table-column>
        <el-table-column prop="name" label="状态">
          <template #default="{ row }">
            <!-- 状态 -->
            <span v-if="row.status == '0'" type="success">未读</span>
            <span v-if="row.status == '1'" type="success">已读</span>
            <span v-if="row.status == '2'" type="success">待确认</span>
            <span v-if="row.status == '3'" type="success">已下单</span>
            <span v-if="row.status == '4'" type="success">待支付</span>
          </template>
        </el-table-column>
        <el-table-column label="操作" type="" width="180">
          <template #default="{ row }">
            <el-button type="warning" link @click="handlerDetail(row)">查看详情</el-button>
          </template>
        </el-table-column>
      </el-table>
      <div style="padding-top: 5px">
        <el-pagination
background layout="total, sizes, prev, pager, next, jumper" @current-change="handlerChange" @size-change="handlerChange"
          :page-sizes="[10, 20, 30, 40]" v-model:current-page="searchForm.pageNo" v-model:page-size="searchForm.pageSize"
          :total="total" prev-text="上一页" next-text="下一页" />
      </div>
    </section>
  </div>
  <add-price-dialog v-model:visiable="visiable" />
</template>

<script lang="ts" setup>
import { ElNotification } from 'element-plus'
import { RefreshRight, ArrowDown, ArrowLeft, ArrowRight, Search } from '@element-plus/icons-vue'
import dropdownMenu from './dropdownMenu.vue'
import addPriceDialog from './addPriceDialog.vue'
import type { TableInstance } from 'element-plus'
import dayjs from 'dayjs'
const router = useRouter()
const checkAll = ref<boolean>(false)
const noRead = ref<boolean>(false)
const visiable = ref<boolean>(false)
const chekckedCountry = ref<Array<string>>([])
const countrySeach = ref<string | number>()
const countryRef = ref<any>(null)
import { page as inquiryPage, del as inquiryDel, update as inquiryUpdate } from '@/api/B2B/inquiry/index'
import { create as orderCreate } from '@/api/B2B/order/index'
const timeList = [
{
    label: '最近一小时',
    value: () => {
      const end = new Date()
      const start = new Date()
      start.setTime(start.getTime() - 3600 * 1000 * 1)
      return [start, end]
    }
  },
{
    label: '最近三天',
    value: () => {
      const end = new Date()
      const start = new Date()
      start.setTime(start.getTime() - 3600 * 1000 * 24 * 3)
      return [start, end]
    }
  },
  {
    label: '最近一周',
    value: () => {
      const end = new Date()
      const start = new Date()
      start.setTime(start.getTime() - 3600 * 1000 * 24 * 7)
      return [start, end]
    }
  },
  {
    label: '最近一月',
    value: () => {
      const end = new Date()
      const start = new Date()
      start.setTime(start.getTime() - 3600 * 1000 * 24 * 30)
      return [start, end]
    }
  },
  {
    label: '最近三月',
    value: () => {
      const end = new Date()
      const start = new Date()
      start.setTime(start.getTime() - 3600 * 1000 * 24 * 90)
      return [start, end]
    }
  }
]
const searchForm = ref({
  pageNo: 1,
  pageSize: 10,
  status: '',
  orderCloumn: '',
  orderBy: '',
  beginTime:'',
  endTime:''
})
const loadingRefsh = ref(false)
const total = ref<number>(0)
const tableData = ref<any>([])
const mulitpList = ref([])
const countryList = ref([
  {
    id: '1',
    text: '中国',
    url: ''
  },
  {
    id: '2',
    text: '美国',
    url: ''
  },
  {
    id: '3',
    text: '法国',
    url: ''
  }
])

const flagsList: { label: string; value?: string; icon?: string }[] = [
  { label: 'all', value: '0', icon: '' },
  {
    label: '',
    value: '1',
    icon: 'data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAUAAAAHCAYAAADAp4fuAAAATElEQVQImU3KsQ1AQACF4Y+wgTn0OjqrqMyiMsXVEhNIjHTFKTi51/1fXuWQsGNFhNq7BSe6EmHEjb5EaDE1X1zYEBAzDuU9ozSnHx/FqgwBXAR5IwAAAABJRU5ErkJggg=='
  },
  {
    label: '',
    value: '2',
    icon: 'data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAUAAAAHCAYAAADAp4fuAAAAWUlEQVQImV3MsQ2DQBQE0XcId0AxpK6AOhw5P2IKIKIKN0ADd2XQh4PvACwBI22w0uwmuQQWvGPqv9DYeWFNY+0gHeafDUPjygPP9igVMz77by4REc65z8EPUpgfK+wMxeMAAAAASUVORK5CYII='
  },
  {
    label: '',
    value: '3',
    icon: 'data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAUAAAAHCAYAAADAp4fuAAAAUElEQVQImV3NMRGDUBRFwf0MOMALdRSgI3LS4AIDKHi4iA+KS5FkMrDdqY4ixVIMSSTR+Xhi21sboRXx98bcuRrw6L9ReGGdkkOR3+A+ujgB+E8iJ6jGLT0AAAAASUVORK5CYII='
  }
]
const dateList: Array<{ label: string; value: string }> = [
  { label: '按更新时间从新到旧', value: '1' },
  { label: '按更新时间从旧到新', value: '2' },

  { label: '按创建时间从新到旧', value: '3' },

  { label: '按创建时间从旧到新', value: '4' }
]
const personList: Array<{ label: string; value: string }> = [
  { label: 'All', value: '0' },
  { label: '德古拉', value: '1' }
]
const tableRef = ref<TableInstance>()

const allocation = ref<string | number>()
const timeCom = computed(() => {
  return () => {
   const index = timeList.findIndex(itc => itc.label == selectTime.value)
   if(index!=-1){
    const timeArs = timeList[index].value()
   return  timeArs.map(itc => {
    return  dayjs(itc).format('YYYY-MM-DD HH:mm:ss')
    })
    
   }else{
    return [null,null]
   }
   
    
  }
})
const flagsimg = computed(() => {
  return (flags) => {
   const index = flagsList.findIndex(itc => itc.value == flags)
    if(index!=-1){
     return  flagsList[index].icon
    }else{
      return ''
    }
    
  }
})
const handlerActive = (item) => {
  active.value = item.id
  searchForm.value.status = item.id
  getTableData()
}
const getTableData = async () => {
  console.log(selectTime.value,'selectTime.value--')
  searchForm.value.beginTime = timeCom.value()[0] 
  searchForm.value.endTime =  timeCom.value()[1]
  loadingRefsh.value = true
  const res = await inquiryPage(searchForm.value)
  tableData.value = res.list
  total.value = res.total
  loadingRefsh.value = false

}
const filterChange = (record) => {
  console.log(record)
  if(record == 1){
    searchForm.value.orderCloumn='update_time'
  searchForm.value.orderBy = 'asc'
  }else if(record == 2){
    searchForm.value.orderCloumn='update_time'
    searchForm.value.orderBy = 'desc'
  }else if(record == 3){
    searchForm.value.orderCloumn='create_time'
    searchForm.value.orderBy = 'asc'
  }else if(record == 4){
    searchForm.value.orderCloumn='create_time'
    searchForm.value.orderBy = 'desc'
  }
  getTableData()
}
onMounted(() => {
  getTableData()
})


interface List {
  label: string
  value: string
  children?: List
}
const allocationList = ref<Array<List>>([
  {
    label: '德古拉',
    value: '德古拉'
  }
])
const moreList = ref<Array<List>>([
  {
    label: '设置旗标',
    value: '0'
  },
  {
    label: '标记为已读',
    value: '1'
  },
  {
    label: '标记为未读',
    value: '2'
  },
  {
    label: '添加客户',
    value: '3'
  },
  {
    label: '翻译',
    value: '4'
  }
])
const moveList = ref<Array<List>>([
  {
    label: '德古拉',
    value: '德古拉'
  }
])

const active = ref<string>('')
 
const selectTime = ref('最近三月')
const search = ref<string | number>()

const tabList: Array<{ id: string; text: string }> = [
  {
    id: '',
    text: '全部'
  },
  {
    id: '0',
    text: '待回复'
  },
  {
    id: '1',
    text: '新询价'
  },
  {
    id: '3',
    text: '已下单'
  },
  {
    id: '4',
    text: '待支付'
  },
  {
    id: '2',
    text: '待确认'
  }
]
const handlerChange = () => {
  getTableData()
}
const selectionChange = (val) => {
  mulitpList.value = val
}
// 全选
const handlerSelecrtAll = () => {
  tableRef.value.toggleAllSelection()
}
const handlerDelete = async () => {
  let ids: (string | number)[] = mulitpList.value.map(itc => itc.id);
  if (ids.length == 0) {
    return ElNotification({
      title: '提示',
      message: '请至少选择一项',
      type: 'warning'
    })
  }
  await inquiryDel({ id: ids.join(',') })
  ElNotification({
    title: '成功',
    message: '操作成功',
    type: 'success'
  })
  await getTableData()
}
const handlerAddPrice = () => {
  visiable.value = true
}
const handlerClear = () => {
  chekckedCountry.value = []
}
const handlerOk = () => {
  countryRef.value.handleClose()
}
const handlerSort = () => {
  getTableData()
}
const flagChange = (record) => {
  console.log(record)
  searchForm.value.orderCloumn='flags'
  if(record == 1){
    searchForm.value.orderBy = 'asc'
  }
  getTableData()
}
const handlerDetail = async (row) => {
  let obj = JSON.parse(JSON.stringify(row))
  obj.status = 3
  await inquiryUpdate(obj)
  await orderCreate({
    sellInfo: 0,
    productId: 25047,
    orderMoney: 0,
    transFlag: 0,
    status: 1,
    sellName: "string"
  })
  await getTableData()
  router.push('/b2b/chatDetail?id=' + row.id)
}
</script>

<style lang="less" scoped>
.table-box {
  width: 100%;

  .table-title {
    line-height: 50px;
    height: 50px;
    font-size: 20px;
    color: #333;
  }

  .tabs-header {
    width: 100%;
    height: 30px;
    display: flex;
    align-items: center;

    .btn-item {
      .el-button+.el-button {
        margin-left: 5px;
        margin-right: 5px;
      }
    }

    .menu-item-btn {
      .el-dropdown {
        margin: 0 5px;
      }
    }

    .btn-item-no {
      .el-button+.el-button {
        margin-left: 0px;
        margin-right: 5px;
      }
    }

    .menu-item-left {
      .el-dropdown {
        margin-left: 10px;
      }
    }

    .noread {
      margin-left: 10px;
    }
  }

  .table-header {
    width: 100%;

    .el-dropdown-menu {
      width: 250px;
      height: 400px;

      .menu-box {
        width: 250px;
        height: 400px;
        max-height: 400px;

        .menu-search {
          width: 100%;
        }
      }
    }

    .flags {
      width: 100%;
      display: flex;
      flex-direction: column;

      .column-item {
        height: 50px;
        width: 100%;
        font-size: 12px;
        color: #666;
        display: flex;
        align-items: center;

        .tubiao {
          width: 10px;
          height: 10px;
          // background-color: #666;
        }
      }

      .flags-box {
        height: 70px;
        width: 100%;
        display: flex;
        align-items: center;

        .img {
          width: 90px;
          height: 100%;

          img {
            width: 100%;
            height: 100%;
          }
        }

        .flags-title {
          padding-left: 30px;
        }
      }
    }

    .date {
      width: 100%;
      font-size: 12px;
      color: #666;

      .date-item {
        display: flex;
        min-width: fit-content;

        >span {
          display: flex;
          min-width: fit-content;
          align-items: center;
          height: 50px;
        }
      }

      .date-box {
        height: 70px;
        width: 100%;
      }
    }

    .country {
      width: 100%;
      display: flex;
      flex-direction: column;

      .country-top {
        width: 100%;
        display: flex;

        >span {
          &:first-of-type {
            width: 24px;
            height: 24px;
            border-radius: 100%;
            background: rgb(235, 236, 240);
            color: #000;
            text-align: center;
            line-height: 24px;
            font-size: 14px;
            overflow: hidden;
          }

          &:last-of-type {
            margin-left: 10px;
            white-space: nowrap;
            text-overflow: ellipsis;
            width: 130px;
            overflow: hidden;
          }
        }
      }

      .country-bottom {
        width: 100%;
        display: flex;
        align-items: center;

        >span {
          &:first-of-type {
            width: 24px;
            height: 24px;
            background-image: url('data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAB4AAAC0CAMAAAC0aWwYAAAAdVBMVEVMaXEZlubFxcUZluYZluYZluYZluYZluYZluYZluYZluYZlubFxcXFxcUZluYZluYZlubFxcXFxcXFxcUZluYZluYZluYZluYZluYZluYZlubFxcXFxcXFxcXFxcXFxcUZlubFxcXFxcUZlubFxcX///+YmJjXkKuVAAAAI3RSTlMAzeviZB5C+PIN6rcL9zoEpGerQK4TwC5MVYbMvFEfiXIxGF0vnHoAAAE1SURBVHhe7djLboMwEEBR46SAwRCANA+AUjJO//8Ti0ZYWB4sIXXZOQs2V47lsLAGgdT1+v0pws4A6eOuQrkCFJ0vgvq4gXVTtJ5gk5Ocg+vhL3ZjApWXn4BSfMRwIodCJeY7JPsZ90iekHo5BhSve0deVgmGDBB0wtOBIyP/vYq2msSCUJWtp1LsKbsIIMvxjRzFGGO6aeqXCKuNkeOsQ7kxqK8vgvoajDVoUl/SbAaSB+Ma/Z92Y2EaL49rwEdrJDkUas1CzqbYz7hHMZLVrV2N3fRe1gUGe7pJeCbjkNrPut9q0e69MFslVmKe+qU1tRZHMMbYv50NMIVnA3gjMhtsGTA7swHNzmxAMsDbmw3I3nQ2oJnOBrD6+2zAGOPbgL8UwSp4G6DwbYDCt8HPgm+DA9gvI9Nlojim1oUAAAAASUVORK5CYII=');
            background-repeat: no-repeat;
            background-position-y: 4px;
          }

          &:last-of-type {
            width: 22px;
            height: 18px;
            margin-left: 10px;

            img {
              width: 100%;
            }
          }
        }
      }
    }
  }
}

.tabs {
  width: 100%;
  margin-top: 15px;
  display: flex;
  justify-content: space-between;

  ul,
  li {
    margin: 0;
    padding: 0;
    list-style: none;
  }

  .tab {
    ul {
      width: 100%;
      display: flex;

      li {
        cursor: pointer;
        font-size: 12px;
        height: 30px;
        line-height: 30px;
        padding: 0 20px;
        margin-right: 10px;
        color: #333;
        border: 2px solid #e9eef5;
        background-color: #e9eef5;
        min-width: max-content;
      }

      .active {
        border-top: 2px solid #ff6a00;
        background-color: #fff;
        border-left: 2px solid #e9eef5;
        border-bottom: 2px solid #fff;
        border-right: 2px solid #e9eef5;
      }
    }
  }

  .search {
    width: 800px;
    height: 30px;
    display: flex;
    align-items: center;
  }
}</style>
