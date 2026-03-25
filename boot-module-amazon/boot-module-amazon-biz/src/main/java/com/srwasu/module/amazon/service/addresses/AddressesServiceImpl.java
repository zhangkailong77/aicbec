package com.srwasu.module.amazon.service.addresses;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.amazon.controller.admin.addresses.vo.AddressesPageReqVO;
import com.srwasu.module.amazon.controller.admin.addresses.vo.AddressesSaveReqVO;
import com.srwasu.module.amazon.dal.dataobject.addresses.AddressesDO;
import com.srwasu.module.amazon.dal.mysql.addresses.AddressesMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.Date;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.amazon.enums.ErrorCodeConstants.ADDRESSES_NOT_EXISTS;

/**
 * 地址 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class AddressesServiceImpl implements AddressesService {

    public static final int ADDRESS_TYPE_VALUE1 = 0;
    public static final int ADDRESS_TYPE_VALUE2 = 2;
    public static final int ADDRESS_TYPE_VALUE3 = 3;

    @Resource
    private AddressesMapper addressesMapper;

    /**
     *  type 0  公司地址
     * @return {@link Integer}
     */
    @Override
    public Integer bScore(Integer sellerId, LocalDateTime startTime,LocalDateTime endTime) {
        AddressesDO addressesDO1 = addressesMapper.selectOne(new LambdaQueryWrapperX<AddressesDO>().eq(AddressesDO::getType,5)
                .eq(AddressesDO::getSellerId, sellerId).between(AddressesDO::getCreateTime,startTime,endTime)
                .orderByDesc(AddressesDO::getCreateTime).last(" limit 1"));
        if (addressesDO1==null){
            return 0;
        }else {
            if (addressesDO1.getCountry()!=null && addressesDO1.getProvince()!=null && addressesDO1.getAddress()!=null){
                return 1;
            }
                return 0;
        }

    }
    @Override
    public Integer zcScore(Integer sellerId, LocalDateTime startTime,LocalDateTime endTime) {
        AddressesDO addressesDO1 = addressesMapper.selectOne(new LambdaQueryWrapperX<AddressesDO>().eq(AddressesDO::getType,ADDRESS_TYPE_VALUE2)
                .eq(AddressesDO::getSellerId, sellerId).between(AddressesDO::getCreateTime,startTime,endTime)
                .orderByDesc(AddressesDO::getCreateTime).last(" limit 1"));
        if (addressesDO1==null){
            return 0;
        }else {
            if (addressesDO1.getCountry()!=null && addressesDO1.getProvince()!=null && addressesDO1.getAddress()!=null){
                return 1;
            }else {
                return 0;
            }
        }

    }

    @Override
    public Integer thScore(Integer sellerId, LocalDateTime startTime, LocalDateTime endTime) {
        int s=0;
        AddressesDO addressesDO1 = addressesMapper.selectOne(new LambdaQueryWrapperX<AddressesDO>().eq(AddressesDO::getType,ADDRESS_TYPE_VALUE3)
                .eq(AddressesDO::getSellerId, sellerId).between(AddressesDO::getCreateTime,startTime,endTime)
                .orderByDesc(AddressesDO::getCreateTime).last(" limit 1"));
        if (addressesDO1 != null) {
            if (addressesDO1.getAddress() != null) {
                s += 1;
            }
            if (addressesDO1.getCountry()!=null && "中国".equals(addressesDO1.getCountry())) {
                s += 1;
            }
            if (addressesDO1.getFullName()!=null &&"WangXiaoMing".equals(addressesDO1.getFullName())) {
                s += 1;
            }
            if (addressesDO1.getTelephone()!=null && "13225860120".equals(addressesDO1.getTelephone())) {
                s += 1;
            }
            if (addressesDO1.getPostcode()!=null && "361000".equals(addressesDO1.getPostcode())) {
                s += 1;
            }
        }
        return s;

    }

    @Override
    public Integer createAddresses(AddressesSaveReqVO createReqVO) {
        // 插入
        AddressesDO addresses = BeanUtils.toBean(createReqVO, AddressesDO.class);
        addressesMapper.insert(addresses);
        if (addresses.getType()==3 && addresses.getEnable()==1){
            updateAddresses(addresses.getId(),3);
        }
        // 返回
        return addresses.getId();
    }

    @Override
    public AddressesDO getOne(Integer id) {
        return addressesMapper.selectById(id);
    }
    @Override
    public AddressesDO getOneAddress(LambdaQueryWrapperX<AddressesDO> lambdaQueryWrapperX) {
        return addressesMapper.selectOne(lambdaQueryWrapperX);
    }

    @Override
    public void updateAddresses(AddressesSaveReqVO updateReqVO) {
        // 校验存在
        validateAddressesExists(updateReqVO.getId());
        // 更新
        AddressesDO updateObj = BeanUtils.toBean(updateReqVO, AddressesDO.class);
        updateObj.setUpdateTime(new Date());
        addressesMapper.updateById(updateObj);
    }
    @Override
    public void updateAddresses(Integer id,Integer type) {
        // 校验存在
        validateAddressesExists(id);
        // 更新
        //选取地址enable=1，其他的变为零
        switch (type){
            case 5:
                addressesMapper.update(new UpdateWrapper<AddressesDO>().set("enable",0).set("update_time",new Date()).eq("type",5));
                addressesMapper.update(new UpdateWrapper<AddressesDO>().set("enable",1).eq("type",5).eq("id",id));
                return;
            case 2:
                addressesMapper.update(new UpdateWrapper<AddressesDO>().set("enable",0).set("update_time",new Date()).eq("type",2));
                addressesMapper.update(new UpdateWrapper<AddressesDO>().set("enable",1).eq("type",2).eq("id",id));
                return;
            case 3:
                addressesMapper.update(new UpdateWrapper<AddressesDO>().set("enable",0).set("update_time",new Date()).eq("type",3));
                addressesMapper.update(new UpdateWrapper<AddressesDO>().set("enable",1).eq("type",3).eq("id",id));
                return;
            case 4:
                addressesMapper.update(new UpdateWrapper<AddressesDO>().set("enable",0).set("update_time",new Date()).eq("type",4));
                addressesMapper.update(new UpdateWrapper<AddressesDO>().set("enable",1).eq("type",4).eq("id",id));
                return;
            default:
        }


    }

    @Override
    public void deleteAddresses(Integer id) {
        // 校验存在
        validateAddressesExists(id);
        // 删除
        addressesMapper.deleteById(id);
    }

    private void validateAddressesExists(Integer id) {
        if (addressesMapper.selectById(id) == null) {
            throw exception(ADDRESSES_NOT_EXISTS);
        }
    }

    @Override
    public AddressesDO getAddresses(Integer id, Integer type) {
        return addressesMapper.selectOne(new LambdaQueryWrapperX<AddressesDO>().eq(AddressesDO::getSellerId, id).eq(AddressesDO::getType, type)
                .orderByDesc(AddressesDO::getCreateTime).last(" limit 1"));
    }

    @Override
    public PageResult<AddressesDO> getAddressesPage(AddressesPageReqVO pageReqVO) {
        return addressesMapper.selectPage(pageReqVO);
    }

}
