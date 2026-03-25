package com.srwasu.module.b2b.controller.admin.industryinfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.util.*;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - b2b-类目数据新增/修改 Request VO")
@Data
public class Temp {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "19925")
    private Integer id;

    @Schema(description = "关键字")
    private String keywords;

    @Schema(description = "开始时间")
    private String startTime;

    @Schema(description = "结束时间")
    private String endTime;

    @Schema(description = "公共id", example = "19009")
    private Integer comid;

    @Schema(description = "标题")
    private String title;

    @Schema(description = "英文名称", example = "张三")
    private String englishName;

    @Schema(description = "父Id", example = "26398")
    private Integer parentId;

    @Schema(description = "url", example = "https://www.iocoder.cn")
    private String iconUrl;

    @Schema(description = "url", example = "https://www.iocoder.cn")
    private String picUrl;

    @Schema(description = "级别")
    private Integer level;

    @Schema(description = "排序", example = "567")
    private Integer sortId;

    @Schema(description = "0")
    private Integer isRecommend;

    @Schema(description = "描述", example = "你说的对")
    private String description;

    @Schema(description = "更新时间")
    private LocalDateTime gmtUpdate;

    @Schema(description = "创建时间")
    private LocalDateTime gmtCreate;

    @Schema(description = "子机")
    private List<Temp> childrenList;

    @Schema(description = "子机")
    private String children;

    @Schema(description = "spu")
    private String spuList;

}