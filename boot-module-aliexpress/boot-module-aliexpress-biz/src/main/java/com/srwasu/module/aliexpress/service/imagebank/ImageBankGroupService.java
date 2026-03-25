package com.srwasu.module.aliexpress.service.imagebank;

import java.util.*;
import com.srwasu.module.aliexpress.controller.admin.imagebank.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.imagebank.ImageBankGroupDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

import javax.validation.Valid;

/**
 * 速卖通-图片银行-分组 Service 接口
 *
 * @author BOOT源码
 */
public interface ImageBankGroupService {

    /**
     * 创建速卖通-图片银行-分组
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createImageBankGroup(@Valid ImageBankGroupSaveReqVO createReqVO);

    /**
     * 更新速卖通-图片银行-分组
     *
     * @param updateReqVO 更新信息
     */
    void updateImageBankGroup(@Valid ImageBankGroupSaveReqVO updateReqVO);

    /**
     * 删除速卖通-图片银行-分组
     *
     * @param id 编号
     */
    void deleteImageBankGroup(Long id);

    /**
     * 获得速卖通-图片银行-分组
     *
     * @param id 编号
     * @return 速卖通-图片银行-分组
     */
    ImageBankGroupDO getImageBankGroup(Long id);

    /**
     * 获得速卖通-图片银行-分组分页
     *
     * @param pageReqVO 分页查询
     * @return 速卖通-图片银行-分组分页
     */
    PageResult<ImageBankGroupDO> getImageBankGroupPage(ImageBankGroupPageReqVO pageReqVO);

    List<ImageBankGroupDO> queryAll();
}