package com.srwasu.module.aliexpress.dal.dataobject.imagebank;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * 速卖通-图片银行-详情 DO
 *
 * @author BOOT源码
 */
@TableName("aliexpress_image_bank_info")
@KeySequence("aliexpress_image_bank_info_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ImageBankInfoDO extends BaseDO {

    /**
     * 主键id
     */
    @TableId
    private Long id;
    /**
     * 图片名称
     */
    private String name;
    /**
     * 图片url
     */
    private String url;
    /**
     * 分组主键
     */
    private Long groupId;
    /**
     * 文件主键
     */
    private Long fileId;
    /**
     * 创建者姓名
     */
    private String createName;

}