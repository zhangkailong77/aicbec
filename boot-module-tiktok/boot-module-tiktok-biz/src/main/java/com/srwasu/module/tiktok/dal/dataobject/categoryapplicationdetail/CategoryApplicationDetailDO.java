package com.srwasu.module.tiktok.dal.dataobject.categoryapplicationdetail;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.time.LocalDateTime;

/**
 * tiktok商品分类资质申请详细 DO
 *
 * @author 管理员账号
 */
@TableName("tiktok_category_application_detail")
@KeySequence("tiktok_category_application_detail_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CategoryApplicationDetailDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 商业登记证url,可用,隔开
     */
    private String ssm;
    /**
     * 商业登记证到期日
     */
    private LocalDateTime ssmEndTime;
    /**
     * 授权委托书url,可用,隔开
     */
    private String powerAttorney;
    /**
     * 授权委托书结束日期
     */
    private LocalDateTime pEndTime;
    /**
     * 发票url,可用,隔开
     */
    private String invoice;
    /**
     * 产品注册号或合格证url
     */
    private String certification;
    /**
     * 审核状态 0未审核 1通过 2 未通过 
     */
    private Integer status;
    /**
     * 分类名称 用,隔开
     */
    private String categoryName;
    /**
     * 创建人姓名;创建人姓名
     */
    private String createName;
    /**
     * 资质申请id
     */
    private Long categoryId;
    /**
     * 标题名
     */
    private String title;

}