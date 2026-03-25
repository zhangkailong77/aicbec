package com.srwasu.module.tiktok.dal.dataobject.brandapplication;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.time.LocalDateTime;

/**
 * tiktok品牌授权申请 DO
 *
 * @author 管理员账号
 */
@TableName("tiktok_brand_application")
@KeySequence("tiktok_brand_application_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BrandApplicationDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 授权类型，0是商标所有人 1是一级 2是二级 3是三级 4全国独一级
     */
    private Integer type;
    /**
     * 卖家id
     */
    private Integer sellerId;
    /**
     * 商标拥有者
     */
    private String owner;
    /**
     * 商标名称
     */
    private String trademarkName;
    /**
     * 注册号码
     */
    private String registrationNumber;
    /**
     * 品牌名称
     */
    private String brandName;
    /**
     * 国家
     */
    private String country;
    /**
     * 商标注册申请日期
     */
    private LocalDateTime trademarkStartTime;
    /**
     * 商标结束日期
     */
    private LocalDateTime trademarkEndTime;
    /**
     * 申请商品类别
     */
    private String category;
    /**
     * 商标证书url 可用,隔开
     */
    private String trademarkCertificate;
    /**
     * 电子邮箱
     */
    private String email;
    /**
     * 到期日 用于123级别和全国独一级
     */
    private LocalDateTime expiryDate1;
    /**
     * 授权url 可用,隔开
     */
    private String authorization1;
    /**
     * 到期日 用于123级别和全国独一级
     */
    private LocalDateTime expiryDate2;
    /**
     * 授权url 可用,隔开
     */
    private String authorization2;
    /**
     * 到期日 用于123级别和全国独一级
     */
    private LocalDateTime expiryDate3;
    /**
     * 授权url 可用,隔开
     */
    private String authorization3;

}