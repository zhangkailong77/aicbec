package com.srwasu.module.amazon.service.country;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.amazon.controller.admin.country.vo.CountryPageReqVO;
import com.srwasu.module.amazon.controller.admin.country.vo.CountrySaveReqVO;
import com.srwasu.module.amazon.dal.dataobject.country.CountryDO;

import javax.validation.Valid;
import java.util.*;


/**
 * 国家列 Service 接口
 *
 * @author BOOT源码
 */
public interface CountryService {

    /**
     * 创建国家列
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createCountry(@Valid CountrySaveReqVO createReqVO);

    /**
     * 更新国家列
     *
     * @param updateReqVO 更新信息
     */
    void updateCountry(@Valid CountrySaveReqVO updateReqVO);

    /**
     * 删除国家列
     *
     * @param id 编号
     */
    void deleteCountry(Integer id);

    /**
     * 获得国家列
     *
     * @param id 编号
     * @return 国家列
     */
    CountryDO getCountry(Integer id);

    /**
     * 获得国家列分页
     *
     * @param pageReqVO 分页查询
     * @return 国家列分页
     */
    PageResult<CountryDO> getCountryPage(CountryPageReqVO pageReqVO);

}