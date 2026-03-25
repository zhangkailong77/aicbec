package com.srwasu.module.amazon.service.country;

import com.srwasu.module.amazon.controller.admin.country.vo.CountryPageReqVO;
import com.srwasu.module.amazon.controller.admin.country.vo.CountrySaveReqVO;
import com.srwasu.module.amazon.dal.dataobject.country.CountryDO;
import com.srwasu.module.amazon.dal.mysql.country.CountryMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.util.object.BeanUtils;


import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.amazon.enums.ErrorCodeConstants.COUNTRY_NOT_EXISTS;

/**
 * 国家列 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class CountryServiceImpl implements CountryService {

    @Resource
    private CountryMapper countryMapper;

    @Override
    public Integer createCountry(CountrySaveReqVO createReqVO) {
        // 插入
        CountryDO country = BeanUtils.toBean(createReqVO, CountryDO.class);
        countryMapper.insert(country);
        // 返回
        return country.getId();
    }

    @Override
    public void updateCountry(CountrySaveReqVO updateReqVO) {
        // 校验存在
        validateCountryExists(updateReqVO.getId());
        // 更新
        CountryDO updateObj = BeanUtils.toBean(updateReqVO, CountryDO.class);
        countryMapper.updateById(updateObj);
    }

    @Override
    public void deleteCountry(Integer id) {
        // 校验存在
        validateCountryExists(id);
        // 删除
        countryMapper.deleteById(id);
    }

    private void validateCountryExists(Integer id) {
        if (countryMapper.selectById(id) == null) {
            throw exception(COUNTRY_NOT_EXISTS);
        }
    }

    @Override
    public CountryDO getCountry(Integer id) {
        // 校验存在
        validateCountryExists(id);
        return countryMapper.selectById(id);
    }

    @Override
    public PageResult<CountryDO> getCountryPage(CountryPageReqVO pageReqVO) {
        return countryMapper.selectPage(pageReqVO);
    }

}