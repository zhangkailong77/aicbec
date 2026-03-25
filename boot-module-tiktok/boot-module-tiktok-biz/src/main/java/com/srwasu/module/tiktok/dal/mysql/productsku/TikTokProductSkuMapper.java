package com.srwasu.module.tiktok.dal.mysql.productsku;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.tiktok.dal.dataobject.productsku.TikTokProductSkuDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.tiktok.controller.admin.productsku.vo.*;
import org.apache.ibatis.annotations.Param;

/**
 * 商品SKU Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface TikTokProductSkuMapper extends BaseMapperX<TikTokProductSkuDO> {

    default PageResult<TikTokProductSkuDO> selectPage(TikTokProductSkuPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TikTokProductSkuDO>()
                .eqIfPresent(TikTokProductSkuDO::getSpecOptions, reqVO.getSpecOptions())
                .eqIfPresent(TikTokProductSkuDO::getRetailPrice, reqVO.getRetailPrice())
                .eqIfPresent(TikTokProductSkuDO::getQuantity, reqVO.getQuantity())
                .eqIfPresent(TikTokProductSkuDO::getProductId, reqVO.getProductId())
                .likeIfPresent(TikTokProductSkuDO::getCreateName, reqVO.getCreateName())
                .betweenIfPresent(TikTokProductSkuDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(TikTokProductSkuDO::getId));
    }
    IPage<TikTokProductSkuRespVO> queryProdectSkuPage(IPage page,@Param("reqVo") TikTokProductSkuPageReqVO reqVO);

}