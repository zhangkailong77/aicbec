package com.srwasu.module.b2b.service.inquiry;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.b2b.controller.admin.order.vo.OrderSaveReqVO;
import com.srwasu.module.b2b.enums.DictTypeConstants;
import com.srwasu.module.b2b.service.order.OrderService;
import com.srwasu.module.system.dal.dataobject.permission.RoleDO;
import com.srwasu.module.system.dal.dataobject.permission.UserRoleDO;
import com.srwasu.module.system.dal.mysql.permission.RoleMapper;
import com.srwasu.module.system.dal.mysql.permission.UserRoleMapper;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Collectors;

import com.srwasu.module.b2b.controller.admin.inquiry.vo.*;
import com.srwasu.module.b2b.dal.dataobject.inquiry.InquiryDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.b2b.dal.mysql.inquiry.InquiryMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.b2b.enums.ErrorCodeConstants.*;

/**
 * b2b-询盘数据 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class InquiryServiceImpl implements InquiryService {

    @Resource
    private InquiryMapper inquiryMapper;



    @Resource
    private UserRoleMapper userRoleMapper;

    @Resource
    private RoleMapper roleMapper;


    @Override
    public Long createInquiry(InquirySaveReqVO createReqVO) {
        // 插入
        InquiryDO inquiry = BeanUtils.toBean(createReqVO, InquiryDO.class);
        inquiryMapper.insert(inquiry);
        // 返回
        return inquiry.getId();
    }

    @Override
    public void updateInquiry(InquirySaveReqVO updateReqVO) {
        // 校验存在
        validateInquiryExists(updateReqVO.getId());
        // 更新
        InquiryDO updateObj = BeanUtils.toBean(updateReqVO, InquiryDO.class);
        inquiryMapper.updateById(updateObj);
        //如果状态更改为待确认此时插入一条订单数据
    }

    @Override
    public void deleteInquiry(String id) {
        // 校验存在

        // 删除
        inquiryMapper.deleteBatchIds(Arrays.asList(id.split(",")));
    }

    private void validateInquiryExists(Long id) {
        if (inquiryMapper.selectById(id) == null) {
           // throw exception(INQUIRY_NOT_EXISTS);
        }
    }

    @Override
    public InquiryDO getInquiry(Long id,Long userId) {
        QueryWrapper queryWrapper=new QueryWrapper();
        queryWrapper.eq("id",id);
        queryWrapper.eq("creator",userId);
        return inquiryMapper.selectOne(queryWrapper);
    }

    @Override
    public PageResult<InquiryDO> getInquiryPage(InquiryPageReqVO pageReqVO) {
        LambdaQueryWrapperX<InquiryDO> wrapperX = new LambdaQueryWrapperX<InquiryDO>()
                .eqIfPresent(InquiryDO::getInquiryNum, pageReqVO.getInquiryNum())
                .likeIfPresent(InquiryDO::getCountryName, pageReqVO.getCountryName())
                .eqIfPresent(InquiryDO::getHeadPersonId, pageReqVO.getHeadPersonId())
                .eqIfPresent(InquiryDO::getFlags, pageReqVO.getFlags())
                .eqIfPresent(InquiryDO::getSellMessage, pageReqVO.getSellMessage())
                .eqIfPresent(InquiryDO::getStatus, pageReqVO.getStatus())
                .eqIfPresent(InquiryDO::getGroupId, pageReqVO.getGroupId())
                .betweenIfPresent(InquiryDO::getCreateTime, pageReqVO.getBeginTime(),pageReqVO.getEndTime())
                .eqIfPresent(InquiryDO::getCreator, pageReqVO.getCreator());

        if(!ObjectUtils.isEmpty(pageReqVO.getOrderCloumn())){
            wrapperX.last(" order by "+pageReqVO.getOrderCloumn()+" "+(pageReqVO.getOrderBy().equals("asc")?"asc":"desc"));
        }else{
            wrapperX.orderByDesc(InquiryDO::getId);
        }


        return inquiryMapper.selectPage(pageReqVO,wrapperX);
    }

}