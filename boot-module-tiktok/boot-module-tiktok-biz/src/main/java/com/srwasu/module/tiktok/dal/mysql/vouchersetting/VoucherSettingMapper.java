package com.srwasu.module.tiktok.dal.mysql.vouchersetting;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.tiktok.controller.admin.vouchersetting.vo.VoucherSettingPageReqVO;
import com.srwasu.module.tiktok.dal.dataobject.vouchersetting.VoucherSettingDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * tiktok优惠券设置 Mapper
 *
 * @author 管理员账号
 */
@Mapper
public interface VoucherSettingMapper extends BaseMapperX<VoucherSettingDO> {

    default PageResult<VoucherSettingDO> selectPage(VoucherSettingPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<VoucherSettingDO>()
                .eqIfPresent(VoucherSettingDO::getActivityId, reqVO.getActivityId())
                .eqIfPresent(VoucherSettingDO::getType, reqVO.getType())
                .eqIfPresent(VoucherSettingDO::getMoney, reqVO.getMoney())
                .eqIfPresent(VoucherSettingDO::getMiniSpendType, reqVO.getMiniSpendType())
                .eqIfPresent(VoucherSettingDO::getMinSpend, reqVO.getMinSpend())
                .eqIfPresent(VoucherSettingDO::getSellerId, reqVO.getSellerId())
                .eqIfPresent(VoucherSettingDO::getUsageQuantity, reqVO.getUsageQuantity())
                .eqIfPresent(VoucherSettingDO::getClaims, reqVO.getClaims())
                .eqIfPresent(VoucherSettingDO::getMaxDiscountType, reqVO.getMaxDiscountType())
                .eqIfPresent(VoucherSettingDO::getMaxDiscount, reqVO.getMaxDiscount())
                .betweenIfPresent(VoucherSettingDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(VoucherSettingDO::getId));
    }

}