package com.srwasu.module.aliexpress.service.imagebank.impl;

import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
import com.srwasu.module.aliexpress.service.imagebank.ImageBankInfoService;
import com.srwasu.module.system.api.user.AdminUserApi;
import com.srwasu.module.system.api.user.dto.AdminUserRespDTO;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.*;

import com.srwasu.module.aliexpress.controller.admin.imagebank.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.imagebank.ImageBankInfoDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.aliexpress.dal.mysql.imagebank.ImageBankInfoMapper;

import javax.annotation.Resource;
import javax.validation.Valid;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.aliexpress.enums.ErrorCodeConstants.*;

/**
 * 速卖通-图片银行-详情 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class ImageBankInfoServiceImpl implements ImageBankInfoService {

    @Resource
    private ImageBankInfoMapper imageBankInfoMapper;
    @Resource
    private AdminUserApi adminUserApi;

    @Override
    public Boolean createImageBankInfo(@Valid List<ImageBankInfoSaveReqVO> createReqVO) {
        AdminUserRespDTO user = adminUserApi.getUser(SecurityFrameworkUtils.getLoginUserId());
        // 插入
        List<ImageBankInfoDO> imageBankInfo = BeanUtils.toBean(createReqVO, ImageBankInfoDO.class);
        imageBankInfo.forEach(item->{
            item.setCreator(user.getId().toString());
            item.setCreateName(user.getNickname());
        });
        // 返回
        return imageBankInfoMapper.insertBatch(imageBankInfo);
    }

    @Override
    public void updateImageBankInfo(ImageBankInfoSaveReqVO updateReqVO) {
        // 校验存在
        validateImageBankInfoExists(updateReqVO.getId());
        AdminUserRespDTO user = adminUserApi.getUser(SecurityFrameworkUtils.getLoginUserId());
        // 更新
        ImageBankInfoDO updateObj = BeanUtils.toBean(updateReqVO, ImageBankInfoDO.class);
        updateObj.setUpdater(user.getId().toString());
        imageBankInfoMapper.updateById(updateObj);
    }

    @Override
    public void deleteImageBankInfo(Long id) {
        // 校验存在
        validateImageBankInfoExists(id);
        // 删除
        imageBankInfoMapper.deleteById(id);
    }

    private void validateImageBankInfoExists(Long id) {
        if (imageBankInfoMapper.selectById(id) == null) {
            throw exception(IMAGE_BANK_INFO_NOT_EXISTS);
        }
    }

    @Override
    public void deleteBatch(List<String> ids) {
        imageBankInfoMapper.deleteBatchIds(ids);
    }

    @Override
    public ImageBankInfoDO getImageBankInfo(Long id) {
        return imageBankInfoMapper.selectById(id);
    }

    @Override
    public PageResult<ImageBankInfoDO> getImageBankInfoPage(ImageBankInfoPageReqVO pageReqVO) {
        pageReqVO.setCreater(SecurityFrameworkUtils.getLoginUserId());
        return imageBankInfoMapper.selectPage(pageReqVO);
    }

}