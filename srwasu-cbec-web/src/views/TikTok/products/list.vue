<!--
 * @Description: 
 * @Author: zuoben
 * @Date: 2024-01-10 11:00:47
 * @LastEditTime: 2024-04-30 10:11:09
 * @LastEditors: DaiJiaMing 852863600@qq.com
 * @Reference: 
-->
<template>
  <div>
    <div class="product-title">
      <span>Manage Product</span>
      <span>Tutorials & Help</span>
    </div>

    <el-row class="label" :gutter="20">
      <el-col :span="16">
        <el-text class="mx-1">All</el-text>
        <el-text class="mx-1">Live</el-text>
        <el-text class="mx-1">Deactivated</el-text>
        <el-text class="mx-1">Reviewing</el-text>
        <el-text class="mx-1">Suspended</el-text>
        <el-text class="mx-1">Draft</el-text>
        <el-text class="mx-1">Deleted</el-text>
      </el-col>
      <el-col :span="8">
        <el-button @click="success">Bulk action</el-button>
        <el-button @click="addFun">Add new product</el-button>
      </el-col>
    </el-row>
    <el-row class="label">
      <img :src="webImg" />
    </el-row>
    <div class="searchBox">
      <el-input
        v-model="queryParams.name"
        placeholder="Search a product name, lD or seller sku"
        class="input-with-select"
      >
        <template #append>
          <el-button :icon="Search" @click="getList" />
        </template>
      </el-input>

      <el-select class="m-2" placeholder="Price" style="width: 240px">
        <el-option
          v-for="item in options"
          :key="item.value"
          :label="item.label"
          :value="item.value"
        />
      </el-select>

      <el-select class="m-2" placeholder="Category" style="width: 240px">
        <el-option
          v-for="item in options"
          :key="item.value"
          :label="item.label"
          :value="item.value"
        />
      </el-select>

      <el-select class="m-2" placeholder="More filters" style="width: 240px">
        <el-option
          v-for="item in options"
          :key="item.value"
          :label="item.label"
          :value="item.value"
        />
      </el-select>
      <span class="add-cls">Reset</span>

      <el-row class="label">
        <el-text class="mx-1">Selected:0</el-text>
        <el-button>Activate</el-button>
        <el-button>Deactivate</el-button>
        <el-button>Delete</el-button>
        <el-button>Set affillate commission</el-button>
        <el-button>Set discount</el-button>
        <el-button>Set alert</el-button>
      </el-row>
    </div>
    <ContentWrap style="margin-top: 20px">
      <el-table
        v-loading="loading"
        :data="list"
        @selection-change="handleSelectionChange"
      >
        <el-table-column type="selection" width="35" />
        <el-table-column label="Product" align="center" width="230">
          <template #default="scope">
            <div class="head_cp">
              <div v-if="scope.row.productImages">
                <img
                  :src="scope.row.productImages.split(',')[0]"
                  style="width: 40px; height: 40px"
                />
              </div>
              <div class="cp_describe">
                <span>{{ scope.row.productName }}</span>
                <span>ID：{{ scope.row.id }}</span>
                <el-tag type="info">Pre-order</el-tag>
              </div>
            </div>
          </template>
        </el-table-column>
        <el-table-column label="SKU" align="center" prop="sellerSku">
          <template #default="scope">
            <!-- <div>YZ7QSJ02W1*{{ scope.row.quantity }}</div> -->
            <div v-for="spec in scope.row.specifications" :key="spec.sellerSKU">
              TK{{ spec.sellerSKU }}
            </div>
          </template>
        </el-table-column>
        <el-table-column label="Quantity" align="center" prop="quantity">
          <template #default="scope">
            <div>
              {{ totalQuantity(scope.row.specifications) }}
            </div>
          </template>
        </el-table-column>
        <el-table-column label="Retail Price" align="center" prop="retailPrice" sortable>
          <template #default="scope">
            <div>${{ scope.row.retailPrice }}</div>
          </template>
        </el-table-column>
        <el-table-column label="Updated" align="center" prop="createTime" sortable />
        <el-table-column label="Status" align="center" prop="status">
          <template #default="scope">
            <div v-show="scope.row.status == 0">Draft</div>
            <div v-show="scope.row.status == 1">Audit</div>
            <div v-show="scope.row.status == 2">Suspend</div>
            <div v-show="scope.row.status == 3">Live</div>
            <div v-show="scope.row.status == 4">Active</div>
            <el-text class="mx-1" type="success">Active</el-text>
          </template>
        </el-table-column>
        <el-table-column label="Action" align="center" min-width="70" fixed="right">
          <template #default="scope">
            <el-button link type="primary" @click="createPlate(scope.row.id)">
              Edit </el-button
            ><br />
            <el-button link type="primary" @click="handleEdit(scope.row.id)">
              Deactivate </el-button
            ><br />

            <el-dropdown trigger="click">
              <span class="el-dropdown-link">
                <el-text class="mx-1" type="primary">More</el-text>
                <el-icon class="el-icon--right">
                  <arrow-down />
                </el-icon>
              </span>
              <template #dropdown>
                <el-dropdown-menu>
                  <el-dropdown-item @click="handleCopy(scope.row)"
                    ><el-text class="mx-1" type="primary">
                      Copy
                    </el-text></el-dropdown-item
                  >
                  <el-dropdown-item @click="handleDelete(scope.row)"
                    ><el-text class="mx-1" type="primary">
                      Delete
                    </el-text></el-dropdown-item
                  >
                  <el-dropdown-item
                    ><el-button type="primary" link>
                      Edit affiliatecommission
                    </el-button></el-dropdown-item
                  >
                  <el-dropdown-item
                    ><el-button type="primary" link>
                      Set discount
                    </el-button></el-dropdown-item
                  >
                  <el-dropdown-item
                    ><el-button type="primary" link>
                      Create ad
                    </el-button></el-dropdown-item
                  >
                  <el-dropdown-item
                    ><el-button type="primary" link>
                      Set alert
                    </el-button></el-dropdown-item
                  >
                  <el-dropdown-item
                    ><el-button type="primary" link
                      >Product analytics
                    </el-button></el-dropdown-item
                  >
                </el-dropdown-menu>
              </template>
            </el-dropdown>
          </template>
        </el-table-column>
      </el-table>
      <!-- 分页 -->
      <div class="f-cls">
        <!-- 分页 -->
        <Pagination
          :total="total"
          v-model:page="queryParams.pageNo"
          v-model:limit="queryParams.pageSize"
          layout="prev, pager, next, jumper, ->, total"
          @pagination="getList"
        />
      </div>
    </ContentWrap>
  </div>

  <el-dialog v-model="dialogFormVisible" width="200">
    <el-form :model="form" label-position="top">
      <el-form-item label="Stock">
        <el-input v-model="form.name" autocomplete="off" />
      </el-form-item>
    </el-form>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="cancelFun">Cancel</el-button>
        <el-button type="primary" @click="submitFun"> Save </el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script lang="ts" setup>
import { ref, reactive, onMounted } from "vue";
import * as TikTokApi from "@/api/tiktok/product";
import { Search } from "@element-plus/icons-vue";
import webImg from "@/assets/imgs/tiktok/1707200244965.jpg";
import { Edit, ArrowDown } from "@element-plus/icons-vue";

import { ElNotification } from "element-plus";

defineOptions({ name: "CarriagePlate" });

const dialogFormVisible = ref(false);
const form = reactive({
  name: "",
});

const { push } = useRouter();

const loading = ref(true); // 列表的加载中
const total = ref(0); // 列表的总页数
const list = ref([]); // 列表的数据
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  name: "",
});
const options = [
  {
    value: "Option1",
    label: "Option1",
  },
  {
    value: "Option2",
    label: "Option2",
  },
  {
    value: "Option3",
    label: "Option3",
  },
  {
    value: "Option4",
    label: "Option4",
  },
  {
    value: "Option5",
    label: "Option5",
  },
];

/** 查询列表 */
const getList = async () => {
  loading.value = true;
  try {
    const data = await TikTokApi.queryProdectPage(queryParams);
    total.value = data.total;

    list.value = data.list.map((item) => {
      // 检查 specificationJson 是否存在且可以解析
      if (item.specificationJson) {
        let parsedSpecJson;

        try {
          parsedSpecJson = JSON.parse(item.specificationJson);
        } catch (e) {
          console.error("Error parsing specificationJson:", e);
          parsedSpecJson = null;
        }

        // 确保解析后的数据结构符合预期
        if (parsedSpecJson && Array.isArray(parsedSpecJson[1])) {
          const specsDetails = parsedSpecJson[1]; // 规格的详细信息
          const retailPrices = specsDetails.map((spec) => {
            const price = Number(spec.retailPrice);
            return isNaN(price) ? 0 : price; // 如果价格是NaN，设置为0
          });

          const quantities = specsDetails.map((spec) => {
            const quantity = Number(spec.quantity);
            return isNaN(quantity) ? 0 : quantity; // 如果数量是NaN，设置为0
          });

          // 计算最低和最高价格
          const minPrice = retailPrices.length > 0 ? Math.min(...retailPrices) : 0;
          const maxPrice = retailPrices.length > 0 ? Math.max(...retailPrices) : 0;
          console.log("min price" + minPrice);
          console.log("max price" + maxPrice);
          console.log(retailPrices);
          // 设置 item 中的 retailPrice 为"最低价 - 最高价"
          item.retailPrice = `${minPrice} - ${maxPrice}`;

          // 将数量相加
          item.totalQuantity = quantities.reduce((sum, qty) => sum + qty, 0);

          // 保存规格
          item.specifications = specsDetails;
        } else {
          // 如果规格数据不符合预期，设为空数组
          item.specifications = [];
          item.retailPrice = null;
          item.totalQuantity = 0;
        }
      } else {
        item.specifications = [];
        item.retailPrice = null;
        item.totalQuantity = 0;
      }

      return item;
    });
  } catch (error) {
    console.error("Error fetching product list:", error);
  } finally {
    loading.value = false;
  }
  console.log(list.value);
};

/** 初始化 **/
onMounted(async () => {
  await getList();
});

const addFun = () => {
  push({
    path: "/addProduct",
    query: {
      from: "add",
    },
  });
};

const success = () => {
  // push({
  //   path: "/success"
  // })
};

const handleEdit = async (record: any) => {
  // console.log(record)
  // await TikTokApi.freightSetDefault(record.id, record.isDefault == 0 ? 1 : 0)
  ElNotification({
    message: "success",
    type: "success",
  });
  await getList();
};

const submitFun = async () => {
  dialogFormVisible.value = false;
  form.name = "";
  ElNotification({
    message: "success",
    type: "success",
  });
};

const cancelFun = async () => {
  dialogFormVisible.value = false;
  form.name = "";
};

const handleCopy = async (record: any) => {
  ElNotification({
    message: "success",
    type: "success",
  });
  await getList();
};

const handleDelete = async (record: any) => {
  console.log(record);
  await TikTokApi.queryProdectDelete({ id: record.id });
  ElNotification({
    title: "success",
    message: "delete success",
    type: "success",
  });
  await getList();
};

const handleSelectionChange = (val) => {
  console.log(val);
};

const createPlate = (id) => {
  push({
    path: "/addProduct",
    query: {
      id,
      from: "edit",
    },
  });
};
interface Specification {
  sort: string;
  retailPrice: string;
  quantity: string;
  sellerSKU: string;
  [key: string]: any; // 支持不确定的键
}

const totalQuantity = (specifications: Specification[] | undefined) => {
  if (!specifications || specifications.length === 0) return 0;
  // 将所有数量相加
  return specifications.reduce((sum, spec) => sum + Number(spec.quantity), 0);
};
</script>

<style scoped lang="less">
.main-content {
  font-size: 14px;
  color: #363636;
  margin-top: 20px;
  min-height: 500px;
}

.product-title {
  display: flex;
  align-items: center;

  // margin: 12px 0;
  > span {
    font-weight: bold;
    font-size: 22px;
  }

  span:nth-child(2) {
    color: #57988f;
    font-size: 14px;
    margin-left: 10px;
  }
}

.table-cls {
  padding: 10px 20px 20px;
}

.head_cp {
  // width: 400px;
  margin-left: 10px;
  display: flex;

  img {
    width: 100px;
  }

  .cp_describe {
    width: 240px;
    display: flex;
    flex-direction: column;
    justify-content: space-between;
    margin-left: 10px;
    align-items: flex-start;

    > span:first-child {
      color: #000;
      font-weight: 500;
      white-space: nowrap;
      overflow: hidden;
      text-overflow: ellipsis;
      word-wrap: break-word;
    }
  }
}

.add-cls {
  padding: 6px 10px;
  padding-bottom: 9px;
  font-size: 12px;
  margin-left: 30px;
  background: #2d80dd;
  border-radius: 5px;
  color: #fff;
  cursor: pointer;
}

:deep(.el-card__body) {
  padding: 0;
}

:deep(.el-table th.el-table__cell) {
  color: #000;
}

:deep(.el-table tr) {
  color: #000;
}

:deep(.el-card) {
  border: none;
  background: rgba(255, 255, 255, 0);
}

.searchBox {
  padding: 20px;
  background-color: white;
  margin-top: 30px;
}

.f-cls {
  display: flex;
  justify-content: center;
  margin-top: 30px;
}

.label {
  margin-top: 20px;

  span {
    margin-right: 30px;
    font-weight: bold;
  }

  img {
    width: 100%;
  }

  div:nth-child(2) {
    text-align: right;
  }
}

.input-with-select {
  width: 350px;
}

:deep(.el-select) {
  width: 180px !important;
}

.block-col-2 .demonstration {
  display: block;
  color: var(--el-text-color-secondary);
  font-size: 14px;
  margin-bottom: 20px;
}

.block-col-2 .el-dropdown-link {
  display: flex;
  align-items: center;
}
</style>
