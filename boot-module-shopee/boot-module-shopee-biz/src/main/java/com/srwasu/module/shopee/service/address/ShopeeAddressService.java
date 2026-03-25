package com.srwasu.module.shopee.service.address;

import java.util.*;
import javax.validation.Valid;
import com.srwasu.module.shopee.controller.admin.address.vo.*;
import com.srwasu.module.shopee.dal.dataobject.address.AddressDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

/**
 * shioee发货地址 Service 接口
 *
 * @author 管理员账号
 */
public interface ShopeeAddressService {

    /**
     * 创建shioee发货地址
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createAddress(@Valid AddressSaveReqVO createReqVO);

    /**
     * 更新shioee发货地址
     *
     * @param updateReqVO 更新信息
     */
    void updateAddress(@Valid AddressSaveReqVO updateReqVO);

    /**
     * 删除shioee发货地址
     *
     * @param id 编号
     */
    void deleteAddress(Long id);

    /**
     * 获得shioee发货地址
     *
     * @param id 编号
     * @return shioee发货地址
     */
    AddressDO getAddress(Long id);

    /**
     * 获得shioee发货地址分页
     *
     * @param pageReqVO 分页查询
     * @return shioee发货地址分页
     */
    PageResult<AddressDO> getAddressPage(AddressPageReqVO pageReqVO);

    AddressDO getReturnAddress();
}