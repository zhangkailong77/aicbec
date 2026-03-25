package com.srwasu.module.b2b.dal.dataobject.industryinfo;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * b2b-类目数据 DO
 *
 * @author BOOT源码
 */
@TableName("b2b_industry_info")
@KeySequence("b2b_industry_info_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class IndustryInfoDO  {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 关键字
     */
    private String keywords;
    /**
     * 开始时间
     */
    private String startTime;
    /**
     * 结束时间
     */
    private String endTime;
    /**
     * 公共id
     */
    private Integer comid;
    /**
     * 标题
     */
    private String title;
    /**
     * 英文名称
     */
    private String englishName;
    /**
     * 父Id
     */
    private Integer parentId;
    /**
     * url
     */
    private String iconUrl;
    /**
     * url
     */
    private String picUrl;
    /**
     * 级别
     */
    private Integer level;
    /**
     * 排序
     */
    private Integer sortId;
    /**
     * 0
     */
    private Integer isRecommend;
    /**
     * 描述
     */
    private String description;
    /**
     * 更新时间
     */
    private LocalDateTime gmtUpdate;
    /**
     * 创建时间
     */
    private LocalDateTime gmtCreate;


    @TableField(exist = false)
    private List<IndustryInfoDO> children;
    /**
     * spu
     */
    private String spuList;

}