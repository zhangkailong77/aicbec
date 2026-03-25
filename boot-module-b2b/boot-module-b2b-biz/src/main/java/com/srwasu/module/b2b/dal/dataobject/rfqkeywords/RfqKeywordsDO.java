package com.srwasu.module.b2b.dal.dataobject.rfqkeywords;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * RFQ-个人定制关键词和商机订阅 DO
 *
 * @author BOOT源码
 */
@TableName("b2b_rfq_keywords")
@KeySequence("b2b_rfq_keywords_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data

@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RfqKeywordsDO   {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 类别 0-个人定制 1:商机订阅
     */
    private Integer type;
    /**
     * 字典值
     */
    private String value;
    /**
     * userId
     */
    private Long userId;
    /**
     * 创建时间
     */
    private LocalDateTime createDate;
    /**
     * 更新时间
     */
    private LocalDateTime updateDate;

}