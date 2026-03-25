package com.srwasu.module.shopee.service.address;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.srwasu.module.shopee.utils.ShopeeUserUtil;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;

import com.srwasu.module.shopee.controller.admin.address.vo.*;
import com.srwasu.module.shopee.dal.dataobject.address.AddressDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.shopee.dal.mysql.address.AddressMapper;

import javax.annotation.Resource;

import java.util.List;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;


/**
 * shioee发货地址 Service 实现类
 *
 * @author 管理员账号
 */
@Service
@Validated
public class ShopeeAddressServiceImpl implements ShopeeAddressService {

    @Autowired
    private AddressMapper addressMapper;

    @Autowired
    private ShopeeUserUtil utils;

    @Override
    public Long createAddress(AddressSaveReqVO createReqVO) {
        // 插入
        AddressDO address = BeanUtils.toBean(createReqVO, AddressDO.class);

            AddressDO addressDO =null;
        if (!ObjectUtils.isEmpty(createReqVO.getFlag1())&& 1==createReqVO.getFlag1()){
            Long count = addressMapper.selectCount(new QueryWrapper<AddressDO>().eq("s_id", utils.getSid()).eq("flag1", 1).eq("deleted", 0));
            if (count>0){
                addressDO=addressMapper.selectOne(new QueryWrapper<AddressDO>().eq("s_id", utils.getSid()).eq("flag1", 1).eq("deleted", 0));
                addressDO.setFlag1(0);
                addressMapper.updateById(addressDO);
            }
        }

        if (!ObjectUtils.isEmpty(createReqVO.getFlag2()) && 1==createReqVO.getFlag2()){
            Long count = addressMapper.selectCount(new QueryWrapper<AddressDO>().eq("s_id", utils.getSid()).eq("flag2", 1).eq("deleted", 0));
            if (count>0){
                addressDO=addressMapper.selectOne(new QueryWrapper<AddressDO>().eq("s_id", utils.getSid()).eq("flag2", 1).eq("deleted", 0));
                addressDO.setFlag2(0);
                addressMapper.updateById(addressDO);
            }
        }
        if (!ObjectUtils.isEmpty(createReqVO.getFlag3())&& 1==createReqVO.getFlag3()){
            Long count = addressMapper.selectCount(new QueryWrapper<AddressDO>().eq("s_id", utils.getSid()).eq("flag3", 1).eq("deleted", 0));
            if (count>0){
                addressDO=addressMapper.selectOne(new QueryWrapper<AddressDO>().eq("s_id", utils.getSid()).eq("flag3", 1).eq("deleted", 0));
                addressDO.setFlag3(0);
                addressMapper.updateById(addressDO);
            }
        }


        addressMapper.insert(address);
        // 返回
        return address.getId();
    }

    @Override
    public void updateAddress(AddressSaveReqVO updateReqVO) {
        // 校验存在
        validateAddressExists(updateReqVO.getId());
        // 更新
        AddressDO updateObj = BeanUtils.toBean(updateReqVO, AddressDO.class);
        AddressDO addressDO =null;
        if (!ObjectUtils.isEmpty(updateReqVO.getFlag1())&& 1==updateReqVO.getFlag1()){
            Long count = addressMapper.selectCount(new QueryWrapper<AddressDO>().eq("s_id", utils.getSid()).eq("flag1", 1).eq("deleted", 0));
            if (count>0){
                addressDO=addressMapper.selectOne(new QueryWrapper<AddressDO>().eq("s_id", utils.getSid()).eq("flag1", 1).eq("deleted", 0));
                addressDO.setFlag1(0);
                addressMapper.updateById(addressDO);
            }
        }

        if (!ObjectUtils.isEmpty(updateReqVO.getFlag2()) && 1==updateReqVO.getFlag2()){
            Long count = addressMapper.selectCount(new QueryWrapper<AddressDO>().eq("s_id", utils.getSid()).eq("flag2", 1).eq("deleted", 0));
            if (count>0){
                addressDO=addressMapper.selectOne(new QueryWrapper<AddressDO>().eq("s_id", utils.getSid()).eq("flag2", 1).eq("deleted", 0));
                addressDO.setFlag2(0);
                addressMapper.updateById(addressDO);
            }
        }
        if (!ObjectUtils.isEmpty(updateReqVO.getFlag3())&& 1==updateReqVO.getFlag3()){
            Long count = addressMapper.selectCount(new QueryWrapper<AddressDO>().eq("s_id", utils.getSid()).eq("flag3", 1).eq("deleted", 0));
            if (count>0){
                addressDO=addressMapper.selectOne(new QueryWrapper<AddressDO>().eq("s_id", utils.getSid()).eq("flag3", 1).eq("deleted", 0));
                addressDO.setFlag3(0);
                addressMapper.updateById(addressDO);
            }
        }
        addressMapper.updateById(updateObj);
    }

    @Override
    public void deleteAddress(Long id) {
        // 校验存在
        validateAddressExists(id);
        // 删除
        addressMapper.deleteById(id);
    }

    private void validateAddressExists(Long id) {
        if (addressMapper.selectById(id) == null) {
           //throw exception(ADDRESS_NOT_EXISTS);
        }
    }

    @Override
    public AddressDO getAddress(Long id) {
        return addressMapper.selectById(id);
    }

    @Override
    public PageResult<AddressDO> getAddressPage(AddressPageReqVO pageReqVO) {

        return addressMapper.selectPage(pageReqVO);
    }

    @Override
    public AddressDO getReturnAddress() {
        List<AddressDO> addressDOS = addressMapper.selectList(new QueryWrapper<AddressDO>().eq("s_id", utils.getSid()).eq("flag3", 1).eq("deleted", 0).orderByDesc("create_time").last(" limit 1"));
        if (!ObjectUtils.isEmpty(addressDOS)){
            return addressDOS.get(0);
        }
        return null;

    }

}