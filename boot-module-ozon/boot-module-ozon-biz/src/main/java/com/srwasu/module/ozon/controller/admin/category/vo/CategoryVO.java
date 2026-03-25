package com.srwasu.module.ozon.controller.admin.category.vo;

import lombok.Data;

import java.util.List;

/**
 * @author: lambyang
 * @date: 2025/01/19 19:05:30
 * @version: 1.0
 */
@Data
public class CategoryVO {

    private Long id;

    private String name;

    private Long parentId;

    private Integer sort;

    private List<String> property;

    private List<String> variantProperty;

    private List<CategoryVO> childrenCategorys;
}
