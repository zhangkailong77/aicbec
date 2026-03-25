package com.srwasu.module.shopee.dal.mysql.freight;

import java.util.*;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.shopee.dal.dataobject.freight.FreightDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.shopee.controller.admin.freight.vo.*;

/**
 * shopee-快递 Mapper
 *
 * @author 管理员账号
 */
@Mapper
public interface FreightMapper extends BaseMapperX<FreightDO> {

    default PageResult<FreightDO> selectPage(FreightPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<FreightDO>()
                .eqIfPresent(FreightDO::getSId, reqVO.getSId())
                .likeIfPresent(FreightDO::getName, reqVO.getName())
                .eqIfPresent(FreightDO::getDuring, reqVO.getDuring())
                .eqIfPresent(FreightDO::getDiscountBudget, reqVO.getDiscountBudget())
                .eqIfPresent(FreightDO::getChanel, reqVO.getChanel())
                .eqIfPresent(FreightDO::getValue, reqVO.getValue())
                .betweenIfPresent(FreightDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(FreightDO::getId));
    }

}