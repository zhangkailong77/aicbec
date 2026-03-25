package com.srwasu.module.amazon.controller.admin.sellers.vo;

import com.srwasu.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "亚马逊管理后台 - 卖家信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class SellersPageReqVO extends PageParam {

    @Schema(description = "名字", example = "芋艿")
    private String username;
    @Schema(description = "用户id", example = "133")
    private Integer uid;
    @Schema(description = "团队id", example = "133")
    private Integer teamId;
    @Schema(description = "密码")
    private String password;

    @Schema(description = "邮箱")
    private String email;

    @Schema(description = "是否合法,1法定代表人，0董事或代表人")
    private Integer isLegal;

    @Schema(description = "身份证，护照，等，0身份证，1护照。。", example = "1")
    private Integer identityType;

    @Schema(description = "身份证号码")
    private String identityCart;

    @Schema(description = "结束日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date[] identityDate;

    @Schema(description = "签发国家")
    private String identityCountry;

    @Schema(description = "名", example = "赵六")
    private String firstName;

    @Schema(description = "姓", example = "李四")
    private String lastName;

    @Schema(description = "出生日期")
    private Date birthday;

    @Schema(description = "登记注册的公司名称", example = "王五")
    private String registerCompanyName;

    @Schema(description = "营业执照编号")
    private String registerNumber;

    @Schema(description = "国家")
    private String country;

    @Schema(description = "省")
    private String province;

    @Schema(description = "城市")
    private String city;

    @Schema(description = "街道")
    private String street;

    @Schema(description = "邮编")
    private String postcode;

    @Schema(description = "唯一显示公司名称", example = "王五")
    private String companyName;

    @Schema(description = "网站URL（可选）", example = "https://www.iocoder.cn")
    private String url;

    @Schema(description = "手机号")
    private String telephone;

    @Schema(description = "是否亚马逊商家，1是，0不是")
    private Integer isAmazon;

    @Schema(description = "信用卡账号")
    private String creditCard;

    @Schema(description = "持卡人姓名")
    private String cardholder;

    @Schema(description = "信用卡到期日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date[] creditCardDate;

    @Schema(description = "商品是否拥有通用商品编码（UPC）,1是，0不是")
    private Integer isUpc;

    @Schema(description = "对于您想要在亚马逊上销售的任何商品，您是制造商还是品牌所有者 （或品牌代理或者代表），是否代理商品，1代理，0未代理")
    private Integer isBrandAgency;

    @Schema(description = "店铺名称", example = "李四")
    private String storeName;

    @Schema(description = "正面照片URL")
    private String imgfront;

    @Schema(description = "背面照片URL")
    private String imgback;

    @Schema(description = "营业执照照片URL")
    private String license;

    @Schema(description = "假期状态，0未休假，1休假")
    private Integer vacation;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date[] createTime;

    @Schema(description = "国家图片URL")
    private String countryImg;

}
