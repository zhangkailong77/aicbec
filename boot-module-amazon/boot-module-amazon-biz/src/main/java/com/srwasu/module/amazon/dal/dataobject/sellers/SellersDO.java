package com.srwasu.module.amazon.dal.dataobject.sellers;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * 卖家信息 DO
 *
 * @author BOOT源码
 */
@TableName("amazon_sellers")
@KeySequence("amazon_sellers_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SellersDO implements Serializable {

    /**
     * id
     */
    @TableId
    private Integer id;
    //用户id
    private Integer uid;
    private Integer teamId;
    /**
     * 名字
     */
    private String username;
    /**
     * 密码
     */
    private String password;
    /**
     * 邮箱
     */
    private String email;
    /**
     * 1法定代表人，0董事或代表人")
     */
    private Integer isLegal;
    /**
     * 身份证，护照，等，0身份证，1护照。。
     */
    private Integer identityType;
    /**
     * 身份证号码
     */
    private String identityCart;
    /**
     * 结束日期
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date identityDate;
    /**
     * 签发国家
     */
    private String identityCountry;
    /**
     * 名
     */
    private String firstName;
    /**
     * 姓
     */
    private String lastName;
    /**
     * 出生日期
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date birthday;
    /**
     * 登记注册的公司名称
     */
    private String registerCompanyName;
    /**
     * 营业执照编号
     */
    private String registerNumber;
    /**
     * 国家
     */
    private String country;
    /**
     * 省
     */
    private String province;
    /**
     * 城市
     */
    private String city;
    /**
     * 街道
     */
    private String street;
    /**
     * 邮编
     */
    private String postcode;
    /**
     * 唯一显示公司名称
     */
    private String companyName;
    /**
     * 网站URL（可选）
     */
    private String url;
    /**
     * 手机号
     */
    private String telephone;
    /**
     * 是否亚马逊商家，1是，0不是
     */
    private Integer isAmazon;
    /**
     * 信用卡账号
     */
    private String creditCard;
    /**
     * 持卡人姓名
     */
    private String cardholder;
    /**
     * 信用卡到期日期
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date creditCardDate;
    /**
     * 商品是否拥有通用商品编码（UPC）,1是，0不是
     */
    private Integer isUpc;
    /**
     * 对于您想要在亚马逊上销售的任何商品，您是制造商还是品牌所有者 （或品牌代理或者代表），是否代理商品，1代理，0未代理
     */
    private Integer isBrandAgency;
    /**
     * 店铺名称
     */
    private String storeName;
    /**
     * 正面照片URL
     */
    private String imgfront;
    /**
     * 背面照片URL
     */
    private String imgback;
    /**
     * 营业执照照片URL
     */
    private String license;
    /**
     * 假期状态，0未休假，1休假
     */
    private Integer vacation;
    /**
     * 国家图片URL
     */
    private String countryImg;
    /**
     * 创建时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;
    /**
     * 最后更新时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;
}
