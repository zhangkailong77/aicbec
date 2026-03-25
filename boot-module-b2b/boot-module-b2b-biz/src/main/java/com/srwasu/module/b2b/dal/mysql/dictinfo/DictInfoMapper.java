package com.srwasu.module.b2b.dal.mysql.dictinfo;

import java.util.*;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.b2b.dal.dataobject.dictinfo.DictInfoDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.b2b.controller.admin.dictinfo.vo.*;

/**
 * b2b -字典值 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface DictInfoMapper extends BaseMapperX<DictInfoDO> {

    default PageResult<DictInfoDO> selectPage(DictInfoPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<DictInfoDO>()
                .likeIfPresent(DictInfoDO::getName, reqVO.getName())
                .likeIfPresent(DictInfoDO::getEnglishName, reqVO.getEnglishName())
                .eqIfPresent(DictInfoDO::getType, reqVO.getType())
//                .betweenIfPresent(DictInfoDO::getAddTime, reqVO.getAddTime())
                .orderByDesc(DictInfoDO::getId));
    }

}