package com.srwasu.module.tiktok.dal.mysql.productbundles;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.tiktok.controller.admin.productbundles.vo.ProductBundlesPageReqVO;
import com.srwasu.module.tiktok.dal.dataobject.productbundles.ProductBundlesDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * tiktok产品捆绑包 Mapper
 *
 * @author 管理员账号
 */
@Mapper
public interface ProductBundlesMapper extends BaseMapperX<ProductBundlesDO> {

    default PageResult<ProductBundlesDO> selectPage(ProductBundlesPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProductBundlesDO>()
                .likeIfPresent(ProductBundlesDO::getTitle, reqVO.getTitle())
                .eqIfPresent(ProductBundlesDO::getProductIds, reqVO.getProductIds())
                .eqIfPresent(ProductBundlesDO::getSellerId, reqVO.getSellerId())
                .eqIfPresent(ProductBundlesDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(ProductBundlesDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ProductBundlesDO::getId));
    }

}