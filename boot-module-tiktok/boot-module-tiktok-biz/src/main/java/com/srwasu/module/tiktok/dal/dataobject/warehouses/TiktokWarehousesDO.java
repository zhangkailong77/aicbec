package com.srwasu.module.tiktok.dal.dataobject.warehouses;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * tiktok仓库 DO
 *
 * @author 管理员账号
 */
@TableName("tiktok_warehouses")
@KeySequence("tiktok_warehouses_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TiktokWarehousesDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 卖家id
     */
    private Integer sellerId;
    /**
     * 仓库类型，0是提货 1是退货
     */
    private Integer type;
    /**
     * 仓库名称
     */
    private String wName;
    /**
     * 仓库代码
     */
    private String wCode;
    /**
     * 联系人
     */
    private String name;
    /**
     * 电话
     */
    private String phone;
    /**
     * 仓库地址详细
     */
    private String address1;
    /**
     * 国家省市邮编
     */
    private String address2;
    /**
     * 状态
     */
    private Integer status;

}