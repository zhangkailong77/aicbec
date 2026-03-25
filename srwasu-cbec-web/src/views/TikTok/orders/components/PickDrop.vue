<template>
  <el-dialog
    v-model="dialogVisible"
    title="Collection method settings"
    custom-class="collection-box"
    width="900"
  >
    <template #header>
      <div class="header-title">
        <h4 class="title">Collection method settings</h4>
        <p class="sub-title">The collection method you select will be saved as default</p>
      </div>
    </template>
    <div class="dialog-box">
      <el-radio-group v-model="val">
        <el-radio v-for="item in list" :key="item.value" :label="item.value">
          <div class="radio-item">
            <p class="title">{{ item.title }}</p>
            <p class="desc">{{ item.desc }}</p>
          </div>
        </el-radio>
      </el-radio-group>
    </div>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="dialogVisible = false">Cancel</el-button>
        <el-button color="#009995" :disabled="!val" @click="handlerSave">Save</el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
const emit = defineEmits(['update:visiable','save'])
const props = defineProps({
  visiable: {
    type: Boolean,
    default: false
  }
})
const val = ref()
const list = [
  {
    title: 'Pick-up',
    desc: 'Schedule pickups at your warehouse locations',
    value: '0'
  },
  {
    title: 'Drop-off',
    desc: 'Take packages to your nearest drop-off location',
    value: '1'
  }
]
const dialogVisible = computed({
  set: (val) => {
    emit('update:visiable', val)
  },
  get: () => props.visiable
})

const handlerSave = () => {
  emit('save')
}
</script>

<style lang="scss" scoped>
$color-text-1: #000000eb;
$color-text-2: #000000a6;
$color-text-3: #0000008c;
$bg-color-1: #009995;
$border-color-1: #00000024;

* {
  box-sizing: border-box;
}

p {
  margin: 0;
}

.header-title {
  .title {
    margin-bottom: 8px;
    color: $color-text-1;
  }

  .sub-title {
    font-size: 12px;
    color: $color-text-3;
  }
}

.dialog-box {
  :deep(.el-radio__input.is-checked .el-radio__inner) {
    background: $bg-color-1;
    border-color: $bg-color-1;
  }

  :deep(.el-radio) {
    padding: 45px;
    border: 1px solid $border-color-1;
    border-radius: 8px;

    .title {
      color: $color-text-1;
    }

    .desc {
      font-size: 12px;
      color: $color-text-3;
    }
  }

  :deep(.el-radio.is-checked) {
    border: 1px solid $bg-color-1;
  }
}
</style>
