package com.srwasu.module.b2b.controller.admin.industryinfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - b2b-类目数据 Response VO")
@Data
@ExcelIgnoreUnannotated
public class IndustryInfoRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "19925")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "关键字")
    @ExcelProperty("关键字")
    private String keywords;

    @Schema(description = "开始时间")
    @ExcelProperty("开始时间")
    private String startTime;

    @Schema(description = "结束时间")
    @ExcelProperty("结束时间")
    private String endTime;

    @Schema(description = "公共id", example = "19009")
    @ExcelProperty("公共id")
    private Integer comid;

    @Schema(description = "标题")
    @ExcelProperty("标题")
    private String title;

    @Schema(description = "英文名称", example = "张三")
    @ExcelProperty("英文名称")
    private String englishName;

    @Schema(description = "父Id", example = "26398")
    @ExcelProperty("父Id")
    private Integer parentId;

    @Schema(description = "url", example = "https://www.iocoder.cn")
    @ExcelProperty("url")
    private String iconUrl;

    @Schema(description = "url", example = "https://www.iocoder.cn")
    @ExcelProperty("url")
    private String picUrl;

    @Schema(description = "级别")
    @ExcelProperty("级别")
    private Integer level;

    @Schema(description = "排序", example = "567")
    @ExcelProperty("排序")
    private Integer sortId;

    @Schema(description = "0")
    @ExcelProperty("0")
    private Integer isRecommend;

    @Schema(description = "描述", example = "你说的对")
    @ExcelProperty("描述")
    private String description;

    @Schema(description = "更新时间")
    @ExcelProperty("更新时间")
    private LocalDateTime gmtUpdate;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime gmtCreate;

    @Schema(description = "子机")
    @ExcelProperty("子机")
    private String children;

    @Schema(description = "spu")
    @ExcelProperty("spu")
    private String spuList;

}