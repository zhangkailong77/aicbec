package com.srwasu.module.ozon.service.stock;

import com.baomidou.mybatisplus.extension.service.IService;
import com.srwasu.module.ozon.controller.admin.stock.dto.StockRespDTO;
import com.srwasu.module.ozon.controller.admin.stock.dto.StockSaveReqDTO;
import com.srwasu.module.ozon.controller.admin.warehouse.dto.WarehouseRespDTO;
import com.srwasu.module.ozon.dal.dataobject.stock.StockDO;

import javax.validation.Valid;
import java.util.List;

/**
 * <p>
 * ozon店铺表 服务类
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
public interface IStockService extends IService<StockDO> {

    List<StockRespDTO> getStocks(Long storeId, Long matchId);

    void updateStock(@Valid StockSaveReqDTO newData);

    List<StockRespDTO> getStocksByWarehouse(Long warehouseId,Long storeId, Long matchId);

    List<StockRespDTO> getStocksByDetailId(Long productDetailId,Long storeId, Long matchId);

    List<StockRespDTO> getProductStocks(Long storeId, Long matchId);
}
