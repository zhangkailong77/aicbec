package com.srwasu.module.tiktok.dal.mysql.sellerapplication;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.tiktok.controller.admin.sellerapplication.vo.SellerApplicationPageReqVO;
import com.srwasu.module.tiktok.dal.dataobject.sellerapplication.SellerApplicationDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * tiktok卖家资质 Mapper
 *
 * @author 管理员账号
 */
@Mapper
public interface SellerApplicationMapper extends BaseMapperX<SellerApplicationDO> {

    default PageResult<SellerApplicationDO> selectPage(SellerApplicationPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SellerApplicationDO>()
                .likeIfPresent(SellerApplicationDO::getCompanyName, reqVO.getCompanyName())
                .eqIfPresent(SellerApplicationDO::getImgs, reqVO.getImgs())
                .betweenIfPresent(SellerApplicationDO::getEndTime, reqVO.getEndTime())
                .likeIfPresent(SellerApplicationDO::getNumber, reqVO.getNumber())
                .eqIfPresent(SellerApplicationDO::getSellerId, reqVO.getSellerId())
                .eqIfPresent(SellerApplicationDO::getType, reqVO.getType())
                .betweenIfPresent(SellerApplicationDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(SellerApplicationDO::getId));
    }

}