package com.srwasu.module.b2b.service.companyexhibition;

import com.srwasu.module.b2b.controller.admin.companyexhibition.vo.CompanyExhibitionPageReqVO;
import com.srwasu.module.b2b.controller.admin.companyexhibition.vo.CompanyExhibitionSaveReqVO;
import com.srwasu.module.b2b.dal.dataobject.companyfactory.CompanyFactoryDO;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;

import com.srwasu.module.b2b.dal.dataobject.companyexhibition.CompanyExhibitionDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.b2b.dal.mysql.companyexhibition.CompanyExhibitionMapper;

import javax.annotation.Resource;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.b2b.enums.ErrorCodeConstants.*;

/**
 * 公司展会 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class CompanyExhibitionServiceImpl implements CompanyExhibitionService {

    @Resource
    private CompanyExhibitionMapper companyExhibitionMapper;

    @Override
    public String createCompanyExhibition(List<CompanyExhibitionSaveReqVO> createReqVO) {
        // 插入
        // 插入
        StringBuffer buffer=new StringBuffer();
        if (!Objects.isNull(createReqVO)){

            List<CompanyExhibitionDO> doList=new ArrayList<>();
            createReqVO.stream().forEach(f->{
                doList.add(BeanUtils.toBean(f, CompanyExhibitionDO.class));
            });
            Boolean aBoolean = companyExhibitionMapper.insertBatch(doList);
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
    public void updateCompanyExhibition(List<CompanyExhibitionSaveReqVO>  updateReqVO) {
        // 校验存在
        List<CompanyExhibitionDO>  doList=new ArrayList<>();
        if (!Objects.isNull(updateReqVO)){
            updateReqVO.stream().forEach(f->{
                doList.add( BeanUtils.toBean(f, CompanyExhibitionDO.class));
            });
        }

        companyExhibitionMapper.updateBatch(doList);
    }

    @Override
    public void deleteCompanyExhibition(Long id) {
        // 校验存在
        validateCompanyExhibitionExists(id);
        // 删除
        companyExhibitionMapper.deleteById(id);
    }

    private void validateCompanyExhibitionExists(Long id) {
        if (companyExhibitionMapper.selectById(id) == null) {
            throw exception(B2B_COMPANY_EXHIBITION_NOT_EXISTS);
        }
    }

    @Override
    public List<CompanyExhibitionDO> getCompanyExhibition(String id) {

            return companyExhibitionMapper.selectBatchIds(Arrays.asList(id.split(",")));


    }

    @Override
    public PageResult<CompanyExhibitionDO> getCompanyExhibitionPage(CompanyExhibitionPageReqVO pageReqVO) {
        return companyExhibitionMapper.selectPage(pageReqVO);
    }

}