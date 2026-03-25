package com.srwasu.module.ozon.service.order;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.module.ozon.controller.admin.order.dto.OrderRespDTO;
import com.srwasu.module.ozon.controller.admin.order.dto.OrderSaveReqDTO;
import com.srwasu.module.ozon.dal.dataobject.detail.ProductDetailDO;
import com.srwasu.module.ozon.dal.dataobject.method.DeliveryMethodDO;
import com.srwasu.module.ozon.dal.dataobject.order.OrderDO;
import com.srwasu.module.ozon.dal.dataobject.warehouse.WarehouseDO;
import com.srwasu.module.ozon.dal.mysql.detail.ProductDetailMapper;
import com.srwasu.module.ozon.dal.mysql.method.OzonDeliveryMethodMapper;
import com.srwasu.module.ozon.dal.mysql.order.OzonOrderMapper;
import com.srwasu.module.ozon.dal.mysql.warehouse.OzonWarehouseMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.ozon.enums.ErrorCodeConstants.*;

/**
 * <p>
 * ozon订单表 服务实现类
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@Service("OzonOrderService")
public class OrderServiceImpl extends ServiceImpl<OzonOrderMapper, OrderDO> implements IOrderService {

    @Resource
    private OzonOrderMapper ozonOrderMapper;

    @Resource
    private OzonWarehouseMapper ozonWarehouseMapper;

    @Resource
    private OzonDeliveryMethodMapper ozonDeliveryMethodMapper;

    @Resource
    private ProductDetailMapper productDetailMapper;


    @Override
    public List<OrderRespDTO> getAllOrders(Long storeId, Long matchId) {
        return ozonOrderMapper.getAllOrders(storeId,matchId);
    }

    @Override
    public OrderRespDTO getOrderById(Long orderId,Long storeId, Long matchId){
        return ozonOrderMapper.getOrderById(orderId,storeId,matchId);
    }

    @Override
    public Map<String, List<Map<String, Object>>> getOrderFilterOptions(Long storeId, Long matchId) {

        // 用Map来存放返回的多个选项对象
        Map<String, List<Map<String, Object>>> filterOptions = new HashMap<>();

        // 查询所有仓库
        List<WarehouseDO> warehouseList = ozonWarehouseMapper.selectList(
                new QueryWrapper<WarehouseDO>().eq("store_id", storeId)
                        .eq("match_id", matchId)
                        .eq("is_live", 0)
                        .eq("status","active")
        );

        // 查询所有配送方式
        List<DeliveryMethodDO> deliveryMethodList = ozonDeliveryMethodMapper.selectList(
                new QueryWrapper<DeliveryMethodDO>().eq("store_id", storeId)
                        .eq("match_id", matchId)
                        .eq("is_live", 0)
                        .eq("status","active")
        );

        // 仓库选项
        List<Map<String, Object>> warehouseOptions = warehouseList.stream()
                .map(warehouse -> {
                    Map<String, Object> option = new HashMap<>();
                    option.put("id", warehouse.getId());
                    option.put("name", warehouse.getName());
                    return option;
                })
                .collect(Collectors.toList());

        // 配送方式选项
        List<Map<String, Object>> deliveryMethodOptions = deliveryMethodList.stream()
                .map(method -> {
                    Map<String, Object> option = new HashMap<>();
                    option.put("id", method.getId());
                    option.put("name", method.getName());
                    return option;
                })
                .collect(Collectors.toList());

        // 从配送方式中获取服务类型，并确保名称不重复
        List<Map<String, Object>> serviceOptions = new ArrayList<>();
        Set<String> uniqueServiceNames = new HashSet<>();
        int serviceIdCounter = 1;
        for (DeliveryMethodDO method : deliveryMethodList) {
            if (method.getDeliveryServiceProvider() != null && !uniqueServiceNames.contains(method.getDeliveryServiceProvider())) {
                Map<String, Object> option = new HashMap<>();
                option.put("id", (long) serviceIdCounter++);
                option.put("name", method.getDeliveryServiceProvider());
                serviceOptions.add(option);
                uniqueServiceNames.add(method.getDeliveryServiceProvider());
            }
        }

        // 将选项添加到Map中
        filterOptions.put("warehouse", warehouseOptions);
        filterOptions.put("deliveryMethod", deliveryMethodOptions);
        filterOptions.put("service", serviceOptions);

        return filterOptions;
    }



    @Override
    public void assignTraceNumber(Long orderId, OrderSaveReqDTO reqDTO, Long storeId, Long matchId) {
        // 校验订单是否存在
        QueryWrapper<OrderDO> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", orderId)
                .eq("store_id", storeId)
                .eq("match_id", matchId)
                .eq("is_live", 0);

        OrderDO orderDO = ozonOrderMapper.selectOne(queryWrapper);
        if (orderDO == null) {
            throw exception(OZON_ORDER_NOT_EXISTS);
        }
        if (!Objects.equals(orderDO.getStatus(), "waiting_for_stock")){
            throw exception(OZON_ORDER_STATUS_ERROR);
        }

        // 更新订单的追踪号码
        orderDO.setTraceNumber(reqDTO.getTraceNumber());
        orderDO.setStatus("waiting_for_shipment");

        ozonOrderMapper.updateById(orderDO);
    }

    @Override
    public Long createOrder(OrderSaveReqDTO newData) {
        // 校验仓库是否存在
        QueryWrapper<WarehouseDO> warehouseQuery = new QueryWrapper<>();

        warehouseQuery.eq("id", newData.getWarehouseId())
                .eq("store_id", newData.getStoreId())
                .eq("match_id", newData.getMatchId())
                .eq("is_live", 0);

        WarehouseDO warehouseDO = ozonWarehouseMapper.selectOne(warehouseQuery);
        if (warehouseDO == null) {
            throw exception(OZON_WAREHOUSE_NOT_EXISTS);
        }

        QueryWrapper<DeliveryMethodDO> deliveryMethodQuery = new QueryWrapper<>();
        deliveryMethodQuery.eq("id", newData.getDeliveryMethodId())
                .eq("warehouse_id", newData.getWarehouseId())
                .eq("store_id", newData.getStoreId())
                .eq("match_id", newData.getMatchId())
                .eq("is_live", 0);
        DeliveryMethodDO deliveryMethodDO = ozonDeliveryMethodMapper.selectOne(deliveryMethodQuery);
        if (deliveryMethodDO == null) {
            throw exception(OZON_DELIVERY_METHOD_NOT_EXISTS);
        }

        QueryWrapper<ProductDetailDO> productDetailQuery = new QueryWrapper<>();
        productDetailQuery.eq("id", newData.getProductDetailId())
                .eq("store_id", newData.getStoreId())
                .eq("match_id", newData.getMatchId());
        //                .eq("is_live", 0);
        ProductDetailDO productDetailDO = productDetailMapper.selectOne(productDetailQuery);
        if (productDetailDO == null) {
            throw exception(OZON_PRODUCT_DETAIL_NOT_EXISTS);
        }

        // 创建新订单
        OrderDO orderDO = BeanUtils.toBean(newData, OrderDO.class);
        ozonOrderMapper.insert(orderDO);

        return orderDO.getId();
    }

}
