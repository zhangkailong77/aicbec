package com.srwasu.module.tiktok.service.warehouses;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.tiktok.controller.admin.warehouses.vo.WarehousesPageReqVO;
import com.srwasu.module.tiktok.controller.admin.warehouses.vo.WarehousesSaveReqVO;
import com.srwasu.module.tiktok.dal.dataobject.warehouses.TiktokWarehousesDO;

import javax.validation.Valid;

/**
 * tiktok仓库 Service 接口
 *
 * @author 管理员账号
 */
public interface TiktokWarehousesService {

    /**
     * 创建tiktok仓库
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createWarehouses(@Valid WarehousesSaveReqVO createReqVO);

    /**
     * 更新tiktok仓库
     *
     * @param updateReqVO 更新信息
     */
    void updateWarehouses(@Valid WarehousesSaveReqVO updateReqVO);

    /**
     * 删除tiktok仓库
     *
     * @param id 编号
     */
    void deleteWarehouses(Integer id);

    /**
     * 获得tiktok仓库
     *
     * @param id 编号
     * @return tiktok仓库
     */
    TiktokWarehousesDO getWarehouses(Integer id);

    /**
     * 获得tiktok仓库分页
     *
     * @param pageReqVO 分页查询
     * @return tiktok仓库分页
     */
    PageResult<TiktokWarehousesDO> getWarehousesPage(WarehousesPageReqVO pageReqVO);

}