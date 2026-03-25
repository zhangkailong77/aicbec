package com.srwasu.module.ozon.service.method;

import com.baomidou.mybatisplus.extension.service.IService;
import com.srwasu.module.ozon.controller.admin.method.vo.DeliveryMethodSaveReqVO;
import com.srwasu.module.ozon.dal.dataobject.method.DeliveryMethodDO;

import java.util.List;


/**
 * <p>
 * ozon配送方式 服务类
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
public interface IDeliveryMethodService extends IService<DeliveryMethodDO> {

    Long createDeliveryMethod(DeliveryMethodSaveReqVO deliveryMethodSaveReqVO);

    void updateDeliveryMethod(Long id, DeliveryMethodSaveReqVO deliveryMethodSaveReqVO);

    void deleteDeliveryMethod(Long id, Long storeId,Long matchId);

    boolean checkMethodNameUnique(String name,Long excludeId,Long matchId,Long storeId);

    void archiveDeliveryMethod(Long id, Long storeId,Long matchId);

    List<DeliveryMethodSaveReqVO> getWarehouseDeliveryMethod(Long warehouseId, Long storeId,Long matchId);
}

