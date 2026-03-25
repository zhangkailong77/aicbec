package com.srwasu.module.shopee.service.freight;

import java.util.*;
import javax.validation.Valid;
import com.srwasu.module.shopee.controller.admin.freight.vo.*;
import com.srwasu.module.shopee.dal.dataobject.freight.FreightDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

/**
 * shopee-快递 Service 接口
 *
 * @author 管理员账号
 */
public interface FreightService {

    /**
     * 创建shopee-快递
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createFreight(@Valid FreightSaveReqVO createReqVO);

    /**
     * 更新shopee-快递
     *
     * @param updateReqVO 更新信息
     */
    void updateFreight(@Valid FreightSaveReqVO updateReqVO);

    /**
     * 删除shopee-快递
     *
     * @param id 编号
     */
    void deleteFreight(Long id);

    /**
     * 获得shopee-快递
     *
     * @param id 编号
     * @return shopee-快递
     */
    FreightDO getFreight(Long id);

    /**
     * 获得shopee-快递分页
     *
     * @param pageReqVO 分页查询
     * @return shopee-快递分页
     */
    PageResult<FreightDO> getFreightPage(FreightPageReqVO pageReqVO);

    FreightDO getFreightData(long sid);
}