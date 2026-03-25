package com.srwasu.module.tiktok.dal.mysql.warehouses;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.tiktok.controller.admin.warehouses.vo.WarehousesPageReqVO;
import com.srwasu.module.tiktok.dal.dataobject.warehouses.TiktokWarehousesDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * tiktok仓库 Mapper
 *
 * @author 管理员账号
 */
@Mapper
public interface TiktokWarehousesMapper extends BaseMapperX<TiktokWarehousesDO> {

    default PageResult<TiktokWarehousesDO> selectPage(WarehousesPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TiktokWarehousesDO>()
                .eqIfPresent(TiktokWarehousesDO::getType, reqVO.getType())
                .likeIfPresent(TiktokWarehousesDO::getWName, reqVO.getWName())
                .eqIfPresent(TiktokWarehousesDO::getWCode, reqVO.getWCode())
                .likeIfPresent(TiktokWarehousesDO::getName, reqVO.getName())
                .eqIfPresent(TiktokWarehousesDO::getPhone, reqVO.getPhone())
                .eqIfPresent(TiktokWarehousesDO::getSellerId, reqVO.getSellerId())
                .likeIfPresent(TiktokWarehousesDO::getAddress1, reqVO.getAddress1())
                .likeIfPresent(TiktokWarehousesDO::getAddress2, reqVO.getAddress2())
                .eqIfPresent(TiktokWarehousesDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(TiktokWarehousesDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(TiktokWarehousesDO::getId));
    }

}