package com.srwasu.module.race.dal.mysql.country;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.race.dal.dataobject.country.RaceCountryDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @author yxs
 * @description 国家信息映射
 * @create 2025/7/7 13:49
 */
@Mapper
public interface RaceCountryMapper extends BaseMapperX<RaceCountryDO> {

    /**
     * 获取所有国家信息
     *
     * @return 国家信息列表
     */
    default List<RaceCountryDO> selectList() {
        return selectList(new QueryWrapper<>());
    }
}
