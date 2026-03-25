package com.srwasu.module.aliexpress.dal.mysql.imagebank;

import java.util.*;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.aliexpress.dal.dataobject.imagebank.ImageBankGroupDO;
import com.srwasu.module.aliexpress.enums.DictTypeConstants;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.aliexpress.controller.admin.imagebank.vo.*;
import org.apache.ibatis.annotations.Param;

/**
 * 速卖通-图片银行-分组 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface ImageBankGroupMapper extends BaseMapperX<ImageBankGroupDO> {

    default PageResult<ImageBankGroupDO> selectPage(ImageBankGroupPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ImageBankGroupDO>()
                .eq(ImageBankGroupDO::getDeleted, DictTypeConstants.ZERO)
                .eqIfPresent(ImageBankGroupDO::getCreator,reqVO.getCreate())
                .likeIfPresent(ImageBankGroupDO::getGroupName, reqVO.getGroupName())
                .likeIfPresent(ImageBankGroupDO::getCreateName, reqVO.getCreateName())
                .betweenIfPresent(ImageBankGroupDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ImageBankGroupDO::getId));
    }

    void deleteBatch(@Param("ids") List<String> id);
}