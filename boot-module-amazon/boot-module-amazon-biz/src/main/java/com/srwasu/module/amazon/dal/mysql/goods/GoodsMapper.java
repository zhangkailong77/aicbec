package com.srwasu.module.amazon.dal.mysql.goods;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.amazon.controller.admin.goods.vo.GoodsPageReqVO;
import com.srwasu.module.amazon.dal.dataobject.goods.GoodsDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 亚马逊库存商品 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface GoodsMapper extends BaseMapperX<GoodsDO> {

    default PageResult<GoodsDO> selectPage(GoodsPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<GoodsDO>()
//                .eqIfPresent(GoodsDO::getCategoryId, reqVO.getCategoryId())
                .eqIfPresent(GoodsDO::getMaxPrice, reqVO.getMaxPrice())
                .eqIfPresent(GoodsDO::getMinPrice, reqVO.getMinPrice())
                .eqIfPresent(GoodsDO::getFreightTemplateId, reqVO.getFreightTemplateId())
                .betweenIfPresent(GoodsDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(GoodsDO::getPrice, reqVO.getPrice())
                .eqIfPresent(GoodsDO::getGoodsStatus, reqVO.getGoodsStatus())
                .likeIfPresent(GoodsDO::getTitle, reqVO.getTitle())
                .eqIfPresent(GoodsDO::getSpuNumber, reqVO.getSpuNumber())
                .eqIfPresent(GoodsDO::getIsDelete, reqVO.getIsDelete())
                .eqIfPresent(GoodsDO::getSize, reqVO.getSize())
                .eqIfPresent(GoodsDO::getWeight, reqVO.getWeight())
                .betweenIfPresent(GoodsDO::getDeliveryDate, reqVO.getDeliveryDate())
                .eqIfPresent(GoodsDO::getStock, reqVO.getStock())
                .eqIfPresent(GoodsDO::getSellerId, reqVO.getSellerId())
                .eqIfPresent(GoodsDO::getAgreement, reqVO.getAgreement())
                .eqIfPresent(GoodsDO::getMaxOrderNum, reqVO.getMaxOrderNum())
                .eqIfPresent(GoodsDO::getPostPrice, reqVO.getPostPrice())
                .orderByDesc(GoodsDO::getId));

    }

}
