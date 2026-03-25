package com.srwasu.module.b2b.controller.admin.companyoverseasbranch.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 海外办事处分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CompanyOverseasBranchPageReqVO extends PageParam {

    @Schema(description = "公司id", example = "32448")
    private Long comid;

    @Schema(description = "exportCapacityId", example = "8211")
    private Long exportCapacityId;

    @Schema(description = "国家")
    private String country;

    @Schema(description = "省份")
    private String province;

    @Schema(description = "城市")
    private String city;

    @Schema(description = "街道地址")
    private String streetAddress;

    @Schema(description = "联系电话")
    private String contactTel;

    @Schema(description = "职能")
    private String functional;

    @Schema(description = "负责人")
    private String personInCharge;

    @Schema(description = "工作人数")
    private Integer workPersonNum;

    @Schema(description = "房产/租赁证明")
    private String leaseCertificateImg;

    @Schema(description = "办公室照片")
    private String officeImg;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}