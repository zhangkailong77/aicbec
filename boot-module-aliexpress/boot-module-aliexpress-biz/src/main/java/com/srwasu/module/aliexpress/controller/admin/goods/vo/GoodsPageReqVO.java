package com.srwasu.module.aliexpress.controller.admin.goods.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 速卖通-商品分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class GoodsPageReqVO extends PageParam {

    @Schema(description = "商品标题")
    private String title;
    @Schema(description = "商品标题")
    private Long teamId;

    @Schema(description = "商品图片（多个图片）")
    private String img;

    @Schema(description = "计量单位")
    private Boolean unit;

    @Schema(description = "销售方式", example = "1")
    private Boolean saleType;

    @Schema(description = "库存减少方式", example = "1")
    private Boolean inventoryReduceType;

    @Schema(description = "零售价", example = "13872")
    private BigDecimal retailPrice;

    @Schema(description = "库存")
    private Long inventory;

    @Schema(description = "发货期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Integer[] deliveryDate;

    @Schema(description = "商品视频", example = "https://www.iocoder.cn")
    private String videoUrl;

    @Schema(description = "商品视频封面", example = "https://www.iocoder.cn")
    private String vodeoCoverUrl;

    @Schema(description = "商品描述", example = "你说的对")
    private String description;

    @Schema(description = "重量（kg）")
    private Integer weight;

    @Schema(description = "长宽高")
    private String size;

    @Schema(description = "是否上架")
    private String putAway;

    @Schema(description = "是否橱窗推荐")
    private String recommend;

    @Schema(description = "运费模板", example = "4480")
    private Long freightTemplateId;

    @Schema(description = "商品类别")
    private Long category;

    @Schema(description = "销售数量")
    private Long sellNum;

    @Schema(description = "创建者姓名", example = "李四")
    private String createName;

    private Long creator;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;
    @Schema(description = "库存查询条件 1 小于100 2 100~1000  3 大于 1000")
    private Integer inventorySearch;
    private Date startTime;

}