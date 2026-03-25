package com.srwasu.module.shopee.service.message;

import java.util.*;
import javax.validation.Valid;
import com.srwasu.module.shopee.controller.admin.message.vo.*;
import com.srwasu.module.shopee.dal.dataobject.message.MessageDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

/**
 * shopee-自动回复内容 Service 接口
 *
 * @author 管理员账号
 */
public interface MessageService {

    /**
     * 创建shopee-自动回复内容
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createMessage(@Valid MessageSaveReqVO createReqVO);

    /**
     * 更新shopee-自动回复内容
     *
     * @param updateReqVO 更新信息
     */
    void updateMessage(@Valid MessageSaveReqVO updateReqVO);

    /**
     * 删除shopee-自动回复内容
     *
     * @param id 编号
     */
    void deleteMessage(Long id);

    /**
     * 获得shopee-自动回复内容
     *
     * @param id 编号
     * @return shopee-自动回复内容
     */
    MessageDO getMessage(Long id);

    /**
     * 获得shopee-自动回复内容分页
     *
     * @param pageReqVO 分页查询
     * @return shopee-自动回复内容分页
     */
    PageResult<MessageDO> getMessagePage(MessagePageReqVO pageReqVO);


    MessageDO getMessageData(long sid);

}