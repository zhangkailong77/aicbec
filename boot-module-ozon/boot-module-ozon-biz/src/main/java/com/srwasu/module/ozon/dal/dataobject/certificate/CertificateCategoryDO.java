package com.srwasu.module.ozon.dal.dataobject.certificate;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;
import org.apache.ibatis.type.Alias;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 
 * </p>
 *
 * @author lambyang
 * @since 2025-01-20
 */
@TableName("ozon_certificate_category")
@Alias("OzonCertificateCategoryDO")
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CertificateCategoryDO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 父ID
     */
    private Long parentId;

    /**
     * 证书分类名称
     */
    private String name;

    /**
     * 是否有子选择(0-有 1-无)
     */
    private Integer isSub;

    private Date createTime;


}
