package com.srwasu.module.tiktok.service.vouchersetting;

import java.util.*;
import javax.validation.Valid;
import com.srwasu.module.tiktok.controller.admin.vouchersetting.vo.*;
import com.srwasu.module.tiktok.dal.dataobject.vouchersetting.VoucherSettingDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

/**
 * tiktok优惠券设置 Service 接口
 *
 * @author 管理员账号
 */
public interface VoucherSettingService {

    /**
     * 创建tiktok优惠券设置
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createVoucherSetting(@Valid VoucherSettingSaveReqVO createReqVO);

    /**
     * 更新tiktok优惠券设置
     *
     * @param updateReqVO 更新信息
     */
    void updateVoucherSetting(@Valid VoucherSettingSaveReqVO updateReqVO);

    /**
     * 删除tiktok优惠券设置
     *
     * @param id 编号
     */
    void deleteVoucherSetting(Integer id);

    /**
     * 获得tiktok优惠券设置
     *
     * @param id 编号
     * @return tiktok优惠券设置
     */
    VoucherSettingDO getVoucherSetting(Integer id);

    /**
     * 获得tiktok优惠券设置分页
     *
     * @param pageReqVO 分页查询
     * @return tiktok优惠券设置分页
     */
    PageResult<VoucherSettingDO> getVoucherSettingPage(VoucherSettingPageReqVO pageReqVO);

}