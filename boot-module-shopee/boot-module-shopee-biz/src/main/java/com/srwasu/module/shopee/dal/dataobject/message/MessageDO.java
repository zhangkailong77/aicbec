package com.srwasu.module.shopee.dal.dataobject.message;

import lombok.*;
import java.util.*;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * shopee-自动回复内容 DO
 *
 * @author 管理员账号
 */
@TableName("shopee_message")
@KeySequence("shopee_message_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MessageDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * s_id
     */
    private Long sId;
    /**
     * 离线自动回复内动
     */
    private String offlineMessage;
    /**
     * 预设回复内容
     */
    private String preperyMessage;
    /**
     * 选择日期
     */
    private String selectDay;
    /**
     * 时段
     */
    private String hour;

    private Integer openFlag;

    private Integer flag;

}