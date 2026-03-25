package com.srwasu.module.b2b.dal.dataobject.Optional;

import lombok.*;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * b2b-关键字 DO
 *
 * @author BOOT源码
 */
@TableName("b2b_keywords")
@KeySequence("b2b_keywords_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OptionalDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 倾向
     */
    private Integer inclination;
    /**
     * 倾向建议
     */
    private Integer inclinationProposal;
    /**
     * 潜在数量
     */
    private String potentialQuantity;
    /**
     * 推荐原因
     */
    private Integer promoteId;
    /**
     * 推荐原因
     */
    private String recommendationReasons;
    /**
     * 标题
     */
    private String title;
    /**
     * 是否选择
     */
    private Integer isSelect;
    /**
     * 类型
     */
    private Integer type;
    /**
     * 区间
     */
    private String section;

}