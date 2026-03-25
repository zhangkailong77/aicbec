package com.srwasu.module.aliexpress.dal.mysql.goods;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.aliexpress.dal.dataobject.freighttemplate.AliExpFreightTemplateDO;
import com.srwasu.module.aliexpress.dal.dataobject.goods.AliExpGoodsDO;
import com.srwasu.module.aliexpress.enums.DictTypeConstants;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.aliexpress.controller.admin.goods.vo.*;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Objects;

/**
 * 速卖通-商品 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface AliExpGoodsMapper extends BaseMapperX<AliExpGoodsDO> {

    default PageResult<AliExpGoodsDO> selectPage(GoodsPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<AliExpGoodsDO>()
                .likeIfPresent(AliExpGoodsDO::getTitle, reqVO.getTitle())
                .eqIfPresent(AliExpGoodsDO::getImg, reqVO.getImg())
                .eqIfPresent(AliExpGoodsDO::getCreator, reqVO.getCreator())
                .eqIfPresent(AliExpGoodsDO::getUnit, reqVO.getUnit())
                .eqIfPresent(AliExpGoodsDO::getSaleType, reqVO.getSaleType())
                .eqIfPresent(AliExpGoodsDO::getInventoryReduceType, reqVO.getInventoryReduceType())
                .eqIfPresent(AliExpGoodsDO::getRetailPrice, reqVO.getRetailPrice())
                .eqIfPresent(AliExpGoodsDO::getTeamId, reqVO.getTeamId())
                .betweenIfPresent(AliExpGoodsDO::getDeliveryDate, reqVO.getDeliveryDate())
                .eqIfPresent(AliExpGoodsDO::getVideoUrl, reqVO.getVideoUrl())
                .eqIfPresent(AliExpGoodsDO::getVodeoCoverUrl, reqVO.getVodeoCoverUrl())
                .eqIfPresent(AliExpGoodsDO::getDescription, reqVO.getDescription())
                .eqIfPresent(AliExpGoodsDO::getWeight, reqVO.getWeight())
                .eqIfPresent(AliExpGoodsDO::getSize, reqVO.getSize())
                .eqIfPresent(AliExpGoodsDO::getPutAway, reqVO.getPutAway())
                .eqIfPresent(AliExpGoodsDO::getRecommend, reqVO.getRecommend())
                .eqIfPresent(AliExpGoodsDO::getFreightTemplateId, reqVO.getFreightTemplateId())
                .eqIfPresent(AliExpGoodsDO::getCategory, reqVO.getCategory())
                .eqIfPresent(AliExpGoodsDO::getSellNum, reqVO.getSellNum())
                .geIfPresent(AliExpGoodsDO::getCreateTime, reqVO.getStartTime())
                .likeIfPresent(AliExpGoodsDO::getCreateName, reqVO.getCreateName())
                // 是否删除为 否的
                .eqIfPresent(AliExpGoodsDO::getDeleted, DictTypeConstants.ZERO)
                .betweenIfPresent(AliExpGoodsDO::getCreateTime, reqVO.getCreateTime())
                .lt(Objects.nonNull(reqVO.getInventorySearch()) &&reqVO.getInventorySearch().equals(Integer.valueOf(1)),AliExpGoodsDO::getInventory,100)
                .between(Objects.nonNull(reqVO.getInventorySearch()) &&reqVO.getInventorySearch().equals(Integer.valueOf(2)),AliExpGoodsDO::getInventory,100,1000)
                .gt(Objects.nonNull(reqVO.getInventorySearch()) &&reqVO.getInventorySearch().equals(Integer.valueOf(3)),AliExpGoodsDO::getInventory,1000)
                .orderByDesc(AliExpGoodsDO::getId));
    }

    void batchDeleted(@Param("ids") List<String> ids);
}