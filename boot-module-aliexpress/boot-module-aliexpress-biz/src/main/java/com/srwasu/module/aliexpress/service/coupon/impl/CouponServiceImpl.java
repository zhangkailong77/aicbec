package com.srwasu.module.aliexpress.service.coupon.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.srwasu.framework.mybatis.core.util.MyBatisUtils;
import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
import com.srwasu.module.aliexpress.controller.admin.buyerinfo.vo.BuyerInfoRespVO;
import com.srwasu.module.aliexpress.dal.dataobject.coupon.CouponGoodsRefDO;
import com.srwasu.module.aliexpress.dal.dataobject.coupon.CouponUserRefDO;
import com.srwasu.module.aliexpress.dal.mysql.coupon.CouponGoodsRefMapper;
import com.srwasu.module.aliexpress.dal.mysql.coupon.CouponUserRefMapper;
import com.srwasu.module.aliexpress.dal.mysql.goods.GoodsImgRefMapper;
import com.srwasu.module.aliexpress.dal.mysql.sellerinfo.SellerInfoMapper;
import com.srwasu.module.aliexpress.service.coupon.CouponService;
import com.srwasu.module.system.api.user.AdminUserApi;
import com.srwasu.module.system.api.user.dto.AdminUserRespDTO;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import com.srwasu.module.aliexpress.controller.admin.coupon.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.coupon.CouponDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.aliexpress.dal.mysql.coupon.CouponMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.aliexpress.enums.ErrorCodeConstants.*;

/**
 * 速卖通-店铺优惠券 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class CouponServiceImpl implements CouponService {

    @Resource
    private CouponMapper couponMapper;
    @Resource
    private CouponGoodsRefMapper goodsRefMapper;
    @Resource
    private CouponUserRefMapper userRefMapper;
    @Resource
    private AdminUserApi adminUserApi;
    @Resource
    private GoodsImgRefMapper goodsImgRefMapper;
    @Resource
    private SellerInfoMapper sellerInfoMapper;
    // 优惠券结束时间是两小时后的优惠券类型
    private static final List<Integer> TYPES = Arrays.asList(Integer.valueOf(3), Integer.valueOf(4));

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createCoupon(CouponSaveReqVO createReqVO) {
        AdminUserRespDTO user = adminUserApi.getUser(SecurityFrameworkUtils.getLoginUserId());
        // 如果是定向发放型优惠券需要校验用户是否为空
        if(createReqVO.getType().equals(Integer.valueOf(2))){
            if(CollectionUtils.isEmpty(createReqVO.getUserList())){
                throw exception(USER_LIST_NOT_EXISTS);
            }
        }
        // 校验使用条件是否填写
        if (Objects.nonNull(createReqVO.getUseConditionType()) && Integer.valueOf(1).equals(createReqVO.getUseConditionType())) {
            if (Objects.isNull(createReqVO.getOrderAmount())) {
                throw exception(USE_QUERY_NOT_EXISTS);
            }
        }
        // 校验使用时间
        if (Objects.nonNull(createReqVO.getUseTimeType())) {
            if (Integer.valueOf(1).equals(createReqVO.getUseTimeType())) {
                if (Objects.isNull(createReqVO.getUseDays())) {
                    throw exception(USE_TIME_NOT_EXISTS);
                }
            } else if(Integer.valueOf(2).equals(createReqVO.getUseTimeType())){
                if (Objects.isNull(createReqVO.getValidBeginTime()) || Objects.isNull(createReqVO.getValidEndTime())) {
                    throw exception(USE_TIME_NOT_EXISTS);
                }
                if (createReqVO.getValidBeginTime().isAfter(createReqVO.getValidEndTime()) ||createReqVO.getValidBeginTime().equals(createReqVO.getValidEndTime())) {
                    throw exception(VALID_BEGIN_GT_END_TIME);
                }

            }
        }
        // 插入
        CouponDO coupon = BeanUtils.toBean(createReqVO, CouponDO.class);
        coupon.setCreator(user.getId().toString());
        coupon.setCreateName(user.getNickname());
        // 默认未开始
        coupon.setStatus(0);
        LocalDateTime activeBeginTime = coupon.getActiveBeginTime();
        LocalDateTime activeEndTime = coupon.getActiveEndTime();
        if (TYPES.contains(createReqVO.getType())) {

            // 3 秒抢优惠券活动 4 聚人气优惠券活动 结束时间为 活动开始两小时后结束
            coupon.setActiveEndTime(coupon.getActiveBeginTime().plusHours(2));
            activeEndTime = coupon.getActiveEndTime();
        }
        if (activeBeginTime.isAfter(activeEndTime) ||activeBeginTime.equals(activeEndTime)) {
            throw exception(START_TIME_CANNOT_LATER_END_TIME);
        }
        // 优惠券状态修改
        if (activeBeginTime.isBefore(LocalDateTime.now())) {
            coupon.setStatus(1);
        }
        if (activeEndTime.isBefore(LocalDateTime.now())) {
            coupon.setStatus(2);
        }
        if(user.getDeptId()!=101){
            coupon.setTeamId(sellerInfoMapper.selectTeamId(user.getId()));
        }
        couponMapper.insert(coupon);
        List<String> goodsList = createReqVO.getGoodsList();
        if (CollectionUtils.isNotEmpty(goodsList)) {
            List<CouponGoodsRefDO> refDOList = goodsList.stream().map(item -> {
                CouponGoodsRefDO refDO = new CouponGoodsRefDO();
                refDO.setCouponId(coupon.getId());
                refDO.setCreateName(user.getNickname());
                refDO.setGoodsId(Long.valueOf(item));
                return refDO;
            }).collect(Collectors.toList());
            List<CouponGoodsRefDO> couponGoodsRefDOS = BeanUtils.toBean(refDOList, CouponGoodsRefDO.class);
            goodsRefMapper.insertBatch(couponGoodsRefDOS);
        }
        List<String> userList = createReqVO.getUserList();
        if (CollectionUtils.isNotEmpty(userList)) {
            List<CouponUserRefDO> refDOList = userList.stream().map(item -> {
                CouponUserRefDO refDO = new CouponUserRefDO();
                refDO.setUserId(Long.valueOf(item));
                refDO.setCouponId(coupon.getId());
                refDO.setCreateName(user.getNickname());
                return refDO;
            }).collect(Collectors.toList());
            List<CouponUserRefDO> couponUserRefDOS = BeanUtils.toBean(refDOList, CouponUserRefDO.class);
            userRefMapper.insertBatch(couponUserRefDOS);
        }
        // 返回
        return coupon.getId();
    }

    @Override
    public void updateCoupon(CouponSaveReqVO updateReqVO) {
        // 校验存在
        validateCouponExists(updateReqVO.getId());
        // 更新
        CouponDO updateObj = BeanUtils.toBean(updateReqVO, CouponDO.class);
        couponMapper.updateById(updateObj);
    }

    @Override
    public void deleteCoupon(Long id) {
        // 校验存在
        validateCouponExists(id);
        // 删除
        couponMapper.deleteById(id);
    }

    private void validateCouponExists(Long id) {
        if (couponMapper.selectById(id) == null) {
            throw exception(COUPON_NOT_EXISTS);
        }
    }

    @Override
    public CouponDO getCoupon(Long id) {
        return couponMapper.selectById(id);
    }

    @Override
    public PageResult<CouponGoodsRefRespVO> getCouponGoods(CouponPageReqVO pageReqVO) {
        IPage<CouponGoodsRefRespVO> mpPage = MyBatisUtils.buildPage(pageReqVO);
        Page<CouponGoodsRefRespVO> goodsRefRespVOPage = goodsRefMapper.getCouponGoods(mpPage, pageReqVO);
        List<CouponGoodsRefRespVO> records = goodsRefRespVOPage.getRecords();
        records.forEach(item -> {
            item.setGoodsFirImg(goodsImgRefMapper.queryGoodsFirstImg(item.getGoodsId().toString()));
        });
        return new PageResult<CouponGoodsRefRespVO>(records, goodsRefRespVOPage.getTotal());
    }

    @Override
    public PageResult<BuyerInfoRespVO> getCouponUsers(CouponPageReqVO pageReqVO) {
        IPage<BuyerInfoRespVO> mpPage = MyBatisUtils.buildPage(pageReqVO);
        Page<BuyerInfoRespVO> goodsRefRespVOPage = goodsRefMapper.getCouponUsers(mpPage, pageReqVO);
        List<BuyerInfoRespVO> records = goodsRefRespVOPage.getRecords();

        return new PageResult<BuyerInfoRespVO>(records, goodsRefRespVOPage.getTotal());
    }

    @Override
    public PageResult<CouponDO> getCouponPage(CouponPageReqVO pageReqVO) {


        AdminUserRespDTO user = adminUserApi.getUser(SecurityFrameworkUtils.getLoginUserId());
        if(user.getDeptId()==101){
            pageReqVO.setCreator(user.getId());

        }else{
            Date startTime = sellerInfoMapper.getStartTimeByUid(user.getId());
            pageReqVO.setStartTime(startTime);
            pageReqVO.setTeamId(sellerInfoMapper.selectTeamId(user.getId()));
        }
        PageResult<CouponDO> couponDOPageResult = couponMapper.selectPage(pageReqVO);
        List<CouponDO> list = couponDOPageResult.getList();
        // 后面需要改成定时任务去触发
        list.forEach(coupon -> {
            LocalDateTime activeBeginTime = coupon.getActiveBeginTime();
            LocalDateTime activeEndTime = coupon.getActiveEndTime();
            if (activeBeginTime.isAfter(LocalDateTime.now())) {
                coupon.setStatus(0);
            }
            if (activeBeginTime.isBefore(LocalDateTime.now())) {
                coupon.setStatus(1);
            }
            if (activeEndTime.isBefore(LocalDateTime.now())) {
                coupon.setStatus(2);
            }
        });
        if (CollectionUtils.isNotEmpty(list)) {
            couponMapper.updateBatch(list);
        }
        couponDOPageResult.setList(list);
        return couponDOPageResult;
    }


}