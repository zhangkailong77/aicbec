package com.srwasu.module.amazon.service.sellers;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.query.QueryWrapperX;
import com.srwasu.framework.quartz.core.scheduler.SchedulerManager;
import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
import com.srwasu.module.amazon.controller.admin.sellers.vo.SellersPageReqVO;
import com.srwasu.module.amazon.controller.admin.sellers.vo.SellersRespVO;
import com.srwasu.module.amazon.controller.admin.sellers.vo.SellersSaveReqVO;
import com.srwasu.module.amazon.dal.dataobject.addresses.AddressesDO;
import com.srwasu.module.amazon.dal.dataobject.sellers.SellersDO;
import com.srwasu.module.amazon.dal.mysql.addresses.AddressesMapper;
import com.srwasu.module.amazon.dal.mysql.sellers.SellersMapper;
import com.srwasu.module.amazon.enums.Seller.AddressTypeEnum;
import com.srwasu.module.amazon.service.addresses.AddressesService;
import com.srwasu.module.system.api.user.AdminUserApi;
import com.srwasu.module.system.api.user.dto.AdminUserRespDTO;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.text.ParseException;
import java.time.LocalDateTime;
import java.util.Date;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.amazon.enums.ErrorCodeConstants.SELLERS_NOT_EXISTS;

/**
 * 卖家信息 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class SellersServiceImpl implements SellersService {

    @Resource
    private SellersMapper sellersMapper;
    @Resource
    private AddressesService addressesService;
    @Resource
    private AddressesMapper addressesMapper;
    @Resource
    private AdminUserApi userApi;


    public static final int ADDRESS_TYPE_VALUE = 0;
    public static final String ADDRESS_COUNTRY_VALUE = "中国";
    public static final String ADDRESS_POSTCODE_VALUE = "361000";
    public static final String ADDRESS_PROVINCE_VALUE = "福建省";
    public static final String ADDRESS_CITY_VALUE = "厦门市";
    public static final String ADDRESS_ADDRESS_VALUE = "湖里区湖里路22号";
    /**
     * @param sellersDO 买家信息
     * @param startTime 竞赛开始时间
     * @param endTime 竞赛结束时间
     * @return {@link Integer}
     */
    @Override
    public Integer getScore(SellersDO sellersDO, LocalDateTime startTime, LocalDateTime endTime){
        // 满分16
        Integer score1 = null;
        try {
            score1 = sellersMapper.getScore1(sellersDO);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        AddressesDO addressesDO = addressesMapper.selectOne(new LambdaQueryWrapperX<AddressesDO>()
                .eq(AddressesDO::getSellerId, sellersDO.getId())
                .eq(AddressesDO::getType, ADDRESS_TYPE_VALUE)
                .between(AddressesDO::getCreateTime, startTime, endTime)
                .eq(AddressesDO::getCountry, ADDRESS_COUNTRY_VALUE)
                .eq(AddressesDO::getPostcode, ADDRESS_POSTCODE_VALUE)
                .eq(AddressesDO::getProvince, ADDRESS_PROVINCE_VALUE)
                .eq(AddressesDO::getCity, ADDRESS_CITY_VALUE)
                .eq(AddressesDO::getAddress, ADDRESS_ADDRESS_VALUE)
                .last(" limit 1"));
        if (addressesDO!=null){
                score1 += 1;
        }
        return score1;
    };

    /**
     * 获取返回卖家相关信息
     *
     * @return {@link SellersRespVO}
     */
    @Override
    public SellersRespVO getSellerInfo(Integer uid) {
        AdminUserRespDTO user = userApi.getUser(SecurityFrameworkUtils.getLoginUserId());
        SellersDO amazonSellers;
        System.out.println(sellersMapper.selectTeamId(Long.valueOf(uid)));
        if (user.getDeptId()==101){
           amazonSellers = sellersMapper.selectOne(new QueryWrapperX<SellersDO>().eq("uid",uid).orderByDesc("create_time").limitN(1));
        }else {
           amazonSellers = sellersMapper.selectOne(new QueryWrapperX<SellersDO>().eq("team_id",sellersMapper.selectTeamId(Long.valueOf(uid))).orderByDesc("create_time").limitN(1));
        }

        SellersRespVO amazonSellersRespVo = BeanUtils.toBean(amazonSellers, SellersRespVO.class);
        //获取网店地址
        AddressesDO amazonAddresses1 = addressesService.getOneAddress(new LambdaQueryWrapperX<AddressesDO>().eqIfPresent(AddressesDO::getEnable,1).eqIfPresent(AddressesDO::getSellerId, amazonSellers.getId())
                .eqIfPresent(AddressesDO::getType, AddressTypeEnum.YMX_ADDRESS.getType()).orderByDesc(AddressesDO::getUpdateTime).last(" limit 1"));
        //获取账单地址
        AddressesDO amazonAddresses2 = addressesService.getOneAddress(new LambdaQueryWrapperX<AddressesDO>().eqIfPresent(AddressesDO::getSellerId, amazonSellers.getId())
                .eqIfPresent(AddressesDO::getType, AddressTypeEnum.YMXBILL_ADDRESS.getType()).eqIfPresent(AddressesDO::getEnable,1).orderByDesc(AddressesDO::getUpdateTime).last(" limit 1"));
            amazonSellersRespVo.setYmxAddress(amazonAddresses1);

        amazonSellersRespVo.setYmxBillAddress(amazonAddresses2);
        return amazonSellersRespVo;
    }
    @Override
    public SellersRespVO getSellerInfo1(Integer uid) {
        SellersDO amazonSellers = sellersMapper.selectOne(new QueryWrapperX<SellersDO>().eq("uid",uid).orderByDesc("create_time").limitN(1));
        return BeanUtils.toBean(amazonSellers, SellersRespVO.class);
    }

    @Override
    public Integer createSellers(SellersSaveReqVO createReqVO) {
        // 插入
        SellersDO sellers = BeanUtils.toBean(createReqVO, SellersDO.class);
        AdminUserRespDTO user = userApi.getUser(SecurityFrameworkUtils.getLoginUserId());
        if (user.getDeptId()!=101){
            sellers.setTeamId(sellersMapper.selectTeamId(user.getId()));
        }
        sellersMapper.insert(sellers);
        Integer sellerId = sellers.getId();
        //地址插入
        //公司地址
        AddressesDO ymxAddress = createReqVO.getYmxAddress();
        ymxAddress.setSellerId(sellerId);
        //账单地址
        AddressesDO ymxBillAddress = createReqVO.getYmxBillAddress();
        ymxBillAddress.setSellerId(sellerId);
        addressesMapper.insert(ymxAddress);
        addressesMapper.insert(ymxBillAddress);
        // 返回
        return sellers.getId();
    }

    @Override
    public void updateSellers(SellersSaveReqVO updateReqVO) {
        // 校验存在
        validateSellersExists(updateReqVO.getId());
        // 更新
        SellersDO updateObj = BeanUtils.toBean(updateReqVO, SellersDO.class);
        sellersMapper.updateById(updateObj);
    }

    @Override
    public void deleteSellers(Integer id) {
        // 校验存在
        validateSellersExists(id);
        // 删除
        sellersMapper.deleteById(id);
    }

    private void validateSellersExists(Integer id) {
        if (sellersMapper.selectById(id) == null) {
            throw exception(SELLERS_NOT_EXISTS);
        }
    }

    @Override
    public SellersDO getSellers(Integer id) {
        return sellersMapper.selectById(id);
    }

    @Override
    public PageResult<SellersDO> getSellersPage(SellersPageReqVO pageReqVO) {
        Date startTime = sellersMapper.getStartTimeByUid(pageReqVO.getUid());
        AdminUserRespDTO user = userApi.getUser(SecurityFrameworkUtils.getLoginUserId());
        if (user.getDeptId()==101){
            return sellersMapper.selectPage(pageReqVO, startTime);
        }else{
            pageReqVO.setUid(null);
            pageReqVO.setTeamId(sellersMapper.selectTeamId(user.getId()));
            return sellersMapper.selectPage(pageReqVO, startTime);
        }

        // 调用 selectPage 并传入额外的比赛开始时间过滤条件

    }

}
