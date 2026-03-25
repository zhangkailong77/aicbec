package com.srwasu.module.ozon.dal.mysql.method;

import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.ozon.dal.dataobject.method.DeliveryMethodDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

/**
 * <p>
 * ozon仓库表 Mapper 接口
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@Mapper
public interface OzonDeliveryMethodMapper extends BaseMapperX<DeliveryMethodDO> {

    @Update({
            "UPDATE ozon_delivery_method d " +
                    "SET d.status = 'archived' " +
                    "WHERE d.warehouse_id = #{warehouseId} " +
                    "AND d.status != 'archived' " +
                    "AND d.is_live = 0 " +
                    "AND d.store_id = #{storeId} " +
                    "AND d.match_id = #{matchId}"
    })
    Integer updateDeliveryMethod(@Param("warehouseId") Long warehouseId, @Param("storeId") Long storeId, @Param("matchId") Long matchId);
}
