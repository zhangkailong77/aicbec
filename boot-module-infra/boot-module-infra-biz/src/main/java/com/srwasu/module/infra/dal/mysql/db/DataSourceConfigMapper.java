package com.srwasu.module.infra.dal.mysql.db;

import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.infra.dal.dataobject.db.DataSourceConfigDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 数据源配置 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface DataSourceConfigMapper extends BaseMapperX<DataSourceConfigDO> {
}
