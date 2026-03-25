package com.srwasu.module.tiktok.service.orders;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.mybatis.core.util.MyBatisUtils;
import com.srwasu.module.tiktok.controller.admin.orders.vo.OrdersPageReqVO;
import com.srwasu.module.tiktok.controller.admin.orders.vo.OrdersRespVO;
import com.srwasu.module.tiktok.controller.admin.orders.vo.OrdersSaveReqVO;
import com.srwasu.module.tiktok.dal.dataobject.orders.TiktokOrdersDO;
import com.srwasu.module.tiktok.dal.dataobject.product.TikTokProductDO;
import com.srwasu.module.tiktok.dal.mysql.orders.TiktokOrdersMapper;
import com.srwasu.module.tiktok.dal.mysql.product.TikTokProductMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.tiktok.enums.ErrorCodeConstants.ORDERS_NOT_EXISTS1;

/**
 * tiktok订单 Service 实现类
 *
 * @author 管理员账号
 */
@Service
@Validated
public class TiktokOrdersServiceImpl implements TiktokOrdersService {

    @Resource
    private TiktokOrdersMapper tiktokOrdersMapper;

    @Resource
    private TikTokProductMapper tikTokProductMapper;
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createOrders(OrdersSaveReqVO createReqVO) {
        // 插入
        TiktokOrdersDO orders = BeanUtils.toBean(createReqVO, TiktokOrdersDO.class);
        tiktokOrdersMapper.insert(orders);
        // 返回
        return orders.getId();
    }

    @Override
    public void updateOrders(OrdersSaveReqVO updateReqVO) {
        // 校验存在
        validateOrdersExists(updateReqVO.getId());
        // 更新
        TiktokOrdersDO updateObj = BeanUtils.toBean(updateReqVO, TiktokOrdersDO.class);
        tiktokOrdersMapper.updateById(updateObj);
    }

    @Override
    public void deleteOrders(Long id) {
        // 校验存在
        validateOrdersExists(id);
        // 删除
        tiktokOrdersMapper.deleteById(id);
    }

    private void validateOrdersExists(Long id) {
        if (tiktokOrdersMapper.selectById(id) == null) {
            throw exception(ORDERS_NOT_EXISTS1);
        }
    }

    @Override
    public TiktokOrdersDO getOrders(Long id) {
        return tiktokOrdersMapper.selectById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public PageResult<OrdersRespVO> getOrdersPage(OrdersPageReqVO pageReqVO) {
        PageResult<TiktokOrdersDO> ordersDOPageResult = tiktokOrdersMapper.selectPage(pageReqVO);
        //查询出对应的产品信息
        List<TiktokOrdersDO> list = ordersDOPageResult.getList();
        List<OrdersRespVO> collect = list.stream().map(ordersDO -> {
            Integer productId = ordersDO.getProductId();
            OrdersRespVO ordersRespVO = BeanUtils.toBean(ordersDO, OrdersRespVO.class);
            TikTokProductDO tikTokProductDO = tikTokProductMapper.selectById(productId);
            ordersRespVO.setTikTokProductDO(tikTokProductDO);
            return ordersRespVO;
        }).collect(Collectors.toList());
        // MyBatis Plus 查询
        IPage<OrdersRespVO> mpPage = MyBatisUtils.buildPage(pageReqVO);
        mpPage.setRecords(collect);
        mpPage.setTotal(ordersDOPageResult.getTotal());
        // 转换返回
        return new PageResult<>(mpPage.getRecords(), mpPage.getTotal());
    }

}