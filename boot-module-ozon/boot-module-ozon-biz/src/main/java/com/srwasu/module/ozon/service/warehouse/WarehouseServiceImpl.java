package com.srwasu.module.ozon.service.warehouse;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.module.ozon.controller.admin.method.vo.DeliveryMethodRespVO;
import com.srwasu.module.ozon.controller.admin.order.vo.OrderCountVO;
import com.srwasu.module.ozon.controller.admin.warehouse.dto.WarehouseRespDTO;
import com.srwasu.module.ozon.controller.admin.warehouse.dto.WarehouseSaveReqDTO;
import com.srwasu.module.ozon.controller.admin.warehouse.vo.*;
import com.srwasu.module.ozon.convert.warehouse.WarehouseConvert;
import com.srwasu.module.ozon.dal.dataobject.method.DeliveryMethodDO;
import com.srwasu.module.ozon.dal.dataobject.warehouse.WarehouseDO;
import com.srwasu.module.ozon.dal.mysql.method.OzonDeliveryMethodMapper;
import com.srwasu.module.ozon.dal.mysql.order.OzonOrderMapper;
import com.srwasu.module.ozon.dal.mysql.stock.OzonStockMapper;
import com.srwasu.module.ozon.dal.mysql.warehouse.OzonWarehouseMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.ozon.enums.ErrorCodeConstants.*;

/**
 * <p>
 * ozon仓库表 服务实现类
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@Service("OzonWarehouseService")
public class WarehouseServiceImpl extends ServiceImpl<OzonWarehouseMapper, WarehouseDO> implements IWarehouseService {

    @Resource
    private OzonWarehouseMapper ozonWarehouseMapper;

    @Resource
    private OzonDeliveryMethodMapper ozonDeliveryMethodMapper;

    @Resource
    private OzonOrderMapper ozonOrderMapper;

    @Resource
    private OzonStockMapper ozonStockMapper;

    private final WarehouseConvert warehouseConvert = WarehouseConvert.INSTANCE;

    @Override
    public List<WarehouseRespDTO> getAllWarehouses(Long storeId, Long matchId) {
        QueryWrapper<WarehouseDO> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("is_live", 0)
                .eq("match_id", matchId)
                .eq("store_id", storeId);

        List<WarehouseDO> warehouses = ozonWarehouseMapper.selectList(queryWrapper);

        Map<Long, List<DeliveryMethodDO>> warehouseDeliveryMethods;
        if (!warehouses.isEmpty()) {
            List<Long> warehouseIds = warehouses.stream()
                    .map(WarehouseDO::getId)
                    .collect(Collectors.toList());

            QueryWrapper<DeliveryMethodDO> deliveryMethodQueryWrapper = new QueryWrapper<>();
            deliveryMethodQueryWrapper.in("warehouse_id", warehouseIds)
                    .eq("is_live", 0);

            List<DeliveryMethodDO> deliveryMethods = ozonDeliveryMethodMapper.selectList(deliveryMethodQueryWrapper);

            warehouseDeliveryMethods = deliveryMethods.stream()
                    .collect(Collectors.groupingBy(DeliveryMethodDO::getWarehouseId));
        } else {
            warehouseDeliveryMethods = new HashMap<>();
        }

        List<OrderCountVO> orderCountVOS = ozonOrderMapper.countOrderGroupByMethod(storeId, matchId);

        Map<Long, Integer> orderCountMap = orderCountVOS.stream()
                .collect(Collectors.toMap(OrderCountVO::getDeliveryMethodId, OrderCountVO::getOrderCount));

        return warehouses.stream()
                .map(warehouse -> {
                    WarehouseRespDTO warehouseRespDTO = warehouseConvert.toWarehouseRespVO(warehouse);

                    Integer ozonProductCount =  ozonStockMapper.countDistinctProductDetailByWarehouseId(warehouse.getId(),storeId,matchId);
                    warehouseRespDTO.setOzonProductCount(ozonProductCount);

                    List<DeliveryMethodDO> methods = warehouseDeliveryMethods.get(warehouse.getId());

                    if (methods != null && !methods.isEmpty()) {
                        List<DeliveryMethodRespVO> deliveryMethodRespVOList = BeanUtils.toBean(methods, DeliveryMethodRespVO.class);

                        for (DeliveryMethodRespVO deliveryMethodRespVO : deliveryMethodRespVOList) {
                            Integer orderCount = orderCountMap.get(deliveryMethodRespVO.getId());
                            if (orderCount != null) {
                                deliveryMethodRespVO.setOrderCount(orderCount);
                            } else {
                                deliveryMethodRespVO.setOrderCount(0);
                            }
                        }

                        warehouseRespDTO.setDeliveryMethods(deliveryMethodRespVOList);
                    } else {
                        warehouseRespDTO.setDeliveryMethods(new ArrayList<>());
                    }

                    return warehouseRespDTO;
                })
                .collect(Collectors.toList());
    }

    @Override
    public WarehouseRespDTO getWarehouseById(Long id, Long storeId, Long matchId) {
        // 查询指定的仓库
        QueryWrapper<WarehouseDO> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", id)
                .eq("store_id", storeId)
                .eq("match_id", matchId)
                .eq("is_live", 0);

        WarehouseDO warehouseDO = ozonWarehouseMapper.selectOne(queryWrapper);
        if (warehouseDO == null) {
            throw exception(OZON_WAREHOUSE_NOT_EXISTS);
        }

        // 查询当前仓库对应的配送方式
        QueryWrapper<DeliveryMethodDO> deliveryMethodQueryWrapper = new QueryWrapper<>();
        deliveryMethodQueryWrapper.eq("warehouse_id", id)
                .eq("is_live", 0);

        List<OrderCountVO> orderCountVOS = ozonOrderMapper.countOrderGroupByMethod(storeId,matchId);
        System.out.println(orderCountVOS);
        Map<Long, Integer> orderCountMap = new HashMap<>();
        for (OrderCountVO orderCountVO : orderCountVOS) {
            orderCountMap.put(orderCountVO.getDeliveryMethodId(), orderCountVO.getOrderCount());
        }

        List<DeliveryMethodDO> deliveryMethods = ozonDeliveryMethodMapper.selectList(deliveryMethodQueryWrapper);

        // 转换仓库信息
        WarehouseRespDTO warehouseRespDTO = warehouseConvert.toWarehouseRespVO(warehouseDO);

        // 转换配送方式
        if (deliveryMethods != null && !deliveryMethods.isEmpty()) {
            List<DeliveryMethodRespVO> deliveryMethodRespVOList = BeanUtils.toBean(deliveryMethods, DeliveryMethodRespVO.class);

            for (DeliveryMethodRespVO deliveryMethodRespVO : deliveryMethodRespVOList) {
                Integer orderCount = orderCountMap.get(deliveryMethodRespVO.getId());
                if (orderCount != null) {
                    deliveryMethodRespVO.setOrderCount(orderCount);
                } else {
                    deliveryMethodRespVO.setOrderCount(0);
                }
            }

            // 设置到 WarehouseRespVO 中
            warehouseRespDTO.setDeliveryMethods(deliveryMethodRespVOList);
        } else {
            // 如果没有配送方式，设置为空列表
            warehouseRespDTO.setDeliveryMethods(new ArrayList<>());
        }

        return warehouseRespDTO;
    }

    @Override
    public Long createWarehouse(WarehouseSaveReqDTO createReqVO) {
        checkWarehouseNameExist(createReqVO.getStoreId(), createReqVO.getMatchId(), createReqVO.getName());
        System.out.println(createReqVO);
        WarehouseDO warehouse = warehouseConvert.toWarehouseDO(createReqVO);
        warehouse.setMatchId(createReqVO.getMatchId());
        warehouse.setStoreId(createReqVO.getStoreId());

        ozonWarehouseMapper.insert(warehouse);
        return warehouse.getId();
    }

    @Override
    public void updateWarehouse(Long id, WarehouseSaveReqDTO updateReqVO) {
        QueryWrapper<WarehouseDO> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", id)
                .eq("store_id", updateReqVO.getStoreId())
                .eq("match_id", updateReqVO.getMatchId())
                .eq("is_live", 0);

        WarehouseDO warehouseDO = ozonWarehouseMapper.selectOne(queryWrapper);
        if (warehouseDO == null) {
            throw exception(OZON_WAREHOUSE_NOT_EXISTS);
        }
        WarehouseDO updateObj = warehouseConvert.toWarehouseDO(updateReqVO);
        updateObj.setId(id);
        updateObj.setMatchId(updateReqVO.getMatchId());
        updateObj.setStoreId(updateReqVO.getStoreId());

        ozonWarehouseMapper.updateById(updateObj);
    }

    @Override
    public void deleteWarehouse(Long id, Long storeId,Long matchId) {
        QueryWrapper<WarehouseDO> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", id)
                .eq("store_id", storeId)
                .eq("match_id", matchId)
                .eq("is_live", 0);

        WarehouseDO warehouseDO = ozonWarehouseMapper.selectOne(queryWrapper);

        if (warehouseDO == null) {
            throw exception(OZON_WAREHOUSE_NOT_EXISTS);
        }
        warehouseDO.setIsLive(1);
        System.out.println(warehouseDO);
        ozonWarehouseMapper.updateById(warehouseDO);
    }

    @Override
    public void archiveWarehouse(Long id, Long storeId,Long matchId) {
        QueryWrapper<WarehouseDO> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", id)
                .eq("store_id", storeId)
                .eq("match_id", matchId)
                .eq("is_live", 0);

        WarehouseDO warehouseDO = ozonWarehouseMapper.selectOne(queryWrapper);
        if (warehouseDO != null) {
            if (Objects.equals(warehouseDO.getStatus(), "active")) {
                warehouseDO.setStatus("archived");
                ozonDeliveryMethodMapper.updateDeliveryMethod(id, storeId, matchId);
                ozonOrderMapper.updateOrderIsLiveByWarehouseId(id, storeId, matchId);
                ozonStockMapper.setStockQuantityToZeroByWarehouseId(id, storeId, matchId);
                ozonWarehouseMapper.updateById(warehouseDO);
            } else {
                throw exception(OZON_WAREHOUSES_STATUS_ERROR);
            }
        } else {
            throw exception(OZON_WAREHOUSE_NOT_EXISTS);
        }
    }

    @Override
    public void activeWarehouse(Long id, Long storeId,Long matchId) {
        QueryWrapper<WarehouseDO> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", id)
                .eq("store_id", storeId)
                .eq("match_id", matchId)
                .eq("is_live", 0);

        WarehouseDO warehouseDO = ozonWarehouseMapper.selectOne(queryWrapper);
        if (warehouseDO != null) {
            warehouseDO.setStatus("active");
            ozonWarehouseMapper.updateById(warehouseDO);
        } else {
            throw exception(OZON_WAREHOUSE_NOT_EXISTS);
        }
    }

    @Override
    public List<WarehouseOptionVO> getWarehouseOptions(Long storeId, Long matchId) {
        return ozonWarehouseMapper.selectWarehouseOptions(storeId,matchId);
    }

    private void checkWarehouseNameExist(Long storeId, Long matchId, String name) {
        QueryWrapper<WarehouseDO> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("store_id", storeId)
                .eq("match_id", matchId)
                .eq("is_live", 0)
                .eq("name", name);

        WarehouseDO existingWarehouse = ozonWarehouseMapper.selectOne(queryWrapper);
        if (existingWarehouse != null) {
            throw exception(OZON_WAREHOUSE_NAME_EXISTS);
        }
    }
}
