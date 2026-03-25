package com.srwasu.module.shopee.dal.mysql.message;

import java.util.*;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.shopee.dal.dataobject.message.MessageDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.shopee.controller.admin.message.vo.*;

/**
 * shopee-自动回复内容 Mapper
 *
 * @author 管理员账号
 */
@Mapper
public interface MessageMapper extends BaseMapperX<MessageDO> {

    default PageResult<MessageDO> selectPage(MessagePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<MessageDO>()
                .eqIfPresent(MessageDO::getSId, reqVO.getSId())
                .eqIfPresent(MessageDO::getOfflineMessage, reqVO.getOfflineMessage())
                .eqIfPresent(MessageDO::getPreperyMessage, reqVO.getPreperyMessage())
                .eqIfPresent(MessageDO::getSelectDay, reqVO.getSelectDay())
                .eqIfPresent(MessageDO::getHour, reqVO.getHour())
                .orderByDesc(MessageDO::getId));
    }

}