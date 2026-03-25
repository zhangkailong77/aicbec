package com.srwasu.module.infra.api.file.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class FileRespDTO {
    /**
     * 编号，数据库自增
     */
    private Long id;
    /**
     * 配置编号
     */
    private Long configId;
    /**
     * 原文件名
     */
    private String name;
    /**
     * 路径，即文件名
     */
    private String path;
    /**
     * 访问地址
     */
    private String url;
}

