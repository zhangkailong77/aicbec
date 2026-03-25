package com.srwasu.module.amazon.service.addresses;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.amazon.controller.admin.addresses.vo.AddressesPageReqVO;
import com.srwasu.module.amazon.controller.admin.addresses.vo.AddressesSaveReqVO;
import com.srwasu.module.amazon.dal.dataobject.addresses.AddressesDO;

import javax.validation.Valid;
import java.time.LocalDateTime;

/**
 * 地址 Service 接口
 *
 * @author BOOT源码
 */
public interface AddressesService {

    /**
     * 公司地址  type 0
     * @param sellerId
     * @param startTime
     * @param endTime
     * @return {@link Integer}
     */
    Integer bScore(Integer sellerId, LocalDateTime startTime, LocalDateTime endTime);

    /**
     * 注册地址  type 2
     * @param sellerId
     * @param startTime
     * @param endTime
     * @return {@link Integer}
     */
    Integer zcScore(Integer sellerId, LocalDateTime startTime,LocalDateTime endTime);

    /**
     * 退货地址  type 3
     * @param sellerId
     * @param startTime
     * @param endTime
     * @return {@link Integer}
     */
    Integer thScore(Integer sellerId, LocalDateTime startTime,LocalDateTime endTime);
    /**
     * 创建地址
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createAddresses(@Valid AddressesSaveReqVO createReqVO);

    /**
     * 根据卖家id获取地址
     *
     * @param id id
     * @return 编号
     */
    AddressesDO getOne(Integer id);
    AddressesDO getOneAddress(LambdaQueryWrapperX<AddressesDO> lambdaQueryWrapperX);

    /**
     * 更新地址
     *
     * @param updateReqVO 更新信息
     */
    void updateAddresses(@Valid AddressesSaveReqVO updateReqVO);

    /**
     * 选取地址enable状态
     *
     * @param id 地址id
     * @param type 地址类型
     */
    void updateAddresses(Integer id,Integer type);

    /**
     * 删除地址
     *
     * @param id 编号
     */
    void deleteAddresses(Integer id);

    /**
     * 获得地址
     *
     * @param id 编号
     * @return 地址
     */
    AddressesDO getAddresses(Integer id, Integer type);

    /**
     * 获得地址分页
     *
     * @param pageReqVO 分页查询
     * @return 地址分页
     */
    PageResult<AddressesDO> getAddressesPage(AddressesPageReqVO pageReqVO);

}
