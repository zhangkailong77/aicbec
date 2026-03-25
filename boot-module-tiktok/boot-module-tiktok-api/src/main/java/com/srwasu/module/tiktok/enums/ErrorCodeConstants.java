package com.srwasu.module.tiktok.enums;

import com.srwasu.framework.common.exception.ErrorCode;

/**
 * @author Felix
 * @date 2024/2/5 9:47
 * TODO tiktok 错误码区间 [1-033-000-000 ~ 1-034-000-000)
 */
public interface ErrorCodeConstants {

    ErrorCode TIKTOK_PRODUCT_SPEC_NOT_EXISTS = new ErrorCode(1_033_000_002, "Tiktok 系统中不存在商品规格！");
    ErrorCode TIKTOK_PRODUCT_SKU_NOT_EXISTS = new ErrorCode(1_033_000_003, "Tiktok 系统中不存在商品SKU！");
    ErrorCode TIKTOK_PRODUCT_CATEGORY_BRAND_NOT_EXISTS = new ErrorCode(1_033_000_004, "Tiktok 系统中不存在品牌！");
    ErrorCode TIKTOK_PRODUCT_CATEGORY_NOT_EXISTS = new ErrorCode(1_033_000_005, "Tiktok 系统中不存在分类！");
    ErrorCode TIKTOK_PRODUCT_NOT_EXISTS = new ErrorCode(1_033_000_006, "Tiktok 系统中不存在商品！");
    ErrorCode TikTok_PRODUCT_IMG_REF_NOT_EXISTS = new ErrorCode(1_033_000_007, "Tiktok 系统中不存在商品关联图片！");
    ErrorCode TikTok_PRODUCT_SPEC_DETAIL_NOT_EXISTS = new ErrorCode(1_033_000_008, "Tiktok 系统中不存在规格明细！");

    ErrorCode ACTIVITY_NOT_EXISTS1 = new ErrorCode(1_033_000_011, "Tiktok 系统中不存在促销活动！");
    ErrorCode ACTIVITY_GIFT_NOT_EXISTS = new ErrorCode(1_033_000_012, "Tiktok 系统中不存在促销活动礼物关联数据！");
    ErrorCode ACTIVITY_PRODUCTS_NOT_EXISTS = new ErrorCode(1_033_000_013, "Tiktok 系统中不存在促销活动产品关联数据！");
    ErrorCode BRAND_APPLICATION_NOT_EXISTS = new ErrorCode(1_033_000_014, "Tiktok 系统中不存在品牌授权数据！");
    ErrorCode CATEGORY_APPLICATION_NOT_EXISTS = new ErrorCode(1_033_000_015, "Tiktok 系统中不存在商品分类资质申请数据！");
    ErrorCode ORDERS_NOT_EXISTS1 = new ErrorCode(1_033_000_016, "Tiktok 系统中不存在订单数据！");
    ErrorCode PRODUCT_BUNDLES_NOT_EXISTS = new ErrorCode(1_033_000_017, "Tiktok 系统中不存在产品捆绑包数据！");
    ErrorCode SELLER_APPLICATION_NOT_EXISTS = new ErrorCode(1_033_000_018, "Tiktok 系统中不存在卖家资质数据！");
    ErrorCode SELLERS_NOT_EXISTS1 = new ErrorCode(1_033_000_019, "Tiktok 系统中不存在卖家信息数据！");
    ErrorCode VOUCHER_SETTING_NOT_EXISTS = new ErrorCode(1_033_000_020, "Tiktok 系统中不存在优惠券设置数据！");
    ErrorCode WAREHOUSES_NOT_EXISTS1 = new ErrorCode(1_033_000_021, "Tiktok 系统中不存在仓库数据！");
    ErrorCode CAN_NOT_LOGIN = new ErrorCode(1_033_000_022, "卖家登录失败，账号密码不正确！");
    ErrorCode PHONE_IS_EXISTS1 = new ErrorCode(1_033_000_023, "手机号已存在！");
    ErrorCode PHONE_NOT_NULL = new ErrorCode(1_033_000_030, "注意填写手机号！");
    ErrorCode EMAIL_NOT_NULL = new ErrorCode(1_033_000_031, "注意填写邮箱！");

    ErrorCode EMAIL_IS_EXISTS1 = new ErrorCode(1_033_000_025, "邮箱已存在！");
    ErrorCode NOT_LOGIN = new ErrorCode(1_033_000_024, "当前比赛用户未登录！");
    ErrorCode CAN_LOGIN = new ErrorCode(1_033_000_027, "当前用户已有关联账号，请直接登录！{}");
    ErrorCode CATEGORY_APPLICATION_DETAIL_NOT_EXISTS = new ErrorCode(1_033_000_066, "资质关联数据不存在！");
}
