/*
 * @Author: zuoben 1214237256@qq.com
 * @Date: 2024-01-18 09:30:08
 * @LastEditors: zuoben 1214237256@qq.com
 * @LastEditTime: 2024-02-23 15:47:35
 * @FilePath: \srwasu-cbec-web\src\layout\components\Breadcrumb\src\helper.ts
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
import { pathResolve } from '@/utils/routerHelper'
import type { RouteMeta } from 'vue-router'

export const filterBreadcrumb = (
  routes: AppRouteRecordRaw[],
  parentPath = ''
): AppRouteRecordRaw[] => {
  const res: AppRouteRecordRaw[] = []

  for (const route of routes) {
    const meta = route?.meta as RouteMeta
    if(meta) {
      if (meta.hidden && !meta.canTo) {
        continue
      }
  
      const data: AppRouteRecordRaw =
        !meta.alwaysShow && route.children?.length === 1
          ? { ...route.children[0], path: pathResolve(route.path, route.children[0].path) }
          : { ...route }
  
      data.path = pathResolve(parentPath, data.path)
  
      if (data.children) {
        data.children = filterBreadcrumb(data.children, data.path)
      }
      if (data) {
        res.push(data)
      }
      
    }
  }
  return res
}
