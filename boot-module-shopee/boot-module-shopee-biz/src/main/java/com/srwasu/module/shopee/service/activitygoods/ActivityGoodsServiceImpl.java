package com.srwasu.module.shopee.service.activitygoods;

import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import com.srwasu.module.shopee.controller.admin.activitygoods.vo.*;
import com.srwasu.module.shopee.dal.dataobject.activitygoods.ActivityGoodsDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.shopee.dal.mysql.activitygoods.ActivityGoodsMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;


/**
 * shopee促销关联商品 Service 实现类
 *
 * @author 管理员账号
 */
@Service
@Validated
public class ActivityGoodsServiceImpl implements ActivityGoodsService {

    @Autowired
    private ActivityGoodsMapper activityGoodsMapper;

    @Override
    public Long createActivityGoods(List<ActivityGoodsSaveReqVO> createReqVO) {
        // 插入
        if (!ObjectUtils.isEmpty(createReqVO)){
            List<ActivityGoodsDO> list =new ArrayList<>();
            createReqVO.forEach(f->{
                list.add(BeanUtils.toBean(f, ActivityGoodsDO.class));
            });
            activityGoodsMapper.insertBatch(list);
        }

        // 返回
        return null;
    }

    @Override
    public void updateActivityGoods(List<ActivityGoodsSaveReqVO> updateReqVO) {
        // 校验存在
        //validateActivityGoodsExists(updateReqVO.getId());
        // 更新
        if (!ObjectUtils.isEmpty(updateReqVO)){
            List<ActivityGoodsDO> list=new ArrayList<>();
            updateReqVO.forEach(f->{
                list.add(BeanUtils.toBean(f, ActivityGoodsDO.class));
            });
            activityGoodsMapper.updateBatch(list);
        }

    }

    @Override
    public void deleteActivityGoods(String id) {
        // 校验存在
       // validateActivityGoodsExists(id);
        // 删除
        activityGoodsMapper.deleteBatchIds(Arrays.asList(id.split(",")));
    }

    private void validateActivityGoodsExists(Long id) {
        if (activityGoodsMapper.selectById(id) == null) {
           // throw exception(ACTIVITY_GOODS_NOT_EXISTS);
        }
    }

    @Override
    public List<ActivityGoodsDO> getActivityGoods(String ids) {
        return activityGoodsMapper.selectBatchIds(Arrays.asList(ids.split(",")));
    }

    @Override
    public PageResult<ActivityGoodsDO> getActivityGoodsPage(ActivityGoodsPageReqVO pageReqVO) {
        return activityGoodsMapper.selectPage(pageReqVO);
    }

}