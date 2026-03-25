package com.srwasu.module.b2b.dal.dataobject.companyexportcapacity;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * 公司外贸出口能力 DO
 *
 * @author BOOT源码
 */
@TableName("b2b_company_export_capacity")
@KeySequence("b2b_company_export_capacity_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data

@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompanyExportCapacityDO   {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * companyId
     */
    private Long comid;
    /**
     * 上一年销售额
     */
    private String salesAmount;
    /**
     * 出口比率
     */
    private String exportRatio;
    /**
     * 	最高比例
     */
    private String topProportion;
    /**
     * 主要市场比例
     */
    private String proportion;
    /**
     * 出口年份
     */
    private Integer exportYears;
    /**
     * 添加客户案例
     */
    private Integer isAddCaseCustomers;
    /**
     * 外贸部门员工
     */
    private String departmentStaff;
    /**
     * 是否能跨行业采购 0否 1:是
     */
    private Integer isCross;
    /**
     * 研发数量
     */
    private String researchNum;
    /**
     * 质检人员数量
     */
    private String qualityTestingNum;
    /**
     * 出口方式
     */
    private Integer exportType;
    /**
     * 对外贸易经营者备案登记表编号
     */
    private String registrationNo;
    /**
     * 登记表中公司名英文名
     */
    private String registrationCompanyEnglishName;
    /**
     * 登记表图片
     */
    private String registrationImg;
    /**
     * 出口港口
     */
    private String exportPort;
    /**
     * 备货期
     */
    private Integer leadTime;
    /**
     * 海外办事处
     */
    private Integer isOverseasBranch;
    /**
     * 交货条款
     */
    private String deliveryTerms;
    /**
     * 接受的付款货币
     */
    private String paymentCurrency;
    /**
     * 接受的付款方式
     */
    private String payType;
    /**
     * 语言能力
     */
    private String language;

    /**
     * 语言能力
     */
    private String createTime;

    private String updateTime;

}