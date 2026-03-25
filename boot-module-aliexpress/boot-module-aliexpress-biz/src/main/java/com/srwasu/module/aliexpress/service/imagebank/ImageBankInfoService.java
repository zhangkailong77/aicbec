package com.srwasu.module.aliexpress.service.imagebank;

import java.util.*;

import com.srwasu.module.aliexpress.controller.admin.imagebank.vo.ImageBankInfoSaveReqVO;

import com.srwasu.module.aliexpress.controller.admin.imagebank.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.imagebank.ImageBankInfoDO;
import com.srwasu.framework.common.pojo.PageResult;

import javax.validation.Valid;

/**
 * 速卖通-图片银行-详情 Service 接口
 *
 * @author BOOT源码
 */
public interface ImageBankInfoService {

    /**
     * 创建速卖通-图片银行-详情
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Boolean createImageBankInfo(@Valid List<ImageBankInfoSaveReqVO> createReqVO);

    /**
     * 更新速卖通-图片银行-详情
     *
     * @param updateReqVO 更新信息
     */
    void updateImageBankInfo(@Valid ImageBankInfoSaveReqVO updateReqVO);

    /**
     * 删除速卖通-图片银行-详情
     *
     * @param id 编号
     */
    void deleteImageBankInfo(Long id);

    /**
     * 获得速卖通-图片银行-详情
     *
     * @param id 编号
     * @return 速卖通-图片银行-详情
     */
    ImageBankInfoDO getImageBankInfo(Long id);

    /**
     * 获得速卖通-图片银行-详情分页
     *
     * @param pageReqVO 分页查询
     * @return 速卖通-图片银行-详情分页
     */
    PageResult<ImageBankInfoDO> getImageBankInfoPage(ImageBankInfoPageReqVO pageReqVO);

    void deleteBatch(List<String> ids);
}