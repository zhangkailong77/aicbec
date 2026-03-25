package com.srwasu.module.tiktok.dal.dataobject.orders;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * tiktok订单 DO
 *
 * @author 管理员账号
 */
@TableName("tiktok_orders")
@KeySequence("tiktok_orders_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TiktokOrdersDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 产品id
     */
    private Integer productId;
    /**
     * 卖家id
     */
    private Integer sellerId;
    /**
     * 买方
     */
    private String owner;
    /**
     * 状态 0未支付 1等待发货 2在途中 3待领取 4已送达 5已完成
     */
    private Integer status;

    /**
     * 邮寄方式
     */
    private String shippingMethod;
    /**
     * 订单编号
     */
    private String orderNumber;
    /**
     * 申请原因
     */
    private String reason;
    /**
     * 退款金额
     */
    private String refundAmount;
    /**
     * 赔偿金额
     */
    private String compensationAmount;
    /**
     * 取消请求处理 0申请中 1接受 2拒绝
     */
    private Integer cancelFlag;
    /**
     * 退货请求处理 0申请中 1接受 2拒绝 3存在争议
     */
    private Integer returnFlag;
    /**
     * 打印标签状态，0未打印，1已打印
     */
    private Integer printFlag;

}