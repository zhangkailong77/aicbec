package com.srwasu.module.ozon.dal.dataobject.certificate;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;
import org.apache.ibatis.type.Alias;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * ozon商品证书表
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@TableName("ozon_product_certificate")
@Alias("OzonProductCertificateDO")
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductCertificateDO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 名称
     */
    private String name;

    /**
     * 编号
     */
    private String code;

    /**
     * 证书类型
     */
    private Long typeId;

    private Long typeChildrenId;

    /**
     * 是否是无期限
     */
    private Integer isMaxTime;

    /**
     * 生效时间
     */
    private Date startTime;

    /**
     * 过期时间
     */
    private Date endTime;

    /**
     * 扫描件url
     */
    private String docUrl;

    /**
     * 比赛ID
     */
    private Long matchId;

    /**
     * 店铺ID
     */
    private Long storeId;

    private Date createTime;

    @TableField(exist = false)
    private Integer productNum;

    private Integer deleted;

    public ProductCertificateDO(Long id, Integer deleted) {
        this.id = id;
        this.deleted = deleted;
    }
}
