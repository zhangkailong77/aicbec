package com.srwasu.module.ozon.service.stock;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.ozon.controller.admin.stock.dto.StockRespDTO;
import com.srwasu.module.ozon.controller.admin.stock.dto.StockSaveReqDTO;
import com.srwasu.module.ozon.controller.admin.stock.vo.StockProductVO;
import com.srwasu.module.ozon.dal.dataobject.detail.ProductDetailDO;
import com.srwasu.module.ozon.dal.dataobject.method.DeliveryMethodDO;
import com.srwasu.module.ozon.dal.dataobject.order.OrderDO;
import com.srwasu.module.ozon.dal.dataobject.stock.StockDO;
import com.srwasu.module.ozon.dal.dataobject.warehouse.WarehouseDO;
import com.srwasu.module.ozon.dal.mysql.detail.ProductDetailMapper;
import com.srwasu.module.ozon.dal.mysql.method.OzonDeliveryMethodMapper;
import com.srwasu.module.ozon.dal.mysql.order.OzonOrderMapper;
import com.srwasu.module.ozon.dal.mysql.stock.OzonStockMapper;
import com.srwasu.module.ozon.dal.mysql.warehouse.OzonWarehouseMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.stream.Collectors;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.ozon.enums.ErrorCodeConstants.*;

/**
 * <p>
 * ozon店铺表 服务实现类
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@Service("OzonStoreService")
public class StockServiceImpl extends ServiceImpl<OzonStockMapper, StockDO> implements IStockService {

    @Resource
    private OzonStockMapper ozonStockMapper;
    @Resource
    private ProductDetailMapper productDetailMapper;
    @Resource
    private OzonWarehouseMapper ozonWarehouseMapper;
    @Resource
    private OzonOrderMapper ozonOrderMapper;
    @Resource
    private OzonDeliveryMethodMapper ozonDeliveryMethodMapper;


    @Override
    public List<StockRespDTO> getStocks(Long storeId, Long matchId) {

        // 获取店铺所有的商品
        List<StockProductVO> productVOList = ozonStockMapper.selectStockProductListByDetailId(1L,storeId, matchId);

        // 遍历 productVOList 填充 StockRespDTO
        List<StockRespDTO> stockRespDTOList = productVOList.stream().map(productVO -> {

            // 使用 QueryWrapper 构造查询条件
            QueryWrapper<StockDO> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("product_detail_id", productVO.getProductDetailId());

            // 获取商品的库存信息
            List<StockDO> stockDOList = ozonStockMapper.selectList(queryWrapper);

            // 创建 StockRespDTO 对象
            StockRespDTO stockRespDTO = new StockRespDTO();
            stockRespDTO.setProductDetailId(productVO.getProductDetailId());
            stockRespDTO.setSellingPrice(productVO.getSellingPrice());
            stockRespDTO.setName(productVO.getName());
            stockRespDTO.setPhoto(productVO.getPhoto());
            stockRespDTO.setCatalogNumber(productVO.getCatalogNumber());
            stockRespDTO.setIsError(false);
            stockRespDTO.setCreateTime(productVO.getCreateTime());


            // 遍历 stockDOList，填充仓库信息
            List<StockRespDTO.WarehouseInfo> warehouseInfos = stockDOList.stream().map(stockDO -> {
                // 连接查询 ozon_warehouse 表
                WarehouseDO warehouse = ozonWarehouseMapper.selectById(stockDO.getWarehouseId());
                if (warehouse != null) {
                    StockRespDTO.WarehouseInfo warehouseInfo = new StockRespDTO.WarehouseInfo();
                    warehouseInfo.setStockId(stockDO.getId());
                    warehouseInfo.setWarehouseId(warehouse.getId());
                    warehouseInfo.setWarehouseName(warehouse.getName());
                    warehouseInfo.setQuantity(stockDO.getStockQuantity());
                    return warehouseInfo;
                }
                return null;
            }).filter(Objects::nonNull).collect(Collectors.toList());

            stockRespDTO.setOwnerWarehouses(warehouseInfos);

            return stockRespDTO;
        }).collect(Collectors.toList());

        return stockRespDTOList;
    }


    @Override
    public void updateStock(StockSaveReqDTO newData) {
        LambdaQueryWrapperX<StockDO> queryWrapper = new LambdaQueryWrapperX<>();

        queryWrapper
                .eqIfPresent(StockDO::getIsLive, 0)
                .eqIfPresent(StockDO::getMatchId, newData.getMatchId())
                .eqIfPresent(StockDO::getStoreId, newData.getStoreId())
                .eqIfPresent(StockDO::getWarehouseId, newData.getWarehouseId())
                .eqIfPresent(StockDO::getProductDetailId, newData.getProductDetailId());

        StockDO stockDO = ozonStockMapper.selectOne(queryWrapper);

        if (stockDO == null) {
            checkCanCreateStock(newData.getWarehouseId(), newData.getProductDetailId(), newData.getStoreId(), newData.getMatchId());

            StockDO newStock = BeanUtils.toBean(newData, StockDO.class);
            ozonStockMapper.insert(newStock);
            // 固定的 shipmentId 列表
            List<String> shipmentIds = Arrays.asList("EM2731", "ZP5318", "GI0593");

            for (int i = 0; i < 3; i++) {
                if (ozonOrderMapper.getAllOrders(newData.getStoreId(), newData.getMatchId()).size() < 3) {

                    QueryWrapper<ProductDetailDO> productDetailQueryWrapper = new QueryWrapper<>();
                    productDetailQueryWrapper.eq("id", newStock.getProductDetailId())
                            .eq("match_id", newData.getMatchId())
                            .eq("store_id", newData.getStoreId());
                    ProductDetailDO productDetailDO = productDetailMapper.selectOne(productDetailQueryWrapper);

                    if (productDetailDO == null) {
                        throw exception(OZON_PRODUCT_DETAIL_NOT_EXISTS);
                    }

                    OrderDO orderDO = new OrderDO();

                    // 生成1到3之间的随机数量
                    Random random = new Random();
                    int quantity = random.nextInt(1) + 2;
                    orderDO.setQuantity(quantity);

                    // 使用固定的 shipmentId
                    String shipmentId = shipmentIds.get(i);
                    orderDO.setShipmentId(shipmentId);

                    // 将 quantity 转换为 BigDecimal
                    BigDecimal quantityBigDecimal = new BigDecimal(quantity);

                    // 使用 BigDecimal.multiply() 进行乘法运算
                    BigDecimal totalPrice = productDetailDO.getPrice().multiply(quantityBigDecimal);

                    // 设置订单总价
                    orderDO.setPrice(totalPrice);

                    orderDO.setProductDetailId(newData.getProductDetailId());
                    orderDO.setWarehouseId(newData.getWarehouseId());
                    orderDO.setStoreId(newData.getStoreId());
                    orderDO.setMatchId(newData.getMatchId());

                    QueryWrapper<DeliveryMethodDO> deliveryMethodQueryWrapper = new QueryWrapper<>();
                    deliveryMethodQueryWrapper.eq("warehouse_id", newData.getWarehouseId())
                            .eq("status", "active")
                            .eq("store_id", newData.getStoreId())
                            .eq("match_id", newData.getMatchId())
                            .eq("is_live", 0);

                    List<DeliveryMethodDO> deliveryMethodDOList = ozonDeliveryMethodMapper.selectList(deliveryMethodQueryWrapper);

                    // 随机选择一个配送方式
                    if (!deliveryMethodDOList.isEmpty()) {
                        DeliveryMethodDO randomDeliveryMethod = deliveryMethodDOList.get(random.nextInt(deliveryMethodDOList.size()));
                        orderDO.setDeliveryMethodId(randomDeliveryMethod.getId());
                    } else {
                        throw exception(OZON_DELIVERY_METHOD_NOT_EXISTS);
                    }

                    // 插入订单
                    ozonOrderMapper.insert(orderDO);
                }
            }

        } else {
            stockDO.setStockQuantity(newData.getStockQuantity());
            ozonStockMapper.updateById(stockDO);
        }
    }

    @Override
    public List<StockRespDTO> getStocksByWarehouse(Long warehouseId,Long storeId, Long matchId) {
        WarehouseDO warehouseDO = ozonWarehouseMapper.selectActiveWarehouseById(warehouseId, storeId,  matchId);
        if (warehouseDO==null){
            throw exception(OZON_WAREHOUSE_NOT_EXISTS);
        }

        List<StockProductVO> stockProductVOList = ozonStockMapper.selectWarehouseStockProductList(warehouseId, storeId, matchId);

        return BeanUtils.toBean(stockProductVOList, StockRespDTO.class);
    }

    @Override
    public List<StockRespDTO> getStocksByDetailId(Long productDetailId, Long storeId, Long matchId) {

        List<StockProductVO> stockProductVOList = ozonStockMapper.selectStockProductListByDetailId(productDetailId, storeId, matchId);

        return BeanUtils.toBean(stockProductVOList, StockRespDTO.class);
    }

    @Override
    public List<StockRespDTO> getProductStocks(Long storeId, Long matchId) {
        List<StockProductVO> stockProductVOList = ozonStockMapper.selectAllProducts(storeId, matchId);

        return BeanUtils.toBean(stockProductVOList, StockRespDTO.class);
    }

    public void checkCanCreateStock(Long warehouseId, Long productDetailId, Long storeId, Long matchId) {
        QueryWrapper<WarehouseDO> warehouseQueryWrapper = new QueryWrapper<>();
        warehouseQueryWrapper.eq("id", warehouseId)
                .eq("status", "active")
                .eq("match_id", matchId)
                .eq("store_id", storeId)
                .eq("is_live", 0);
        WarehouseDO warehouseDO = ozonWarehouseMapper.selectOne(warehouseQueryWrapper);

        if (warehouseDO == null) {
            throw exception(OZON_WAREHOUSE_NOT_EXISTS);
        }

        QueryWrapper<ProductDetailDO> productDetailQueryWrapper = new QueryWrapper<>();
        productDetailQueryWrapper.eq("id", productDetailId)
                .eq("match_id", matchId)
                .eq("store_id", storeId);
        ProductDetailDO productDetailDO = productDetailMapper.selectOne(productDetailQueryWrapper);

        if (productDetailDO == null) {
            throw exception(OZON_PRODUCT_DETAIL_NOT_EXISTS);
        }
    }

}
