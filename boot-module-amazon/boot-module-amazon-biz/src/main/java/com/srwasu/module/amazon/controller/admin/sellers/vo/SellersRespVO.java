package com.srwasu.module.amazon.controller.admin.sellers.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.srwasu.module.amazon.dal.dataobject.addresses.AddressesDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Schema(description = "亚马逊管理后台 - 卖家信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class SellersRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "24877")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "用户id", example = "133")
    private Integer uid;

    @Schema(description = "名字", example = "芋艿")
    @ExcelProperty("名字")
    private String username;

    @Schema(description = "密码")
    @ExcelProperty("密码")
    private String password;

    @Schema(description = "邮箱")
    @ExcelProperty("邮箱")
    private String email;

    @Schema(description = "是否合法,1法定代表人，0董事或代表人")
    @ExcelProperty("是否合法,1合法，0不合法")
    private Integer isLegal;

    @Schema(description = "身份证，护照，等，0身份证，1护照。。", example = "1")
    @ExcelProperty("身份证，护照，等，0身份证，1护照。。")
    private Integer identityType;

    @Schema(description = "身份证号码")
    @ExcelProperty("身份证号码")
    private String identityCart;

    @Schema(description = "结束日期")
    @ExcelProperty("结束日期")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date identityDate;

    @Schema(description = "签发国家")
    @ExcelProperty("签发国家")
    private String identityCountry;

    @Schema(description = "名", example = "赵六")
    @ExcelProperty("名")
    private String firstName;

    @Schema(description = "姓", example = "李四")
    @ExcelProperty("姓")
    private String lastName;

    @Schema(description = "出生日期")
    @ExcelProperty("出生日期")
//    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
//    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date birthday;

    @Schema(description = "登记注册的公司名称", example = "王五")
    @ExcelProperty("登记注册的公司名称")
    private String registerCompanyName;

    @Schema(description = "营业执照编号")
    @ExcelProperty("营业执照编号")
    private String registerNumber;

    @Schema(description = "国家")
    @ExcelProperty("国家")
    private String country;

    @Schema(description = "省")
    @ExcelProperty("省")
    private String province;

    @Schema(description = "城市")
    @ExcelProperty("城市")
    private String city;

    @Schema(description = "街道")
    @ExcelProperty("街道")
    private String street;

    @Schema(description = "邮编")
    @ExcelProperty("邮编")
    private String postcode;

    @Schema(description = "唯一显示公司名称", example = "王五")
    @ExcelProperty("唯一显示公司名称")
    private String companyName;

    @Schema(description = "网站URL（可选）", example = "https://www.iocoder.cn")
    @ExcelProperty("网站URL（可选）")
    private String url;

    @Schema(description = "手机号")
    @ExcelProperty("手机号")
    private String telephone;

    @Schema(description = "是否亚马逊商家，1是，0不是")
    @ExcelProperty("是否亚马逊商家，1是，0不是")
    private Integer isAmazon;

    @Schema(description = "信用卡账号")
    @ExcelProperty("信用卡账号")
    private String creditCard;

    @Schema(description = "持卡人姓名")
    @ExcelProperty("持卡人姓名")
    private String cardholder;

    @Schema(description = "信用卡到期日期")
    @ExcelProperty("信用卡到期日期")
//    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
//    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date creditCardDate;

    @Schema(description = "商品是否拥有通用商品编码（UPC）,1是，0不是")
    @ExcelProperty("商品是否拥有通用商品编码（UPC）,1是，0不是")
    private Integer isUpc;

    @Schema(description = "对于您想要在亚马逊上销售的任何商品，您是制造商还是品牌所有者 （或品牌代理或者代表），是否代理商品，1代理，0未代理")
    @ExcelProperty("对于您想要在亚马逊上销售的任何商品，您是制造商还是品牌所有者 （或品牌代理或者代表），是否代理商品，1代理，0未代理")
    private Integer isBrandAgency;

    @Schema(description = "店铺名称", example = "李四")
    @ExcelProperty("店铺名称")
    private String storeName;

    @Schema(description = "正面照片URL")
    @ExcelProperty("正面照片URL")
    private String imgfront;

    @Schema(description = "背面照片URL")
    @ExcelProperty("背面照片URL")
    private String imgback;

    @Schema(description = "营业执照照片URL")
    @ExcelProperty("营业执照照片URL")
    private String license;

    @Schema(description = "假期状态，0未休假，1休假")
    @ExcelProperty("假期状态，0未休假，1休假")
    private Integer vacation;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
//    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
//    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date createTime;

    @Schema(description = "国家图片URL")
    @ExcelProperty("国家图片URL")
    private String countryImg;

    /**
     * 亚马逊网店地址
     */
    private AddressesDO ymxAddress;

    /**
     * 亚马逊账单地址
     */
    private AddressesDO ymxBillAddress;
}
