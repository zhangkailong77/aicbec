package com.srwasu.module.aliexpress.dal.dataobject.imagebank;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * 速卖通-图片银行-分组 DO
 *
 * @author BOOT源码
 */
@TableName("aliexpress_image_bank_group")
@KeySequence("aliexpress_image_bank_group_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ImageBankGroupDO extends BaseDO {

    /**
     * 主键id
     */
    @TableId
    private Long id;
    /**
     * 分组名
     */
    private String groupName;
    /**
     * 创建者姓名
     */
    private String createName;
    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

}