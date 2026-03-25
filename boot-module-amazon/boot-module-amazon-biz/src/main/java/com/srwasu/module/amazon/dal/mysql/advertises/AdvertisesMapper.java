package com.srwasu.module.amazon.dal.mysql.advertises;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.amazon.controller.admin.advertises.vo.AdvertisesPageReqVO;
import com.srwasu.module.amazon.dal.dataobject.advertises.AdvertisesDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 广告 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface AdvertisesMapper extends BaseMapperX<AdvertisesDO> {

    default PageResult<AdvertisesDO> selectPage(AdvertisesPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<AdvertisesDO>()
                .likeIfPresent(AdvertisesDO::getTitle, reqVO.getTitle())
//                .betweenIfPresent(AdvertisesDO::getStartTime, reqVO.getStartTime())
//                .betweenIfPresent(AdvertisesDO::getEndTime, reqVO.getEndTime())
                .eqIfPresent(AdvertisesDO::getDailyBudget, reqVO.getDailyBudget())
                .eqIfPresent(AdvertisesDO::getPosition, reqVO.getPosition())
                .eqIfPresent(AdvertisesDO::getSellerId, reqVO.getSellerId())
                .likeIfPresent(AdvertisesDO::getGroupName, reqVO.getGroupName())
                .eqIfPresent(AdvertisesDO::getPrice, reqVO.getPrice())
                .betweenIfPresent(AdvertisesDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(AdvertisesDO::getKeyword, reqVO.getKeyword())
                .eqIfPresent(AdvertisesDO::getType, reqVO.getType())
                .orderByDesc(AdvertisesDO::getId));
    }

}
