package com.srwasu.module.ozon.service.warehouse;

import com.baomidou.mybatisplus.extension.service.IService;
import com.srwasu.module.ozon.controller.admin.warehouse.vo.WarehouseOptionVO;
import com.srwasu.module.ozon.controller.admin.warehouse.dto.WarehouseRespDTO;
import com.srwasu.module.ozon.controller.admin.warehouse.dto.WarehouseSaveReqDTO;
import com.srwasu.module.ozon.dal.dataobject.warehouse.WarehouseDO;

import javax.validation.Valid;
import java.util.List;

/**
 * <p>
 * ozon仓库表 服务类
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
public interface IWarehouseService extends IService<WarehouseDO> {

    List<WarehouseRespDTO> getAllWarehouses(Long storeId, Long matchId) ;

    WarehouseRespDTO getWarehouseById(Long id, Long storeId, Long matchId);

    Long createWarehouse(@Valid WarehouseSaveReqDTO createReqVO);

    void updateWarehouse(Long id, @Valid WarehouseSaveReqDTO updateReqVO);

    void deleteWarehouse(Long id, Long storeId, Long matchId);

    void archiveWarehouse(Long id, Long storeId, Long matchId);

    void activeWarehouse(Long id, Long storeId, Long matchId);

    List<WarehouseOptionVO> getWarehouseOptions(Long storeId, Long matchId);


}
