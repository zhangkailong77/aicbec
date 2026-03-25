package com.srwasu.module.aliexpress.dal.mysql.coupon;

import java.util.*;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.aliexpress.controller.admin.buyerinfo.vo.BuyerInfoRespVO;
import com.srwasu.module.aliexpress.dal.dataobject.coupon.CouponGoodsRefDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.aliexpress.controller.admin.coupon.vo.*;
import org.apache.ibatis.annotations.Param;

/**
 * 速卖通-优惠券-商品关联 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface CouponGoodsRefMapper extends BaseMapperX<CouponGoodsRefDO> {

    default PageResult<CouponGoodsRefDO> selectPage(CouponGoodsRefPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CouponGoodsRefDO>()
                .eqIfPresent(CouponGoodsRefDO::getGoodsId, reqVO.getGoodsId())
                .eqIfPresent(CouponGoodsRefDO::getCouponId, reqVO.getCouponId())
                .likeIfPresent(CouponGoodsRefDO::getCreateName, reqVO.getCreateName())
                .betweenIfPresent(CouponGoodsRefDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CouponGoodsRefDO::getId));
    }

    Page<CouponGoodsRefRespVO> getCouponGoods(IPage<CouponGoodsRefRespVO> mpPage, @Param("dto") CouponPageReqVO pageReqVO);

    Page<BuyerInfoRespVO> getCouponUsers(IPage<BuyerInfoRespVO> mpPage, @Param("dto") CouponPageReqVO pageReqVO);
}