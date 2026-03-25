package com.srwasu.module.ozon.dal.dataobject.warehouse;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.srwasu.module.ozon.controller.admin.warehouse.vo.OzonAddressVO;
import com.srwasu.module.ozon.controller.admin.warehouse.vo.OzonDayVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import org.apache.ibatis.type.Alias;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * ozon仓库表
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@TableName("ozon_warehouse")
@Alias("OzonWarehouseDO")
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WarehouseDO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 仓库名称
     */
    private String name;

    /**
     * 仓库电话
     */
    private String phone;

    /**
     * 订单准备时间
     */
    private Integer preparationTime;

    /**
     * 仓库状态,eg:draft,active,archived
     */
    private String status;

    /**
     * 仓库地址，JSON格式
     */

    private String address;

    /**
     * 节假日/非工作日，JSON格式
     */
    private String workDays;

    /**
     * 退货处理方式
     */
    private String returnHandling;

    /**
     * 退货物流
     */
    private String returnLogistics;

    /**
     * 退货地址，JSON格式
     */
    private String returnAddress;

    /**
     * 退货电话
     */
    private String returnPhone;

    /**
     * 退货收件人
     */
    private String returnAddressee;

    /**
     * 是否被删除仓库，0为健在，1为被删除
     */
    private Integer isLive;

    /**
     * 比赛ID
     */
    private Long matchId;

    /**
     * 店铺ID
     */
    private Long storeId;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 修改时间
     */
    private Date updateTime;

    /**
     * 是否启用与仓库电话一致
     */
    private Boolean isSamePhone;

    /**
     * 是否启用与仓库地址一致
     */
    private Boolean isSameAddress;

    /**
     * 是否启用与公司名称一致
     */
    private Boolean isSameCompany;
}
