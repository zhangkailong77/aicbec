package com.srwasu.module.tiktok.dal.dataobject.sellers;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.time.LocalDateTime;

/**
 * tiktok卖家信息 DO
 *
 * @author 管理员账号
 */
@TableName("tiktok_sellers")
@KeySequence("tiktok_sellers_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TiktokSellersDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 电子邮箱
     */
    private String email;
    /**
     * 密码
     */
    private String pwd;
    /**
     * 电话号码
     */
    private String phone;
    /**
     * 账户
     */
    private String account;
    /**
     * 店铺名称
     */
    private String shopName;
    /**
     * 店铺图片
     */
    private String icon;
    /**
     * 店铺代码
     */
    private String shopCode;
    /**
     * 公司注册号码
     */
    private String number;
    /**
     * 业务类型
     */
    private Integer type;
    /**
     * 公司名称
     */
    private String companyName;
    /**
     * 卖家类型，0个人 1企业
     */
    private Integer sellerType;
    /**
     * 营业执照
     */
    private String licenseUrl;
    /**
     * 身份证照片
     */
    private String cardUrl;
    /**
     * 用户 id
     */
    private Long uid;
    /**
     * 身份证号码
     */
    private String cardNumber;
    /**
     * 企业主姓名
     */
    private String businessOwnerName;
    /**
     * 出生日期
     */
    private LocalDateTime birth;
    /**
     * 居住地址
     */
    private String address;
    /**
     * 附加联系方式
     */
    private String additionalPhone;
    private String additionalEmail;
    private String shopEmail;
    private String shopPhone;



}