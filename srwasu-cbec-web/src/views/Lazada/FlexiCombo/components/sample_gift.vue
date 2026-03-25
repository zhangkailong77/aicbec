<template>
  <div class="page-container">
    <div class="container">
      <div class="card-container">
        <section class="card">
          <div>
            <div class="mb-2 flex items-center text-sm">
              <el-radio-group v-model="discountType" class="ml-4">
                <el-radio :label="true" size="large">赠品</el-radio>
                <el-radio :label="false" size="large">样品</el-radio>
              </el-radio-group>
            </div>

            <div class="info">
              <p class="discount">Discount Overview:</p>
              <div v-for="(tier, index) in tiers" :key="index">
                <span>
                  买{{ threshold === '满件' ? tier.minQuantity : tier.minAmount }}{{ threshold === '满件' ? '件' : '฿' }}得1小样/样品 ，消费者可以从{{ tier.giftChoices.length }}个礼品中，选择一个
                </span><br/>
              </div>
            </div>
            <h5>优惠门槛</h5>
            <div class="mb-2 flex items-center text-sm">
              <el-radio-group v-model="threshold" class="ml-4">
                <el-radio label="满件" size="large">满件</el-radio>
                <el-radio label="订单金额达到门槛" size="large">订单金额达到门槛</el-radio>
              </el-radio-group>
            </div>

            <div v-for="(tier, index) in tiers" :key="index" class="form-container">
              <div class="tier-header">
                <h6 class="tier-title">门槛 {{ index + 1 }}</h6>
                <el-button v-if="index !== 0" type="text" class="close-button" @click="removeTier(index)">×</el-button>
              </div>
              <div class="input-group-row">
                <div class="input-group" v-if="threshold === '满件'">
                  <label> <span class="required">*</span>当购买数量大于等于</label>
                  <el-input v-model="tier.minQuantity" :disabled="index !== tiers.length - 1" placeholder="">
                    <template #prepend>件</template>
                  </el-input>
                </div>
                <div class="input-group" v-else-if="threshold === '订单金额达到门槛'">
                  <label> <span class="required">*</span>当订单金额大于等于</label>
                  <el-input v-model="tier.minAmount" :disabled="index !== tiers.length - 1" placeholder="">
                    <template #prepend>฿</template>
                  </el-input>
                </div>
              </div>
              <div class="add-gift-button-container">
                <el-button type="primary" @click="openDialog(index)" class="add-gift-button">+ 添加赠品/样品</el-button>
              </div>
              <el-table :data="tier.giftChoices" style="width: 100%;">
                <el-table-column prop="productName" label="商品名称" />
                <el-table-column prop="price" label="零售价格" />
                <el-table-column prop="currentPrice" label="当前销售价格" />
                <el-table-column prop="stock" label="当前库存" />
              </el-table>
            </div>

            <el-button type="primary" @click="addTier">+ 添加门槛</el-button>
          </div>
        </section>
      </div>
    </div>

    <el-dialog v-model="dialogTableVisible" title="选择SKU" width="1000px">
      <el-table :data="tableDataSechData" style="width: 100%;" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" />
        <el-table-column prop="name" label="基本信息" width="380">
          <template #default="scope">
            <div class="flex">
              <div>
                <img :src="scope.row.productImg" alt="" style="width: 48px;height: 48px;margin-right: 20px;" />
              </div>
              <div>
                <p>{{ scope.row.productName }}</p>
                <p>{{ scope.row.phoneType }}</p>
              </div>
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="price" label="零售价格" />
        <el-table-column prop="currentPrice" label="当前销售价格">
          <template #default>
            <p>฿12000</p>
          </template>
        </el-table-column>
        <el-table-column prop="stock" label="当前库存" />
        <el-table-column label="过去30天销售数量" />
        <el-table-column label="最近30天加入SFS次数" />
      </el-table>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="dialogTableVisible = false">取消</el-button>
          <el-button type="primary" @click="confirmGiftChoices">确定</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>



<script lang="ts" setup>
import { ref } from 'vue';
import * as AliExpressApi from '@/api/lazada/commodity'
import { onMounted } from 'vue';

const multipleSelection = ref([]);
const dialogTableVisible = ref(false);
const tableDataSechData = ref([]);
const selectedTierIndex = ref<number | null>(null);

const discountType = ref(true); // true 表示赠品，false 表示样品
const threshold = ref('满件');
const tiers = ref([{ minQuantity: 1, minAmount: 1, discount: 5, discountPercentage: 10, giftChoices: [] }]);

const addTier = () => {
  const lastTier = tiers.value[tiers.value.length - 1];
  if (threshold.value === '满件') {
    tiers.value.push({ minQuantity: lastTier.minQuantity + 1, minAmount: 0, discount: lastTier.discount + 1, discountPercentage: lastTier.discountPercentage + 1, giftChoices: [] });
  } else {
    tiers.value.push({ minQuantity: 0, minAmount: lastTier.minAmount + 1, discount: lastTier.discount + 1, discountPercentage: lastTier.discountPercentage + 1, giftChoices: [] });
  }
};

const removeTier = (index) => {
  if (index !== 0) {
    tiers.value.splice(index, 1);
  }
};

const openDialog = (index) => {
  selectedTierIndex.value = index;
  dialogTableVisible.value = true;
};

const handleSelectionChange = (val) => {
  multipleSelection.value = val;
};

const confirmGiftChoices = () => {
  if (selectedTierIndex.value !== null) {
    tiers.value[selectedTierIndex.value].giftChoices = multipleSelection.value;
    dialogTableVisible.value = false;
  }
};

onMounted(async () => {
  const data = await AliExpressApi.lazadapage();
  tableDataSechData.value = data.list;
});
</script>
<style lang="scss" scoped>
.container {
  display: flex;
  justify-content: space-between;
  width: 95%;
  background-color: rgb(251, 252, 253);
  margin: 20px;
  border-radius: 18px;
  padding-right: -50px;
  border: 1px solid #ccc;
  padding: 50px;
}

.form-container {
  padding: 20px;
  background-color: #fff;
  margin: 20px;
  border-radius: 16px;
  display: flex;
  flex-direction: column;
  justify-content: flex-start;
  width: 90%;
  position: relative;
}

.input-group-row {
  display: flex;
  align-items: flex-end;
  margin-bottom: 10px;
  width: 100%;
}

.input-group {
  display: flex;
  flex-direction: column;
  margin-right: 2%;
}

.input-group label {
  margin-bottom: 0px;
}

.required {
  color: red;
}

.card-container {
  display: flex;
  flex-direction: column;
  width: 100%;
}

.info {
  background-color: rgb(223, 235, 255);
  border-radius: 18px;
  padding-left: 20px;
  padding-top: 2px;
  padding-bottom: 20px;
  font-size: 14px;
  margin-top: 10px;
}

.discount {
  font-size: 16px;
  color: blue;
  margin-top: 10px;
}

.add-gift-button-container {
  margin-bottom: 20px;
  display: flex;
  width: 100%;
}

.add-gift-button {
  margin-top: 10px;
}
</style>
