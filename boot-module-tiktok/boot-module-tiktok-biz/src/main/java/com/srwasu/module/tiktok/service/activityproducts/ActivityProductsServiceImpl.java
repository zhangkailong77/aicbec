package com.srwasu.module.tiktok.service.activityproducts;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.module.tiktok.controller.admin.activityproducts.vo.ActivityProductsPageReqVO;
import com.srwasu.module.tiktok.controller.admin.activityproducts.vo.ActivityProductsSaveReqVO;
import com.srwasu.module.tiktok.dal.dataobject.activityproducts.ActivityProductsDO;
import com.srwasu.module.tiktok.dal.mysql.activityproducts.ActivityProductsMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.tiktok.enums.ErrorCodeConstants.ACTIVITY_PRODUCTS_NOT_EXISTS;

/**
 * tiktok促销关联商品 Service 实现类
 *
 * @author 管理员账号
 */
@Service
@Validated
public class ActivityProductsServiceImpl implements ActivityProductsService {

    @Resource
    private ActivityProductsMapper activityProductsMapper;

    @Override
    public Long createActivityProducts(ActivityProductsSaveReqVO createReqVO) {
        // 插入
        ActivityProductsDO activityProducts = BeanUtils.toBean(createReqVO, ActivityProductsDO.class);
        activityProductsMapper.insert(activityProducts);
        // 返回
        return activityProducts.getId();
    }

    @Override
    public void updateActivityProducts(ActivityProductsSaveReqVO updateReqVO) {
        // 校验存在
        validateActivityProductsExists(updateReqVO.getId());
        // 更新
        ActivityProductsDO updateObj = BeanUtils.toBean(updateReqVO, ActivityProductsDO.class);
        activityProductsMapper.updateById(updateObj);
    }

    @Override
    public void deleteActivityProducts(Long id) {
        // 校验存在
        validateActivityProductsExists(id);
        // 删除
        activityProductsMapper.deleteById(id);
    }

    private void validateActivityProductsExists(Long id) {
        if (activityProductsMapper.selectById(id) == null) {
            throw exception(ACTIVITY_PRODUCTS_NOT_EXISTS);
        }
    }

    @Override
    public ActivityProductsDO getActivityProducts(Long id) {
        return activityProductsMapper.selectById(id);
    }

    @Override
    public PageResult<ActivityProductsDO> getActivityProductsPage(ActivityProductsPageReqVO pageReqVO) {
        return activityProductsMapper.selectPage(pageReqVO);
    }

}