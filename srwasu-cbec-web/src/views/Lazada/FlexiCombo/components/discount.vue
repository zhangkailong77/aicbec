<template>
  <div class="container">
    <div class="card-container">
      <section class="card">
        <div>
          <div class="mb-2 flex items-center text-sm">
            <el-radio-group v-model="discountType" class="ml-4">
              <el-radio :label="true" size="large">减钱</el-radio>
              <el-radio :label="false" size="large">折扣</el-radio>
            </el-radio-group>
          </div>

          <div class="info">
            <p class="discount">Discount Overview:</p>
            <div v-for="(tier, index) in tiers" :key="index">
              <span>
                买{{ threshold === '满件' ? tier.minQuantity : tier.minAmount }}{{ threshold === '满件' ? '件' : '฿' }}
                得{{ discountType ? tier.discount : tier.discountPercentage }}{{ discountType ? '฿' : '%'}}折扣
              </span><br />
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
            <div class="input-group" v-if="threshold === '满件'">
              <label> <span class="required">*</span>当购买数量大于等于</label>
              <el-input v-model="tier.minQuantity" placeholder="">
                <template #prepend>件</template>
              </el-input>
            </div>
            <div class="input-group" v-else-if="threshold === '订单金额达到门槛'">
              <label> <span class="required">*</span>当订单金额大于等于</label>
              <el-input v-model="tier.minAmount" placeholder="">
                <template #prepend>฿</template>
              </el-input>
            </div>
            <div class="input-group" v-if="discountType">
              <label> <span class="required">*</span>优惠为</label>
              <el-input v-model="tier.discount" placeholder="">
                <template #prepend>฿</template>
              </el-input>
            </div>
            <div class="input-group" v-else>
              <label> <span class="required">*</span>优惠为</label>
              <el-input v-model="tier.discountPercentage" placeholder="">
                <template #prepend>%</template>
              </el-input>
            </div>
          </div>

          <el-button type="primary" @click="addTier">+ 添加门槛</el-button>
        </div>
      </section>
    </div>
  </div>
</template>

<script>
import { ref } from 'vue';

export default {
  name: 'DiscountForm',
  setup() {
    const discountType = ref(true); // true 表示减钱，false 表示折扣
    const threshold = ref('满件');
    const tiers = ref([{ minQuantity: 1, minAmount: 1, discount: 5, discountPercentage: 10 }]);

    const addTier = () => {
      const lastTier = tiers.value[tiers.value.length - 1];
      if (threshold.value === '满件') {
        tiers.value.push({ minQuantity: lastTier.minQuantity + 1, minAmount: 0, discount: lastTier.discount + 1, discountPercentage: lastTier.discountPercentage + 1 });
      } else {
        tiers.value.push({ minQuantity: 0, minAmount: lastTier.minAmount + 1, discount: lastTier.discount + 1, discountPercentage: lastTier.discountPercentage + 1 });
      }
    };

    const removeTier = (index) => {
      if (index !== 0) {
        tiers.value.splice(index, 1);
      }
    };

    return {
      discountType,
      threshold,
      tiers,
      addTier,
      removeTier
    };
  }
};
</script>

<style scoped>
.container {
  margin: 20px;
}
.card-container {
  background: #fff;
  padding: 20px;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}
.tier-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.close-button {
  font-size: 20px;
  color: #f56c6c;
}
</style>
