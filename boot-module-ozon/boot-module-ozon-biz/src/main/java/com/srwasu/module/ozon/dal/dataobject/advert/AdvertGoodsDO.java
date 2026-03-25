package com.srwasu.module.ozon.dal.dataobject.advert;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;
import org.apache.ibatis.type.Alias;

import java.io.Serializable;

/**
 * <p>
 * ozon广告关联商品表
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@TableName("ozon_advert_goods")
@Alias("OzonAdvertGoodsDO")
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AdvertGoodsDO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 广告ID
     */
    private Long advertId;

    /**
     * 商品ID
     */
    private Long productId;


}
