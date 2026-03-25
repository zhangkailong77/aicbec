package com.srwasu.module.tiktok.service.activity;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.util.MyBatisUtils;
import com.srwasu.module.tiktok.controller.admin.activity.vo.ActivityPageReqVO;
import com.srwasu.module.tiktok.controller.admin.activity.vo.ActivityRespVO;
import com.srwasu.module.tiktok.controller.admin.activity.vo.ActivitySaveReqVO;
import com.srwasu.module.tiktok.dal.dataobject.activity.TiktokActivityDO;
import com.srwasu.module.tiktok.dal.dataobject.activitygift.ActivityGiftDO;
import com.srwasu.module.tiktok.dal.dataobject.activityproducts.ActivityProductsDO;
import com.srwasu.module.tiktok.dal.dataobject.vouchersetting.VoucherSettingDO;
import com.srwasu.module.tiktok.dal.mysql.activity.TiktokActivityMapper;
import com.srwasu.module.tiktok.dal.mysql.activitygift.ActivityGiftMapper;
import com.srwasu.module.tiktok.dal.mysql.activityproducts.ActivityProductsMapper;
import com.srwasu.module.tiktok.dal.mysql.vouchersetting.VoucherSettingMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.tiktok.enums.ErrorCodeConstants.ACTIVITY_NOT_EXISTS1;

/**
 * tiktok促销活动 Service 实现类
 *
 * @author 管理员账号
 */
@Service
@Validated
public class TiktokActivityServiceImpl implements TiktokActivityService {

    @Resource
    private TiktokActivityMapper tiktokActivityMapper;
    @Resource
    private ActivityGiftMapper activityGiftMapper;
    @Resource
    private VoucherSettingMapper voucherSettingMapper;
    @Resource
    private ActivityProductsMapper activityProductsMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createActivity(ActivitySaveReqVO createReqVO) {
        // 插入
        TiktokActivityDO activity = BeanUtils.toBean(createReqVO, TiktokActivityDO.class);
        tiktokActivityMapper.insert(activity);
        //分三种情况
        //1.如果是优惠券设置需要插入表，关联活动id
        if (createReqVO.getType()==5 && createReqVO.getVoucherSettingDO()!=null){
            VoucherSettingDO voucherSettingDO = createReqVO.getVoucherSettingDO();
            voucherSettingDO.setActivityId(Math.toIntExact(activity.getId()));
            voucherSettingMapper.insert(voucherSettingDO);
        }
        //2.如果是赠送礼物的话，需要关联活动礼物表
        if (createReqVO.getType()==3 && createReqVO.getActivityGiftDOList().size()!=0){
            List<ActivityGiftDO> activityGiftDOList = createReqVO.getActivityGiftDOList();
            List<ActivityGiftDO> collect = activityGiftDOList.stream().peek(activityGiftDO ->
                            activityGiftDO.setActivityId(activity.getId())
                    ).collect(Collectors.toList());
            activityGiftMapper.insertBatch(collect);
        }
        //3.每一个都需要关联活动产品表
        if (createReqVO.getActivityProductsDOList()!=null && createReqVO.getActivityProductsDOList().size()!=0){
            List<ActivityProductsDO> activityProductsDOList = createReqVO.getActivityProductsDOList().stream().peek(activityProductsDO ->
                    activityProductsDO.setActivityId(activity.getId())).collect(Collectors.toList());
            activityProductsMapper.insertBatch(activityProductsDOList);
        }
        return activity.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateActivity(ActivitySaveReqVO updateReqVO) {
        // 校验存在
        validateActivityExists(updateReqVO.getId());
        // 更新
        TiktokActivityDO updateObj = BeanUtils.toBean(updateReqVO, TiktokActivityDO.class);
        tiktokActivityMapper.updateById(updateObj);
        //分三种情况
        //1.如果是优惠券设置需要插入表，关联活动id
        if (updateReqVO.getType()==5 && updateReqVO.getVoucherSettingDO()!=null){
            voucherSettingMapper.updateById(updateReqVO.getVoucherSettingDO());
        }
        //2.如果是赠送礼物的话，需要关联活动礼物表
        if (updateReqVO.getType()==3 && updateReqVO.getActivityGiftDOList().size()!=0){
            activityGiftMapper.updateBatch(updateReqVO.getActivityGiftDOList());
        }
        //3.每一个都需要关联活动产品表
        if (updateReqVO.getActivityProductsDOList()!=null && updateReqVO.getActivityProductsDOList().size()!=0){
            activityProductsMapper.updateBatch(updateReqVO.getActivityProductsDOList());
        }

    }

    @Override
    public void deleteActivity(Long id) {
        // 校验存在
        validateActivityExists(id);
        // 删除
        tiktokActivityMapper.deleteById(id);
    }

    private void validateActivityExists(Long id) {
        if (tiktokActivityMapper.selectById(id) == null) {
            throw exception(ACTIVITY_NOT_EXISTS1);
        }
    }

    @Override
    public ActivityRespVO getActivity(Long id) {
        TiktokActivityDO tiktokActivityDO = tiktokActivityMapper.selectById(id);
        ActivityRespVO activitySaveReqVO = BeanUtils.toBean(tiktokActivityDO, ActivityRespVO.class);
        //1.如果是优惠券设置需要插入表，关联活动id
        if (tiktokActivityDO.getType()==5 ){
            List<VoucherSettingDO> voucherSettingDOList = voucherSettingMapper.selectList(new LambdaQueryWrapperX<VoucherSettingDO>().eq(VoucherSettingDO::getActivityId, tiktokActivityDO.getId()));
            activitySaveReqVO.setVoucherSettingDOList(voucherSettingDOList);
        }
        //2.如果是赠送礼物的话，需要关联活动礼物表
        if (tiktokActivityDO.getType()==3){
            List<ActivityGiftDO> activityGiftDOList = activityGiftMapper.selectList(new LambdaQueryWrapperX<ActivityGiftDO>().eq(ActivityGiftDO::getActivityId, tiktokActivityDO.getId()));
            activitySaveReqVO.setActivityGiftDOList(activityGiftDOList);
        }
        List<ActivityProductsDO> activityProductsDOList = activityProductsMapper.selectList(new LambdaQueryWrapperX<ActivityProductsDO>().eq(ActivityProductsDO::getActivityId, tiktokActivityDO.getId()));
        activitySaveReqVO.setActivityProductsDOList(activityProductsDOList);
        return activitySaveReqVO;
    }

    @Override
    public PageResult<ActivityRespVO> getActivityPage(ActivityPageReqVO pageReqVO) {

        PageResult<TiktokActivityDO> tiktokActivityDOPageResult = tiktokActivityMapper.selectPage(pageReqVO);
        List<ActivityRespVO> list = tiktokActivityDOPageResult.getList().stream().map(tiktokActivityDO -> {
            ActivityRespVO activitySaveReqVO = BeanUtils.toBean(tiktokActivityDO, ActivityRespVO.class);
            //1.如果是优惠券设置需要插入表，关联活动id
            if (tiktokActivityDO.getType()==5 ){
                List<VoucherSettingDO> voucherSettingDOList = voucherSettingMapper.selectList(new LambdaQueryWrapperX<VoucherSettingDO>().eq(VoucherSettingDO::getActivityId, tiktokActivityDO.getId()));
                activitySaveReqVO.setVoucherSettingDOList(voucherSettingDOList);
            }
            //2.如果是赠送礼物的话，需要关联活动礼物表
            if (tiktokActivityDO.getType()==3){
                List<ActivityGiftDO> activityGiftDOList = activityGiftMapper.selectList(new LambdaQueryWrapperX<ActivityGiftDO>().eq(ActivityGiftDO::getActivityId, tiktokActivityDO.getId()));
                activitySaveReqVO.setActivityGiftDOList(activityGiftDOList);
            }
            List<ActivityProductsDO> activityProductsDOList = activityProductsMapper.selectList(new LambdaQueryWrapperX<ActivityProductsDO>().eq(ActivityProductsDO::getActivityId, tiktokActivityDO.getId()));
            activitySaveReqVO.setActivityProductsDOList(activityProductsDOList);
            return activitySaveReqVO;
        }).collect(Collectors.toList());
        // MyBatis Plus 查询
        IPage<ActivityRespVO> mpPage = MyBatisUtils.buildPage(pageReqVO);
        mpPage.setRecords(list);
        mpPage.setTotal(tiktokActivityDOPageResult.getTotal());
        // 转换返回
        return new PageResult<>(mpPage.getRecords(), mpPage.getTotal());
    }

}