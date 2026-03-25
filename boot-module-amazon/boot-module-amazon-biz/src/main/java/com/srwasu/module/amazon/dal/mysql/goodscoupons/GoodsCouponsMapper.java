package com.srwasu.module.amazon.dal.mysql.goodscoupons;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.amazon.controller.admin.goodscoupons.vo.GoodsCouponsPageReqVO;
import com.srwasu.module.amazon.dal.dataobject.goodscoupons.GoodsCouponsDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 优惠券_商品关联 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface GoodsCouponsMapper extends BaseMapperX<GoodsCouponsDO> {

    default PageResult<GoodsCouponsDO> selectPage(GoodsCouponsPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<GoodsCouponsDO>()
                .eqIfPresent(GoodsCouponsDO::getGoodsTitle, reqVO.getGoodsTitle())
                .eqIfPresent(GoodsCouponsDO::getGoodsPrice, reqVO.getGoodsPrice())
                .eqIfPresent(GoodsCouponsDO::getGoodsImg, reqVO.getGoodsImg())
                .eqIfPresent(GoodsCouponsDO::getGoodsStock, reqVO.getGoodsStock())
                .eqIfPresent(GoodsCouponsDO::getRefCouponId, reqVO.getRefCouponId())
                .betweenIfPresent(GoodsCouponsDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(GoodsCouponsDO::getId));
    }

}
