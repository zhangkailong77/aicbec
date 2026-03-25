package com.srwasu.module.b2b.controller.admin.company.vo;

import com.srwasu.module.b2b.dal.dataobject.companycustomscase.CompanyCustomsCaseDO;
import com.srwasu.module.b2b.dal.dataobject.companyexhibition.CompanyExhibitionDO;
import com.srwasu.module.b2b.dal.dataobject.companyfactory.CompanyFactoryDO;
import com.srwasu.module.b2b.dal.dataobject.companyoverseasbranch.CompanyOverseasBranchDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.*;

import javax.validation.constraints.NotNull;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;


@Schema(description = "管理后台 - 公司基本信息新增/修改 Request VO")
@Data
public class CompanySaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "11818")
    private Long id;

    @Schema(description = "公司名称", example = "李四")
    private String companyName;

    @Schema(description = "公司注册地")
    private String country;

    @Schema(description = "公司运营地址")
    private String address;

    @Schema(description = "街道地址")
    private String area;

    @Schema(description = "主营类型")
    private String businessModel;

    @Schema(description = "主营业务")
    private String mainBusiness;

    @Schema(description = "更多经营产品")
    private String businessProduct;

    @Schema(description = "公司注册年份")
    private String companyRegYear;

    @Schema(description = "公司员工总数")
    private String staffNum;

    @Schema(description = "公司网址")
    private String companyWebsite;

    @Schema(description = "法人代表", example = "赵六")
    private String englishName;

    @Schema(description = "办公面积")
    private String officeSpace;

    @Schema(description = "核心优势")
    private String advantages;

    @Schema(description = "审核状态:默认为 0:暂存 1:审核中 2:已生效", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "审核状态:默认为 0:暂存 1:审核中 2:已生效不能为空")
    private Integer status;

    @Schema(description = "合作工厂id", example = "3984")
    private String teamFactoryId;

    @Schema(description = "客户合作案例id")
    private String customerCase;

    @Schema(description = "海外办事处id")
    private String overseasBranch;

    @Schema(description = "公司标志")
    private String companyLogo;

    @Schema(description = "公司详细信息")
    private String companyDetails;

    @Schema(description = "公司形象展示图")
    private String companyDisplayImage;

    @Schema(description = "公司展会id")
    private String companyExhibition;

    @Schema(description = "经营模式")
    private String managementModel;

    @Schema(description = "合作工厂新增数据")
    private List<CompanyFactoryDO> factorySaveReqVOList;

    @Schema(description = "客户合作案例新增数据")
    private List<CompanyCustomsCaseDO> companyCustomsCaseSaveReqVOS;

    @Schema(description = "海外办事处新增数据")
    private List<CompanyOverseasBranchDO> overseasBranchSaveReqVOS;

    @Schema(description = "公司展会新增数据")
    private List<CompanyExhibitionDO> exhibitionSaveReqVOS;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date createTime;

    @Schema(description = "创建人id")
    private Long creator;



}