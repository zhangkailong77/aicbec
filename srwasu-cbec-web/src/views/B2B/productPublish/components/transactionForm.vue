<!--
 * @Author: lijiangdong
 * @Date: 2024-01-27 10:33:24
 * @LastEditTime: 2024-03-13 16:37:41
 * @LastEditors: lijiangdong
 * @FilePath: \srwasu-cbec-web\src\views\B2B\productPublish\components\transactionForm.vue
 * @Description: 拆分页面表单,交易信息
-->

<template>
  <el-form ref="localFormDataRef" :model="localFormData" :rules="rules" label-width="130px" class="basic-form" status-icon>
    <div class="basic-form-title">
      <span class="item-title">交易信息</span>
      <span class="item-title-small">完善交易信息，方便买家做出采购决定。</span>
    </div>
    <div class="basic-form-body">
      <el-form-item label="价格设置" prop="priceSet">
        <el-radio-group v-model="localFormData.priceSet">
          <el-radio :label="0" size="large">根据数量设置价格</el-radio>
          <el-radio :label="1" size="large" v-if="localFormData.productSpecificationsColor?.length > 0">根据规格设置价格</el-radio>
        </el-radio-group>
      </el-form-item>
      <el-form-item label="计量单位" prop="priceUnit">
        <el-select v-model="localFormData.priceUnit" filterable placeholder="可选择或输入" style="width: 240px" text-color="#ff6e01" @change="changeMeasurement">
          <el-option v-for="item in measurementList" :key="item.id" :label="item.name" :value="item.id" text-color="#ff6e01" />
        </el-select>
      </el-form-item>
      <el-form-item label="销售方式">
        <el-radio-group v-model="localFormData.priceType">
          <el-radio :label="1" size="large">按件卖</el-radio>
          <el-radio :label="2" size="large">按批买</el-radio>
        </el-radio-group>
      </el-form-item>
      <el-form-item label="1批等于" v-if="localFormData.priceType === 2" prop="oneBatchPrice">
        <div class="flex">
          <el-input type="number" v-model="localFormData.oneBatchPrice" style="width: 230px" />
        </div>
      </el-form-item>
      <el-form-item label="阶梯价">
        <div class="teables-border">
          <div class="teables">
            <div class="teables-title">
              <div class="input-width">
                <span>最小起订量(<a>{{ localFormData.measurementName }}</a>)</span>
              </div>
              <div class="input-width">
                <span>产品价格({{ localFormData.measurementName }})</span>
              </div>
              <span class="del-width"></span>
            </div>
            <div class="teables-body" v-for="(item, index) in localFormData.fobPrice" :key="index">
              <div class="teables-body-item">
                <div class="input-width">
                  <span class="form-icon p-r-10px">≥</span>
                  <el-input type="number" v-model="item.num" placeholder="请输入数量" style="width: 130px" />
                </div>
                <div class="input-width">
                  <span class="form-icon p-r-10px">US $</span>
                  <el-input type="number" v-model="item.price" placeholder="请输入价格" style="width: 130px" />
                </div>
                <div class="del-width">
                  <img v-show="localFormData.fobPrice.length > 1" @click="removePrice(index)" class="form-icon" width="15" height="15" src="data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAMgAAADICAYAAACtWK6eAAAOf0lEQVR4Xu2dWaxlRRWGPxQn0DhgN6DMgjIICkQEQQEFEXBoIioOROFBBQdM5MkXNT74ognGAQcMaITEINF2QFCknQdIVBRoJu0GUZAGISoYNUSz6H1yOrfvOXvXqqqz1973r6RzO921VlX9f/13rT2t2gY1ISAEZiKwjbARAkJgNgISiHaHEJiDgASi7SEEJBDtASHgQ0ARxIebrFYIAhLICiFay/QhIIH4cJPVCkFAAlkhRGuZPgQkEB9uslohCEggK4RoLdOHgATiw01WKwQBCWSFEK1l+hCQQHy4LbV6PvAa4Jgy7rK9/BBYC/w229MKdyCB5G2AtwIfAvbIc1PNemMzvy9VG2HkjiUQH8EWMS4E7OcQmkWSMxRR0qmSQNIxW9OI4ynppr1aPNCI5Bu9zmJgg0sgaYRZxPhNmkmo3iaSYxVJunMigXTHyiLGBmBokWPpCk0kewL2U60FAQmk+xa5CLCL8jE0u2h/2xgWUnsNEkg3hO0ulUWPMTWLInaXS20OAhJIt+1xHnBOt66D6fUJ4H2DmW1PE5VAugFv0SPqs45uK9i6l0UPiyJqiiDZe+B/2R5iOtAvyBZeBFD7xh3j9cdk1boOkUDaFdDSw96vWpftJaYDeyZi722pzUBAEaR9a0gg7RiNtocE0k6tBNKO0Wh7SCDt1OYK5PaKzxvs+mj39iXM7KEUS9cgGdtns2muQD7cvHKePZFlHNir9h/McCyBSCAZ20cCyQZv6A6UYrUzqAjSjtFoe0gg7dRKIO0YjbaHBNJOrQTSjtFoe0gg7dRKIO0YjbaHBNJOrQTSjtFoe0gg7dRKIO0YjbaHBNJOrQTSjtFoe0gg7dRKIO0YjbaHBNJOrQTSjtFoe0gg7dRKIO0YjbaHBNJOrQTSjtFoe5QSyH7A0cC+gP39cZUReyzwVGB7YDvgYeAh4J/AfYXHtjpYz8vwGflt3usq1MfaAXhiw8ujG14eBO4H/pOBYxfTfwPrmz/2IdjNXYzm9ckViG3OTwJn5k5E9kKgAgKfAd6V4zdHIPZb4kfAITkTkK0QqIzAj5vsxjVMjkAuBU51jSojIbBYBD4NvNszpFcgdliMqoR7EJdNXwhYppNceNwrkJ8AR/W1Uo0rBBwIXAK8OdXOIxC79vhH6kDqLwR6RsCq2dudz6TmEcg+wC1Jo6izEIiBwM7A3SlT8QhkN8Du7asJgaEhsCtwZ8qkPQIx/2OtVZuCnfoOCwF7kGwPlpOaVyCXAycmjaTOQqBfBOyu6ympU/AK5OXAlamDqb8Q6BGBw4BrU8f3CsTG+YrntlnqBNVfCBRA4HzgbI+fHIHYe1j2GP9Qz8CyEQILQqC3V01sfSYSe4yvAyEXxLaGSULgU8B7kiyWdM6JIFu6svPD7Y3eg3ImM8f2xcCjnL43ATc6bWU2HwH7tGF1Bkj2smuNdg1wQYnndaUEUmORW/r8F/B45yBfBU5z2spsPgI516H2Dc+20QGWQKIzFHt+EkgQfhRBghCxZBoSSBBeJJAgREggMYmQQGLyoggShBcJJAgRiiAxiZBAYvKiCBKEFwkkCBGKIDGJkEBi8qIIEoQXCSQIEYogMYmQQGLyoggShBcJJAgRiiAxiZBAYvKiCBKEFwkkCBGKIDGJkEBi8qIIEoQXCSQIEYogMYmQQGLyoggShBcJJAgRiiAxiRiCQF4CHNh8JXcDYH/uWiCcVorpAMCwsk+Mf1fh9Kily1EEWSDB84aKKpC9gXOa8kfLFUa2Y8DOAm6qhKNVlHkv8NoZVQMva/7/L5XGl0AqAZvqNqJAjgXWAk9qWYydm2jnqVyduuiW/qcDX+7g06LYcZUKV0ggHQhYRJdoAtkduL45rLLL+u24CKv4srFL5w59jmhqknUtemDjHlwh5ZJAOpC1iC7RBPJT4MjEhVuJGztSOrfZCcK3AlapPKV9AXh7ikGHvhJIB5AW0SWSQF4GXOVctAkktxbUOwErpelpuwB/9hjOsJFACoKZ4yqSQKxan/do4Y8D5+YAAVwBnOD0YeL6nNN2OTMJpCCYOa4iCSTn6IfvA3Y7NqdZemV3zzzNfdqrIogH7sXZRBJIzgGm64H9M2GzI8R2dPqwu25rnLaKIAWBK+0qkkA8F+gTPG4D7IzHnHYPsMrpwKLfyU5bCaQgcKVdSSBTRCWQ0rtrjj/V5k0HWxFkipku0tP3TxWLSBEk5xrkDxkX2BNg/5px5MB3gZMKMiSBFAQzx5UEMkVPAsnZSYm2SrESAQMUQZRipe+ayhaRIoideWcnXnnaH4FneQy3sMm5zWsPGUse360UK5PMUuYSyBRJCaTUrurgRylWB5CWdFEEUYqVvmsqW0SKIPayoX096GkbgL08hlvY2PcdOzl9XAm8wmm7nJlSrIJg5riSQKboSSA5OynRVilWImDN6+qKIJtxUwRJ3z9VLCJFEPvO/GjnKu3Lvj2dthMz+758Z6eP72W8Kq8Uywn6IswkkCnKEsgidlwzhlKsdLAVQaaYKcVK3z9VLCJFkHUZ35bfDuyRiZB9MvsMp48SH2xtObQE4iSitJkEMkVUAim9u+b4U4qVDrYiiFKs9F1T2SJSBLECcFY0ztPuAKymVk67E3im04FVYzneaau7WAWBK+1KApkiKoGU3l1KsTitIKaKIEqxCm6nMq4iRZAfAC91LutPwG5O24mZ+bACcJ5mc7c6vaWa7mKVQjLTjwQyBVACydxMKea6i5WC1ua+iiBKsdJ3TWWLSBHE7gRZfV5Pswvs1KLTS8exO2FeH3b95J37cutViuXZBRVsJJApqBJIhQ02y6VSrHSwFUGUYqXvmsoWkSKIvc/kvRNkr4l470BNILb3ubx3wuwtAO8dOKVYlTd5jnsJZIqeBJKzkxJtlWIlAgYogijFSt81lS0iRRD7Ks/7PpN97OR9j2oCsX2V6H2fy75l8b5HphSr8ibPcS+BTNGTQHJ2UqKtUqxEwABFEKVY6bumskWkCGK1pbzHqFnJHu/XgBOIrbaW96vEUiftTuaiB4WVN35X9xLIFCkJpOuuKdBPKVY6iIogSrHSd01li0gRJOcYZis87a1pNYHYKsR7a2tZXWFvTS/dxaq8yXPcSyBT9CSQnJ2UaKsUKxEwQBFEKVb6rqlsESmC2Dl/3grpdnyatzL7BGI759BbId5Ox/LWFVaKVXmT57iXQKboSSA5OynRVilWImCAIohSrPRdU9kiUgS5POOcv3uAHTOxui3jnEM74917vqJSrEziappLIFN0JZCaO22Jb6VY6WArgijFSt81lS0iRZDvACc517sJWO20nZjdCuzt9PEz4CinrVKsgsCVdiWBTBGVQErvrjn+lGKlg60IohQrfddUtogUQb4NnOxc773AKqftxOwWYB+nj58DRzptlWIVBK60KwlkiqgEUnp3KcUqWt1dEUQp1gIl2m2oSBHkW8Aru017q173AU932k7Mbgae7fTxC+BFTlulWAWBK+1KApkiKoGU3l1KsYqmWIogSrEWKNFuQ0WKIN8EXtVt2lv1+huwg9N2YnYT8Bynj18CRzhtlWIVBK60KwlkiqgEUnp3KcUqmmIpgijFWqBEuw0VKYKsBV7dbdpb9bofeJrTdmK2HtjX6eNXwOFOW6VYBYEr7UoCmSIqgZTeXUqxiqZYXwfWODkq8RzkeuAA5/i6SE8ETi8rJgIGfBE4M93sEQt7huFNjyZDWm0r71eB9haA9w6cUiwn6Yswi5RivR/4mHPRlwGnOm0nZp8F3uH08VHgA05bCaQgcKVdRRKIvUlrLwx62umAFXzOaScC9lWjpx0GXOsxnGGj4tUFwcxxFUkgto5LgDcmLsieXzwXeDjRbrnuvwYOTvRj57t7z1acNZQEkkhCre7RBGJPw29IqFDyX+BQ4PeFANq/iQTbdfRnT/APBOyEq5JNAimJZoavaAKxpRwCWKX3Lm/n2l0ve35Sstl38fZ1Y1t7ADgBuKato+P/JRAHaDVMIgrE1mnHMZ8HnDJj0fZ6+VnAdTVAAQ4Czp/zCvvXALupcEel8SWQSsCmuo0qkMk67PsME8kTmn+wlMqOait5QTwPsxc0p149pun0EGB3zKxMac0mgdREN8F3dIEkLGVUXSWQIHRKIEGIWDINCSQILxJIECIkkJhESCAxeVEECcKLBBKECEWQmERIIDF5UQQJwosEEoQIRZCYREggMXlRBAnCiwQShAhFkJhESCAxeVEECcKLBBKECEWQmERIIDF5UQQJwosEEoQIRZCYREggMXlRBAnCiwQShAhFkJhESCAxeVEECcKLBBKECEWQmERIIDF5UQQJwsuDQNcKHkunvAm4Mcg6xjaN/YDVGYsKX9kz/AQb8HMiSAZ/Mq2IgNUH27ai/yKuhyIQK13z5CIrlpMoCFhhie2jTGbWPIYiEKvOsVd0MDW/JAQ2DIHToQjEDn6xurJq40Gg9FEMVZAZikByjhyoApycZiPw+Ywq9dmDd3UwFIG8Cbi466LUbxAIvA6wyo+h21AEYvVv7Xat2ngQsLMa7czG0G0oAjEQLy1w+ExoMlbQ5OwBo52VEr4NSSDHAOvCI6oJdkHghZWqzXcZO6nPkARiC7uiKeWftEh1DoWAZQKvDzWjOZMZmkBWNQfX2E+14SFwV3OI6d+HMvWhCcRwtSOQrwJ2GgrImucjCNgZJcdnnO/YC4xDFIgBtUtz0X54L6hp0FQErgbeANybath3/6EKZILb2cBHALtlqBYPgbuBc4f8DGvoArEtYac6nQG8Bdi1iS7xtsrKmZGlUhuBi4ALh77sMQhk6Bxo/oERkEACk6Op9Y+ABNI/B5pBYAQkkMDkaGr9IyCB9M+BZhAYAQkkMDmaWv8ISCD9c6AZBEZAAglMjqbWPwISSP8caAaBEZBAApOjqfWPgATSPweaQWAEJJDA5Ghq/SMggfTPgWYQGIH/A8GEvvYLDxplAAAAAElFTkSuQmCC" alt="" />
                </div>
              </div>
            </div>
            <div class="teables-footer">
              <el-button type="primary" text @click="addPrice" v-if="localFormData.fobPrice.length < 4">新增数量区间</el-button>（可设置不超过 4 个区间价格）
            </div>
          </div>
          <div class="teables-right">
            <div class="teables-title">
              <span>预览(计量单位:{{ localFormData.measurementName }})</span>
            </div>
            <div class="teables-body-item" v-for="(item, index) in localFormData.fobPrice" :key="index">
              <div class="flex-bet preview" v-if="item.price && item.num">
                <div v-if="index == localFormData.fobPrice.length - 1">≥ {{ item.num }} </div>
                <div v-else style="line-height: 1;">{{ item.num }} ~ {{ localFormData.fobPrice[index + 1]?.num - 1 }}</div>
                <div>US$<span style="color: rgb(255 0 0)">{{ item.price }}</span></div>
              </div>
            </div>
          </div>
        </div>
      </el-form-item>
      <div v-if="localFormData.productSpecificationsColor[0].value != ''">
        <el-table :data="localFormData.productSpecificationsColor" border style="width: 100%">
          <el-table-column prop="value" label="颜色" />
          <el-table-column prop="saleNum" label="可销售数量">
            <template #default="scope">
              <span v-if="scope.row.disabled">{{ scope.row.saleNum }}</span>
              <el-input v-else type="number" v-model="scope.row.saleNum" placeholder="请输入数量" style="width: 130px" />
            </template>
          </el-table-column>
          <el-table-column prop="price" label="价格" v-if="localFormData.priceSet === '2'">
            <template #default="scope">
              <span v-if="scope.row.disabled">{{ scope.row.price }}</span>
              <el-input v-else type="number" v-model="scope.row.price" placeholder="请输入价格" style="width: 130px" />
            </template>
          </el-table-column>
          <el-table-column prop="code" label="商品编码">
            <template #default="scope">
              <span v-if="scope.row.disabled">{{ scope.row.code }}</span>
              <el-input v-else v-model="scope.row.code" placeholder="请输入商品编码" style="width: 130px" />
            </template>
          </el-table-column>
          <el-table-column label="操作" width="100">
            <template #default="{ row }">
              <el-button type="text" size="small" @click="row.disabled = !row.disabled">{{ row.disabled ? '已禁用' : '已启用' }}</el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>
      <div class="m-t-10px"></div>
      <el-form-item label="国家/地区">
        <div>
          <div class="m-b-10px" v-if="localFormData.priceCountry.length > 0">
            <el-tag v-for="tag in localFormData.priceCountry" :key="tag" class="m-l-10px" closable @close="delCountry">
              {{ tag }}
            </el-tag>
          </div>
          <div class="flex">
            <el-input v-model="country" placeholder="请输入国家名称" style="width: 230px" />
            <el-button class="m-l-10px" @click="addCountry" round> +添加 </el-button>
          </div>
        </div>
      </el-form-item>

      <el-form-item label="国别化阶梯价" v-if="localFormData.priceCountry.length > 0">
        <div>
          <div class="flex">
            <span>价格方式</span>
            <el-select class="m-l-10px" v-model="localFormData.nationalPricing" style="width: 240px" text-color="#ff6e01">
              <el-option label="直接设置价格" :value="1" />
              <el-option label="基础价加减金额" :value="2" />
              <el-option label="基础价调整比例" :value="3" />
            </el-select>
          </div>
          <p style="margin-bottom: 0">建议对欧盟成员国设置相同的价格，以避免引起法务纠纷，相关定价法律法规包括但不限于 <a>Regulation (EU) 2018/302</a></p>
        </div>
      </el-form-item>

      <div v-if="localFormData.priceCountry.length > 0" class="p-l-130px m-b-20px" style="width: 100%; overflow: auto; box-sizing: border-box;">
        <el-table :data="localFormData.nationalFloatPrice" border style="max-width: 1200px">
          <el-table-column :label="`*最小起订量（${localFormData.measurementName}）`" width="200" fixed>
            <template #default="{ $index }">
              ≥ {{ localFormData.fobPrice[$index]?.num }}
            </template>
          </el-table-column>
          <el-table-column v-for="(item, index) in localFormData.priceCountry" :key="index" :label="item" align="center" min-width="160">
            <template #default="scope">
              <el-input v-model="scope.row.price" placeholder="请输入价格" style="width: 130px" />
            </template>
          </el-table-column>
        </el-table>
      </div>

      <el-form-item label="可售数量" v-if="false">
        <div class="flex">
          <el-input type="number" v-model="localFormData.saleNumber" placeholder="请输入数量" style="width: 230px" />
        </div>
      </el-form-item>
    </div>
  </el-form>
</template>

<script lang="ts" setup>
import { ref } from "vue";
import { page as dictPage } from '@/api/B2B/dict/index'

const rules = {
  priceSet: [
    { required: true, message: '请选择价格设置', trigger: 'change' }
  ],
  priceUnit: [
    { required: true, message: '请选择计量单位', trigger: 'change' }
  ],
  oneBatchPrice: [
    { required: true, message: '请输入按批买数量', trigger: 'blur' }
  ]
}

const country = ref('')
const addCountry = () => {
  console.log(country)
  if (country.value) {
    // 如果有重复的,提示用户请勿重复添加
    if (localFormData.value.priceCountry.includes(country.value)) {
      return
    }
    localFormData.value.priceCountry.push(country.value)
    country.value = ''
  }
}

const changeMeasurement = (val: string) => {
  localFormData.value.measurementName = measurementList.value.find(item => item.id === val)?.name ?? ''
}

const removePrice = (index: number) => {
  localFormData.value.fobPrice.splice(index, 1)
  localFormData.value.nationalFloatPrice.splice(index, 1)
}
const addPrice = () => {
  localFormData.value.fobPrice.push({
    num: null,
    price: null
  })

  localFormData.value.nationalFloatPrice.push({
    country: null,
    price: null
  })
}

const delCountry = (e: Event) => {
  const target = e.target as HTMLElement
  const text = target.innerText
  const index = localFormData.value.priceCountry.findIndex(item => item === text)
  localFormData.value.priceCountry.splice(index, 1)
}


// 对数据进行绑定
const emits = defineEmits(['update:modelValue'])
const props = defineProps({
  modelValue: {
    type: Object,
    default: () => ({})
  },
});
const localFormData = ref(props.modelValue)
watchEffect(() => {
  localFormData.value = props.modelValue;
});
watchEffect(() => {
  emits('update:modelValue', localFormData.value);
});

const pageLocation = ref({
  pageNo: 1,
  pageSize: 100,
  type: 9
})

const measurementList = ref<Array<{ id: string, name: string }>>([]);
const getdictData = async () => {
  const res = await dictPage(pageLocation.value)
  measurementList.value = res.list
  console.log(res)
  // 如果是编辑页面,需要将数据进行回显
  if (localFormData.value.priceUnit) {
    changeMeasurement(localFormData.value.priceUnit)
  }
}
onMounted(() => {
  getdictData()
})
</script>

<style lang="scss" scoped>
::v-deep(input[type="number"]) {
  appearance: textfield;
}

a {
  color: #5584ff;
  cursor: pointer;

  &:hover {
    color: #5584ff;
    text-decoration: underline;
  }
}

.flex {
  display: flex;
}

.p-tips {
  width: 100%;
  font-size: 12px;
  color: #999;
}

.page-title {
  width: 100%;
  padding: 0 20px;
  box-sizing: border-box;
}

.flex-bet {
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.flex-center {
  display: flex;
  align-items: center;
}

.basic-form {
  padding: 0;
  border-radius: 20px;

  .basic-form-title {
    width: 100%;
    padding: 30px 20px;
    border-bottom: 1px solid rgb(230 230 230);
    box-sizing: border-box;
  }

  .basic-form-body {
    width: 80%;
    padding: 30px 0;
    margin: 0 auto;
    box-sizing: border-box;
  }

  .form-icon {
    margin-left: 5px;
  }

  .input-body {
    display: flex;
    width: 100%;
    align-items: center;
    margin-top: 10px;
  }

  .add-btn {
    margin-top: 20px;

    p {
      font-size: 12px;
      font-weight: 400;
      color: #999;
    }
  }
}

.text {
  font-size: 12px;
  line-height: 24px;
  color: #999;
}

.img-list {
  margin-top: 10px;

  img {
    width: 130px;
    height: 130px;

    &+img {
      margin-left: 20px;
    }
  }
}

.bor {
  padding-top: 10px;
  font-size: 14px;
  color: #bbb;
  border-top: 1px dashed #999;
}

.custom-icon {
  padding: 0 8px;
}

.editor-body {
  width: 100%;
}

.editor-insert {
  width: 300px;
  height: 500px;
  padding: 0 20px;
  border: 1px solid #ccc;
  box-sizing: border-box;
}

.check-box {
  width: 100%;
  margin-top: 15px;
}

.check-box-text {
  display: inline-block;
  width: 120px;
}

.teables-border {
  display: flex;
  width: 100%;
  border: 1px solid #d8d8d8;
  border-radius: 6px;
}

.teables-right {
  width: 25%;
  padding-left: 10px;
  border-left: 1px solid #d8d8d8;
  box-sizing: border-box;

  .teables-title {
    display: flex;
    width: 100%;
    min-height: 45px;
    line-height: 45px;
    border-bottom: 1px solid #d8d8d8;
    align-items: center;

    span {
      padding-left: 10px;
      line-height: 20px;
    }
  }

  .teables-body-item {
    display: flex;
    height: 45px;
    padding: 0 10px;
    line-height: 45px;
    box-sizing: border-box;
  }

  .preview {
    width: 100%;
  }
}

.item-title {
  font-size: 18px;
}

.item-title-small {
  padding-left: 10px;
  font-size: 14px;
  color: #999;
}

.teables-border {
  display: flex;
  width: 100%;
  border: 1px solid #d8d8d8;
  border-radius: 6px;
}

.teables-right {
  width: 25%;
  padding-left: 10px;
  border-left: 1px solid #d8d8d8;
  box-sizing: border-box;

  .teables-title {
    display: flex;
    width: 100%;
    min-height: 45px;
    // line-height: 45px;
    align-items: center;
    border-bottom: 1px solid #d8d8d8;

    span {
      padding-left: 10px;
      line-height: 20px;
    }
  }

  .teables-body-item {
    display: flex;
    height: 45px;
    padding: 0 10px;
    line-height: 45px;
    box-sizing: border-box;
  }

  .preview {
    width: 100%;
  }
}

.teables {
  width: 75%;
  border-radius: 6px;

  .teables-title {
    display: flex;
    width: 100%;
    min-height: 45px;
    // line-height: 45px;
    border-bottom: 1px solid #d8d8d8;
    align-items: center;
    box-sizing: border-box;

    span {
      padding-left: 10px;
      line-height: 20px;
    }

    .input-width {
      width: 50%;
      line-height: 20px;
      display: flex;
      align-items: center;
    }

    .del-width {
      width: 10%;
    }
  }

  .teables-body {
    width: 100%;
    height: 45px;
    line-height: 45px;
    border-bottom: 1px solid #d8d8d8;
    box-sizing: border-box;

    .teables-body-item {
      display: flex;
      height: 45px;
      padding: 0 10px;
      line-height: 45px;
      box-sizing: border-box;

      .input-width {
        width: 50%;
        line-height: 20px;
        display: flex;
        align-items: center;
      }

      .del-width {
        width: 10%;
      }
    }
  }

  .img-uploader .avatar {
    display: block;
    width: 178px;
    height: 178px;
  }
}
</style>
