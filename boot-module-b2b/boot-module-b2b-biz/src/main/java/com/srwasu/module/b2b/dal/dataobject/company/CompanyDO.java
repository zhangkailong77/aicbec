package com.srwasu.module.b2b.dal.dataobject.company;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.srwasu.module.b2b.dal.dataobject.companycustomscase.CompanyCustomsCaseDO;
import com.srwasu.module.b2b.dal.dataobject.companyexhibition.CompanyExhibitionDO;
import com.srwasu.module.b2b.dal.dataobject.companyfactory.CompanyFactoryDO;
import com.srwasu.module.b2b.dal.dataobject.companyoverseasbranch.CompanyOverseasBranchDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;
import org.springframework.format.annotation.DateTimeFormat;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 公司基本信息 DO
 *
 * @author BOOT源码
 */
@TableName("b2b_company")
@KeySequence("b2b_company_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data

@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompanyDO   {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 公司名称
     */
    private String companyName;
    /**
     * 公司注册地
     */
    private String country;
    /**
     * 公司运营地址
     */
    private String address;
    /**
     * 街道地址
     */
    private String area;
    /**
     * 主营类型
     */
    private String businessModel;
    /**
     * 主营业务
     */
    private String mainBusiness;
    /**
     * 更多经营产品
     */
    private String businessProduct;
    /**
     * 公司注册年份
     */
    private String companyRegYear;
    /**
     * 公司员工总数
     */
    private String staffNum;
    /**
     * 公司网址
     */
    private String companyWebsite;
    /**
     * 法人代表
     */
    private String englishName;
    /**
     * 办公面积
     */
    private String officeSpace;
    /**
     * 核心优势
     */
    private String advantages;
    /**
     * 审核状态:默认为 0:暂存 1:审核中 2:已生效
     */
    private Integer status;
    /**
     * 合作工厂id
     */
    private String teamFactoryId;
    /**
     * 客户合作案例id
     */
    private String customerCase;
    /**
     * 海外办事处id
     */
    private String overseasBranch;
    /**
     * 公司标志
     */
    private String companyLogo;
    /**
     * 公司详细信息
     */
    private String companyDetails;
    /**
     * 公司形象展示图
     */
    private String companyDisplayImage;
    /**
     * 公司展会id
     */
    private String companyExhibition;
    /**
     * 经营模式
     */
    private String managementModel;

    /**
     * 合作工厂
     */
    @TableField(exist = false)
    private List<CompanyFactoryDO> factoryDOList;

    /**
     * 客户合作案例
     */
    @TableField(exist = false)
    private List<CompanyCustomsCaseDO> customsCaseDOList;

    /**
     * 海外办事处
     */
    @TableField(exist = false)
    private List<CompanyOverseasBranchDO> overseasBranchDOList;

    /**
     * 公司展会
     */
    @TableField(exist = false)
    private List<CompanyExhibitionDO> exhibitionDOList;

    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date createTime;

    @Schema(description = "创建人id")
    private Long creator;

}