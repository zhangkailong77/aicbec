package com.srwasu.module.amazon.controller.admin.goodscategory.vo;

import com.srwasu.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "亚马逊管理后台 - 亚马逊-商品类别分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class GoodsCategoryPageReqVO extends PageParam {

    @Schema(description = "类别名称", example = "李四")
    private String name;

    @Schema(description = "父级id", example = "4032")
    private Long parentId;

    @Schema(description = "排序")
    private Integer sort;

    @Schema(description = "状态", example = "2")
    private Boolean status;

    @Schema(description = "级别")
    private Boolean level;

    @Schema(description = "图片url", example = "https://www.iocoder.cn")
    private String url;

    @Schema(description = "子节点ids(含自己)")
    private String childNodes;

    @Schema(description = "创建者姓名", example = "赵六")
    private String createName;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}