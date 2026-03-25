package com.srwasu.module.aliexpress.dal.mysql.cart;

import java.util.*;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.aliexpress.dal.dataobject.cart.CartDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.aliexpress.controller.admin.cart.vo.*;

/**
 * 速卖通-我的购物车 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface CartMapper extends BaseMapperX<CartDO> {

    default PageResult<CartDO> selectPage(CartPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CartDO>()
                .eqIfPresent(CartDO::getGoodsId, reqVO.getGoodsId())
                .eqIfPresent(CartDO::getRetailPrice, reqVO.getRetailPrice())
                .eqIfPresent(CartDO::getFreightPrice, reqVO.getFreightPrice())
                .likeIfPresent(CartDO::getCreateName, reqVO.getCreateName())
                .betweenIfPresent(CartDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CartDO::getId));
    }

}