package com.srwasu.module.amazon.dal.mysql.goodsadvertises;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.amazon.controller.admin.goodsadvertises.vo.GoodsAdvertisesPageReqVO;
import com.srwasu.module.amazon.dal.dataobject.goodsadvertises.GoodsAdvertisesDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 广告_商品关联 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface GoodsAdvertisesMapper extends BaseMapperX<GoodsAdvertisesDO> {

    default PageResult<GoodsAdvertisesDO> selectPage(GoodsAdvertisesPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<GoodsAdvertisesDO>()
                .eqIfPresent(GoodsAdvertisesDO::getGoodsTitle, reqVO.getGoodsTitle())
                .eqIfPresent(GoodsAdvertisesDO::getGoodsPrice, reqVO.getGoodsPrice())
                .eqIfPresent(GoodsAdvertisesDO::getGoodsImg, reqVO.getGoodsImg())
                .eqIfPresent(GoodsAdvertisesDO::getGoodsStock, reqVO.getGoodsStock())
                .eqIfPresent(GoodsAdvertisesDO::getRefAdvertiseId, reqVO.getRefAdvertiseId())
                .betweenIfPresent(GoodsAdvertisesDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(GoodsAdvertisesDO::getId));
    }

}
