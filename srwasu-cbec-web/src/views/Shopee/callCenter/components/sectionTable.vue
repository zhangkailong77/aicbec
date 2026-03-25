<template>
  <section class="coupon-list shadow">
    <header class="title">
      <div class="title-left">
        <span>{{ title }}</span>
        
        <span class='p'><slot name="more"></slot></span>
      </div>
      <div class="more">
        <slot name='create'></slot>
        
      </div>
    </header>
    <nav class="tabs" v-if="tablist.length > 0">
      <el-tabs v-model="activeName" class="demo-tabs">
        <el-tab-pane :label="item.label" :name="item.name" v-for="(item, index) in tablist" :key="index" />
      </el-tabs>
    </nav>
    <section class="search">
      <slot name="search"></slot>
    </section>
    <main class="coupon-table">
      <slot></slot>
    </main>
    <footer class="pagination-footer">
      <slot name="footer"></slot>
    </footer>

  </section>
</template>

<script setup lang='ts'>
const emit = defineEmits(['update:tab'])
const props = defineProps({
  title: {
    type: String,
    default: ''
  },
  add:{
    type: Boolean,
    default: false

  },
  tablist: {
    type: Array,
    default: () => []
  },
  active: {
    type: String,
    default: '0'
  }
})
const activeName = computed({
  set: (val) => {
    emit('update:tab', val)
  },
  get: () => props.active
})
</script>


<style lang='scss' scoped>
// 优惠券列表
.coupon-list {
  width: 100%;
  padding: 24px;
  margin-bottom: 16px;
  background-color: #fff;

  .title {
    display: flex;
    margin-bottom: 16px;
    font-size: 18px;
    line-height: 20px;
    color: #333;
    justify-content: space-between;

    .title-left {
      display: flex;
      flex-direction: column;
      justify-content: flex-start ;

      .p {
        margin: 16px 0 24px;
        font-size: 14px;
        line-height: 16px;
        color: #999;
      }
    }


  }

  .tabs {
    :deep(.el-tabs__item.is-active) {
      color: #ee4d2d;
    }

    :deep(.el-tabs__active-bar) {
      background-color: #ee4d2d;
    }

    :deep(.el-tabs__item:hover) {
      color: #ee4d2d;

    }
   
  }

  .search {
    margin: 8px 0 20px;
    font-size: 14px;

    .search-txt {
      color: #333;
    }

    :deep(.el-input-group__prepend) {
      background-color: #fff;

    }

    :deep(.el-button) {
      margin-left: 8px;
      color: #ee4d2d;
      background-color: #fff;
      border-color: #ee4d2d;

    }

    :deep(.el-button.el-button--default.reset){
      color: #333;
      background-color: #fff;
      border-color: #e5e5e5;


      
    }
  }

  .coupon-table {
    width: 100%;

    :deep(.el-table th.el-table__cell) {
      font-size: 14px;
      font-weight: 400;
      background-color: #f5f5f5;
    }

    .table-title {
      display: flex;

      .img {
        width: 56px;
        height: 56px;
        margin-right: 8px;

        img {
          width: 100%;
          height: 100%;
        }
      }

      .title {
        font-size: 12px;

        .active {
          height: 18px;
          padding: 0 4px;
          border-style: none;
          border-radius: 2px;
          box-sizing: border-box;
        }

        .default {
          color: #666;
          background-color: #eee;
        }

        .success {
          color: #5c7;
          background-color: #eaf9ef;
        }

        .text {
          max-width: 100%;
          font-size: 14px;
          font-weight: 500;
          line-height: 16px;
          color: #333;
        }

        .btn {
          color: #ee4d2d;
          border: 1px solid #f6a696;
          border-radius: 2px;
        }
      }
    }
  }

  .pagination-footer {
    display: flex;
    justify-content: flex-end;
    align-items: center;
    padding: 24px 0;
  }
}
</style>