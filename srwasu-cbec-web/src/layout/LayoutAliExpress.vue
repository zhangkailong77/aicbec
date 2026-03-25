<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-08 17:08:48
 * @LastEditTime: 2024-01-10 09:37:24
 * @LastEditors: Please set LastEditors
 * @Reference: 
-->
<script lang="tsx">
import { computed, defineComponent, unref } from 'vue'
import { useAppStore } from '@/store/modules/app'
import { Backtop } from '@/components/Backtop'
// import { Setting } from '@/layout/components/Setting'
// import { useRenderLayout } from './components/useRenderLayoutAliExpress/useRenderLayoutAliExpress'
import AliExpressLayout from './components/useRenderLayoutAliExpress/useRenderLayoutAliExpress.vue'
import { useDesign } from '@/hooks/web/useDesign'

const { getPrefixCls } = useDesign()

const prefixCls = getPrefixCls('layout')

const appStore = useAppStore()

// 是否是移动端
const mobile = computed(() => appStore.getMobile)

// 菜单折叠
const collapse = computed(() => appStore.getCollapse)

const layout = computed(() => appStore.getLayout)

const handleClickOutside = () => {
  appStore.setCollapse(true)
}

const renderLayout = () => {
  // const { renderTopLeft } = useRenderLayout()
  // return renderTopLeft()
  return <AliExpressLayout />
}

export default defineComponent({
  name: 'LayoutAliExpress',
  setup() {
    return () => (
      <section class={[prefixCls, `${prefixCls}__${layout.value}`, 'w-[100%] h-[100%] relative']}>
        {mobile.value && !collapse.value ? (
          <div
            class="absolute left-0 top-0 z-99 h-full w-full bg-[var(--el-color-black)] opacity-30"
            onClick={handleClickOutside}
          ></div>
        ) : undefined}

        {renderLayout()}

        <Backtop></Backtop>
      </section>
    )
  }
})
</script>

<style lang="scss" scoped>
$prefix-cls: #{$namespace}-layout;

.#{$prefix-cls} {
  background-color: var(--app-content-bg-color);
  :deep(.#{$elNamespace}-scrollbar__view) {
    height: 100% !important;
  }
}
</style>
