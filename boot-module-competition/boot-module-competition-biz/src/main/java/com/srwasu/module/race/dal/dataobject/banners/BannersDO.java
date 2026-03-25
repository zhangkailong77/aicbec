package com.srwasu.module.race.dal.dataobject.banners;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * banner表	 DO
 *
 * @author 评委2
 */
@TableName("race_banners")
@KeySequence("race_banners_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BannersDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 图片地址
     */
    private String url;

}