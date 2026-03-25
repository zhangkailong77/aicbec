package com.srwasu.module.tiktok.service.brandapplication;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.module.tiktok.controller.admin.brandapplication.vo.BrandApplicationPageReqVO;
import com.srwasu.module.tiktok.controller.admin.brandapplication.vo.BrandApplicationSaveReqVO;
import com.srwasu.module.tiktok.dal.dataobject.brandapplication.BrandApplicationDO;
import com.srwasu.module.tiktok.dal.mysql.brandapplication.BrandApplicationMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.tiktok.enums.ErrorCodeConstants.BRAND_APPLICATION_NOT_EXISTS;

/**
 * tiktok品牌授权申请 Service 实现类
 *
 * @author 管理员账号
 */
@Service
@Validated
public class BrandApplicationServiceImpl implements BrandApplicationService {

    @Resource
    private BrandApplicationMapper brandApplicationMapper;

    @Override
    public Integer createBrandApplication(BrandApplicationSaveReqVO createReqVO) {
        // 插入
        BrandApplicationDO brandApplication = BeanUtils.toBean(createReqVO, BrandApplicationDO.class);
        brandApplicationMapper.insert(brandApplication);
        // 返回
        return brandApplication.getId();
    }

    @Override
    public void updateBrandApplication(BrandApplicationSaveReqVO updateReqVO) {
        // 校验存在
        validateBrandApplicationExists(updateReqVO.getId());
        // 更新
        BrandApplicationDO updateObj = BeanUtils.toBean(updateReqVO, BrandApplicationDO.class);
        brandApplicationMapper.updateById(updateObj);
    }

    @Override
    public void deleteBrandApplication(Integer id) {
        // 校验存在
        validateBrandApplicationExists(id);
        // 删除
        brandApplicationMapper.deleteById(id);
    }

    private void validateBrandApplicationExists(Integer id) {
        if (brandApplicationMapper.selectById(id) == null) {
            throw exception(BRAND_APPLICATION_NOT_EXISTS);
        }
    }

    @Override
    public BrandApplicationDO getBrandApplication(Integer id) {
        return brandApplicationMapper.selectById(id);
    }

    @Override
    public PageResult<BrandApplicationDO> getBrandApplicationPage(BrandApplicationPageReqVO pageReqVO) {
        return brandApplicationMapper.selectPage(pageReqVO);
    }

}