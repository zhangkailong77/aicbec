package com.srwasu.module.tiktok.dal.mysql.categoryapplication;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.tiktok.controller.admin.categoryapplication.vo.CategoryApplicationPageReqVO;
import com.srwasu.module.tiktok.dal.dataobject.categoryapplication.CategoryApplicationDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * tiktok商品分类资质申请 Mapper
 *
 * @author 管理员账号
 */
@Mapper
public interface CategoryApplicationMapper extends BaseMapperX<CategoryApplicationDO> {

    default PageResult<CategoryApplicationDO> selectPage(CategoryApplicationPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CategoryApplicationDO>()
                .eqIfPresent(CategoryApplicationDO::getSsm, reqVO.getSsm())
                .betweenIfPresent(CategoryApplicationDO::getSsmEndTime, reqVO.getSsmEndTime())
                .eqIfPresent(CategoryApplicationDO::getPowerAttorney, reqVO.getPowerAttorney())
                .betweenIfPresent(CategoryApplicationDO::getPEndTime, reqVO.getPEndTime())
                .eqIfPresent(CategoryApplicationDO::getInvoice, reqVO.getInvoice())
                .eqIfPresent(CategoryApplicationDO::getCertification, reqVO.getCertification())
                .eqIfPresent(CategoryApplicationDO::getStatus, reqVO.getStatus())
                .eqIfPresent(CategoryApplicationDO::getSellerId, reqVO.getSellerId())
                .likeIfPresent(CategoryApplicationDO::getCategoryName, reqVO.getCategoryName())
                .likeIfPresent(CategoryApplicationDO::getCreateName, reqVO.getCreateName())
                .betweenIfPresent(CategoryApplicationDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CategoryApplicationDO::getId));
    }

}