package com.srwasu.module.b2b.service.company;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.srwasu.module.b2b.controller.admin.company.vo.CompanyPageReqVO;
import com.srwasu.module.b2b.controller.admin.company.vo.CompanySaveReqVO;
import com.srwasu.module.b2b.dal.mysql.companycustomscase.CompanyCustomsCaseMapper;
import com.srwasu.module.b2b.dal.mysql.companyexhibition.CompanyExhibitionMapper;
import com.srwasu.module.b2b.dal.mysql.companyfactory.CompanyFactoryMapper;
import com.srwasu.module.b2b.dal.mysql.companyoverseasbranch.CompanyOverseasBranchMapper;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;

import java.util.*;

import com.srwasu.module.b2b.dal.dataobject.company.CompanyDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.b2b.dal.mysql.company.CompanyMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.b2b.enums.ErrorCodeConstants.*;

/**
 * 公司基本信息 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class CompanyServiceImpl implements CompanyService {

    @Resource
    private CompanyMapper companyMapper;

    @Resource
    private CompanyCustomsCaseMapper companyCustomsCaseMapper;
    @Resource
    private CompanyFactoryMapper companyFactoryMapper;

    @Resource
    private CompanyOverseasBranchMapper overseasBranchMapper;

    @Resource
    private CompanyExhibitionMapper exhibitionMapper;

    @Override
    public Long createCompany(CompanySaveReqVO createReqVO) {
        // 插入
        CompanyDO company = BeanUtils.toBean(createReqVO, CompanyDO.class);
        //判断是否拥有合作工厂
        if (!Objects.isNull(createReqVO.getFactorySaveReqVOList())){
//            StringBuffer factoryIds=new StringBuffer();
//            createReqVO.getFactorySaveReqVOList().stream().forEach(f->{
//
//                factoryIds.append(f.getId()+",");
//            });
//            company.setTeamFactoryId(factoryIds.substring(0,factoryIds.length()-1));
        }
        //判断是否拥有用户案例
        if (!Objects.isNull(createReqVO.getCompanyCustomsCaseSaveReqVOS())){
//            StringBuffer customIds=new StringBuffer();
//            createReqVO.getCompanyCustomsCaseSaveReqVOS().stream().forEach(f->{
//                companyCustomsCaseMapper.insert(f);
//                customIds.append(f.getId()+",");
//            });
//            company.setCustomerCase(customIds.substring(0,customIds.length()-1));
        }
        //判断是否拥有用户案例
        if (!Objects.isNull(createReqVO.getOverseasBranchSaveReqVOS())){
//            StringBuffer branchIds=new StringBuffer();
//            createReqVO.getOverseasBranchSaveReqVOS().stream().forEach(f->{
//                overseasBranchMapper.insert(f);
//                branchIds.append(f.getId()+",");
//            });
//            company.setOverseasBranch(branchIds.substring(0,branchIds.length()-1));
        }
        //判断是否拥有用户案例
        if (!Objects.isNull(createReqVO.getExhibitionSaveReqVOS())){
//            StringBuffer exhibitionIds=new StringBuffer();
//            createReqVO.getExhibitionSaveReqVOS().stream().forEach(f->{
//                exhibitionMapper.insert(f);
//                exhibitionIds.append(f.getId()+",");
//            });
//            company.setCompanyExhibition(exhibitionIds.substring(0,exhibitionIds.length()-1));
        }
        companyMapper.insert(company);
        // 返回
        return company.getId();
    }

    @Override
    public void updateCompany(CompanySaveReqVO updateReqVO) {
        // 校验存在
        validateCompanyExists(updateReqVO.getId());

        //判断是否拥有合作工厂
//        if (!Objects.isNull(updateReqVO.getFactorySaveReqVOList())){
//            companyFactoryMapper.updateBatch(updateReqVO.getFactorySaveReqVOList());
//        }else{
//            updateReqVO.setTeamFactoryId(null);
//        }
        //判断是否拥有用户案例
//        if (!Objects.isNull(updateReqVO.getCompanyCustomsCaseSaveReqVOS())){
//            companyCustomsCaseMapper.updateBatch(updateReqVO.getCompanyCustomsCaseSaveReqVOS());
//        }else{
//            updateReqVO.setCustomerCase(null);
//        }
        //判断是否拥有用户案例
//        if (!Objects.isNull(updateReqVO.getOverseasBranchSaveReqVOS())){
//            overseasBranchMapper.updateBatch(updateReqVO.getOverseasBranchSaveReqVOS());
//        }else {
//            updateReqVO.setOverseasBranch(null);
//        }
        //判断是否拥有用户案例
//        if (!Objects.isNull(updateReqVO.getExhibitionSaveReqVOS())){
//            exhibitionMapper.updateBatch(updateReqVO.getExhibitionSaveReqVOS());
//        }else {
//            updateReqVO.setCompanyExhibition(null);
//        }
        CompanyDO updateObj = BeanUtils.toBean(updateReqVO, CompanyDO.class);

        companyMapper.updateById(updateObj);
    }

    @Override
    public void deleteCompany(Long id) {
        // 校验存在
        validateCompanyExists(id);
        // 删除
        companyMapper.deleteById(id);
    }

    private void validateCompanyExists(Long id) {
        if (companyMapper.selectById(id) == null) {
            throw exception(B2B_COMPANY_NOT_EXISTS);
        }
    }

    @Override
    public CompanyDO getCompany(Long id) {
        if (!Objects.isNull(id)){
            CompanyDO companyDO = companyMapper.selectOne("creator",id);
            if (!Objects.isNull(companyDO)){
                if (!Objects.isNull(companyDO.getTeamFactoryId())){
                    companyDO.setFactoryDOList(companyFactoryMapper.selectBatchIds(Arrays.asList(companyDO.getTeamFactoryId().split(","))));
                }
                if (!Objects.isNull(companyDO.getCustomerCase())){
                    companyDO.setCustomsCaseDOList(companyCustomsCaseMapper.selectBatchIds(Arrays.asList(companyDO.getCustomerCase().split(","))));
                }
                if (!Objects.isNull(companyDO.getOverseasBranch())){
                    companyDO.setOverseasBranchDOList(overseasBranchMapper.selectBatchIds(Arrays.asList(companyDO.getOverseasBranch().split(","))));
                }
                if (!Objects.isNull(companyDO.getCompanyExhibition())){
                    companyDO.setExhibitionDOList(exhibitionMapper.selectBatchIds(Arrays.asList(companyDO.getCompanyExhibition().split(","))));
                }
                return companyDO;
            }
        }

        return null;

    }

    @Override
    public PageResult<CompanyDO> getCompanyPage(CompanyPageReqVO pageReqVO) {

        return companyMapper.selectPage(pageReqVO);
    }

}