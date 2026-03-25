package com.srwasu.module.b2b.dal.dataobject.companyexhibition;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * 公司展会 DO
 *
 * @author BOOT源码
 */
@TableName("b2b_company_exhibition")
@KeySequence("b2b_company_exhibition_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data

@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompanyExhibitionDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * companyId
     */
    private Long comid;
    /**
     * 展会名称
     */
    private String exhibitionName;
    /**
     * 参展年份
     */
    private Integer exhibitionYear;
    /**
     * 展会月份
     */
    private Integer exhibitionMonth;
    /**
     * 展会国家
     */
    private String exhibitionCountry;
    /**
     * 展会详情
     */
    private String exhibitionContent;
    /**
     * 参展照片
     */
    private String exhibitionImg;

}