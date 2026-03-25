package com.srwasu.module.ozon.service.method;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.module.ozon.controller.admin.method.vo.DeliveryMethodSaveReqVO;
import com.srwasu.module.ozon.dal.dataobject.method.DeliveryMethodDO;
import com.srwasu.module.ozon.dal.dataobject.warehouse.WarehouseDO;
import com.srwasu.module.ozon.dal.mysql.method.OzonDeliveryMethodMapper;
import com.srwasu.module.ozon.dal.mysql.order.OzonOrderMapper;
import com.srwasu.module.ozon.dal.mysql.warehouse.OzonWarehouseMapper;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;

import javax.annotation.Resource;

import java.util.List;
import java.util.Objects;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.ozon.enums.ErrorCodeConstants.*;

/**
 * <p>
 * ozon 配送方式 服务实现类
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@Service("OzonDeliveryMethodService")
public class DeliveryMethodServiceImpl extends ServiceImpl<OzonDeliveryMethodMapper, DeliveryMethodDO> implements IDeliveryMethodService {

    @Resource
    private OzonDeliveryMethodMapper ozonDeliveryMethodMapper;

    @Resource
    private OzonWarehouseMapper ozonWarehouseMapper;

    @Resource
    private OzonOrderMapper ozonOrderMapper;

    @Override
    public Long createDeliveryMethod(DeliveryMethodSaveReqVO deliveryMethodSaveReqVO) {
        // 校验仓库是否存在
        QueryWrapper<WarehouseDO> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", deliveryMethodSaveReqVO.getWarehouseId())
                .eq("store_id", deliveryMethodSaveReqVO.getStoreId())
                .eq("match_id", deliveryMethodSaveReqVO.getMatchId())
                .eq("is_live", 0);

        WarehouseDO warehouseDO = ozonWarehouseMapper.selectOne(queryWrapper);
        if (warehouseDO == null) {
            throw exception(OZON_WAREHOUSE_NOT_EXISTS);
        }

        // 检查配送方式名称是否唯一
        if (!checkMethodNameUnique(deliveryMethodSaveReqVO.getName(), null, deliveryMethodSaveReqVO.getStoreId(), deliveryMethodSaveReqVO.getMatchId())) {
            throw exception(OZON_DELIVERY_METHOD_NAME_EXISTS);
        }

        // 创建配送方式
        DeliveryMethodDO deliveryMethod = BeanUtils.toBean(deliveryMethodSaveReqVO, DeliveryMethodDO.class);
        ozonDeliveryMethodMapper.insert(deliveryMethod);

        // 更新仓库状态
        if(Objects.equals(warehouseDO.getStatus(), "draft")){
            warehouseDO.setStatus("active");
            ozonWarehouseMapper.updateById(warehouseDO);
        }

        return deliveryMethod.getId();
    }

    @Override
    public void updateDeliveryMethod(Long id, DeliveryMethodSaveReqVO deliveryMethodSaveReqVO) {
        // 校验更新的配送方式是否属于同一个 storeId 和 matchId
        QueryWrapper<DeliveryMethodDO> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", id)
                .eq("store_id", deliveryMethodSaveReqVO.getStoreId())
                .eq("match_id", deliveryMethodSaveReqVO.getMatchId())
                .eq("is_live", 0);

        DeliveryMethodDO existingDeliveryMethod = ozonDeliveryMethodMapper.selectOne(queryWrapper);
        if (existingDeliveryMethod == null) {
            throw exception(OZON_DELIVERY_METHOD_NOT_EXISTS);
        }

        // 更新配送方式
        DeliveryMethodDO updatedDeliveryMethod = BeanUtils.toBean(deliveryMethodSaveReqVO, DeliveryMethodDO.class);
        updatedDeliveryMethod.setId(id);
        ozonDeliveryMethodMapper.updateById(updatedDeliveryMethod);
    }

    @Override
    public void deleteDeliveryMethod(Long id, Long storeId,Long matchId) {
        // 校验配送方式是否存在
        QueryWrapper<DeliveryMethodDO> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", id)
                .eq("store_id", storeId)
                .eq("match_id", matchId)
                .eq("is_live", 0);

        DeliveryMethodDO deliveryMethodDO = ozonDeliveryMethodMapper.selectOne(queryWrapper);
        if (deliveryMethodDO != null) {
            // 逻辑删除配送方式
            deliveryMethodDO.setIsLive(1);
            ozonDeliveryMethodMapper.updateById(deliveryMethodDO);
        } else {
            throw exception(OZON_DELIVERY_METHOD_NOT_EXISTS);
        }
    }

    @Override
    public boolean checkMethodNameUnique(String name, Long excludeId, Long storeId, Long matchId) {
        return this.countByName(name, storeId, matchId, excludeId) == 0;
    }

    @Override
    public void archiveDeliveryMethod(Long id, Long storeId, Long matchId) {
        // 校验配送方式是否存在
        QueryWrapper<DeliveryMethodDO> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", id)
                .eq("store_id", storeId)
                .eq("match_id", matchId)
                .eq("is_live", 0);

        DeliveryMethodDO deliveryMethodDO = ozonDeliveryMethodMapper.selectOne(queryWrapper);
        if (deliveryMethodDO != null) {
            if (Objects.equals(deliveryMethodDO.getStatus(), "active")) {
                // 设置为归档状态
                deliveryMethodDO.setStatus("archived");
                ozonOrderMapper.updateOrderIsLiveByDeliveryMethodId(id, storeId, matchId);
                ozonDeliveryMethodMapper.updateById(deliveryMethodDO);
            } else {
                throw exception(OZON_DELIVERY_METHOD_STATUS_ERROR);
            }
        } else {
            throw exception(OZON_DELIVERY_METHOD_NOT_EXISTS);
        }
    }

    @Override
    public List<DeliveryMethodSaveReqVO> getWarehouseDeliveryMethod(Long warehouseId, Long storeId,Long matchId) {
        // 校验配送方式是否存在
        QueryWrapper<DeliveryMethodDO> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("warehouse_id", warehouseId)
                .eq("status", "active")
                .eq("store_id", storeId)
                .eq("match_id", matchId)
                .eq("is_live", 0);

        List<DeliveryMethodDO> deliveryMethodDOList = ozonDeliveryMethodMapper.selectList(queryWrapper);

        return BeanUtils.toBean(deliveryMethodDOList,DeliveryMethodSaveReqVO.class);
    }

    public int countByName(String name, Long storeId, Long matchId, Long excludeId) {
        // 创建查询条件
        QueryWrapper<DeliveryMethodDO> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("name", name)
                .eq("store_id", storeId)
                .eq("match_id", matchId)
                .eq("is_live", 0);

        if (excludeId != null) {
            queryWrapper.ne("id", excludeId);
        }

        // 执行查询并返回计数
        return Math.toIntExact(ozonDeliveryMethodMapper.selectCount(queryWrapper));
    }


}
