package com.srwasu.module.amazon.service.orders;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.mybatis.core.query.QueryWrapperX;
import com.srwasu.module.amazon.controller.admin.goods.vo.GoodsPageReqVO;
import com.srwasu.module.amazon.controller.admin.orders.vo.OrdersPageReqVO;
import com.srwasu.module.amazon.controller.admin.orders.vo.OrdersSaveReqVO;
import com.srwasu.module.amazon.controller.admin.sellers.vo.SellersRespVO;
import com.srwasu.module.amazon.dal.dataobject.goods.GoodsDO;
import com.srwasu.module.amazon.dal.dataobject.orders.OrdersDO;
import com.srwasu.module.amazon.dal.mysql.goods.GoodsMapper;
import com.srwasu.module.amazon.dal.mysql.orders.OrdersMapper;
import com.srwasu.module.amazon.service.sellers.SellersService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.amazon.enums.ErrorCodeConstants.ORDERS_NOT_EXISTS;

/**
 * 物流订单 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class OrdersServiceImpl implements OrdersService {

    @Resource
    private OrdersMapper ordersMapper;
    @Resource
    private GoodsMapper goodsMapper;
    @Resource
    private SellersService sellersService;

    @Override
    public Boolean createOrders(OrdersSaveReqVO createReqVO) {

        List<GoodsDO> goodsDOList = goodsMapper.selectPage(new GoodsPageReqVO(), new QueryWrapperX<GoodsDO>().in("id", createReqVO.getGoodsIds())).getList();
        // 插入
        List<OrdersDO> ordersDOList=new ArrayList<>();

        List<Object> collect = goodsDOList.stream().map(goodsDO -> {
            //订单创建
            OrdersDO orders = BeanUtils.toBean(createReqVO, OrdersDO.class);
            orders.setOrderNumber(goodsDO.getSpuNumber());
            orders.setLogisticsType(0);//亚马逊派送
            SellersRespVO sellerInfo = sellersService.getSellerInfo1(createReqVO.getUid());
            orders.setOrderPlacer(sellerInfo.getLastName()+ sellerInfo.getFirstName());//下单人
            ordersDOList.add(orders);
            //修改库存agreement状态
            goodsMapper.update(new UpdateWrapper<GoodsDO>().eq("id",goodsDO.getId()).set("agreement",1));
            return orders;
        }).collect(Collectors.toList());
        //创建订单
        Boolean aBoolean = ordersMapper.insertBatch(ordersDOList);
        // 返回
        return aBoolean;
    }

    @Override
    public void updateOrders(OrdersSaveReqVO updateReqVO) {
        // 校验存在
        validateOrdersExists(updateReqVO.getId());
        // 更新
        OrdersDO updateObj = BeanUtils.toBean(updateReqVO, OrdersDO.class);
        ordersMapper.updateById(updateObj);
    }

    @Override
    public void deleteOrders(Integer id) {
        // 校验存在
        validateOrdersExists(id);
        // 删除
        ordersMapper.deleteById(id);
    }

    private void validateOrdersExists(Integer id) {
        if (ordersMapper.selectById(id) == null) {
            throw exception(ORDERS_NOT_EXISTS);
        }
    }

    @Override
    public OrdersDO getOrders(Integer id) {
        // 校验存在
        validateOrdersExists(id);
        return ordersMapper.selectById(id);
    }

    @Override
    public PageResult<OrdersDO> getOrdersPage(OrdersPageReqVO pageReqVO) {
        return ordersMapper.selectPage(pageReqVO);
    }

}
