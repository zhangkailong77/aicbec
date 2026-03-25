package com.srwasu.module.ozon.controller.admin.certificate.vo;


import lombok.Data;

import java.util.List;

/**
 * @Author: lambyang
 * @CreateTime: 2025-01-20
 * @Description:
 * @Version: 1.0
 */
@Data
public class CertificateCategoryVO {

    private Long id;

    private String name;

    private Boolean isSub;

    private List<ChildrenCertificateCategoryVO> childrenList;
}
