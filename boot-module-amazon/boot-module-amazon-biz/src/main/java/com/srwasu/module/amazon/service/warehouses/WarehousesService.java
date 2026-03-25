package com.srwasu.module.amazon.service.warehouses;

import java.util.*;
import javax.validation.Valid;
import javax.validation.Valid;

import com.srwasu.module.amazon.controller.admin.warehouses.vo.*;
import com.srwasu.module.amazon.dal.dataobject.warehouses.WarehousesDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;


/**
 * 亚马逊仓库 Service 接口
 *
 * @author BOOT源码
 */
public interface WarehousesService {

    /**
     * 创建亚马逊仓库
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createWarehouses(@Valid WarehousesSaveReqVO createReqVO);

    /**
     * 更新亚马逊仓库
     *
     * @param updateReqVO 更新信息
     */
    void updateWarehouses(@Valid WarehousesSaveReqVO updateReqVO);

    /**
     * 删除亚马逊仓库
     *
     * @param id 编号
     */
    void deleteWarehouses(Integer id);

    /**
     * 获得亚马逊仓库
     *
     * @return 亚马逊仓库
     */
    WarehousesDO getWarehouses();

    /**
     * 获得亚马逊仓库分页
     *
     * @param pageReqVO 分页查询
     * @return 亚马逊仓库分页
     */
    PageResult<WarehousesDO> getWarehousesPage(WarehousesPageReqVO pageReqVO);

}
