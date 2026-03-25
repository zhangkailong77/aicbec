import svg1 from '@/assets/svgs/tiktok/review-tools1.svg'
import svg2 from '@/assets/svgs/tiktok/review-tools2.svg'
import svg3 from '@/assets/svgs/tiktok/review-tools3.svg'
import svg4 from '@/assets/svgs/tiktok/review-tools4.svg'
import svg5 from '@/assets/svgs/tiktok/review-tools5.svg'
import svg6 from '@/assets/svgs/tiktok/review-tools6.svg'
import svg7 from '@/assets/svgs/tiktok/review-tools7.svg'


const toolslist = [
  {
    id:1,
    title:'快捷回复',
    desc:'快速回复您的评论',
    new:false,
    icon:svg1
  }, {
    id:2,
    title:'评价诊断',
    desc:'更好地了解您的评价表现',
    new:false,
    icon:svg2
  },{
    id:3,
    title:'评价激励计划',
    desc:'为您的产品增加评论',
    new:true,
    icon:svg3
  },{
    id:4,
    title:'催评提醒',
    desc:'提醒您的买家撰写评价',
    new:false,
    icon:svg4
  },{
    id:5,
    title:'导入评论',
    desc:'管理导入到您的店铺的评论',
    new:false,
    icon:svg5
  },{
    id:6,
    title:'用户提问',
    desc:'检查并回答客户的问题',
    new:false,
    icon:svg6
  },{
    id:7,
    title:'金币兑换评价',
    desc:'获取优质金币评价,提升销量',
    new:true,
    icon:svg7
  },
]
const statusList = [
  {
    label:'已回复',
    value:'0'
  },
  {
    label:'没有回复',
    value:'1'
  }
]
const contentList = [
  {
    label:'带文字',
    value:'0'
  },
  {
    label:'带有图像或视频',
    value:'1'
  }
]
const rateList = [
  {
    label:'1星',
    value:1
  },
  {
    label:'2星',
    value:2
  },
  {
    label:'3星',
    value:3
  },
  {
    label:'4星',
    value:4
  },
  {
    label:'5星',
    value:5
  }
]
const tablist = [
  {
    label:'所有评价',
    value:'0'
  },
  {
    label:'待评价',
    value:'1'
  },
]


const options = [
  {
    label:'全部',
    value:'0'
  },{
    label:'1 星',
    value:'1'
  },{
    label:'2 星',
    value:'2'
  },{
    label:'3 星',
    value:'3'
  },{
    label:'4 星',
    value:'4'
  },{
    label:'5 星',
    value:'5'
  }
]










export {
  toolslist,
  tablist,
  statusList,
  rateList,
  contentList,
  options
}