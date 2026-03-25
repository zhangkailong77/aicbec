package com.srwasu.module.tiktok.service.vouchersetting;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.module.tiktok.controller.admin.vouchersetting.vo.VoucherSettingPageReqVO;
import com.srwasu.module.tiktok.controller.admin.vouchersetting.vo.VoucherSettingSaveReqVO;
import com.srwasu.module.tiktok.dal.dataobject.vouchersetting.VoucherSettingDO;
import com.srwasu.module.tiktok.dal.mysql.vouchersetting.VoucherSettingMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.tiktok.enums.ErrorCodeConstants.VOUCHER_SETTING_NOT_EXISTS;

/**
 * tiktok优惠券设置 Service 实现类
 *
 * @author 管理员账号
 */
@Service
@Validated
public class VoucherSettingServiceImpl implements VoucherSettingService {

    @Resource
    private VoucherSettingMapper voucherSettingMapper;

    @Override
    public Integer createVoucherSetting(VoucherSettingSaveReqVO createReqVO) {
        // 插入
        VoucherSettingDO voucherSetting = BeanUtils.toBean(createReqVO, VoucherSettingDO.class);
        voucherSettingMapper.insert(voucherSetting);
        // 返回
        return voucherSetting.getId();
    }

    @Override
    public void updateVoucherSetting(VoucherSettingSaveReqVO updateReqVO) {
        // 校验存在
        validateVoucherSettingExists(updateReqVO.getId());
        // 更新
        VoucherSettingDO updateObj = BeanUtils.toBean(updateReqVO, VoucherSettingDO.class);
        voucherSettingMapper.updateById(updateObj);
    }

    @Override
    public void deleteVoucherSetting(Integer id) {
        // 校验存在
        validateVoucherSettingExists(id);
        // 删除
        voucherSettingMapper.deleteById(id);
    }

    private void validateVoucherSettingExists(Integer id) {
        if (voucherSettingMapper.selectById(id) == null) {
            throw exception(VOUCHER_SETTING_NOT_EXISTS);
        }
    }

    @Override
    public VoucherSettingDO getVoucherSetting(Integer id) {
        return voucherSettingMapper.selectById(id);
    }

    @Override
    public PageResult<VoucherSettingDO> getVoucherSettingPage(VoucherSettingPageReqVO pageReqVO) {
        return voucherSettingMapper.selectPage(pageReqVO);
    }

}