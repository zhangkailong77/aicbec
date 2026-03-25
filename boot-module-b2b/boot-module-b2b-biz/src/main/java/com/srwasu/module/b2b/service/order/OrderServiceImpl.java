package com.srwasu.module.b2b.service.order;

import com.srwasu.module.system.dal.dataobject.permission.RoleDO;
import com.srwasu.module.system.dal.dataobject.permission.UserRoleDO;
import com.srwasu.module.system.dal.mysql.permission.RoleMapper;
import com.srwasu.module.system.dal.mysql.permission.UserRoleMapper;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;

import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Collectors;

import com.srwasu.module.b2b.controller.admin.order.vo.*;
import com.srwasu.module.b2b.dal.dataobject.order.OrderDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.b2b.dal.mysql.order.OrderMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * b2b-交易订单 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class OrderServiceImpl implements OrderService {

    @Resource
    private OrderMapper orderMapper;

    @Resource
    private UserRoleMapper userRoleMapper;

    @Resource
    private RoleMapper roleMapper;

    @Override
    public Long createOrder(OrderSaveReqVO createReqVO) {
        // 插入
        OrderDO order = BeanUtils.toBean(createReqVO, OrderDO.class);
        orderMapper.insert(order);
        // 返回
        return order.getId();
    }

    @Override
    public void updateOrder(OrderSaveReqVO updateReqVO) {
        // 校验存在
        validateOrderExists(updateReqVO.getId());
        // 更新
        OrderDO updateObj = BeanUtils.toBean(updateReqVO, OrderDO.class);
        orderMapper.updateById(updateObj);
    }

    @Override
    public void deleteOrder(Long id) {
        // 校验存在
        validateOrderExists(id);
        // 删除
        orderMapper.deleteById(id);
    }

    private void validateOrderExists(Long id) {
        if (orderMapper.selectById(id) == null) {
//            throw exception(ORDER_NOT_EXISTS);
        }
    }

    @Override
    public OrderDO getOrder(Long id) {
        return orderMapper.selectById(id);
    }

    @Override
    public PageResult<OrderDO> getOrderPage(OrderPageReqVO pageReqVO) {
        List<UserRoleDO> userRole = userRoleMapper.selectList("user_id", pageReqVO.getCreator());
        List<Long> ids = userRole.stream().map(UserRoleDO::getRoleId).collect(Collectors.toList());
        List<RoleDO> roleDO = roleMapper.selectList("id", ids);
        roleDO.stream().forEach(f->{
            if (f.getCode().equals("super_admin")){
                pageReqVO.setCreator(null);
            }
        });
        return orderMapper.selectPage(pageReqVO);
    }

    @Override
    public List<Map<String, Object>> culOrderCount(Long userId) {
        List<UserRoleDO> userRole = userRoleMapper.selectList("user_id", userId);
        List<Long> ids = userRole.stream().map(UserRoleDO::getRoleId).collect(Collectors.toList());
        List<RoleDO> roleDO = roleMapper.selectList("id", ids);
        AtomicBoolean flag= new AtomicBoolean(true);
        roleDO.stream().forEach(f->{
            if (f.getCode().equals("super_admin")){
                flag.set(false);
            }
        });
        if (flag.get()){
            return  orderMapper.culOrderCount(userId);
        }else{
            return  orderMapper.culCount();
        }


    }

}