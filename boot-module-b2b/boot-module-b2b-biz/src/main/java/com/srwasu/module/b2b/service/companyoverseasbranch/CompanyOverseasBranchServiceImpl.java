package com.srwasu.module.b2b.service.companyoverseasbranch;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

import com.srwasu.module.b2b.controller.admin.companyoverseasbranch.vo.CompanyOverseasBranchPageReqVO;
import com.srwasu.module.b2b.controller.admin.companyoverseasbranch.vo.CompanyOverseasBranchSaveReqVO;
import com.srwasu.module.b2b.dal.dataobject.companyexportcapacity.CompanyExportCapacityDO;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;

import com.srwasu.module.b2b.dal.dataobject.companyoverseasbranch.CompanyOverseasBranchDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.b2b.dal.mysql.companyoverseasbranch.CompanyOverseasBranchMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.b2b.enums.ErrorCodeConstants.*;

/**
 * 海外办事处 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class CompanyOverseasBranchServiceImpl implements CompanyOverseasBranchService {

    @Resource
    private CompanyOverseasBranchMapper companyOverseasBranchMapper;


    @Override
    public void updateCompanyOverseasBranch(List<CompanyOverseasBranchSaveReqVO> updateReqVO) {


        // 校验存在
        List<CompanyOverseasBranchDO>  doList=new ArrayList<>();
        if (!Objects.isNull(updateReqVO)){
            updateReqVO.stream().forEach(f->{
                doList.add( BeanUtils.toBean(f, CompanyOverseasBranchDO.class));
            });
        }

        companyOverseasBranchMapper.updateBatch(doList);


    }

    @Override
    public String createCompanyOverseasBranch(List<CompanyOverseasBranchSaveReqVO> createReqVO) {
        // 插入
        StringBuffer buffer=new StringBuffer();
        if (!Objects.isNull(createReqVO)){

            List<CompanyOverseasBranchDO> doList=new ArrayList<>();
            createReqVO.stream().forEach(f->{
                doList.add(BeanUtils.toBean(f, CompanyOverseasBranchDO.class));
            });
            Boolean aBoolean = companyOverseasBranchMapper.insertBatch(doList);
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
    public void deleteCompanyOverseasBranch(Long id) {
        // 校验存在
        validateCompanyOverseasBranchExists(id);
        // 删除
        companyOverseasBranchMapper.deleteById(id);
    }

    private void validateCompanyOverseasBranchExists(Long id) {
        if (companyOverseasBranchMapper.selectById(id) == null) {
            throw exception(B2B_COMPANY_OVERSEAS_BRANCH_NOT_EXISTS);
        }
    }

    @Override
    public  List<CompanyOverseasBranchDO> getCompanyOverseasBranch(String id) {

            return  companyOverseasBranchMapper.selectBatchIds(Arrays.asList(id.split(",")));
    }

    @Override
    public PageResult<CompanyOverseasBranchDO> getCompanyOverseasBranchPage(CompanyOverseasBranchPageReqVO pageReqVO) {
        return companyOverseasBranchMapper.selectPage(pageReqVO);
    }

}