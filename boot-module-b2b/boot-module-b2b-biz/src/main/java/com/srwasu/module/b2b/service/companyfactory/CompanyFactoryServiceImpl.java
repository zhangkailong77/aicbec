package com.srwasu.module.b2b.service.companyfactory;

import com.srwasu.module.b2b.controller.admin.companyfactory.vo.CompanyFactoryPageReqVO;
import com.srwasu.module.b2b.controller.admin.companyfactory.vo.CompanyFactorySaveReqVO;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;

import com.srwasu.module.b2b.dal.dataobject.companyfactory.CompanyFactoryDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.b2b.dal.mysql.companyfactory.CompanyFactoryMapper;

import javax.annotation.Resource;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.b2b.enums.ErrorCodeConstants.*;

/**
 * 公司合作厂家 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class CompanyFactoryServiceImpl implements CompanyFactoryService {

    @Resource
    private CompanyFactoryMapper companyFactoryMapper;

    @Override
    public String createCompanyFactory(List<CompanyFactorySaveReqVO> createReqVO) {
        // 插入
        StringBuffer buffer=new StringBuffer();
        if (!Objects.isNull(createReqVO)){

            List<CompanyFactoryDO> doList=new ArrayList<>();
            createReqVO.stream().forEach(f->{
                doList.add(BeanUtils.toBean(f, CompanyFactoryDO.class));
            });
            Boolean aBoolean = companyFactoryMapper.insertBatch(doList);
            if (aBoolean){
                doList.forEach(d->{
                    buffer.append(d.getId()+",");
                });
            }
        }

        // 返回
        return buffer.substring(0,buffer.length()-1);
    }

    @Override
    public void updateCompanyFactory(List<CompanyFactorySaveReqVO> updateReqVO) {
        // 校验存在
        List<CompanyFactoryDO>  doList=new ArrayList<>();
         if (!Objects.isNull(updateReqVO)){
             updateReqVO.stream().forEach(f->{
                 doList.add( BeanUtils.toBean(f, CompanyFactoryDO.class));
             });
         }

        companyFactoryMapper.updateBatch(doList);
    }

    @Override
    public void deleteCompanyFactory(Long id) {
        // 校验存在
        validateCompanyFactoryExists(id);
        // 删除
        companyFactoryMapper.deleteById(id);
    }

    private void validateCompanyFactoryExists(Long id) {
        if (companyFactoryMapper.selectById(id) == null) {
            throw exception(B2B_COMPANY_FACTORY_NOT_EXISTS);
        }
    }

    @Override
    public List<CompanyFactoryDO> getCompanyFactory(String id) {

        return   companyFactoryMapper.selectBatchIds(Arrays.asList(id.split(",")));
    }

    @Override
    public PageResult<CompanyFactoryDO> getCompanyFactoryPage(CompanyFactoryPageReqVO pageReqVO) {
        return companyFactoryMapper.selectPage(pageReqVO);
    }

}