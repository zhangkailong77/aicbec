package com.srwasu.module.race.service.country;

import com.srwasu.module.race.dal.dataobject.country.RaceCountryDO;
import com.srwasu.module.race.dal.mysql.country.RaceCountryMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author yxs
 * @description 国家信息服务实现类
 * @create 2025/7/7 13:52
 */
@Service
public class RaceCountryServiceImpl implements RaceCountryService {

    @Resource
    private RaceCountryMapper raceCountryMapper;

    @Override
    public List<RaceCountryDO> getCountryList() {
        return raceCountryMapper.selectList();
    }
}
