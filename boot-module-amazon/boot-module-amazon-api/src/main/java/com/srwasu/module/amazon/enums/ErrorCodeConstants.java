package com.srwasu.module.amazon.enums;


import com.srwasu.framework.common.exception.ErrorCode;

/**
 * Amazon 错误码枚举类
 * <p>
 * Amazon 系统，使用 1-032-000-000 到 1-033-000-000 段
 * 错误码严格来说禁止重复！
 */
public interface ErrorCodeConstants {

    // ========== 商品 模块 1-032-000-000 ==========
    /**
     * Amazon 系统中不存在商品！
     */
    ErrorCode GROUP_NOT_EXISTS = new ErrorCode(1_032_000_111, "不存在分组数据！");
    /**
     * 系统中仓库不存在
     */
    ErrorCode WAREHOUSES_NOT_EXISTS = new ErrorCode(1_032_000_001, "Amazon 系统中仓库不存在！");
    /**
     * 系统中税务信息不存在
     */
    ErrorCode TAX_INFO_NOT_EXISTS = new ErrorCode(1_032_000_002, "Amazon 系统中税务信息不存在！");
    /**
     * 系统中图片地址信息不存在
     */
    ErrorCode SPU_IMAGES_NOT_EXISTS = new ErrorCode(1_032_000_003, "Amazon 系统中图片地址信息不存在！");
    /**
     * 系统中规格信息不存在
     */
    ErrorCode SKUS_NOT_EXISTS = new ErrorCode(1_032_000_004, "Amazon 系统中规格信息不存在！");
    /**
     * 系统中卖家信息不存在
     */
    ErrorCode SELLERS_NOT_EXISTS = new ErrorCode(1_032_000_005, "Amazon 系统中卖家信息不存在！");
    /**
     * 系统中退货设置信息不存在
     */
    ErrorCode RETURN_POLICY_NOT_EXISTS = new ErrorCode(1_032_000_006, "Amazon 系统中退货设置信息不存在！");
    /**
     * 系统中物流订单不存在
     */
    ErrorCode ORDERS_NOT_EXISTS = new ErrorCode(1_032_000_007, "Amazon 系统中物流订单不存在！");
    /**
     * 系统中公告信息不存在
     */
    ErrorCode NOTICES_NOT_EXISTS = new ErrorCode(1_032_000_008, "Amazon 系统中公告信息不存在！");
    /**
     * 系统中关键字信息不存在
     */
    ErrorCode KEYWORDS_NOT_EXISTS = new ErrorCode(1_032_000_009, "Amazon 系统中关键字信息不存在！");
    /**
     * 系统中地址信息不存在
     */
    ErrorCode ADDRESSES_NOT_EXISTS = new ErrorCode(1_032_000_010, "Amazon 系统中地址信息不存在！");
    /**
     * 系统中广告信息不存在
     */
    ErrorCode ADVERTISES_NOT_EXISTS = new ErrorCode(1_032_000_011, "Amazon 系统中广告信息不存在！");
    /**
     * 系统中自定义属性信息不存在
     */
    ErrorCode ATTRIBUTES_NOT_EXISTS = new ErrorCode(1_032_000_012, "Amazon 系统中自定义属性信息不存在！");
    /**
     * 系统中优惠券信息不存在
     */
    ErrorCode COUPONS_NOT_EXISTS = new ErrorCode(1_032_000_013, "Amazon 系统中优惠券信息不存在！");
    /**
     * 系统中运费模板信息不存在
     */
    ErrorCode FREIGHT_TEMPLATE_NOT_EXISTS = new ErrorCode(1_032_000_014, "Amazon 系统中运费模板信息不存在！");
    ErrorCode FREIGHT_TEMPLATE_EXISTS = new ErrorCode(1_032_000_021, "运费模板名称已存在！");
    /**
     * 系统中运费模板承运商信息不存在
     */
    ErrorCode FREIGHT_TEMPLATE_CARRIER_NOT_EXISTS = new ErrorCode(1_032_000_015, "Amazon 系统中运费模板承运商信息不存在！");
    /**
     * 系统中广告_商品关联信息不存在
     */
    ErrorCode GOODS_ADVERTISES_NOT_EXISTS = new ErrorCode(1_032_000_016, "Amazon 系统中广告_商品关联信息不存在！");
    /**
     * 系统中库存商品信息不存在
     */
    ErrorCode GOODS_NOT_EXISTS = new ErrorCode(1_032_000_017, "Amazon 系统中库存商品信息不存在！");
    ErrorCode GOODS_IS_EXISTS = new ErrorCode(1_032_000_117, "商品名称已存在！");
    /**
     * 系统中商品分类信息不存在
     */
    ErrorCode GOODS_CATEGORY_NOT_EXISTS = new ErrorCode(1_032_000_018, "Amazon 系统中商品分类信息不存在！");
    /**
     * 系统中优惠券_商品关联信息不存在
     */
    ErrorCode GOODS_COUPONS_NOT_EXISTS = new ErrorCode(1_032_000_019, "Amazon 系统中优惠券_商品关联信息不存在！");
    ErrorCode COUNTRY_NOT_EXISTS = new ErrorCode(1_032_000_021, "Amazon 系统中国家列表信息不存在！");


    // ========== 订单 模块 1-032-001-000 ==========
    /**
     * Amazon 关键字已存在！
     */
    ErrorCode AMAZON_ORDER_NOT_EXISTS = new ErrorCode(1_032_001_020, "关键字已存在！");
    ErrorCode NO_COUNT = new ErrorCode(1_032_001_660, "请检查当前用户是否正在比赛或者ToKen失效！");
}
