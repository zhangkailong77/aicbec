package com.srwasu.module.amazon.service.taxinfo;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.amazon.controller.admin.taxinfo.vo.TaxInfoPageReqVO;
import com.srwasu.module.amazon.controller.admin.taxinfo.vo.TaxInfoSaveReqVO;
import com.srwasu.module.amazon.dal.dataobject.taxinfo.TaxInfoDO;
import com.srwasu.module.amazon.dal.mysql.taxinfo.TaxInfoMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

import java.time.LocalDateTime;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.amazon.enums.ErrorCodeConstants.TAX_INFO_NOT_EXISTS;

/**
 * 税务信息 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class TaxInfoServiceImpl implements TaxInfoService {

    public static String CODE= "81441300MJ5F9GPQ48";
    @Resource
    private TaxInfoMapper taxInfoMapper;

    @Override
    public Integer getTS(Integer sellerId, LocalDateTime startTime, LocalDateTime endTime) {
        TaxInfoDO taxInfo = getTaxInfo(sellerId);
        int s=0;
        if (taxInfo!=null){
            if (taxInfo.getIsRfc()!=null && taxInfo.getIsRfc()==1){
                s+=1;
            }
            if (taxInfo.getRfcCode()!=null && CODE.equals(taxInfo.getRfcCode())){
                s+=2;
            }
            if (taxInfo.getLegalName()!=null && !"".equals(taxInfo.getLegalName())){
                s+=1;
            }
        }
        return s;
    }

    @Override
    public Integer createTaxInfo(TaxInfoSaveReqVO createReqVO) {
        // 插入
        TaxInfoDO taxInfo = BeanUtils.toBean(createReqVO, TaxInfoDO.class);
        taxInfoMapper.insert(taxInfo);
        // 返回
        return taxInfo.getId();
    }

    @Override
    public void updateTaxInfo(TaxInfoSaveReqVO updateReqVO) {
        // 校验存在
        validateTaxInfoExists(updateReqVO.getId());
        // 更新
        TaxInfoDO updateObj = BeanUtils.toBean(updateReqVO, TaxInfoDO.class);
        taxInfoMapper.updateById(updateObj);
    }

    @Override
    public void deleteTaxInfo(Integer id) {
        // 校验存在
        validateTaxInfoExists(id);
        // 删除
        taxInfoMapper.deleteById(id);
    }

    private void validateTaxInfoExists(Integer id) {
        if (taxInfoMapper.selectById(id) == null) {
            throw exception(TAX_INFO_NOT_EXISTS);
        }
    }

    @Override
    public TaxInfoDO getTaxInfo(Integer id) {
        return taxInfoMapper.selectOne(new LambdaQueryWrapperX<TaxInfoDO>()
                .eq(TaxInfoDO::getSellerId, id)
                .last("LIMIT 1"));
    }

    @Override
    public PageResult<TaxInfoDO> getTaxInfoPage(TaxInfoPageReqVO pageReqVO) {
        return taxInfoMapper.selectPage(pageReqVO);
    }

}
