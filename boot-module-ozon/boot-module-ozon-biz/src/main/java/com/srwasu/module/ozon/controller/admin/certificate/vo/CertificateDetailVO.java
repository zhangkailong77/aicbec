package com.srwasu.module.ozon.controller.admin.certificate.vo;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.srwasu.module.ozon.controller.admin.product.vo.CertificateProductVO;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * @Author: lambyang
 * @CreateTime: 2025-01-21
 * @Description:
 * @Version: 1.0
 */
@Data
public class CertificateDetailVO {

    /**
     * 证书类型
     */
    private String type;

    private Long typeId;

    private String typeChildren;

    private Long typeChildrenId;

    /**
     * 名称
     */
    private String name;

    /**
     * 编号
     */
    private String code;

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

   private List<CertificateProductVO> productList;
}
