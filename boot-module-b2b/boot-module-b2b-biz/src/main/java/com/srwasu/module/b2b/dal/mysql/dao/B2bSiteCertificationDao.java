package com.srwasu.module.b2b.dal.mysql.dao;

import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.b2b.dal.dataobject.entity.B2bSiteCertification;
import org.apache.ibatis.annotations.Param;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * 公司实地认证(B2bSiteCertification)表数据库访问层
 *
 * @author makejava
 * @since 2024-01-11 14:29:24
 */
public interface B2bSiteCertificationDao extends BaseMapperX<B2bSiteCertification> {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    B2bSiteCertification queryById(Long id);

    /**
     * 查询指定行数据
     *
     * @param b2bSiteCertification 查询条件
     * @param pageable             分页对象
     * @return 对象列表
     */
    List<B2bSiteCertification> queryAllByLimit(B2bSiteCertification b2bSiteCertification, @Param("pageable") Pageable pageable);

    /**
     * 统计总行数
     *
     * @param b2bSiteCertification 查询条件
     * @return 总行数
     */
    long count(B2bSiteCertification b2bSiteCertification);

    /**
     * 新增数据
     *
     * @param b2bSiteCertification 实例对象
     * @return 影响行数
     */
    int insert(B2bSiteCertification b2bSiteCertification);

    /**
     * 批量新增数据（MyBatis原生foreach方法）
     *
     * @param entities List<B2bSiteCertification> 实例对象列表
     * @return 影响行数
     */
    int insertBatch(@Param("entities") List<B2bSiteCertification> entities);

    /**
     * 批量新增或按主键更新数据（MyBatis原生foreach方法）
     *
     * @param entities List<B2bSiteCertification> 实例对象列表
     * @return 影响行数
     * @throws org.springframework.jdbc.BadSqlGrammarException 入参是空List的时候会抛SQL语句错误的异常，请自行校验入参
     */
    int insertOrUpdateBatch(@Param("entities") List<B2bSiteCertification> entities);

    /**
     * 修改数据
     *
     * @param b2bSiteCertification 实例对象
     * @return 影响行数
     */
    int update(B2bSiteCertification b2bSiteCertification);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    int deleteById(Long id);

}

