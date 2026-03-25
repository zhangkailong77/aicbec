package com.srwasu.module.aliexpress.enums;


import com.srwasu.framework.common.exception.ErrorCode;

/**
 * aliexpress 错误码枚举类
 * <p>
 * aliexpress 系统，错误码区间 [1-031-000-000 ~ 1-032-000-000)
 * 错误码严格来说禁止重复！
 */
public interface ErrorCodeConstants {

    // ========== 商品 模块 1-031-000-000 ==========
    /**
     * Amazon 系统中不存在商品！
     */
    ErrorCode ALIEXPRESS_PRODUCT_NOT_EXISTS = new ErrorCode(1_031_000_000, "aliexpress 系统中不存在商品！");


    // ========== 订单 模块 1-031-001-000 ==========
    /**
     * Amazon 系统中不存在订单！
     */
    ErrorCode ALIEXPRESS_ORDER_NOT_EXISTS = new ErrorCode(1_031_001_000, "aliexpress 系统中不存在订单！");

    ErrorCode GOODS_CATEGORY_NOT_EXISTS = new ErrorCode(1_031_001_001, "速卖通-商品类别不存在");
    ErrorCode GOODS_NOT_EXISTS = new ErrorCode(1_031_001_002, "速卖通-商品不存在");
    ErrorCode GOODS_BASIC_ATTR_NOT_EXISTS = new ErrorCode(1_031_001_003, "速卖通-商品基本属性不存在");
    ErrorCode GOODS_IMG_REF_NOT_EXISTS = new ErrorCode(1_031_001_004, "速卖通-商品图片关联不存在");
    ErrorCode GOODS_SPECS_NOT_EXISTS = new ErrorCode(1_031_001_005, "速卖通-商品规格不存在");
    ErrorCode GOODS_SPECS_SKU_NOT_EXISTS = new ErrorCode(1_031_001_006, "速卖通-商品规格-最小存货单位不存在");
    ErrorCode IMAGE_BANK_NOT_EXISTS = new ErrorCode(1_031_001_007, "速卖通-图片银行不存在");
    ErrorCode ORDER_NOT_EXISTS = new ErrorCode(1_031_001_008, "速卖通-订单不存在");
    ErrorCode SELLER_INFO_NOT_EXISTS = new ErrorCode(1_031_001_008, "速卖通-卖家信息不存在");
    ErrorCode ACCOUNT_NOT_EXISTS = new ErrorCode(1_031_001_008, "速卖通-银行账户不存在");
    ErrorCode ACTIVITY_NOT_EXISTS = new ErrorCode(1_031_001_009, "速卖通-店铺活动不存在");
    ErrorCode ACTIVITY_GOODS_REF_NOT_EXISTS = new ErrorCode(1_031_001_010, "速卖通-店铺活动商品关联不存在");
    ErrorCode BUYER_INFO_NOT_EXISTS = new ErrorCode(1_031_001_011, "速卖通-买家信息不存在");
    ErrorCode CART_NOT_EXISTS = new ErrorCode(1_031_001_012, "速卖通-我的购物车不存在");
    ErrorCode COLLECT_NOT_EXISTS = new ErrorCode(1_031_001_013, "速卖通-我的收藏不存在");
    ErrorCode COUPON_NOT_EXISTS = new ErrorCode(1_031_001_014, "速卖通-店铺优惠券不存在");
    ErrorCode COUPON_GOODS_REF_NOT_EXISTS = new ErrorCode(1_031_001_015, "速卖通-优惠券-商品关联不存在");
    ErrorCode FREIGHT_TEMPLATE_NOT_EXISTS = new ErrorCode(1_031_001_016, "速卖通-物流模板不存在");
    ErrorCode IMAGE_BANK_GROUP_NOT_EXISTS = new ErrorCode(1_031_001_017, "速卖通-图片银行-分组不存在");

    ErrorCode IMAGE_BANK_INFO_NOT_EXISTS = new ErrorCode(1_031_001_018, "速卖通-图片银行-详情不存在");
    ErrorCode COUPON_USER_REF_NOT_EXISTS = new ErrorCode(1_031_001_019, "速卖通-优惠券-定向用户关联不存在");
    ErrorCode SYS_ACCOUNT_NOT_EXISTS = new ErrorCode(1_031_001_020, "速卖通-系统账户不存在");

    ErrorCode ORDER_STATUS_CHANGED = new ErrorCode(1_031_001_021, "速卖通-订单状态已发生改变，请刷新页面");
    ErrorCode BANK_ACCOUNT_EXIST = new ErrorCode(1_031_001_022, "速卖通-当前账户已被绑定");
    ErrorCode BANK_ACCOUNT_BY_ID_NOTEXIST = new ErrorCode(1_031_001_023, "速卖通-无法获取有效银行账户");
    ErrorCode BANK_ACCOUNT_INSUFFICIENT_BALANCE = new ErrorCode(1_031_001_024, "速卖通-银行账户余额不足");
    ErrorCode PARAMETER_EXCEPTION = new ErrorCode(1_031_001_025, "速卖通-参数异常");
    ErrorCode IMAGE_BANK_GROUP_EXISTS = new ErrorCode(1_031_001_026, "速卖通-图片银行-已存在当前分组名");
    ErrorCode START_TIME_CANNOT_LATER_END_TIME = new ErrorCode(1_031_001_027, "速卖通-开始时间不能大于等于结束时间");
    ErrorCode USE_QUERY_NOT_EXISTS = new ErrorCode(1_031_001_028, "速卖通-使用条件不能为空");
    ErrorCode USE_TIME_NOT_EXISTS = new ErrorCode(1_031_001_029, "速卖通-使用时间不能为空");
    ErrorCode VALID_BEGIN_GT_END_TIME = new ErrorCode(1_031_001_030, "速卖通-有效期开始时间不能大于等于结束时间");
    ErrorCode VALID_INVALID = new ErrorCode(1_031_001_031, "速卖通-有效期结束时间不能小于当前时间");
    ErrorCode END_TIME_NOT_BEFORE_NOW = new ErrorCode(1_031_001_032, "速卖通-结束时间不能小于当前时间");
    ErrorCode BEGIN_TIME_DISTANCE_NOW_TWO_HOURS = new ErrorCode(1_031_001_033, "速卖通-开始时间距当前时间间隔不能小于两个小时");
    ErrorCode BEGIN_END_TIME_NOT_EXISTS = new ErrorCode(1_031_001_034, "速卖通-开始结束时间不能为空");
    ErrorCode RELATED_GOODS_NOT_EXISTS = new ErrorCode(1_031_001_035, "速卖通-关联商品不能为空");
    ErrorCode ACTIVITY_FULL_SUBTRACTION_CONDITION_NOT_EXISTS = new ErrorCode(1_031_001_036, "速卖通-活动满减条件不能为空");
    ErrorCode FULL_MINUS_GRADIENT_ONE = new ErrorCode(1_031_001_037, "速卖通-活动满减梯度一不能为空");
    ErrorCode MAXOUT_LT_REDUCE= new ErrorCode(1_031_001_038, "速卖通-满减金额不能小于立减金额");
    ErrorCode MAXOUT_REDUCE_PAIR_UP= new ErrorCode(1_031_001_039, "速卖通-满减金额和立减金额需成对出现");
    ErrorCode MAXOUT_REDUCE_NOT_ZERO= new ErrorCode(1_031_001_039, "速卖通-满减金额和立减金额不能小于或等于0");
    ErrorCode USER_LIST_NOT_EXISTS= new ErrorCode(1_031_001_040, "速卖通-用户列表不能为空");
    ErrorCode PRODUCT_SPEC_VALUE_NOT_EXISTS= new ErrorCode(1_031_001_041, "速卖通-商品规格值不能为空");
    ErrorCode PRODUCT_SPEC_VALUE_NOT_REPEAT= new ErrorCode(1_031_001_042, "速卖通-商品规格值不能重复");
    ErrorCode PRODUCT_SPEC_VALUE_IN_VAIN= new ErrorCode(1_031_001_043, "速卖通-商品规格值明细中 库存 原价 现价 都不能小于等于0");
    ErrorCode PRODUCT_SPEC_VALUE_IN_VAIN111= new ErrorCode(1_031_001_143, "分数不存在！");


}
