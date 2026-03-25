package com.srwasu.module.race.dal.mysql.banners;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.race.controller.admin.banners.vo.BannersPageReqVO;
import com.srwasu.module.race.dal.dataobject.banners.BannersDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * banner表	 Mapper
 *
 * @author 评委2
 */
@Mapper
public interface BannersMapper extends BaseMapperX<BannersDO> {

    default PageResult<BannersDO> selectPage(BannersPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<BannersDO>()
                .eqIfPresent(BannersDO::getUrl, reqVO.getUrl())
                .betweenIfPresent(BannersDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(BannersDO::getId));
    }

}