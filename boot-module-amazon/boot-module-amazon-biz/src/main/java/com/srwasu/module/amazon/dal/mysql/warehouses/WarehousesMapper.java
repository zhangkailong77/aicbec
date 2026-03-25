package com.srwasu.module.amazon.dal.mysql.warehouses;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.amazon.controller.admin.warehouses.vo.WarehousesPageReqVO;
import com.srwasu.module.amazon.dal.dataobject.warehouses.WarehousesDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 亚马逊仓库 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface WarehousesMapper extends BaseMapperX<WarehousesDO> {

    default PageResult<WarehousesDO> selectPage(WarehousesPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<WarehousesDO>()
                .likeIfPresent(WarehousesDO::getName, reqVO.getName())
                .eqIfPresent(WarehousesDO::getCountry, reqVO.getCountry())
                .eqIfPresent(WarehousesDO::getCity, reqVO.getCity())
                .eqIfPresent(WarehousesDO::getProvince, reqVO.getProvince())
                .eqIfPresent(WarehousesDO::getAddress, reqVO.getAddress())
                .eqIfPresent(WarehousesDO::getFullAddress, reqVO.getFullAddress())
                .betweenIfPresent(WarehousesDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(WarehousesDO::getId));
    }

}
