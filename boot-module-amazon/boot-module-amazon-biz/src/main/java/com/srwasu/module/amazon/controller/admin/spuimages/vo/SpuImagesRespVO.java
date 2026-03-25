package com.srwasu.module.amazon.controller.admin.spuimages.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.*;
import java.util.*;

import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import com.alibaba.excel.annotation.*;

@Schema(description = "亚马逊管理后台 - 商品图片 Response VO")
@Data
@ExcelIgnoreUnannotated
public class SpuImagesRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "23229")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "库存商品id", example = "1374")
    @ExcelProperty("库存商品id")
    private Integer spuId;

    @Schema(description = "图片名字", example = "王五")
    @ExcelProperty("图片名字")
    private String name;

    @Schema(description = "图床地址", example = "https://www.iocoder.cn")
    @ExcelProperty("图床地址")
    private String imgUrl;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date createTime;

}
