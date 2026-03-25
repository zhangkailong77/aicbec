package com.srwasu.module.b2b.dal.dataobject.companyoverseasbranch;

import lombok.*;

import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * 海外办事处 DO
 *
 * @author BOOT源码
 */
@TableName("b2b_company_overseas_branch")
@KeySequence("b2b_company_overseas_branch_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data

@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompanyOverseasBranchDO  extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 公司id
     */
    private Long comid;
    /**
     * exportCapacityId
     */
    private Long exportCapacityId;
    /**
     * 国家
     */
    private String country;
    /**
     * 省份
     */
    private String province;
    /**
     * 城市
     */
    private String city;
    /**
     * 街道地址
     */
    private String streetAddress;
    /**
     * 联系电话
     */
    private String contactTel;
    /**
     * 职能
     */
    private String functional;
    /**
     * 负责人
     */
    private String personInCharge;
    /**
     * 工作人数
     */
    private Integer workPersonNum;
    /**
     * 房产/租赁证明
     */
    private String leaseCertificateImg;
    /**
     * 办公室照片
     */
    private String officeImg;

}