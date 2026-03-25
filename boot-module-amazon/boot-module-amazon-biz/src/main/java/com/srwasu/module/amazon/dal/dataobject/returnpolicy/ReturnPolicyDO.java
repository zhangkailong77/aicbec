package com.srwasu.module.amazon.dal.dataobject.returnpolicy;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * 退货信息设置 DO
 *
 * @author BOOT源码
 */
@TableName("amazon_return_policy")
@KeySequence("amazon_return_policy_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReturnPolicyDO implements Serializable {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 批准邮件,0不批准，1批准
     */
    private Integer emailEnable;
    /**
     * 退货申请规则，0批准每一个，1亚马逊自动批准符合，2亚马逊自动所有
     */
    private Integer rule;
    /**
     * 退货标准编号，0亚马逊生成，1自己生成
     */
    private Integer customRma;
    private Integer sellerId;
    /**
     * 创建时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date createTime;
    /**
     * 最后更新时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
   private Date updateTime;
}
