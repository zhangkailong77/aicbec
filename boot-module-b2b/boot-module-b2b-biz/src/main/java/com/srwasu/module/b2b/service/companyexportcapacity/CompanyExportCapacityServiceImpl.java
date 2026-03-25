package com.srwasu.module.b2b.service.companyexportcapacity;

import java.util.ArrayList;
import java.util.List;
import com.srwasu.module.b2b.controller.admin.companyexportcapacity.vo.CompanyExportCapacityPageReqVO;
import com.srwasu.module.b2b.controller.admin.companyexportcapacity.vo.CompanyExportCapacitySaveReqVO;
import com.srwasu.module.b2b.dal.dataobject.companyexhibition.CompanyExhibitionDO;
import com.srwasu.module.b2b.dal.dataobject.companyfactory.CompanyFactoryDO;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;

import com.srwasu.module.b2b.dal.dataobject.companyexportcapacity.CompanyExportCapacityDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.b2b.dal.mysql.companyexportcapacity.CompanyExportCapacityMapper;

import javax.annotation.Resource;

import java.util.Arrays;
import java.util.Objects;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.b2b.enums.ErrorCodeConstants.*;

/**
 * 公司外贸出口能力 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class CompanyExportCapacityServiceImpl implements CompanyExportCapacityService {

    @Resource
    private CompanyExportCapacityMapper companyExportCapacityMapper;

    @Override
    public String createCompanyExportCapacity(List<CompanyExportCapacitySaveReqVO> createReqVO) {
        // 插入
        StringBuffer buffer=new StringBuffer();
        if (!Objects.isNull(createReqVO)){

            List<CompanyExportCapacityDO> doList=new ArrayList<>();
            createReqVO.stream().forEach(f->{
                doList.add(BeanUtils.toBean(f, CompanyExportCapacityDO.class));
            });
            Boolean aBoolean = companyExportCapacityMapper.insertBatch(doList);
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
    public void updateCompanyExportCapacity(List<CompanyExportCapacitySaveReqVO> updateReqVO) {

        // 校验存在
        List<CompanyExportCapacityDO>  doList=new ArrayList<>();
        if (!Objects.isNull(updateReqVO)){
            updateReqVO.stream().forEach(f->{
                doList.add( BeanUtils.toBean(f, CompanyExportCapacityDO.class));
            });
        }

        companyExportCapacityMapper.updateBatch(doList);
    }

    @Override
    public void deleteCompanyExportCapacity(Long id) {
        // 校验存在
        validateCompanyExportCapacityExists(id);
        // 删除
        companyExportCapacityMapper.deleteById(id);
    }

    private void validateCompanyExportCapacityExists(Long id) {
        if (companyExportCapacityMapper.selectById(id) == null) {
            throw exception(B2B_COMPANY_EXPORT_NOT_EXISTS);
        }
    }

    @Override
    public List<CompanyExportCapacityDO> getCompanyExportCapacity(String id) {


         return    companyExportCapacityMapper.selectBatchIds(Arrays.asList(id.split(",")));

    }

    @Override
    public PageResult<CompanyExportCapacityDO> getCompanyExportCapacityPage(CompanyExportCapacityPageReqVO pageReqVO) {
        return companyExportCapacityMapper.selectPage(pageReqVO);
    }

}