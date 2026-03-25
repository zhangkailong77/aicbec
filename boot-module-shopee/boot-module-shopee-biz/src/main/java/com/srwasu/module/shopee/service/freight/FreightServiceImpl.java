package com.srwasu.module.shopee.service.freight;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.shopee.dal.dataobject.shopeeactivity.ShopeeActivityDO;
import com.srwasu.module.shopee.utils.ShopeeUserUtil;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import com.srwasu.module.shopee.controller.admin.freight.vo.*;
import com.srwasu.module.shopee.dal.dataobject.freight.FreightDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.shopee.dal.mysql.freight.FreightMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;


/**
 * shopee-快递 Service 实现类
 *
 * @author 管理员账号
 */
@Service
@Validated
public class FreightServiceImpl implements FreightService {

    @Autowired
    private FreightMapper freightMapper;

    @Autowired
    private ShopeeUserUtil utils;


    @Override
    public Long createFreight(FreightSaveReqVO createReqVO) {
        // 插入
        FreightDO freight = BeanUtils.toBean(createReqVO, FreightDO.class);
        freightMapper.insert(freight);
        // 返回
        return freight.getId();
    }

    @Override
    public void updateFreight(FreightSaveReqVO updateReqVO) {
        // 校验存在
        validateFreightExists(updateReqVO.getId());
        // 更新
        FreightDO updateObj = BeanUtils.toBean(updateReqVO, FreightDO.class);
        freightMapper.updateById(updateObj);
    }

    @Override
    public void deleteFreight(Long id) {
        // 校验存在
        validateFreightExists(id);
        // 删除
        freightMapper.deleteById(id);
    }

    private void validateFreightExists(Long id) {
        if (freightMapper.selectById(id) == null) {
            //throw exception(FREIGHT_NOT_EXISTS);
        }
    }

    @Override
    public FreightDO getFreight(Long id) {
        return freightMapper.selectById(id);
    }

    @Override
    public PageResult<FreightDO> getFreightPage(FreightPageReqVO reqVO) {
        LambdaQueryWrapperX<FreightDO> wrapperX = new LambdaQueryWrapperX<FreightDO>()
                .eqIfPresent(FreightDO::getSId, reqVO.getSId())
                .orderByDesc(FreightDO::getCreateTime);
        if (!ObjectUtils.isEmpty(reqVO.getStatus())){
            if (!"0".equals(reqVO.getStatus())){
                if ("3".equals(reqVO.getStatus())){
                    wrapperX.lt(FreightDO::getEndTime, LocalDateTime.now());
                }
                else if("1".equals(reqVO.getStatus())){
                    wrapperX.le(FreightDO::getBeginTime, LocalDateTime.now());
                    wrapperX.ge(FreightDO::getEndTime, LocalDateTime.now());
                }
                else if ("2".equals(reqVO.getStatus())){
                    wrapperX.gt(FreightDO::getBeginTime, LocalDateTime.now());
                }
            }
        }
        PageParam param=new PageParam();
        param.setPageNo(reqVO.getPageNo());
        param.setPageSize(reqVO.getPageSize());
        PageResult<FreightDO> freightDOPageResult = freightMapper.selectPage(param, wrapperX);
        if (!ObjectUtils.isEmpty(freightDOPageResult.getList())){
            List<FreightDO> list = freightDOPageResult.getList();
            list.forEach(f->{
                this.culStatus(f);
            });
            freightDOPageResult.setList(list);
        }
        return freightDOPageResult;
    }

    @Override
    public FreightDO getFreightData(long sid) {
        FreightDO lastCreatedFreight = freightMapper.selectOne(
                new LambdaQueryWrapper<FreightDO>()
                        .eq(FreightDO::getSId, sid)
                        .eq(FreightDO::getDeleted, false)
                        .orderByDesc(FreightDO::getCreateTime)
                        .last("LIMIT 1")
        );
        return lastCreatedFreight;
    }

    private void culStatus(FreightDO f) {
        //1 进行中 2接下来 3已过期
        if (!ObjectUtils.isEmpty(f.getBeginTime()) && !ObjectUtils.isEmpty(f.getEndTime())){
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            if (LocalDateTime.now().isBefore(LocalDateTime.parse(f.getBeginTime(),formatter))){
                f.setStatus("2");
            }
            if (LocalDateTime.now().isAfter(LocalDateTime.parse(f.getEndTime(),formatter))){
                f.setStatus("3");
            }else if(LocalDateTime.now().isAfter(LocalDateTime.parse(f.getBeginTime(),formatter)) &&
                    LocalDateTime.now().isBefore(LocalDateTime.parse(f.getEndTime(),formatter))){
                f.setStatus("1");
            }
        }
    }

}