package com.srwasu.module.ozon.service.certificate;

import com.baomidou.mybatisplus.extension.service.IService;
import com.srwasu.module.ozon.controller.admin.certificate.vo.CertificateCategoryVO;
import com.srwasu.module.ozon.dal.dataobject.certificate.CertificateCategoryDO;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author lambyang
 * @since 2025-01-20
 */
public interface ICertificateCategoryService extends IService<CertificateCategoryDO> {

    /**
     * 获取所有证书分类列表（已分组）
     * @return
     */
    public List<CertificateCategoryVO> getAllList();
}
