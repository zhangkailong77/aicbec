package com.srwasu.module.tiktok.controller.admin.categoryapplication.vo;

import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.module.tiktok.dal.dataobject.categoryapplicationdetail.CategoryApplicationDetailDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.List;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - tiktok商品分类资质申请分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CategoryApplicationPageReqVO extends PageParam {

    @Schema(description = "商业登记证url,可用,隔开")
    private String ssm;

    @Schema(description = "商业登记证到期日")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] ssmEndTime;

    @Schema(description = "授权委托书url,可用,隔开")
    private String powerAttorney;
    @Schema(description = "卖家id", example = "1")
    private Integer sellerId;
    @Schema(description = "授权委托书结束日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] pEndTime;

    @Schema(description = "发票url,可用,隔开")
    private String invoice;

    @Schema(description = "产品注册号或合格证url")
    private String certification;

    @Schema(description = "审核状态 0未审核 1通过 2 未通过 ", example = "2")
    private Integer status;

    @Schema(description = "分类名称 用,隔开", example = "芋艿")
    private String categoryName;

    @Schema(description = "创建人姓名;创建人姓名", example = "王五")
    private String createName;

    @Schema(description = "创建时间;创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;
    @Schema(description = "关联资质数据list", example = "")
    private List<CategoryApplicationDetailDO> categoryApplicationDetailDOList;
}