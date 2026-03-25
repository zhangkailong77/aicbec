package com.srwasu.module.ozon.dal.mysql.login;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.ozon.dal.dataobject.login.OzonLoginDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * ozon登录表 Mapper 接口
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@Mapper
public interface OzonLoginMapper extends BaseMapper<OzonLoginDO> {

    Integer selectSellInfo(@Param("id") Long id);


    String getUserNameById(@Param("id") Long id);

    Long selectTeamId(Long id);

}
