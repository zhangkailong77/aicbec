package com.srwasu.module.amazon.service.warehouses;

import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

import com.srwasu.module.amazon.controller.admin.warehouses.vo.*;
import com.srwasu.module.amazon.dal.dataobject.warehouses.WarehousesDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.amazon.dal.mysql.warehouses.WarehousesMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.amazon.enums.ErrorCodeConstants.*;

/**
 * 亚马逊仓库 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class WarehousesServiceImpl implements WarehousesService {

    @Resource
    private WarehousesMapper warehousesMapper;

    @Override
    public Integer createWarehouses(WarehousesSaveReqVO createReqVO) {
        // 插入
        WarehousesDO warehouses = BeanUtils.toBean(createReqVO, WarehousesDO.class);
        warehousesMapper.insert(warehouses);
        // 返回
        return warehouses.getId();
    }

    @Override
    public void updateWarehouses(WarehousesSaveReqVO updateReqVO) {
        // 校验存在
        validateWarehousesExists(updateReqVO.getId());
        // 更新
        WarehousesDO updateObj = BeanUtils.toBean(updateReqVO, WarehousesDO.class);
        warehousesMapper.updateById(updateObj);
    }

    @Override
    public void deleteWarehouses(Integer id) {
        // 校验存在
        validateWarehousesExists(id);
        // 删除
        warehousesMapper.deleteById(id);
    }

    private void validateWarehousesExists(Integer id) {
        if (warehousesMapper.selectById(id) == null) {
            throw exception(WAREHOUSES_NOT_EXISTS);
        }
    }

    @Override
    public WarehousesDO getWarehouses() {
        // 校验存在
        return warehousesMapper.selectOne(new LambdaQueryWrapperX<WarehousesDO>().orderByDesc(WarehousesDO::getCreateTime).last(" limit 1"));
    }

    @Override
    public PageResult<WarehousesDO> getWarehousesPage(WarehousesPageReqVO pageReqVO) {
        return warehousesMapper.selectPage(pageReqVO);
    }

}
