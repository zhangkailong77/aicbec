import {OzonDeliveryProviderVO, OzonPostalServiceCategoryVO} from "@/api/ozon/warehouse";

export const ozonDeliveryProviders: OzonDeliveryProviderVO[] = [
  {
    id: 1,
    name: "Ozon",
    carriers: [
      "ZTO Economy Premium Big, 7D",
      "Standard Premium Small, 7D",
      "Standard Big, 7D Economy",
      "7D Standard Small, GUOO",
      "Standard Premium Big",
      "其他"
    ],
    contract: "通过Ozon",
    fileHandler: "仅通过Ozon",
    paymentMethod: "仅通过Ozon"
  }
]

export const ozonPostalServiceCategories : OzonPostalServiceCategoryVO[] =
  [
    {
      "category_id": 1,
      "category_name": "Extra Small",
      "weight_min": {
        "value": 1,
        "valid": true
      },
      "weight_max": {
        "value": 500,
        "valid": true
      },
      "price_min": {
        "currency_code": "RUB",
        "units": 1
      },
      "price_max": {
        "currency_code": "RUB",
        "units": 1500
      },
      "category_list_number": 2
    },
    {
      "category_id": 2,
      "category_name": "Budget",
      "weight_min": {
        "value": 501,
        "valid": true
      },
      "weight_max": {
        "value": 25000,
        "valid": true
      },
      "price_min": {
        "currency_code": "RUB",
        "units": 1
      },
      "price_max": {
        "currency_code": "RUB",
        "units": 1500
      },
      "category_list_number": 3
    },
    {
      "category_id": 7,
      "category_name": "Postal Services",
      "weight_min": {
        "value": 1,
        "valid": true
      },
      "weight_max": {
        "value": 30000,
        "valid": true
      },
      "price_min": {
        "currency_code": "RUB",
        "units": 1
      },
      "price_max": null,
      "category_list_number": 1
    },
    {
      "category_id": 4,
      "category_name": "Premium Big",
      "weight_min": {
        "value": 5001,
        "valid": true
      },
      "weight_max": {
        "value": 25000,
        "valid": true
      },
      "price_min": {
        "currency_code": "RUB",
        "units": 7001
      },
      "price_max": {
        "currency_code": "RUB",
        "units": 250000
      },
      "category_list_number": 7
    },
    {
      "category_id": 3,
      "category_name": "Big",
      "weight_min": {
        "value": 2001,
        "valid": true
      },
      "weight_max": {
        "value": 25000,
        "valid": true
      },
      "price_min": {
        "currency_code": "RUB",
        "units": 1501
      },
      "price_max": {
        "currency_code": "RUB",
        "units": 7000
      },
      "category_list_number": 5
    },
    {
      "category_id": 5,
      "category_name": "Small",
      "weight_min": {
        "value": 1,
        "valid": true
      },
      "weight_max": {
        "value": 2000,
        "valid": true
      },
      "price_min": {
        "currency_code": "RUB",
        "units": 1501
      },
      "price_max": {
        "currency_code": "RUB",
        "units": 7000
      },
      "category_list_number": 4
    },
    {
      "category_id": 6,
      "category_name": "Premium Small",
      "weight_min": {
        "value": 1,
        "valid": true
      },
      "weight_max": {
        "value": 5000,
        "valid": true
      },
      "price_min": {
        "currency_code": "RUB",
        "units": 7001
      },
      "price_max": {
        "currency_code": "RUB",
        "units": 250000
      },
      "category_list_number": 6
    },
    {
      "category_id": 8,
      "category_name": "Delivery to CIS",
      "weight_min": {
        "value": 1,
        "valid": true
      },
      "weight_max": {
        "value": 25000,
        "valid": true
      },
      "price_min": {
        "currency_code": "RUB",
        "units": 1
      },
      "price_max": null,
      "category_list_number": 8
    }
  ];

import ozonProviderTemplates from '@/views/Ozon/deliveryMethod/ozonProviderTemplatesData.json'
import ozonDispatchPoints from '@/views/Ozon/deliveryMethod/ozonDispatchPointData.json'
export {
  ozonProviderTemplates,
  ozonDispatchPoints,
}

