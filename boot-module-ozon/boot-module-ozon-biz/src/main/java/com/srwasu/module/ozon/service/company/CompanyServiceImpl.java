package com.srwasu.module.ozon.service.company;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.srwasu.module.ozon.dal.dataobject.company.CompanyDO;
import com.srwasu.module.ozon.dal.mysql.company.OzonCompanyMapper;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@Service("OzonCompanyService")
public class CompanyServiceImpl extends ServiceImpl<OzonCompanyMapper, CompanyDO> implements ICompanyService {

}
