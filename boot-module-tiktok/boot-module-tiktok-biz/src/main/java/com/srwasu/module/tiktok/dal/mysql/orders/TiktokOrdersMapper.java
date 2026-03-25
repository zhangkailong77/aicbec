package com.srwasu.module.tiktok.dal.mysql.orders;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.tiktok.controller.admin.orders.vo.OrdersPageReqVO;
import com.srwasu.module.tiktok.dal.dataobject.orders.TiktokOrdersDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * tiktok订单 Mapper
 *
 * @author 管理员账号
 */
@Mapper
public interface TiktokOrdersMapper extends BaseMapperX<TiktokOrdersDO> {

    default PageResult<TiktokOrdersDO> selectPage(OrdersPageReqVO reqVO) {
        List<Integer> list=new ArrayList<>();
        if (reqVO.getStatus()!=null && !reqVO.getStatus().equals("")){
            String status = reqVO.getStatus();
            String[] split = status.split(",");
            list = Arrays.stream(split).map(Integer::parseInt).collect(Collectors.toList());
        }
        return selectPage(reqVO, new LambdaQueryWrapperX<TiktokOrdersDO>()
                .eqIfPresent(TiktokOrdersDO::getProductId, reqVO.getProductId())
                .eqIfPresent(TiktokOrdersDO::getSellerId, reqVO.getSellerId())
                .likeIfPresent(TiktokOrdersDO::getOwner, reqVO.getOwner())
                .inIfPresent(TiktokOrdersDO::getStatus, list)
                .likeIfPresent(TiktokOrdersDO::getShippingMethod, reqVO.getShippingMethod())
                .likeIfPresent(TiktokOrdersDO::getOrderNumber, reqVO.getOrderNumber())
                .betweenIfPresent(TiktokOrdersDO::getCreateTime, reqVO.getCreateTime())
                .likeIfPresent(TiktokOrdersDO::getReason, reqVO.getReason())
                .likeIfPresent(TiktokOrdersDO::getRefundAmount, reqVO.getRefundAmount())
                .likeIfPresent(TiktokOrdersDO::getCompensationAmount, reqVO.getCompensationAmount())
                .eqIfPresent(TiktokOrdersDO::getCancelFlag, reqVO.getCancelFlag())
                .eqIfPresent(TiktokOrdersDO::getReturnFlag, reqVO.getReturnFlag())
                .eqIfPresent(TiktokOrdersDO::getPrintFlag, reqVO.getPrintFlag())
                .orderByDesc(TiktokOrdersDO::getId));
    }

}