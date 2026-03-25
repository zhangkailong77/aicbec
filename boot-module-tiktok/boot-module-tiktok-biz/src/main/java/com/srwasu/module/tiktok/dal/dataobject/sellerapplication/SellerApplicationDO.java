package com.srwasu.module.tiktok.dal.dataobject.sellerapplication;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.time.LocalDateTime;

/**
 * tiktok卖家资质 DO
 *
 * @author 管理员账号
 */
@TableName("tiktok_seller_application")
@KeySequence("tiktok_seller_application_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SellerApplicationDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 公司名称
     */
    private String companyName;
    private Integer sellerId;
    /**
     * 公司注册文件图片url 
     */
    private String imgs;
    /**
     * 到期时间
     */
    private LocalDateTime endTime;
    /**
     * 公司注册号码
     */
    private String number;
    /**
     * 业务类型
     */
    private String type;

}