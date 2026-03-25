package com.srwasu.module.ozon.dal.dataobject.login;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;
import org.apache.ibatis.type.Alias;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * ozon登录表
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@TableName("ozon_login")
@Alias("OzonLoginDO")
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OzonLoginDO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户姓名
     */
    private String nickName;

    /**
     * 手机号
     */
    private Long phone;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 注册国家
     */
    private String registereCountry;

    /**
     * 公司名称
     */
    private String country;

    /**
     * 统一社会信用码
     */
    private String creditId;

    /**
     * 店铺名称
     */
    private String storeName;

    /**
     * 比赛ID
     */
    private Long matchId;

    private String userId;

    /**
     * 团队ID
     */
    private Long storeId;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 公司纳税人识别号
     */
    private String payTaxesCode;

    /**
     * 法定地址
     */
    private String address;
    /**
     * 更新时间
     */
    private Date updateTime;

    /**
     * 状态(0-正常 1- 停用)
     */
    private Integer status;

    /**
     * ozonID
     */
    private Integer ozonId;
    /**
     * 卖家ID
     */
    private Integer sellId;

    private Integer isAdd;

    private String socialPhone;

    private String certificateUrl;

    private String eWallet;
}
