package com.srwasu.module.aliexpress.service.imagebank.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
import com.srwasu.module.aliexpress.service.imagebank.ImageBankGroupService;
import com.srwasu.module.system.api.user.AdminUserApi;
import com.srwasu.module.system.api.user.dto.AdminUserRespDTO;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.lang.reflect.Array;
import java.util.*;

import com.srwasu.module.aliexpress.controller.admin.imagebank.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.imagebank.ImageBankGroupDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.aliexpress.dal.mysql.imagebank.ImageBankGroupMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.aliexpress.enums.ErrorCodeConstants.*;

/**
 * 速卖通-图片银行-分组 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class ImageBankGroupServiceImpl implements ImageBankGroupService {

    @Resource
    private ImageBankGroupMapper imageBankGroupMapper;
    @Resource
    private AdminUserApi adminUserApi;

    @Override
    public Long createImageBankGroup(ImageBankGroupSaveReqVO createReqVO) {
        AdminUserRespDTO user = adminUserApi.getUser(SecurityFrameworkUtils.getLoginUserId());
        // 插入
        ImageBankGroupDO imageBankGroup = BeanUtils.toBean(createReqVO, ImageBankGroupDO.class);
        imageBankGroup.setCreateName(user.getNickname());
        imageBankGroup.setCreator(user.getId().toString());

        Long count = imageBankGroupMapper.selectCount(Wrappers.<ImageBankGroupDO>lambdaQuery().eq(ImageBankGroupDO::getGroupName, imageBankGroup.getGroupName()).eq(ImageBankGroupDO::getCreator, imageBankGroup.getCreator()));
        if (count > 0) {
            throw exception(IMAGE_BANK_GROUP_EXISTS);
        }
        imageBankGroupMapper.insert(imageBankGroup);
        // 返回
        return imageBankGroup.getId();
    }

    @Override
    public void updateImageBankGroup(ImageBankGroupSaveReqVO updateReqVO) {
        // 校验存在
        validateImageBankGroupExists(updateReqVO.getId());
        // 更新
        ImageBankGroupDO updateObj = BeanUtils.toBean(updateReqVO, ImageBankGroupDO.class);
        updateObj.setUpdater(SecurityFrameworkUtils.getLoginUserId().toString());

        Long count = imageBankGroupMapper.selectCount(Wrappers.<ImageBankGroupDO>lambdaQuery().eq(ImageBankGroupDO::getGroupName, updateObj.getGroupName()).eq(ImageBankGroupDO::getCreator, updateObj.getCreator()).ne(ImageBankGroupDO::getId,updateReqVO.getId()));
        if (count > 0) {
            throw exception(IMAGE_BANK_GROUP_EXISTS);
        }
        imageBankGroupMapper.updateById(updateObj);
    }

    @Override
    public void deleteImageBankGroup(Long id) {
        // 校验存在
        validateImageBankGroupExists(id);
        // 删除
        imageBankGroupMapper.deleteBatch(Arrays.asList(id.toString()));
    }

    private void validateImageBankGroupExists(Long id) {
        if (imageBankGroupMapper.selectById(id) == null) {
            throw exception(IMAGE_BANK_GROUP_NOT_EXISTS);
        }
    }

    @Override
    public ImageBankGroupDO getImageBankGroup(Long id) {
        return imageBankGroupMapper.selectById(id);
    }

    @Override
    public PageResult<ImageBankGroupDO> getImageBankGroupPage(ImageBankGroupPageReqVO pageReqVO) {
        pageReqVO.setCreate(SecurityFrameworkUtils.getLoginUserId());
        return imageBankGroupMapper.selectPage(pageReqVO);
    }

    @Override
    public List<ImageBankGroupDO> queryAll() {
        return imageBankGroupMapper.selectList(new QueryWrapper<ImageBankGroupDO>().eq("creator",SecurityFrameworkUtils.getLoginUserId()).eq("deleted","0"));
    }

}