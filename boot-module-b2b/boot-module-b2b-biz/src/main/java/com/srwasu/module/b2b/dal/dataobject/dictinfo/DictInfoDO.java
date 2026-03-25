package com.srwasu.module.b2b.dal.dataobject.dictinfo;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * b2b -字典值 DO
 *
 * @author BOOT源码
 */
@TableName("b2b_dict_info")
@KeySequence("b2b_dict_info_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data

@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DictInfoDO   {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * name
     */
    private String name;
    /**
     * 英文名称
     */
    private String englishName;
    /**
     * 类型
     */
    private Integer type;
    /**
     * 添加时间
     */
    private LocalDateTime addTime;

}