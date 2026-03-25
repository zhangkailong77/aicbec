package com.srwasu.module.tiktok.dal.mysql.categoryapplicationdetail;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.tiktok.controller.admin.categoryapplicationdetail.vo.CategoryApplicationDetailPageReqVO;
import com.srwasu.module.tiktok.dal.dataobject.categoryapplicationdetail.CategoryApplicationDetailDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * tiktok商品分类资质申请详细 Mapper
 *
 * @author 管理员账号
 */
@Mapper
public interface CategoryApplicationDetailMapper extends BaseMapperX<CategoryApplicationDetailDO> {

    default PageResult<CategoryApplicationDetailDO> selectPage(CategoryApplicationDetailPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CategoryApplicationDetailDO>()
                .eqIfPresent(CategoryApplicationDetailDO::getSsm, reqVO.getSsm())
                .betweenIfPresent(CategoryApplicationDetailDO::getSsmEndTime, reqVO.getSsmEndTime())
                .eqIfPresent(CategoryApplicationDetailDO::getPowerAttorney, reqVO.getPowerAttorney())
                .betweenIfPresent(CategoryApplicationDetailDO::getPEndTime, reqVO.getPEndTime())
                .eqIfPresent(CategoryApplicationDetailDO::getInvoice, reqVO.getInvoice())
                .eqIfPresent(CategoryApplicationDetailDO::getCertification, reqVO.getCertification())
                .eqIfPresent(CategoryApplicationDetailDO::getStatus, reqVO.getStatus())
                .likeIfPresent(CategoryApplicationDetailDO::getCategoryName, reqVO.getCategoryName())
                .likeIfPresent(CategoryApplicationDetailDO::getCreateName, reqVO.getCreateName())
                .betweenIfPresent(CategoryApplicationDetailDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(CategoryApplicationDetailDO::getCategoryId, reqVO.getCategoryId())
                .eqIfPresent(CategoryApplicationDetailDO::getTitle, reqVO.getTitle())
                .orderByDesc(CategoryApplicationDetailDO::getId));
    }

}