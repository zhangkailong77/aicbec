package com.srwasu.module.amazon.dal.mysql.returnpolicy;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.amazon.controller.admin.returnpolicy.vo.ReturnPolicyPageReqVO;
import com.srwasu.module.amazon.dal.dataobject.returnpolicy.ReturnPolicyDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 退货信息设置 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface ReturnPolicyMapper extends BaseMapperX<ReturnPolicyDO> {

    default PageResult<ReturnPolicyDO> selectPage(ReturnPolicyPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ReturnPolicyDO>()
                .eqIfPresent(ReturnPolicyDO::getEmailEnable, reqVO.getEmailEnable())
                .eqIfPresent(ReturnPolicyDO::getRule, reqVO.getRule())
                .eqIfPresent(ReturnPolicyDO::getCustomRma, reqVO.getCustomRma())
                .betweenIfPresent(ReturnPolicyDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ReturnPolicyDO::getId));
    }

}
