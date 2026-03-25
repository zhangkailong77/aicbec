package com.srwasu.module.b2b.service.companycustomscase;

import java.util.ArrayList;
import java.util.List;
import com.srwasu.module.b2b.controller.admin.companycustomscase.vo.CompanyCustomsCasePageReqVO;
import com.srwasu.module.b2b.controller.admin.companycustomscase.vo.CompanyCustomsCaseSaveReqVO;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;

import com.srwasu.module.b2b.dal.dataobject.companycustomscase.CompanyCustomsCaseDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.b2b.dal.mysql.companycustomscase.CompanyCustomsCaseMapper;

import javax.annotation.Resource;

import java.util.Arrays;
import java.util.Objects;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.b2b.enums.ErrorCodeConstants.*;

/**
 * 公司外贸出口能力--用户案例 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class CompanyCustomsCaseServiceImpl implements CompanyCustomsCaseService {

    @Resource
    private CompanyCustomsCaseMapper companyCustomsCaseMapper;

    @Override
    public String createCompanyCustomsCase(List<CompanyCustomsCaseSaveReqVO> createReqVO) {
        // 插入

        StringBuffer buffer=new StringBuffer();
        if (!Objects.isNull(createReqVO)){
            createReqVO.stream().forEach(f->{
                CompanyCustomsCaseDO companyCustomsCase = BeanUtils.toBean(f, CompanyCustomsCaseDO.class);
                companyCustomsCase.setDeleted(false);
                companyCustomsCaseMapper.insert(companyCustomsCase);
                buffer.append(companyCustomsCase.getId()+",");
            });
        }

        // 返回
        return buffer.substring(0,buffer.length()-1);
    }



    @Override
    public void updateCompanyCustomsCase(List<CompanyCustomsCaseSaveReqVO> updateReqVO) {
        List<CompanyCustomsCaseDO> params= new ArrayList<>();
       if (!Objects.isNull(updateReqVO)){
           updateReqVO.stream().forEach(f->{
               params.add(BeanUtils.toBean(f, CompanyCustomsCaseDO.class));
           });

           Boolean aBoolean = companyCustomsCaseMapper.updateBatch(params);
       }

    }

    @Override
    public void deleteCompanyCustomsCase(Long id) {
        // 校验存在
        validateCompanyCustomsCaseExists(id);
        // 删除
        companyCustomsCaseMapper.deleteById(id);
    }

    private void validateCompanyCustomsCaseExists(Long id) {
        if (companyCustomsCaseMapper.selectById(id) == null) {
            throw exception(B2B_COMPANY_CUSTOMS_CASE_NOT_EXISTS);
        }
    }

    @Override
    public List<CompanyCustomsCaseDO> getCompanyCustomsCase(String id) {



        return       companyCustomsCaseMapper.selectBatchIds(Arrays.asList(id.split(",")));
    }

    @Override
    public PageResult<CompanyCustomsCaseDO> getCompanyCustomsCasePage(CompanyCustomsCasePageReqVO pageReqVO) {
        return null;
    }


}