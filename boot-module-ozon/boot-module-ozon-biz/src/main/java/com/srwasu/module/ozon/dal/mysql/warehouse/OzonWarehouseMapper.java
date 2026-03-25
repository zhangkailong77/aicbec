package com.srwasu.module.ozon.dal.mysql.warehouse;

import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.ozon.controller.admin.warehouse.vo.WarehouseOptionVO;
import com.srwasu.module.ozon.dal.dataobject.warehouse.WarehouseDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 * ozon仓库表 Mapper 接口
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@Mapper
public interface OzonWarehouseMapper extends BaseMapperX<WarehouseDO> {
    @Select("SELECT id, name FROM ozon_warehouse WHERE status = 'active' AND store_id = #{storeId} AND match_id = #{matchId} AND is_live = 0")
    List<WarehouseOptionVO> selectWarehouseOptions(@Param("storeId") Long storeId, @Param("matchId") Long matchId);

    @Select("SELECT * FROM ozon_warehouse WHERE id = #{id} AND store_id = #{storeId} AND match_id = #{matchId} AND is_live = 0 AND status = 'active'")
    WarehouseDO selectActiveWarehouseById(@Param("id") Long id, @Param("storeId") Long storeId, @Param("matchId") Long matchId);

}

