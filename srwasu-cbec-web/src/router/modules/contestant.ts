/*
 * @Author: lijiangdong
 * @Date: 2024-02-19 14:49:28
 * @LastEditTime: 2024-02-23 17:56:48
 * @LastEditors: zuoben 1214237256@qq.com
 * @FilePath: \srwasu-cbec-web\src\router\modules\contestant.ts
 * @Description: 参赛者身份路由
 */

import { LayoutNew } from '@/utils/routerHelper'

const contestantRoutes = [
  {
    path: '/contestant',
    component: LayoutNew,
    redirect: '/contestant/index',
    name: 'contestant',
    meta: { hidden: true,},
    children: [
      {
        path: 'index',
        component: () => import('@/views/contestant/index/index.vue'),
        name: 'contestantIndex',
        meta: {
          icon: 'ep:home-filled',
          noCache: false,
          affix: true
        }
      },
      {
        path: 'competition',
        component: () => import('@/views/contestant/competition/index.vue'),
        name: 'contestantCompetition',
        meta: {
          icon: 'ep:home-filled',
          noCache: false,
          affix: true
        }
      },
      {
        path: 'practice',
        component: () => import('@/views/contestant/practice/index.vue'),
        name: 'contestantPractice',
        meta: {
          icon: 'ep:home-filled',
          noCache: false,
          affix: true
        }
      },
      {
        path: 'queryResults',
        component: () => import('@/views/contestant/queryResults/index.vue'),
        name: 'contestantQueryResults',
        meta: {
          icon: 'ep:home-filled',
          noCache: false,
          affix: true
        }
      },
      {
        path: 'notices',
        component: () => import('@/views/contestant/notices/index.vue'),
        name: 'contestantNotices',
        meta: {
          icon: 'ep:home-filled',
          noCache: false,
          affix: true
        }
      }
    ]
  }
]

export default contestantRoutes