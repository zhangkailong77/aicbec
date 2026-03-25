package com.srwasu.module.aliexpress.dal.mysql.goods;

import java.util.*;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.aliexpress.dal.dataobject.goods.GoodsImgRefDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.aliexpress.controller.admin.goods.vo.*;
import org.apache.ibatis.annotations.Param;

/**
 * 速卖通-商品图片关联 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface GoodsImgRefMapper extends BaseMapperX<GoodsImgRefDO> {

    default PageResult<GoodsImgRefDO> selectPage(GoodsImgRefPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<GoodsImgRefDO>()
                .eqIfPresent(GoodsImgRefDO::getGoodsId, reqVO.getGoodsId())
                .eqIfPresent(GoodsImgRefDO::getFileId, reqVO.getFileId())
                .eqIfPresent(GoodsImgRefDO::getIsMain, reqVO.getIsMain())
                .likeIfPresent(GoodsImgRefDO::getCreateName, reqVO.getCreateName())
                .betweenIfPresent(GoodsImgRefDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(GoodsImgRefDO::getId));
    }

    String queryGoodsFirstImg(@Param("goodsId") String goodsId);

}