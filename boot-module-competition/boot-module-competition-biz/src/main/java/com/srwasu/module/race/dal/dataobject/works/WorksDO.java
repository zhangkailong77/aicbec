package com.srwasu.module.race.dal.dataobject.works;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * 作品 DO
 *
 * @author 评委2
 */
@TableName("race_works")
@KeySequence("race_works_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WorksDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 赛事id
     */
    private Integer scheduleId;
    /**
     * 作品名
     */
    private String name;
    /**
     * 作品地址
     */
    private String url;
    /**
     * 作品类型
     */
    private Integer type;

    private Integer teamId;


    @Schema(description = "提交状态")
    private Integer status;

   @TableField(exist = false)
    private String teamName;
}