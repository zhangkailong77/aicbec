/*
 * @Author: lijiangdong
 * @Date: 2024-02-21 15:24:00
 * @LastEditTime: 2024-02-21 16:19:49
 * @LastEditors: lijiangdong
 * @FilePath: \srwasu-cbec-web\src\layout\components\useRenderLayoutNew\roleMenu.ts
 * @Description: 参赛选手侧边栏
 */


import {
  GoldMedal,
  VideoCamera,
  FolderOpened,
  Grid,
  EditPen,
  Search,
  UserFilled,
  BellFilled,
  Picture,
} from '@element-plus/icons-vue'
import { markRaw } from 'vue'

export const contestantMenuList = markRaw([
  {
    title: '首页',
    url: '/contestant/index',
    icon: Grid
  },
  {
    title: '正式竞赛',
    url: '/contestant/competition',
    icon: GoldMedal
  },
  {
    title: '竞赛练习',
    url: '/contestant/practice',
    icon: EditPen
  },
  {
    title: '成绩查询',
    url: '/contestant/queryResults',
    icon: Search
  }
])

export const judgesMenuList = markRaw([
  {
    title: '首页',
    url: '/judges/index',
    icon: Grid
  },
  {
    title: '作品列表',
    url: '/judges/competition',
    icon: FolderOpened
  },
  {
    title: '视频列表',
    url: '/judges/practice',
    icon: VideoCamera
  },
])

export const manageMenuList = markRaw([
  {
    title: '首页',
    url: '/manage/index',
    icon: Grid
  },
  {
    title: '赛程管理',
    url: '/manage/course',
    icon: FolderOpened
  },
  {
    title: '评委管理',
    url: '/manage/judges',
    icon: UserFilled
  },
  {
    title: '参赛团队管理',
    url: '/manage/team',
    icon: UserFilled
  },
  {
    title: '通知公告',
    url: '/manage/notice',
    icon: BellFilled
  },
  {
    title: 'banner管理',
    url: '/manage/carousel',
    icon: Picture
  }
])