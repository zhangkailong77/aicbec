/*
 * @Author: zuoben 1214237256@qq.com
 * @Date: 2024-01-20 09:55:20
 * @LastEditors: lijiangdong
 * @LastEditTime: 2024-02-28 17:12:53
 * @FilePath: \srwasu-cbec-web\src\router\modules\manage.ts
 * @Description: 
 */
// import { LayoutTikTok, LayoutTikTokNoSide } from '@/utils/routerHelper'
import { LayoutNew } from '@/utils/routerHelper'
const { t } = useI18n()

export const manageRoutes = [
  {
    path: '/manage',
    component: LayoutNew,
    redirect: '/manage/index',
    name: 'manage',
    meta: {
      hidden: true
    },
    // meta: { title: 'manage', activeRoute: 'mineTikTok' },
    children:[{
      path: 'index',
      component: () => import('@/views/manage/index/index.vue'),
      name: 'manageIndex',
    },{
      path: 'course',
      component: () => import('@/views/manage/course/course.vue'),
      name: 'manageCourse'
    },{
      path: 'courseDetail',
      component: () => import('@/views/manage/courseDetail/courseDetail.vue'),
      name: 'manageCourseDetail',
    },{
      path: 'judges',
      component: () => import('@/views/manage/Judges/Judges.vue'),
      name: 'manageJudges',
    },{
      path: 'team',
      component: () => import('@/views/manage/team/team.vue'),
      name: 'manageTeam',
    },{
      path: 'notice',
      component: () => import('@/views/manage/notice/notice.vue'),
      name: 'manageNotice',
    },{
      path: 'carousel',
      component: () => import('@/views/manage/Carousel/Carousel.vue'),
      name: 'manageCarousel',
    }]
  }
]

export default manageRoutes
