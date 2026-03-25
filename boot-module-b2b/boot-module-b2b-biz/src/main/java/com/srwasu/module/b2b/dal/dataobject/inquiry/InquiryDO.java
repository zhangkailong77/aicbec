package com.srwasu.module.b2b.dal.dataobject.inquiry;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * b2b-询盘数据 DO
 *
 * @author BOOT源码
 */
@TableName("b2b_inquiry")
@KeySequence("b2b_inquiry_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InquiryDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 询价单号
     */
    private Long inquiryNum;
    /**
     * 国家地区
     */
    private String countryName;
    /**
     * 负责人id
     */
    private Long headPersonId;
    /**
     * 旗标
     */
    private Integer flags;
    /**
     * 卖家消息
     */
    private String sellMessage;
    /**
     * 单据状态 0 未读 1:已读 2:待确认 3:已下单 4:待支付
     */
    private Integer status;
    /**
     * 分组信息
     */
    private Long groupId;

    @Schema(description = "产品图片", example = "https://www.iocoder.cn")
    private String productImgUrl;



}