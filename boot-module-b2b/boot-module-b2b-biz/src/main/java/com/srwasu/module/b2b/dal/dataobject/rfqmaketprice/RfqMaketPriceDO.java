package com.srwasu.module.b2b.dal.dataobject.rfqmaketprice;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * b2b-rfq市场报价价格信息 DO
 *
 * @author BOOT源码
 */
@TableName("b2b_rfq_maket_price")
@KeySequence("b2b_rfq_maket_price_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data

@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RfqMaketPriceDO   {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 产品名称
     */
    private String productName;
    /**
     * 产品编号
     */
    private String productCode;
    /**
     * 产品详情
     */
    private String productInfo;
    /**
     * 产品图片
     */
    private String productImgUrl;
    /**
     * 装运条款
     */
    private String shippingTerms;
    /**
     * 港口
     */
    private String port;
    /**
     * 报价有效期
     */
    private LocalDateTime period;
    /**
     * 货币单位
     */
    private String unit;
    /**
     * 数量单位
     */
    private String numberUnit;
    /**
     * 付款方式
     */
    private String payType;
    /**
     * 区间价格json格式
     */
    private String intervalPrice;
    /**
     * 创建时间
     */
    private LocalDateTime createDate;


    private  Long creator;

}