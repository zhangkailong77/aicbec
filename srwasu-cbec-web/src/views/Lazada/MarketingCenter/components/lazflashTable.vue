<template>
  <div class="lazflash-table">
    <el-table :data="tableData" style="width: 100%" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" />
      <el-table-column label="Product information" prop="goods" fixed="left">
        <template #default="{ row }">
          <div class="goods">
            <div class="imgs">
              <img :src="row.img" style="width: 100%; height: 100%" />
            </div>
            <div class="content">
              <p class="title">{{ row.goods }}</p>
              <p class="sku">
                <span>SKU ID:</span>
                <span class="wrap">{{ row.skuId }}</span>
                <el-link :underline="false">
                  <el-icon>
                    <DocumentCopy />
                  </el-icon>
                </el-link>
              </p>
              <p class="sku">
                <span>Seller SKU:</span>
                <span class="wrap">{{ row.sellerSku }}</span>
                <el-link :underline="false">
                  <el-icon>
                    <DocumentCopy />
                  </el-icon>
                </el-link>
              </p>
            </div>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="Campaign information" prop="CampaignName">
        <template #default="{ row }">
          <div class="campaign-name">
            <p class="title">{{ row.CampaignName }}</p>
            <p class="campaign-time">
              <span class="to-time">从</span>
              <span class="wrap">{{ row.startTime }}</span>
            </p>
            <p class="campaign-time">
              <span class="to-time">到</span>
              <span class="wrap">{{ row.endTime }}</span>
            </p>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="时间段" prop="time" width="220">
        <template #default="{ row }">
          <el-select v-model="row.time" size="large">
            <el-option
              v-for="(item, index) in timeList"
              :key="index"
              :label="item.label"
              :value="item.value"
            />
          </el-select>
        </template>
      </el-table-column>
      <el-table-column label="Price" prop="price" width="240">
        <template #default="{ row }">
          <div class="price">
            <p class="price-title">
              <span class="label">活动</span>
              <el-icon>
                <InfoFilled />
              </el-icon>
              ฿{{ row.activePrice }}
              <el-icon>
                <EditPen />
              </el-icon>
              <el-icon>
                <StarFilled />
              </el-icon>
            </p>
            <p class="desc">现在 ฿{{ row.price }}</p>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="Stock" prop="stock" width="240">
        <template #default="{ row }">
          <div class="price">
            <p class="price-title">
              <span class="label">活动</span>
              <el-icon>
                <InfoFilled />
              </el-icon>
              {{ row.activeStock }}
              <el-icon>
                <EditPen />
              </el-icon>
              <el-icon>
                <StarFilled />
              </el-icon>
            </p>
            <p class="desc">现在 {{ row.stock }}</p>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="130" fixed="right">
        <template #default>
          <el-space>
            <el-link :underline="false" type="danger">拒绝</el-link>
            <el-link :underline="false" type="primary">接受</el-link>
          </el-space>
        </template>
      </el-table-column>
    </el-table>
    <footer class="add-pagination">
      <span class="text">合计:3</span>
      <el-pagination background layout="prev, pager, next" :total="3" />
    </footer>
    <footer class="select-ed"> 
      <span class="text">已选择 / 所有 SKU: 3/3</span>
      <el-button color="#e64a4a" disabled plain>拒绝选定的交易</el-button>
      <el-button color="#1a71ff" disabled>接受选定的交易</el-button>

    </footer>
  </div>
</template>

<script setup lang="ts">
import { DocumentCopy, InfoFilled, StarFilled, EditPen } from '@element-plus/icons-vue'
import dayjs from 'dayjs'
const tableData = [
  {
    img: '	https://lzd-img-global.slatic.net/g/p/b9c1435c51d1ccdb14225ae12c2c357a.png_2200x2200q75.png_.webp',
    goods:
      'CCTV Wi-Fi ใหม่ปี 2023 มีกล้อง 2 ตัว 2 เลนส์ 5MP/1080PSouthOcean CSDDR มุมกว้าง หมุนได้ 360 องศา อินพุตลำโพงไมโครโฟน Ai สำหรับภาพสียามค่ำคืน',
    skuId: '20412464469',
    sellerSku: 'YZ3CQQ02WF',
    CampaignName:
      'CCTV Wi-Fi ใหม่ปี 2023 มีกล้อง 2 ตัว 2 เลนส์ 5MP/1080PSouthOcean CSDDR มุมกว้าง หมุนได้ 360 องศา อินพุตลำโพงไมโครโฟน Ai สำหรับภาพสียามค่ำคืน',
    startTime: '2024-04-25 00:00:00',
    endTime: '2024-04-27 23:59:59',
    time: dayjs().format('YYYY-MM-DD'),
    activePrice: '734.45',
    price: '949.00',
    activeStock: 60,
    stock: 949
  },
  {
    img: '	https://lzd-img-global.slatic.net/g/p/b9c1435c51d1ccdb14225ae12c2c357a.png_2200x2200q75.png_.webp',

    goods:
      'CCTV Wi-Fi ใหม่ปี 2023 มีกล้อง 2 ตัว 2 เลนส์ 5MP/1080PSouthOcean CSDDR มุมกว้าง หมุนได้ 360 องศา อินพุตลำโพงไมโครโฟน Ai สำหรับภาพสียามค่ำคืน',
    skuId: '20412464469',
    sellerSku: 'YZ3CQQ02WF',
    CampaignName:
      'CCTV Wi-Fi ใหม่ปี 2023 มีกล้อง 2 ตัว 2 เลนส์ 5MP/1080PSouthOcean CSDDR มุมกว้าง หมุนได้ 360 องศา อินพุตลำโพงไมโครโฟน Ai สำหรับภาพสียามค่ำคืน',
    startTime: '2024-04-25 00:00:00',
    endTime: '2024-04-27 23:59:59',
    time: '',
    activePrice: '734.45',
    price: '949.00',
    activeStock: 60,
    stock: 949
  },
  {
    img: '	https://lzd-img-global.slatic.net/g/p/b9c1435c51d1ccdb14225ae12c2c357a.png_2200x2200q75.png_.webp',
    goods:
      'CCTV Wi-Fi ใหม่ปี 2023 มีกล้อง 2 ตัว 2 เลนส์ 5MP/1080PSouthOcean CSDDR มุมกว้าง หมุนได้ 360 องศา อินพุตลำโพงไมโครโฟน Ai สำหรับภาพสียามค่ำคืน',
    skuId: '20412464469',
    sellerSku: 'YZ3CQQ02WF',
    CampaignName:
      'CCTV Wi-Fi ใหม่ปี 2023 มีกล้อง 2 ตัว 2 เลนส์ 5MP/1080PSouthOcean CSDDR มุมกว้าง หมุนได้ 360 องศา อินพุตลำโพงไมโครโฟน Ai สำหรับภาพสียามค่ำคืน',
    startTime: '2024-04-25 00:00:00',
    endTime: '2024-04-27 23:59:59',
    time: '',
    activePrice: '734.45',
    price: '949.00',
    activeStock: 60,
    stock: 949
  }
]
const timeList = [
  {
    label: `${dayjs().format('MM')}月 ${dayjs().format('DD')} ${dayjs().format('YYYY')} 00:00 - 23:59`,
    value: dayjs().format('YYYY-MM-DD')
  }
]
</script>

<style lang="scss" scoped>
* {
  box-sizing: boder-box;
}

p {
  padding: 0;
  margin: 0;
}

.lazflash-table {
  font-weight: 400;
    border: 1px solid #eee;
    border-radius: 8px 8px 16px 16px;

  .goods {
    display: flex;
    cursor: pointer;

    .imgs {
      flex-shrink: 0;
      width: 4.57em;
      height: 4.57em;
      cursor: pointer;
      border: 1px solid #ebecf0;
      border-radius: 8px 4px;
    }

    .content {
      padding-left: 8px;
      font-weight: 400;

      .title {
        display: -webkit-box;
        max-height: 2.6em;
        margin-bottom: 0.2em;
        overflow-y: hidden;
        font-size: 14px;
        line-height: 1.3em;
        color: #1a71ff;
        text-overflow: ellipsis;
        -webkit-box-orient: vertical;
        -webkit-line-clamp: 2;
      }

      .sku {
        display: flex;
        width: fit-content;
        max-width: 100%;
        margin-bottom: 0.2em;
        overflow: hidden;
        font-size: 12px;
        color: #858b9c;
        align-items: center;

        .wrap {
          padding-right: 4px;
          overflow: hidden;
          text-overflow: ellipsis;
          white-space: nowrap;
        }
      }
    }
  }

  .campaign-name {
    padding: 12px 16px;
    overflow: hidden;
    font-weight: 400;
    text-overflow: ellipsis;
    word-break: break-all;

    .title {
      display: -webkit-box;
      width: 100%;
      overflow: hidden;
      color: #1971ff;
      -webkit-box-orient: vertical;
      -webkit-line-clamp: 3;
    }

    .campaign-time {
      display: block;
      width: fit-content;
      margin: 0 auto;
      font-size: 1em;

      .to-time {
        width: 35px;
        color: #999;
        text-align: right;
        margin-inline-end: 5px;
      }

      .wrap {
        color: #000000a6;
      }
    }
  }

  .price {
    font-size: 14px;

    .price-title {
      display: flex;
      margin-bottom: 1em;
      color: rgb(0 0 0 / 65%);
      gap: 2px;
      align-items: center;
    }

    .desc {
      color: rgb(156 163 175 / 100%);
    }
  }

  .add-pagination {
    display: flex;
    margin: 16px 0;
    align-items: center;

    .text {
      display: inline-block;
      margin: 0 8px;
      font-size: 16px;
    }
  }

  .select-ed {
    display: flex;
    padding: 16px;
    border-top: 1px solid #eee;
    border-right: 1px solid rgb(238 238 238);
    border-bottom: 1px solid rgb(238 238 238);
    border-left: 1px solid rgb(238 238 238);
    border-image: initial;
    border-radius: 0 0 16px 16px;
    flex-flow: row;
    justify-content: flex-end;
    align-items: center;

    .text{
      margin: 0 5px 0 0;
      font-size: 14px;
      flex-flow: row;
      align-items: center;
    }
  }
}
</style>
