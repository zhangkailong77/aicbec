package com.srwasu.module.b2b.dal.dataobject.rfqmakettemplete;

import lombok.*;
import java.util.*;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * b2b-rfq市场模板 DO
 *
 * @author BOOT源码
 */
@TableName("b2b_rfq_maket_templete")
@KeySequence("b2b_rfq_maket_templete_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data

@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RfqMaketTempleteDO   {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 产品及价格ids
     */
    private String productPriceInfoId;
    /**
     * 报价补充信息-是否提供样品 0;否1;是
     */
    private Integer provideFlag;
    /**
     * 报价补充信息-给买家的消息
     */
    private String message;
    /**
     * 报价补充信息-提供免费样品
     */
    private Integer provideFreeFlag;
    /**
     * 报价补充信息-样品运费支付方 0：买家 1：卖家 2协商
     */
    private Integer freightPayer;
    /**
     * 提供样品-天数
     */
    private Integer days;
    /**
     * 报价置顶服务 0:否 1:是
     */
    private Integer addedServicesFlag;
    /**
     * 创建人id
     */
    private Long createUser;

}