package com.srwasu.module.aliexpress.dal.mysql.imagebank;

import java.util.*;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.aliexpress.dal.dataobject.imagebank.ImageBankInfoDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.aliexpress.controller.admin.imagebank.vo.*;

/**
 * 速卖通-图片银行-详情 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface ImageBankInfoMapper extends BaseMapperX<ImageBankInfoDO> {

    default PageResult<ImageBankInfoDO> selectPage(ImageBankInfoPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ImageBankInfoDO>()
                .likeIfPresent(ImageBankInfoDO::getName, reqVO.getName())
                .eqIfPresent(ImageBankInfoDO::getUrl, reqVO.getUrl())
                .eqIfPresent(ImageBankInfoDO::getCreator, reqVO.getCreater())
                .eqIfPresent(ImageBankInfoDO::getGroupId, reqVO.getGroupId())
                .likeIfPresent(ImageBankInfoDO::getCreateName, reqVO.getCreateName())
                .betweenIfPresent(ImageBankInfoDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ImageBankInfoDO::getId));
    }

}