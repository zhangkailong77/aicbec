import imgA from '@/assets/imgs/tiktok/tiktok-1.png'

const preferenceImg = `data:image/png;base64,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`

const shopOwner = imgA

const businessTypeList = [
  {
    title: 'Individual',
    desc: `When onboarding as a sole trader, please select 'Individual' business type. Please note that we only accept applications from sole traders in Malaysia with an identity card or passport.`,
    value: 0
  },
  {
    title: 'Corporate',
    desc: `When onboarding as a company, please select 'Corporate' business type. Please note that company will need to provide a business license.`,
    value: 1
  }
]

const optionsList = [
  {
    value: 'guide',
    label: 'Guide',
    children: [
      {
        value: 'disciplines',
        label: 'Disciplines',
        children: [
          {
            value: 'consistency',
            label: 'Consistency',
          },
          {
            value: 'feedback',
            label: 'Feedback',
          },
          {
            value: 'efficiency',
            label: 'Efficiency',
          },
          {
            value: 'controllability',
            label: 'Controllability',
          },
        ],
      },
      {
        value: 'navigation',
        label: 'Navigation',
        children: [
          {
            value: 'side nav',
            label: 'Side Navigation',
          },
          {
            value: 'top nav',
            label: 'Top Navigation',
          },
        ],
      },
    ],
  },
  {
    value: 'component',
    label: 'Component',
    children: [
      {
        value: 'basic',
        label: 'Basic',
        children: [
          {
            value: 'layout',
            label: 'Layout',
          },
          {
            value: 'color',
            label: 'Color',
          },
          {
            value: 'typography',
            label: 'Typography',
          },
          {
            value: 'icon',
            label: 'Icon',
          },
          {
            value: 'button',
            label: 'Button',
          },
        ],
      },
      {
        value: 'form',
        label: 'Form',
        children: [
          {
            value: 'radio',
            label: 'Radio',
          },
          {
            value: 'checkbox',
            label: 'Checkbox',
          },
          {
            value: 'input',
            label: 'Input',
          },
          {
            value: 'input-number',
            label: 'InputNumber',
          },
          {
            value: 'select',
            label: 'Select',
          },
          {
            value: 'cascader',
            label: 'Cascader',
          },
          {
            value: 'switch',
            label: 'Switch',
          },
          {
            value: 'slider',
            label: 'Slider',
          },
          {
            value: 'time-picker',
            label: 'TimePicker',
          },
          {
            value: 'date-picker',
            label: 'DatePicker',
          },
          {
            value: 'datetime-picker',
            label: 'DateTimePicker',
          },
          {
            value: 'upload',
            label: 'Upload',
          },
          {
            value: 'rate',
            label: 'Rate',
          },
          {
            value: 'form',
            label: 'Form',
          },
        ],
      },
      {
        value: 'data',
        label: 'Data',
        children: [
          {
            value: 'table',
            label: 'Table',
          },
          {
            value: 'tag',
            label: 'Tag',
          },
          {
            value: 'progress',
            label: 'Progress',
          },
          {
            value: 'tree',
            label: 'Tree',
          },
          {
            value: 'pagination',
            label: 'Pagination',
          },
          {
            value: 'badge',
            label: 'Badge',
          },
        ],
      },
      {
        value: 'notice',
        label: 'Notice',
        children: [
          {
            value: 'alert',
            label: 'Alert',
          },
          {
            value: 'loading',
            label: 'Loading',
          },
          {
            value: 'message',
            label: 'Message',
          },
          {
            value: 'message-box',
            label: 'MessageBox',
          },
          {
            value: 'notification',
            label: 'Notification',
          },
        ],
      },
      {
        value: 'navigation',
        label: 'Navigation',
        children: [
          {
            value: 'menu',
            label: 'Menu',
          },
          {
            value: 'tabs',
            label: 'Tabs',
          },
          {
            value: 'breadcrumb',
            label: 'Breadcrumb',
          },
          {
            value: 'dropdown',
            label: 'Dropdown',
          },
          {
            value: 'steps',
            label: 'Steps',
          },
        ],
      },
      {
        value: 'others',
        label: 'Others',
        children: [
          {
            value: 'dialog',
            label: 'Dialog',
          },
          {
            value: 'tooltip',
            label: 'Tooltip',
          },
          {
            value: 'popover',
            label: 'Popover',
          },
          {
            value: 'card',
            label: 'Card',
          },
          {
            value: 'carousel',
            label: 'Carousel',
          },
          {
            value: 'collapse',
            label: 'Collapse',
          },
        ],
      },
    ],
  },
  {
    value: 'resource',
    label: 'Resource',
    children: [
      {
        value: 'axure',
        label: 'Axure Components',
      },
      {
        value: 'sketch',
        label: 'Sketch Templates',
      },
      {
        value: 'docs',
        label: 'Design Documentation',
      },
    ],
  },
]

const emailList = [
  {
    label: 'Use below',
    value: '0'
  },
  {
    label: 'Use another',
    value: '1'
  }
]

const formJson = {
  businessType: '0',
  account:[],
  shopName: '',
  category: '',
  Identification: '0',
  IdentityNum: '',
  businessName: '',
  address: '',
  birth: '',
  phone: '',
  code: '',
  anotherEmail: '',
  emailCode: '',
  protocol: false,
  businessServices: false,
  fileList: [[], []],
  fileData:[]
}
const formDataJson = {
  account:'', //选择您销售的产品类别
  shopName: '', // 店铺名称
  number: '', //公司注册号
  companyName: '', // 公司名称
  sellerType: 0, // 经营类型 0, 1
  licenseUrl: '', // 营业执照url
  cardUrl: '', // 身份证照片url
  cardNumber:'', // 身份证号码
  businessOwnerName: '', // 姓名
  birth: '', // 出生日期
  address: '', // 居住地
  additionalPhone:'', // 紧急联系人
  additionalEmail:'',
  shopEmail:'', // 店铺邮箱
  shopPhone:'' ,// 店铺手机号
  emailCode1:'', // 邮箱验证码·1
  emailCode2:'',// 邮箱验证码·2
  phoneCode1:'', // 手机验证码·1
  phoneCode2:'',// 手机验证码·1
  businessServices:0
}





export {
  preferenceImg,
  businessTypeList,
  optionsList,
  shopOwner,
  emailList,
  formJson,
  formDataJson
}