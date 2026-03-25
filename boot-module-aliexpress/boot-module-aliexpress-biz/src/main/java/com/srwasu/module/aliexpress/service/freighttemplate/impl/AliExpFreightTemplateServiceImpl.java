package com.srwasu.module.aliexpress.service.freighttemplate.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
import com.srwasu.module.aliexpress.dal.dataobject.goods.AliExpGoodsDO;
import com.srwasu.module.aliexpress.dal.mysql.sellerinfo.SellerInfoMapper;
import com.srwasu.module.aliexpress.enums.DictTypeConstants;
import com.srwasu.module.aliexpress.service.freighttemplate.AliExpFreightTemplateService;
import com.srwasu.module.system.api.user.AdminUserApi;
import com.srwasu.module.system.api.user.dto.AdminUserRespDTO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import com.srwasu.module.aliexpress.controller.admin.freighttemplate.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.freighttemplate.AliExpFreightTemplateDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.aliexpress.dal.mysql.freighttemplate.AliExpFreightTemplateMapper;

import javax.annotation.Resource;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.aliexpress.enums.ErrorCodeConstants.*;

/**
 * 速卖通-物流模板 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class AliExpFreightTemplateServiceImpl implements AliExpFreightTemplateService {

    @Resource
    private AliExpFreightTemplateMapper aliExpFreightTemplateMapper;
    @Resource
    private AdminUserApi adminUserApi;
    @Resource
    private SellerInfoMapper sellerInfoMapper;

    @Override
    public Integer createFreightTemplate(AliExpFreightTemplateSaveReqVO createReqVO) {
        AdminUserRespDTO user = adminUserApi.getUser(SecurityFrameworkUtils.getLoginUserId());
        if (user.getDeptId()!=101){
            createReqVO.setTeamId(sellerInfoMapper.selectTeamId(user.getId()));
        }
        // 插入
        AliExpFreightTemplateDO freightTemplate = BeanUtils.toBean(createReqVO, AliExpFreightTemplateDO.class);
        freightTemplate.setCreateName(user.getNickname());
        freightTemplate.setIsDefault(0);
        freightTemplate.setCreator(user.getId().toString());

        aliExpFreightTemplateMapper.insert(freightTemplate);
        // 返回
        return freightTemplate.getId();
    }

    @Override
    public void updateFreightTemplate(AliExpFreightTemplateSaveReqVO updateReqVO) {
        // 校验存在
        validateFreightTemplateExists(updateReqVO.getId());
        // 更新
        AliExpFreightTemplateDO updateObj = BeanUtils.toBean(updateReqVO, AliExpFreightTemplateDO.class);
        updateObj.setUpdater(SecurityFrameworkUtils.getLoginUserId().toString());
        aliExpFreightTemplateMapper.updateById(updateObj);
    }

    @Override
    public void deleteFreightTemplate(Integer id) {
        // 校验存在
        validateFreightTemplateExists(id);
        // 删除
        aliExpFreightTemplateMapper.deleteById(id);
    }

    private void validateFreightTemplateExists(Integer id) {
        if (aliExpFreightTemplateMapper.selectById(id) == null) {
            throw exception(FREIGHT_TEMPLATE_NOT_EXISTS);
        }
    }

    @Override
    public AliExpFreightTemplateDO getFreightTemplate(Integer id) {
        return aliExpFreightTemplateMapper.selectById(id);
    }

    @Override
    public List<AliExpFreightTemplateRespVO> queryFreightTemplates() {
        AdminUserRespDTO user=adminUserApi.getUser(SecurityFrameworkUtils.getLoginUserId());
        List<AliExpFreightTemplateDO> aliExpFreightTemplateDOS;
        if (user.getDeptId()!=101) {
            Date startTime = sellerInfoMapper.getStartTimeByUid(user.getId());
            aliExpFreightTemplateDOS = aliExpFreightTemplateMapper.selectList(new LambdaQueryWrapper<AliExpFreightTemplateDO>()
                    .select(AliExpFreightTemplateDO::getId, AliExpFreightTemplateDO::getExpressCnhName, AliExpFreightTemplateDO::getExpressEngName, AliExpFreightTemplateDO::getName)
                    .eq(AliExpFreightTemplateDO::getDeleted, DictTypeConstants.ZERO)
                    .eq(AliExpFreightTemplateDO::getTeamId, sellerInfoMapper.selectTeamId(user.getId()))
                    .ge(startTime != null, AliExpFreightTemplateDO::getCreateTime, startTime)
            );
        }else {
            aliExpFreightTemplateDOS = aliExpFreightTemplateMapper.selectList(new LambdaQueryWrapper<AliExpFreightTemplateDO>()
                    .select(AliExpFreightTemplateDO::getId, AliExpFreightTemplateDO::getExpressCnhName, AliExpFreightTemplateDO::getExpressEngName, AliExpFreightTemplateDO::getName)
                    .eq(AliExpFreightTemplateDO::getDeleted, DictTypeConstants.ZERO)
                    .eq(AliExpFreightTemplateDO::getCreator, user.getId())
            );
        }
        return BeanUtils.toBean(aliExpFreightTemplateDOS, AliExpFreightTemplateRespVO.class);

    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean freightSetDefault(Integer id, Integer defaultStr) {
        // 校验存在
        validateFreightTemplateExists(id);
        if (defaultStr.toString().equals(DictTypeConstants.ONE)) {
            aliExpFreightTemplateMapper.update(null, Wrappers.<AliExpFreightTemplateDO>lambdaUpdate().set(AliExpFreightTemplateDO::getIsDefault, 0).eq(AliExpFreightTemplateDO::getCreator,SecurityFrameworkUtils.getLoginUserId()).eq(AliExpFreightTemplateDO::getIsDefault, 1));
        }
        // 当前模板设为默认
        int update = aliExpFreightTemplateMapper.update(null, Wrappers.<AliExpFreightTemplateDO>lambdaUpdate().set(AliExpFreightTemplateDO::getIsDefault, defaultStr).eq(AliExpFreightTemplateDO::getId, id));
        return update > 0;
    }

    @Override
    public PageResult<AliExpFreightTemplateDO> getFreightTemplatePage(AliExpFreightTemplatePageReqVO pageReqVO) {
        AdminUserRespDTO user=adminUserApi.getUser(SecurityFrameworkUtils.getLoginUserId());
        if (user.getDeptId()==101){
            pageReqVO.setTeamId(sellerInfoMapper.selectTeamId(user.getId()));
        }else{
            Date startTime = sellerInfoMapper.getStartTimeByUid(user.getId());
            if (startTime!=null){
                pageReqVO.setStartTime(startTime);
            }
            pageReqVO.setCreator(user.getId());
        }

        return aliExpFreightTemplateMapper.selectPage(pageReqVO);
    }

}