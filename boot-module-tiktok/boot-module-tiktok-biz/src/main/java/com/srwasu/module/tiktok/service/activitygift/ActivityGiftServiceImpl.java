package com.srwasu.module.tiktok.service.activitygift;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.module.tiktok.controller.admin.activitygift.vo.ActivityGiftPageReqVO;
import com.srwasu.module.tiktok.controller.admin.activitygift.vo.ActivityGiftSaveReqVO;
import com.srwasu.module.tiktok.dal.dataobject.activitygift.ActivityGiftDO;
import com.srwasu.module.tiktok.dal.mysql.activitygift.ActivityGiftMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.tiktok.enums.ErrorCodeConstants.ACTIVITY_GIFT_NOT_EXISTS;

/**
 * tiktok促销活动创建赠送礼物关联 Service 实现类
 *
 * @author 管理员账号
 */
@Service
@Validated
public class ActivityGiftServiceImpl implements ActivityGiftService {

    @Resource
    private ActivityGiftMapper activityGiftMapper;

    @Override
    public Integer createActivityGift(ActivityGiftSaveReqVO createReqVO) {
        // 插入
        ActivityGiftDO activityGift = BeanUtils.toBean(createReqVO, ActivityGiftDO.class);
        activityGiftMapper.insert(activityGift);
        // 返回
        return activityGift.getId();
    }

    @Override
    public void updateActivityGift(ActivityGiftSaveReqVO updateReqVO) {
        // 校验存在
        validateActivityGiftExists(updateReqVO.getId());
        // 更新
        ActivityGiftDO updateObj = BeanUtils.toBean(updateReqVO, ActivityGiftDO.class);
        activityGiftMapper.updateById(updateObj);
    }

    @Override
    public void deleteActivityGift(Integer id) {
        // 校验存在
        validateActivityGiftExists(id);
        // 删除
        activityGiftMapper.deleteById(id);
    }

    private void validateActivityGiftExists(Integer id) {
        if (activityGiftMapper.selectById(id) == null) {
            throw exception(ACTIVITY_GIFT_NOT_EXISTS);
        }
    }

    @Override
    public ActivityGiftDO getActivityGift(Integer id) {
        return activityGiftMapper.selectById(id);
    }

    @Override
    public PageResult<ActivityGiftDO> getActivityGiftPage(ActivityGiftPageReqVO pageReqVO) {
        return activityGiftMapper.selectPage(pageReqVO);
    }

}