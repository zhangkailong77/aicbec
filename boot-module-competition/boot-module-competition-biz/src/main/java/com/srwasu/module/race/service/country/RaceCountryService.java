package com.srwasu.module.race.service.country;

import com.srwasu.module.race.dal.dataobject.country.RaceCountryDO;

import java.util.List;

/**
 * @author yxs
 * @description 国家信息服务类
 * @create 2025/7/7 13:51
 */
public interface RaceCountryService {
    /**
     * 获取所有国家信息
     *
     * @return 国家信息列表
     */
    List<RaceCountryDO> getCountryList();
}
