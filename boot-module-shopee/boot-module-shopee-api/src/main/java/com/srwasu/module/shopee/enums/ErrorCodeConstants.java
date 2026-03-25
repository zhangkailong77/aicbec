package com.srwasu.module.shopee.enums;// TODO 待办：请将下面的错误码复制到 boot-module-shopee-api 模块的 ErrorCodeConstants 类中。注意，请给“TODO 补充编号”设置一个错误码编号！！！
// ========== 卖家中心登录 TODO 补充编号 ==========


        import com.srwasu.framework.common.exception.ErrorCode;

/**
 * B2B 错误码枚举类
 * <p>
 * B2B 系统，使用 1-030-000-000 到 1-031-000-000 段
 * 错误码严格来说禁止重复！
 */
        public interface ErrorCodeConstants {

        // ========== 商品 模块 1-030-000-000 ==========
        /**
         * B2B 系统中不存在商品！
         */
        ErrorCode B2B_PRODUCT_NOT_EXISTS = new ErrorCode(1_030_000_000, "B2B 系统中不存在商品！");


        // ========== 订单 模块 1-030-001-000 ==========
        /**
         * B2B 系统中不存在订单！
         */
        ErrorCode B2B_ORDER_NOT_EXISTS = new ErrorCode(1_030_001_000, "B2B 系统中不存在订单！");

        ErrorCode B2B_COMPANY_EXHIBITION_NOT_EXISTS=new ErrorCode(1_030_002_001, "B2B 系统中不存在！");

        ErrorCode B2B_COMPANY_OVERSEAS_BRANCH_NOT_EXISTS=new ErrorCode(1_030_003_001, "B2B 系统中不存在海外办事处！");

        ErrorCode B2B_COMPANY_NOT_EXISTS=new ErrorCode(1_030_004_001, "B2B 系统中不存在公司信息！");

        ErrorCode B2B_COMPANY_CUSTOMS_CASE_NOT_EXISTS=new ErrorCode(1_030_005_001, "B2B 系统中不存在客户案例！");

        ErrorCode B2B_COMPANY_EXPORT_NOT_EXISTS=new ErrorCode(1_030_006_001, "B2B 系统中不存在出口信息！");

        ErrorCode B2B_COMPANY_FACTORY_NOT_EXISTS=new ErrorCode(1_030_007_001, "B2B 系统中不存在合作厂商信息！");

        ErrorCode B2B_FREIGHT_TEMPLATE_NOT_EXISTS=new ErrorCode(1_030_008_001, "B2B 系统中不存在运费目标！");

        ErrorCode B2B_GROUP_CATEGORY_NOT_EXISTS=new ErrorCode(1_030_009_001, "B2B 系统中不存在分组信息！");

        ErrorCode B2B_MAKET_CATEGORY_NOT_EXISTS=new ErrorCode(1_030_010_001, "B2B 系统中不存在市场类目！");

        ErrorCode B2B_PRODUCT_CATEGORY_NOT_EXISTS=new ErrorCode(1_030_011_001, "B2B 系统中不存在产品类目！");

        ErrorCode B2B_PRODUCT_INFO_NOT_EXISTS=new ErrorCode(1_030_012_001, "B2B 系统中不存在产品信息！");

        ErrorCode B2B_BUSINESS_OPPORTUNITY_NOT_EXISTS=new ErrorCode(1_030_013_001, "B2B 系统中不存在商机信息！");

        ErrorCode B2B_OPPORTUNITY_QUOTATION_NOT_EXISTS=new ErrorCode(1_030_014_001, "B2B 系统中不存在商机报价信息！");

        ErrorCode B2B_RFQ_KEYWORDS_NOT_EXISTS=new ErrorCode(1_030_015_001, "B2B 系统中不存在关键字信息！");

        ErrorCode B2B_RFQ_MAKET_PRICE_NOT_EXISTS=new ErrorCode(1_030_016_001, "B2B 系统中不存在报价记录信息！");

        ErrorCode B2B_RFQ_MAKET_TEMPLETE_NOT_EXISTS=new ErrorCode(1_030_017_001, "B2B 系统中不存在报价记录信息！");









        }

