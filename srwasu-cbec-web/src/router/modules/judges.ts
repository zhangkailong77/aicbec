/*
 * @Author: lijiangdong
 * @Date: 2024-02-21 16:21:54
 * @LastEditTime: 2024-02-26 09:39:30
 * @LastEditors: zuoben 1214237256@qq.com
 * @FilePath: \srwasu-cbec-web\src\router\modules\judges.ts
 * @Description: 评委端路由
 */
import { LayoutNew } from '@/utils/routerHelper'

const judgesRoutes = [
  {
    path: '/judges',
    component: LayoutNew,
    redirect: '/judges/index',
    name: 'judges',
    meta: {
      hidden: true
    },
    children: [
      {
        path: 'index',
        component: () => import('@/views/judges/index/index.vue'),
        name: 'judgesIndex',
        meta: {
          icon: 'ep:home-filled',
          noCache: false,
          affix: true
        }
      },
      {
        path: 'competition',
        component: () => import('@/views/judges/works/index.vue'),
        name: 'judgesWorks',
        meta: {
          icon: 'ep:home-filled',
          noCache: false,
          affix: true
        }
      },
      {
        path: 'practice',
        component: () => import('@/views/judges/video/index.vue'),
        name: 'judgesVideo',
        meta: {
          icon: 'ep:home-filled',
          noCache: false,
          affix: true
        }
      },
      {
        path: 'competitionDetails',
        component: () => import('@/views/judges/works/score.vue'),
        name: 'judgesWorksScore',
        meta: {
          icon: 'ep:home-filled',
          noCache: false,
          affix: true
        }
      },
      {
        path: 'practiceDetails',
        component: () => import('@/views/judges/video/score.vue'),
        name: 'judgesVideoScore',
        meta: {
          icon: 'ep:home-filled',
          noCache: false,
          affix: true
        }
      }
    ]
  }
]

export default judgesRoutes