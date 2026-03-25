package com.srwasu.module.ozon.service.certificate;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.srwasu.module.ozon.controller.admin.certificate.vo.CertificateCategoryVO;
import com.srwasu.module.ozon.controller.admin.certificate.vo.ChildrenCertificateCategoryVO;
import com.srwasu.module.ozon.dal.dataobject.certificate.CertificateCategoryDO;
import com.srwasu.module.ozon.dal.mysql.certificate.CertificateCategoryMapper;
import com.srwasu.module.ozon.utils.SystemConstans;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author lambyang
 * @since 2025-01-20
 */
@Service
public class CertificateCategoryServiceImpl extends ServiceImpl<CertificateCategoryMapper, CertificateCategoryDO> implements ICertificateCategoryService {

    @Resource
    private CertificateCategoryMapper certificateCategoryMapper;

    @Override
    public List<CertificateCategoryVO> getAllList() {
        List<CertificateCategoryVO> categoryVOList = new ArrayList<>();
        List<CertificateCategoryDO> certificateCategoryDOS = certificateCategoryMapper.selectList(null);
        if (CollectionUtil.isNotEmpty(certificateCategoryDOS)){
            Map<Long,List<CertificateCategoryDO>> categoryDOMap = certificateCategoryDOS.stream().collect(Collectors.groupingBy(CertificateCategoryDO::getParentId));
            List<CertificateCategoryDO> categoryDOS = categoryDOMap.get(SystemConstans.OZON_ROOT_CATEGORY);
            categoryVOList = categoryDOS.stream().map(categoryDO -> {
                CertificateCategoryVO categoryVO = BeanUtil.copyProperties(categoryDO, CertificateCategoryVO.class);
                if (categoryDO.getIsSub().equals(SystemConstans.OZON_NOMAL)){
                    List<ChildrenCertificateCategoryVO> childrenCertificateCategoryVOS = new ArrayList<>();
                    childrenCertificateCategoryVOS = (categoryDOMap.get(categoryDO.getId())).stream().map(childrenCategoryDO -> {
                        return BeanUtil.copyProperties(childrenCategoryDO, ChildrenCertificateCategoryVO.class);
                    }).sorted(Comparator.comparingLong(ChildrenCertificateCategoryVO::getId)).collect(Collectors.toList());
                    categoryVO.setChildrenList(childrenCertificateCategoryVOS);
                }
                return categoryVO;
            }).sorted(Comparator.comparingLong(CertificateCategoryVO::getId)).collect(Collectors.toList());
        }
        return categoryVOList;
    }
}
