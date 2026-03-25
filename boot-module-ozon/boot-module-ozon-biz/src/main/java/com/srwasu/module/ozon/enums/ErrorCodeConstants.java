package com.srwasu.module.ozon.enums;// TODO 待办：请将下面的错误码复制到 boot-module-shopee-api 模块的 ErrorCodeConstants 类中。注意，请给“TODO 补充编号”设置一个错误码编号！！！
// ========== 卖家中心登录 TODO 补充编号 ==========


        import com.srwasu.framework.common.exception.ErrorCode;

/**
 * OZON 错误码枚举类
 * 错误码严格来说禁止重复！
 */
        public interface ErrorCodeConstants {

        // ========== 商品 模块 1-666-000-000 ==========
        /**
         * OZON 系统中不存在商品！
         */
        ErrorCode OZON_PRODUCT_DETAIL_NOT_EXISTS = new ErrorCode(1_666_001_000, "OZON 系统中不存在商品！");
        /**
         * OZON 系统中仓库不存在
         */
        ErrorCode OZON_WAREHOUSE_NOT_EXISTS = new ErrorCode(1_666_002_001, "OZON 系统中仓库不存在！");
        /**
         * OZON 系统中仓库名称已存在
         */
        ErrorCode OZON_WAREHOUSE_NAME_EXISTS = new ErrorCode(1_666_002_002, "OZON 系统中仓库名称已存在！");
        /**
         * OZON 系统仓库状态异常
         */
        ErrorCode OZON_WAREHOUSES_STATUS_ERROR = new ErrorCode(1_666_002_003, "OZON 系统中仓库状态异常！");
        /**
         * OZON 系统配送方式不存在
         */
        ErrorCode OZON_DELIVERY_METHOD_NOT_EXISTS = new ErrorCode(1_666_003_001, "OZON 系统中不存在配送方式！");
        /**
         * OZON 系统店铺配送方式名称已存在
         */
        ErrorCode OZON_DELIVERY_METHOD_NAME_EXISTS = new ErrorCode(1_666_003_002, "OZON 系统中店铺配送方式名称已存在！");
        /**
         * OZON 系统配送方式状态异常
         */
        ErrorCode OZON_DELIVERY_METHOD_STATUS_ERROR = new ErrorCode(1_666_003_003, "OZON 系统中配送方式状态异常！");
        /**
         * OZON 系统订单不存在
         */
        ErrorCode OZON_ORDER_NOT_EXISTS = new ErrorCode(1_666_004_001, "OZON 系统中不存在订单！");
        /**
         * OZON 系统订单状态异常
         */
        ErrorCode OZON_ORDER_STATUS_ERROR = new ErrorCode(1_666_004_002, "OZON 系统中订单状态异常！");


        /**
         * OZON 系统中手机号非团队登录手机号
         */
        ErrorCode NOT_LOGIN_PHONE_ERROR = new ErrorCode(1_666000_6,"OZON 系统中团队手机号登录错误！");
        /**
         * OZON 系统中不能为空异常
         */
        ErrorCode NOT_NULL_SYSTEM_ERROR = new ErrorCode(1_666000_7,"OZON 系统中参数不能为空！");
        /**
         * OZON 系统中公司信息已添加异常
         */
        ErrorCode NOT_ADD_COMPANY_ERROR = new ErrorCode(1_666000_8,"OZON 系统中公司信息已添加！");
        /**
         * OZON 系统中品牌无法删除异常
         */
        ErrorCode NOT_DEL_BRAND_ERROR = new ErrorCode(1_666000_9,"OZON 系统中品牌信息已存在无法删除！");
        /**
         * OZON 系统中品牌不能修改异常
         */
        ErrorCode NOT_UPDATE_BRAND_ERROR = new ErrorCode(1_666000_10,"OZON 系统中品牌已存在商品无法修改！");
        }

