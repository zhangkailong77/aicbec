/*
 * @Author: lijiangdong
 * @Date: 2024-02-04 15:23:34
 * @LastEditTime: 2024-02-29 15:17:56
 * @LastEditors: lijiangdong
 * @FilePath: \srwasu-cbec-web\src\views\B2B\productPublish\utils\setProductType.ts
 * @Description: 对产品数据格式等进行转换,利于页面展示和使用
 */

import { FormFace } from '@/api/B2B/baseinfo/index'


export interface ProductForm {
  productCategory: any;
  productType: number;
  productName: string;
  productKeyword: any;
  productGroup: string | number;
  productOrigin: string | number;
  productBrand: string;
  productSpecificationsType: number;
  productSpecificationsColor: any;
  productSpecificationsSize: string;
  productSpecificationsImg: any;
  productDescription: string;
  priceUnit: string | number;
  fobPrice: any;
  oneBatchPrice: number | string;
  lessQty: number;
  paymentType: number;
  saleNumber: string;
  nationalPricing: number;
  priceSaleColor: string;
  metalType: number;
  color: any;
  model: string;
  beadColor: string;
  otherColor: string;
  attribute: any;
  projectDiameter: string;
  length: string;
  width: string;
  height: string;
  grossWeight: string;
  productDelivery: any;
  freightTemplate: string | number;
  productPackage: string;
  packageImg: string;
  sampleServiceSettings: number;
  maxSearchNumber: number | string;
  sampleDescription: string;
  productTraceability: number;
  downstreamPlatforms: string;
  downstreamCode: string;
  supportFlag: number;
  supportContent: any;
  privateFlag: number;
  targetCountry: any;
  marketingStatus: number;
  productHeadName: string;
  productHeadId: string;
  productLayering: number;
  groundingFlag: number;
  monthlyExposure: string;
  freightId: number;
  maketId: number;
  groupId: number;
  updateUser: string;
  createUser: string;
  deleted: number;
  priceType: number;
  priceSet: number;
  nationalFloatPrice: any;
  measurementName: string;
  priceCountry: any;
  samplePrice: string | number;
}

const productForm = ref<ProductForm>({
  productName: '',
  productKeyword: [''],
  productGroup: '',
  model: '',
  productBrand: '',
  productOrigin: '',
  color: [{
    value: '',
    image: ''
  }],
  attribute: [{
    name: "",
    value: ""
  }],
  productSpecificationsImg: '',
  productDescription: '',
  priceUnit: '',
  fobPrice: [
    {
      num: null,
      price: null
    }
  ],
  priceCountry: [],
  saleNumber: '',
  productCategory: '',
  productType: 0,
  productSpecificationsType: 0,
  productSpecificationsColor: [
    {
      value: "",
      image: "",
      saleNum: '',
      price: '',
      code: '',
      disabled: false
    }
  ],
  productSpecificationsSize: '',
  oneBatchPrice: '',
  lessQty: 0,
  paymentType: 0,
  nationalPricing: 1,
  priceSaleColor: '',
  metalType: 0,
  beadColor: '',
  otherColor: '',
  projectDiameter: '',
  length: '',
  width: '',
  height: '',
  grossWeight: '',
  productDelivery: [
    {
      num: '',
      time: ''
    }
  ],
  freightTemplate: '',
  productPackage: '',
  packageImg: '',
  sampleServiceSettings: 0,
  maxSearchNumber: '',
  sampleDescription: '',
  productTraceability: 0,
  downstreamPlatforms: '',
  downstreamCode: '',
  supportFlag: 0,
  supportContent: [
    {
      name: '',
      value: ''
    }
  ],
  privateFlag: 0,
  targetCountry: [],
  marketingStatus: 0,
  productHeadName: '',
  productHeadId: '',
  productLayering: 0,
  groundingFlag: 0,
  monthlyExposure: '',
  freightId: 0,
  maketId: 0,
  groupId: 0,
  updateUser: '',
  createUser: '',
  deleted: 0,
  priceType: 1,
  priceSet: 1,
  nationalFloatPrice: [
    {
      price: ''
    }
  ],
  measurementName: '计量单位',
  samplePrice: ''
})

export function setProductType(product){
  productForm.value = {
    ...product
  }

  if (productForm.value.productKeyword) {
    productForm.value.productKeyword = JSON.parse(productForm.value.productKeyword)
  }
  if (productForm.value.color) {
    productForm.value.color = JSON.parse(productForm.value.color)
  }
  if (productForm.value.attribute) {
    productForm.value.attribute = JSON.parse(productForm.value.attribute)
  }
  if (productForm.value.fobPrice) {
    productForm.value.fobPrice = JSON.parse(productForm.value.fobPrice)
  }
  if (productForm.value.priceCountry) {
    productForm.value.priceCountry = JSON.parse(productForm.value.priceCountry)
  }
  if (productForm.value.productSpecificationsColor) {
    productForm.value.productSpecificationsColor = JSON.parse(productForm.value.productSpecificationsColor)
  }
  if (productForm.value.productDelivery) {
    productForm.value.productDelivery = JSON.parse(productForm.value.productDelivery)
  }
  if (productForm.value.supportContent) {
    productForm.value.supportContent = JSON.parse(productForm.value.supportContent)
  }
  if (productForm.value.targetCountry) {
    productForm.value.targetCountry = JSON.parse(productForm.value.targetCountry)
  }
  if (productForm.value.nationalFloatPrice) {
    productForm.value.nationalFloatPrice = JSON.parse(productForm.value.nationalFloatPrice)
  }

  productForm.value.productGroup = Number(productForm.value.productGroup)
  productForm.value.productOrigin = Number(productForm.value.productOrigin)
  productForm.value.priceUnit = Number(productForm.value.priceUnit)

  if (productForm.value.oneBatchPrice) {
    productForm.value.priceType = 2
  }

  console.log('productForm', productForm.value)
  return productForm
}

export function uploadFormData(productForm){
  const formFace: FormFace = {
    ...productForm.value,
    productKeyword: arrayToJson(productForm.value.productKeyword),
    color: arrayToJson(productForm.value.color),
    attribute: arrayToJson(productForm.value.attribute),
    fobPrice: arrayToJson(productForm.value.fobPrice),
    priceCountry: arrayToJson(productForm.value.priceCountry),
    productSpecificationsColor: arrayToJson(productForm.value.productSpecificationsColor),
    productDelivery: arrayToJson(productForm.value.productDelivery),
    supportContent: arrayToJson(productForm.value.supportContent),
    targetCountry: arrayToJson(productForm.value.targetCountry),
    nationalFloatPrice: arrayToJson(productForm.value.nationalFloatPrice),
    oneBatchPrice: Number(productForm.value.oneBatchPrice),
    saleNumber: Number(productForm.value.saleNumber),
    samplePrice: Number(productForm.value.samplePrice),
    freightTemplate: Number(productForm.value.freightTemplate),
    maxSearchNumber: Number(productForm.value.maxSearchNumber),
    productGroup: String(productForm.value.productGroup),
    productOrigin: String(productForm.value.productOrigin),
    priceUnit: String(productForm.value.priceUnit),
  }

  if(productForm.value.id){
    formFace.id = productForm.value.id
  }

  return formFace
}

// 数组转json字符串,如果是空数组返回空字符
const arrayToJson = (arr: any) => {
  if (arr.length === 0) {
    return ''
  }
  return JSON.stringify(arr)
}