package com.srwasu.module.amazon.dal.mysql.sellers;

import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.amazon.controller.admin.sellers.vo.SellersPageReqVO;
import com.srwasu.module.amazon.dal.dataobject.sellers.SellersDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * 卖家信息 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface SellersMapper extends BaseMapperX<SellersDO> {

    public static final String STORE_NAME_VALUE = "YanZhi electronic digital technology";
    public static final String IDENTITY_CARD_VALUE = "450440198803296000";
    public static final String IDENTITY_DATE_VALUE = "2028-06-07";
    //出生日期
    public static final String IDENTITY_DATE_VALUE1 = "1988-03-29";
    public static final String REGISTER_COMPANY_NAME_VALUE = "YanZhi Electronic Digital Technology Co., Ltd";
    public static final String REGISTER_NUMBER_VALUE = "81441300MJ5F9GPQ48";
    public static final String CREDIT_CARD_VALUE = "6212261904123501241";
    public static final String NAME = "WangXiaoMing";
    public static final String EMAIL = "yanzhi2024@gmail.com";
    public static final String COUNTRY = "中国";
    /**
     *  计算分数的方法
     * @param sellers
     * @return {@link Integer}
     */
    default Integer getScore1(SellersDO sellers) throws ParseException {
        int score = 0;

        if (StringUtils.isNotBlank(sellers.getUsername()) && NAME.equals(sellers.getUsername())) {
            // 判断名字是否为空  1
            score += 1;
        }
        if (StringUtils.isNotBlank(sellers.getEmail()) && EMAIL.equals(sellers.getEmail())) {
            // 邮箱  1
            score += 1;
        }
        if (StringUtils.isNotBlank(sellers.getIdentityCart()) && IDENTITY_CARD_VALUE.equals(sellers.getIdentityCart())) {
            // 判断身份证号码是否为空  1
            score += 1;
        }
        if (sellers.getIdentityDate()!=null) {
            Date identityDate = sellers.getIdentityDate(); // 获取日期对象
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String formattedDate = sdf.format(identityDate);
            if (IDENTITY_DATE_VALUE.equals(formattedDate)){
                // 判断结束日期是否为空  1
                score += 1;
            }
        }
        if (sellers.getIdentityCountry()!=null && COUNTRY.equals(sellers.getIdentityCountry())){
            //签发国
            score+=1;
        }
        if (sellers.getBirthday() != null) {
            Date identityDate = sellers.getBirthday(); // 获取日期对象
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String formattedDate = sdf.format(identityDate);
            if (IDENTITY_DATE_VALUE1.equals(formattedDate)){
                // 判断出生日期是否为空  1
                score += 1;
            }

        }
        if (StringUtils.isNotBlank(sellers.getRegisterCompanyName()) && REGISTER_COMPANY_NAME_VALUE.equals(sellers.getRegisterCompanyName())){
            //企业名称  1
            score += 1;
        }
        if (StringUtils.isNotBlank(sellers.getRegisterNumber()) && REGISTER_NUMBER_VALUE.equals(sellers.getRegisterNumber())) {
            // 判断营业执照编号是否为空  1
            score += 1;
        }

        // 判断买家信息  1
        if (StringUtils.isNotBlank(sellers.getCountry()) && StringUtils.isNotBlank(sellers.getPostcode()) &&
                StringUtils.isNotBlank(sellers.getPostcode()) && StringUtils.isNotBlank(sellers.getCompanyName()) &&
                StringUtils.isNotBlank(sellers.getProvince()) && StringUtils.isNotBlank(sellers.getUrl()) &&
                StringUtils.isNotBlank(sellers.getCity()) && StringUtils.isNotBlank(sellers.getTelephone()) &&
                StringUtils.isNotBlank(sellers.getStreet()) ) {
            score += 1;
        }
        if (StringUtils.isNotBlank(sellers.getCreditCard()) && CREDIT_CARD_VALUE.equals(sellers.getCreditCard())) {
            // 判断信用卡账号是否为空  1
            score += 1;
        }
        if (StringUtils.isNotBlank(sellers.getCardholder()) && REGISTER_COMPANY_NAME_VALUE.equals(sellers.getCardholder())) {
            // 判断持卡人姓名是否为空  1
            score += 1;
        }
        if (StringUtils.isNotBlank(sellers.getStoreName()) && STORE_NAME_VALUE.equals(sellers.getStoreName())) {
            // 判断店铺名称是否为空  1
            score += 1;
        }
        if (StringUtils.isNotBlank(sellers.getImgfront()) && StringUtils.isNotBlank(sellers.getImgback())) {
            // 判断正反面照片URL是否为空  1
            score += 1;
        }
        if (StringUtils.isNotBlank(sellers.getLicense())) {
            // 判断营业执照照片URL是否为空  1
            score += 1;
        }
        if (sellers.getIsUpc()!=null){
            score += 1;
        }
        if (sellers.getIsBrandAgency()!=null){
            score += 1;
        }

        return score;
    }

    default PageResult<SellersDO> selectPage(SellersPageReqVO reqVO,Date startTime) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SellersDO>()
                .likeIfPresent(SellersDO::getUsername, reqVO.getUsername())
                .eqIfPresent(SellersDO::getPassword, reqVO.getPassword())
                .eqIfPresent(SellersDO::getEmail, reqVO.getEmail())
                .eqIfPresent(SellersDO::getUid, reqVO.getUid())
                .eqIfPresent(SellersDO::getIsLegal, reqVO.getIsLegal())
                .eqIfPresent(SellersDO::getIdentityType, reqVO.getIdentityType())
                .eqIfPresent(SellersDO::getIdentityCart, reqVO.getIdentityCart())
                .betweenIfPresent(SellersDO::getIdentityDate, reqVO.getIdentityDate())
                .eqIfPresent(SellersDO::getIdentityCountry, reqVO.getIdentityCountry())
                .likeIfPresent(SellersDO::getFirstName, reqVO.getFirstName())
                .likeIfPresent(SellersDO::getLastName, reqVO.getLastName())
                .eqIfPresent(SellersDO::getBirthday, reqVO.getBirthday())
                .likeIfPresent(SellersDO::getRegisterCompanyName, reqVO.getRegisterCompanyName())
                .eqIfPresent(SellersDO::getRegisterNumber, reqVO.getRegisterNumber())
                .eqIfPresent(SellersDO::getCountry, reqVO.getCountry())
                .eqIfPresent(SellersDO::getProvince, reqVO.getProvince())
                .eqIfPresent(SellersDO::getCity, reqVO.getCity())
                .eqIfPresent(SellersDO::getStreet, reqVO.getStreet())
                .eqIfPresent(SellersDO::getPostcode, reqVO.getPostcode())
                .likeIfPresent(SellersDO::getCompanyName, reqVO.getCompanyName())
                .eqIfPresent(SellersDO::getUrl, reqVO.getUrl())
                .eqIfPresent(SellersDO::getTelephone, reqVO.getTelephone())
                .eqIfPresent(SellersDO::getIsAmazon, reqVO.getIsAmazon())
                .eqIfPresent(SellersDO::getCreditCard, reqVO.getCreditCard())
                .eqIfPresent(SellersDO::getCardholder, reqVO.getCardholder())
                .betweenIfPresent(SellersDO::getCreditCardDate, reqVO.getCreditCardDate())
                .eqIfPresent(SellersDO::getIsUpc, reqVO.getIsUpc())
                .eqIfPresent(SellersDO::getTeamId, reqVO.getTeamId())
                .eqIfPresent(SellersDO::getIsBrandAgency, reqVO.getIsBrandAgency())
                .likeIfPresent(SellersDO::getStoreName, reqVO.getStoreName())
                .eqIfPresent(SellersDO::getImgfront, reqVO.getImgfront())
                .eqIfPresent(SellersDO::getImgback, reqVO.getImgback())
                .eqIfPresent(SellersDO::getLicense, reqVO.getLicense())
                .eqIfPresent(SellersDO::getVacation, reqVO.getVacation())
                .betweenIfPresent(SellersDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(SellersDO::getCountryImg, reqVO.getCountryImg())
                .ge(startTime != null, SellersDO::getCreateTime, startTime)
                .orderByDesc(SellersDO::getId));
    }
    @Select("SELECT rs.start_time " +
            "FROM race_team_menbers rtm " +
            "JOIN race_schedules rs ON FIND_IN_SET(rtm.tid, rs.team_ids) " +
            "WHERE rtm.uid = #{uid} " +
            "AND rs.start_time < NOW() " +  // 确保 start_time 在当前时间之前
            "ORDER BY rs.start_time DESC " + // 按开始时间降序排列
            "LIMIT 1")  // 只返回最接近当前时间的一个结果
    Date getStartTimeByUid(@Param("uid") Integer uid);


    Integer selectTeamId(Long id);
}
