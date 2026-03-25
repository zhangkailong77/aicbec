package com.srwasu.module.shopee.service.message;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.srwasu.module.shopee.utils.ShopeeUserUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import com.srwasu.module.shopee.controller.admin.message.vo.*;
import com.srwasu.module.shopee.dal.dataobject.message.MessageDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.shopee.dal.mysql.message.MessageMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;


/**
 * shopee-自动回复内容 Service 实现类
 *
 * @author 管理员账号
 */
@Service
@Validated
public class MessageServiceImpl implements MessageService {

    @Resource
    private MessageMapper messageMapper;

    @Autowired
    private ShopeeUserUtil userUtil;

    @Override
    public Long createMessage(MessageSaveReqVO createReqVO) {
        // 插入
        MessageDO message = BeanUtils.toBean(createReqVO, MessageDO.class);
        messageMapper.insert(message);
        // 返回
        return message.getId();
    }

    @Override
    public void updateMessage(MessageSaveReqVO updateReqVO) {
        // 校验存在
        validateMessageExists(updateReqVO.getId());
        // 更新
        MessageDO updateObj = BeanUtils.toBean(updateReqVO, MessageDO.class);
        messageMapper.updateById(updateObj);
    }

    @Override
    public void deleteMessage(Long id) {
        // 校验存在
        validateMessageExists(id);
        // 删除
        messageMapper.deleteById(id);
    }

    private void validateMessageExists(Long id) {
//        if (messageMapper.selectById(id) == null) {
//            throw exception(MESSAGE_NOT_EXISTS);
//        }
    }

    @Override
    public MessageDO getMessage(Long id) {
        return messageMapper.selectById(id);
    }

    @Override
    public PageResult<MessageDO> getMessagePage(MessagePageReqVO pageReqVO) {
        return messageMapper.selectPage(pageReqVO);
    }

    @Override
    public MessageDO getMessageData(long sid) {
        MessageDO messageDO = messageMapper.selectOne(
                Wrappers.<MessageDO>lambdaQuery()
                        .eq(MessageDO::getSId, sid)
                        .last("LIMIT 1")
        );
        return messageDO;
    }

}