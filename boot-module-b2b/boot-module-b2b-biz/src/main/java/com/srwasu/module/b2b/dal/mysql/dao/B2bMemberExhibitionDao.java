package com.srwasu.module.b2b.dal.mysql.dao;


import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.b2b.dal.dataobject.entity.B2bMemberExhibition;
import org.apache.ibatis.annotations.Param;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * 商户展会(B2bMemberExhibition)表数据库访问层
 *
 * @author makejava
 * @since 2024-01-11 14:29:24
 */
public interface B2bMemberExhibitionDao extends BaseMapperX<B2bMemberExhibition> {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    B2bMemberExhibition queryById(Long id);

    /**
     * 查询指定行数据
     *
     * @param b2bMemberExhibition 查询条件
     * @param pageable            分页对象
     * @return 对象列表
     */
    List<B2bMemberExhibition> queryAllByLimit(B2bMemberExhibition b2bMemberExhibition, @Param("pageable") Pageable pageable);

    /**
     * 统计总行数
     *
     * @param b2bMemberExhibition 查询条件
     * @return 总行数
     */
    long count(B2bMemberExhibition b2bMemberExhibition);

    /**
     * 新增数据
     *
     * @param b2bMemberExhibition 实例对象
     * @return 影响行数
     */
    int insert(B2bMemberExhibition b2bMemberExhibition);

    /**
     * 批量新增数据（MyBatis原生foreach方法）
     *
     * @param entities List<B2bMemberExhibition> 实例对象列表
     * @return 影响行数
     */
    int insertBatch(@Param("entities") List<B2bMemberExhibition> entities);

    /**
     * 批量新增或按主键更新数据（MyBatis原生foreach方法）
     *
     * @param entities List<B2bMemberExhibition> 实例对象列表
     * @return 影响行数
     * @throws org.springframework.jdbc.BadSqlGrammarException 入参是空List的时候会抛SQL语句错误的异常，请自行校验入参
     */
    int insertOrUpdateBatch(@Param("entities") List<B2bMemberExhibition> entities);

    /**
     * 修改数据
     *
     * @param b2bMemberExhibition 实例对象
     * @return 影响行数
     */
    int update(B2bMemberExhibition b2bMemberExhibition);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    int deleteById(Long id);

}

