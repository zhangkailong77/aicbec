package com.srwasu.module.amazon.dal.mysql.spuimages;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.amazon.controller.admin.spuimages.vo.SpuImagesPageReqVO;
import com.srwasu.module.amazon.dal.dataobject.spuimages.SpuImagesDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 商品图片 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface SpuImagesMapper extends BaseMapperX<SpuImagesDO> {

    default PageResult<SpuImagesDO> selectPage(SpuImagesPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SpuImagesDO>()
                .eqIfPresent(SpuImagesDO::getSpuId, reqVO.getSpuId())
                .likeIfPresent(SpuImagesDO::getName, reqVO.getName())
                .eqIfPresent(SpuImagesDO::getImgUrl, reqVO.getImgUrl())
                .betweenIfPresent(SpuImagesDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(SpuImagesDO::getId));
    }

}
