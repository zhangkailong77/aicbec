package com.srwasu.module.b2b.service.sitecertification;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.module.b2b.controller.admin.vo.SiteCertificationPageReqVO;
import com.srwasu.module.b2b.controller.admin.vo.SiteCertificationSaveReqVO;
import com.srwasu.module.b2b.dal.dataobject.sitecertification.SiteCertificationDO;
import com.srwasu.module.b2b.dal.mysql.sitecertification.SiteCertificationMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

/**
 * 公司实地认证 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class SiteCertificationServiceImpl implements SiteCertificationService {

    @Resource
    private SiteCertificationMapper siteCertificationMapper;

    @Override
    public Long createSiteCertification(SiteCertificationSaveReqVO createReqVO) {
        // 插入
        SiteCertificationDO siteCertification = BeanUtils.toBean(createReqVO, SiteCertificationDO.class);
        siteCertificationMapper.insert(siteCertification);
        // 返回
        return siteCertification.getId();
    }

    @Override
    public void updateSiteCertification(SiteCertificationSaveReqVO updateReqVO) {
        // 校验存在
//        validateSiteCertificationExists(updateReqVO.getId());
        // 更新
        SiteCertificationDO updateObj = BeanUtils.toBean(updateReqVO, SiteCertificationDO.class);
        siteCertificationMapper.updateById(updateObj);
    }

    @Override
    public void deleteSiteCertification(Long id) {
        // 校验存在
//        validateSiteCertificationExists(id);
        // 删除
        siteCertificationMapper.deleteById(id);
    }

//    private void validateSiteCertificationExists(Long id) {
//        if (siteCertificationMapper.selectById(id) == null) {
//            throw exception(SITE_CERTIFICATION_NOT_EXISTS);
//        }
//    }

    @Override
    public SiteCertificationDO getSiteCertification(Long id) {
        return siteCertificationMapper.selectById(id);
    }

    @Override
    public PageResult<SiteCertificationDO> getSiteCertificationPage(SiteCertificationPageReqVO pageReqVO) {
        return siteCertificationMapper.selectPage(pageReqVO);
    }

}
