package com.srwasu.module.lazada.service.activitygoods;

import org.apache.commons.lang3.ObjectUtils;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;

import java.util.*;
import com.srwasu.module.lazada.controller.admin.activitygoods.vo.*;
import com.srwasu.module.lazada.dal.dataobject.activitygoods.LazadaActivityGoodsDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.lazada.dal.mysql.activitygoods.LazadaActivityGoodsMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;


/**
 * lazada促销关联商品 Service 实现类
 *
 * @author 管理员账号
 */
@Service
@Validated
public class LazadaLazadaActivityGoodsServiceImpl implements LazadaActivityGoodsService {

    @Resource
    private LazadaActivityGoodsMapper lazadaActivityGoodsMapper;

    @Override
    public Long createActivityGoods(List<ActivityGoodsSaveReqVO> createReqVO) {
        // 插入
        if (!ObjectUtils.isEmpty(createReqVO)){
            List<LazadaActivityGoodsDO> list=new ArrayList<>();
            createReqVO.forEach(f->{
                list.add(BeanUtils.toBean(f, LazadaActivityGoodsDO.class));
            });
            lazadaActivityGoodsMapper.insertBatch(list);
        }

        // 返回
        return null;
    }

    @Override
    public void updateActivityGoods(List<ActivityGoodsSaveReqVO> updateReqVO) {
        // 校验存在
        if (!ObjectUtils.isEmpty(updateReqVO)){
            List<LazadaActivityGoodsDO> list=new ArrayList<>();
            updateReqVO.forEach(f->{
                list.add(BeanUtils.toBean(f, LazadaActivityGoodsDO.class));
            });
            lazadaActivityGoodsMapper.updateBatch(list);
        }


    }

    @Override
    public void deleteActivityGoods(String id) {
        // 校验存在

        // 删除
        lazadaActivityGoodsMapper.deleteBatchIds(Arrays.asList(id.split(",")));
    }



    @Override
    public List<LazadaActivityGoodsDO> getActivityGoods(String ids) {
        return lazadaActivityGoodsMapper.selectBatchIds(Arrays.asList(ids.split(",")));

    }

    @Override
    public PageResult<LazadaActivityGoodsDO> getActivityGoodsPage(ActivityGoodsPageReqVO pageReqVO) {
        return lazadaActivityGoodsMapper.selectPage(pageReqVO);
    }

}