package com.srwasu.module.race.service.platformscore;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.common.util.concurrent.AtomicDouble;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.query.QueryWrapperX;
import com.srwasu.framework.security.core.LoginUser;
import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
import com.srwasu.module.aliexpress.dal.dataobject.account.AccountDO;
import com.srwasu.module.aliexpress.dal.dataobject.activity.ActivityDO;
import com.srwasu.module.aliexpress.dal.dataobject.activity.ActivityGoodsRefDO;
import com.srwasu.module.aliexpress.dal.dataobject.coupon.CouponDO;
import com.srwasu.module.aliexpress.dal.dataobject.coupon.CouponGoodsRefDO;
import com.srwasu.module.aliexpress.dal.dataobject.coupon.CouponUserRefDO;
import com.srwasu.module.aliexpress.dal.dataobject.freighttemplate.AliExpFreightTemplateDO;
import com.srwasu.module.aliexpress.dal.dataobject.goods.AliExpGoodsDO;
import com.srwasu.module.aliexpress.dal.dataobject.goods.GoodsBasicAttrDO;
import com.srwasu.module.aliexpress.dal.dataobject.scores.ScoresDO;
import com.srwasu.module.aliexpress.dal.dataobject.sellerinfo.SellerInfoDO;
import com.srwasu.module.ozon.controller.admin.product.vo.CertificateProductVO;
import com.srwasu.module.ozon.controller.admin.warehouse.vo.OzonDayVO;
import com.srwasu.module.ozon.dal.dataobject.advert.AdvertDO;
import com.srwasu.module.ozon.dal.dataobject.advert.AdvertGoodsDO;
import com.srwasu.module.ozon.dal.dataobject.brand.ProductBrandDO;
import com.srwasu.module.ozon.dal.dataobject.certificate.ProductCertificateDO;
import com.srwasu.module.ozon.dal.dataobject.detail.ProductDetailDO;
import com.srwasu.module.ozon.dal.dataobject.discount.DiscountDO;
import com.srwasu.module.ozon.dal.dataobject.login.OzonLoginDO;
import com.srwasu.module.aliexpress.dal.mysql.account.AccountMapper;
import com.srwasu.module.aliexpress.dal.mysql.activity.ActivityGoodsRefMapper;
import com.srwasu.module.aliexpress.dal.mysql.activity.ActivityMapper;
import com.srwasu.module.aliexpress.dal.mysql.coupon.CouponGoodsRefMapper;
import com.srwasu.module.aliexpress.dal.mysql.coupon.CouponMapper;
import com.srwasu.module.aliexpress.dal.mysql.coupon.CouponUserRefMapper;
import com.srwasu.module.aliexpress.dal.mysql.freighttemplate.AliExpFreightTemplateMapper;
import com.srwasu.module.aliexpress.dal.mysql.goods.AliExpGoodsMapper;
import com.srwasu.module.aliexpress.dal.mysql.goods.GoodsBasicAttrMapper;
import com.srwasu.module.aliexpress.dal.mysql.scores.ScoresMapper;
import com.srwasu.module.aliexpress.dal.mysql.sellerinfo.SellerInfoMapper;
import com.srwasu.module.amazon.dal.dataobject.attributes.AttributesDO;
import com.srwasu.module.amazon.dal.dataobject.freighttemplate.FreightTemplateDO;
import com.srwasu.module.amazon.dal.dataobject.goods.GoodsDO;
import com.srwasu.module.amazon.dal.dataobject.sellers.SellersDO;
import com.srwasu.module.amazon.dal.dataobject.skus.SkusDO;
import com.srwasu.module.amazon.dal.dataobject.spuimages.SpuImagesDO;
import com.srwasu.module.amazon.dal.mysql.attributes.AttributesMapper;
import com.srwasu.module.amazon.dal.mysql.freighttemplate.FreightTemplateMapper;
import com.srwasu.module.amazon.dal.mysql.goods.GoodsMapper;
import com.srwasu.module.amazon.dal.mysql.sellers.SellersMapper;
import com.srwasu.module.amazon.dal.mysql.skus.SkusMapper;
import com.srwasu.module.amazon.dal.mysql.spuimages.SpuImagesMapper;
import com.srwasu.module.amazon.service.addresses.AddressesService;
import com.srwasu.module.amazon.service.advertises.AdvertisesService;
import com.srwasu.module.amazon.service.coupons.CouponsService;
import com.srwasu.module.amazon.service.freighttemplate.FreightTemplateService;
import com.srwasu.module.amazon.service.returnpolicy.ReturnPolicyService;
import com.srwasu.module.amazon.service.sellers.SellersService;
import com.srwasu.module.amazon.service.taxinfo.TaxInfoService;
import com.srwasu.module.b2b.dal.dataobject.company.CompanyDO;
import com.srwasu.module.b2b.dal.dataobject.companyexportcapacity.CompanyExportCapacityDO;
import com.srwasu.module.b2b.dal.dataobject.companyfactory.CompanyFactoryDO;
import com.srwasu.module.b2b.dal.dataobject.groupcategory.GroupCategoryDO;
import com.srwasu.module.b2b.dal.dataobject.productinfo.ProductInfoDO;
import com.srwasu.module.b2b.dal.dataobject.registrationinfo.RegistrationInfoDO;
import com.srwasu.module.b2b.dal.mysql.company.CompanyMapper;
import com.srwasu.module.b2b.dal.mysql.companyexportcapacity.CompanyExportCapacityMapper;
import com.srwasu.module.b2b.dal.mysql.companyfactory.CompanyFactoryMapper;
import com.srwasu.module.b2b.dal.mysql.groupcategory.GroupCategoryMapper;
import com.srwasu.module.b2b.dal.mysql.productinfo.ProductInfoMapper;
import com.srwasu.module.b2b.dal.mysql.registrationinfo.RegistrationInfoMapper;
import com.srwasu.module.ozon.dal.dataobject.method.DeliveryMethodDO;
import com.srwasu.module.ozon.dal.dataobject.order.OrderDO;
import com.srwasu.module.ozon.dal.dataobject.product.ProductDO;
import com.srwasu.module.ozon.dal.dataobject.stock.StockDO;
import com.srwasu.module.ozon.dal.dataobject.warehouse.WarehouseDO;
import com.srwasu.module.ozon.dal.mysql.advert.AdvertGoodsMapper;
import com.srwasu.module.ozon.dal.mysql.advert.AdvertMapper;
import com.srwasu.module.ozon.dal.mysql.brand.ProductBrandMapper;
import com.srwasu.module.ozon.dal.mysql.certificate.ProductCertificateMapper;
import com.srwasu.module.ozon.dal.mysql.detail.ProductDetailMapper;
import com.srwasu.module.ozon.dal.mysql.discount.DiscountMapper;
import com.srwasu.module.ozon.dal.mysql.login.OzonLoginMapper;
import com.srwasu.module.ozon.dal.mysql.method.OzonDeliveryMethodMapper;
import com.srwasu.module.ozon.dal.mysql.order.OzonOrderMapper;
import com.srwasu.module.ozon.dal.mysql.product.OzonProductMapper;
import com.srwasu.module.ozon.dal.mysql.stock.OzonStockMapper;
import com.srwasu.module.ozon.dal.mysql.warehouse.OzonWarehouseMapper;
import com.srwasu.module.ozon.service.product.IProductService;
import com.srwasu.module.race.controller.admin.platformscore.vo.PlatformScorePageReqVO;
import com.srwasu.module.race.controller.admin.platformscore.vo.PlatformScoreSaveReqVO;
import com.srwasu.module.race.dal.dataobject.platformscore.PlatformScoreDO;
import com.srwasu.module.race.dal.dataobject.schedules.SchedulesDO;
import com.srwasu.module.race.dal.dataobject.score.ScoreDO;
import com.srwasu.module.race.dal.dataobject.works.WorksDO;
import com.srwasu.module.race.dal.mysql.platformscore.PlatformScoreMapper;
import com.srwasu.module.race.dal.mysql.schedules.SchedulesMapper;
import com.srwasu.module.race.dal.mysql.score.ScoreMapper;
import com.srwasu.module.race.dal.mysql.works.WorksMapper;
import com.srwasu.module.race.utils.*;
import com.srwasu.module.shopee.controller.admin.order.vo.OrderPageReqVO;
import com.srwasu.module.shopee.dal.dataobject.activitygoods.ActivityGoodsDO;
import com.srwasu.module.shopee.dal.dataobject.address.AddressDO;
import com.srwasu.module.shopee.dal.dataobject.bank.BankDO;
import com.srwasu.module.shopee.dal.dataobject.coupon.ShopeeCouponDO;
import com.srwasu.module.shopee.dal.dataobject.freight.FreightDO;
import com.srwasu.module.shopee.dal.dataobject.login.LoginDO;
import com.srwasu.module.shopee.dal.dataobject.message.MessageDO;
import com.srwasu.module.shopee.dal.dataobject.order.ShopeeOrderDO;
import com.srwasu.module.shopee.dal.dataobject.product.ShopeeProductDO;
import com.srwasu.module.shopee.dal.dataobject.sellerinfo.ShopeeSellerInfoDO;
import com.srwasu.module.shopee.dal.dataobject.shopeeactivity.ShopeeActivityDO;
import com.srwasu.module.shopee.dal.dataobject.store.StoreDO;
import com.srwasu.module.shopee.dal.mysql.login.LoginMapper;
import com.srwasu.module.shopee.service.activity.ShopeeActivityService;
import com.srwasu.module.shopee.service.address.ShopeeAddressService;
import com.srwasu.module.shopee.service.bank.BankService;
import com.srwasu.module.shopee.service.coupon.ShopeeCouponService;
import com.srwasu.module.shopee.service.freight.FreightService;
import com.srwasu.module.shopee.service.message.MessageService;
import com.srwasu.module.shopee.service.order.ShopeeOrderService;
import com.srwasu.module.shopee.service.product.ShopeeProductService;
import com.srwasu.module.shopee.service.sellerinfo.ShopeeSellerInfoService;
import com.srwasu.module.shopee.service.store.StoreService;
import com.srwasu.module.shopee.utils.ShopeeFreightMoney;
import com.srwasu.module.system.dal.mysql.user.AdminUserMapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.apache.tomcat.jni.Time;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.race.enums.ErrorCodeConstants.PLATFORM_SCORE_NOT_EXISTS;

/**
 * 平台操作得分 Service 实现类
 *
 * @author BOOT源码
 */
@Slf4j
@Service
@Validated
public class PlatformScoreServiceImpl implements PlatformScoreService {

    @Resource
    private PlatformScoreMapper platformScoreMapper;
    @Resource
    private WorksMapper worksMapper;
    @Resource
    private ScoreMapper scoreMapper;
    @Resource
    private RegistrationInfoMapper registrationInfoMapper;
    @Resource
    private CompanyMapper companyMapper;
    @Resource
    private CompanyFactoryMapper factoryMapper;
    @Resource
    private CompanyExportCapacityMapper exportCapacityMapper;
    @Resource
    private GroupCategoryMapper groupCategoryMapper;
    @Resource
    private ProductInfoMapper productInfoMapper;
    @Autowired
    private GoodsMapper goodsAmazonMapper;
    @Resource
    private SellerInfoMapper sellerInfoMapper;
    @Autowired
    private AliExpGoodsMapper goodsMapper;
    @Resource
    private ScoresMapper scoresMapper;
    @Autowired
    private ProductBrandMapper productBrandMapper;
    @Autowired
    private OzonProductMapper productMapper;
    @Autowired
    private ProductDetailMapper productDetailMapper;
    @Autowired
    private OzonWarehouseMapper ozonWarehouseMapper;
    @Autowired
    private OzonDeliveryMethodMapper deliveryMethodMapper;
    @Autowired
    private OzonStockMapper stockMapper;
    @Autowired
    private DiscountMapper discountMapper;
    @Autowired
    private AdvertGoodsMapper advertGoodsMapper;
    @Autowired
    private OzonOrderMapper ozonOrderMapper;
    @Autowired
    private AdvertMapper advertMapper;
    @Autowired
    private ProductCertificateMapper certificateMapper;
    @Autowired
    private IProductService ozonProductService;
    @Resource
    private GoodsBasicAttrMapper basicAttrMapper;
    @Resource
    private AliExpFreightTemplateMapper aliExpFreightTemplateMapper;
    @Resource
    private ActivityMapper activityMapper;
    @Resource
    private ActivityGoodsRefMapper activityGoodsRefMapper;
    @Resource
    private CouponMapper couponMapper;
    @Resource
    private CouponGoodsRefMapper couGoodsRef;
    @Resource
    private CouponUserRefMapper couponUserRefMapper;

    @Resource
    private AccountMapper accountMapper;

    @Resource
    private SkusMapper skusMapper;
    @Resource
    private SpuImagesMapper spuImagesMapper;
    @Resource
    private AttributesMapper attributesMapper;
    @Resource
    private SellersMapper sellersMapper;
    @Resource
    private SellersService sellersService;
    @Resource
    private AddressesService addressesService;
    @Resource
    private ReturnPolicyService returnPolicyService;
    @Resource
    private TaxInfoService taxInfoService;
    @Resource
    private FreightTemplateMapper freightTemplateMapper;
    @Resource
    private FreightTemplateService freightTemplateService;
    @Resource
    private AdvertisesService advertisesService;
    @Resource
    private CouponsService couponsService;
    @Resource
    private SchedulesMapper schedulesMapper;
    @Resource
    private AdminUserMapper adminUserMapper;
    @Autowired
    private LoginMapper loginMapper;
    @Autowired
    private OzonLoginMapper ozonLoginMapper;
    @Autowired
    private ShopeeSellerInfoService shopeeSellerInfo;
    @Autowired
    private StoreService storeService;
    @Autowired
    private ShopeeProductService shopeeProductService;

    @Autowired
    private ShopeeOrderService shopeeOrderService;

    @Autowired
    private ShopeeAddressService addressService;

    @Autowired
    private ShopeeCouponService couponService;

    @Autowired
    private ShopeeActivityService shopeeActivityService;

    @Autowired
    private FreightService shopeeFreight;

    @Autowired
    private BankService shopeeBank;

    @Autowired
    private MessageService shopeeMessageService;

    public static String[] PRODUCTS = {
            "YANZ SHOKZ OpenRun Pro S810 Bone Conduction Open-Ear Bluetooth Headphones",
            "YANZ Vipcase C200 Magnetic Wireless Portable Power Bank",
            "YANZ ROLA (YANZ ROLA) Banana MFi Certified Lightning Fast Charger Cable",
            "YANZ ROLA 256g (YANZ ROLA) Edge+ (2024)",
            "YANZ ROLA Tab S9 FE 256GB 2023 Model Tablet 10.9-inch"
    };
    // 分类ids
    public static int[] FIDS = {21946, 21942, 21914, 21904, 21821};
    public static Integer[] WEIGHT = {190, 30, 230, 520, 150};
    public static String[] SIZE = {
            "16,7,8",
            "24,7,3",
            "10,6,2",
            "13,8,2",
            "22,1,1"
    };
    public static String[] NAME = {"YANZ ROLA", "YANZ SHOKZ", "YANZ Vipcase"};

    public static String COMPANYNAME = "YanZhi Electronic Digital Technology Co., Ltd";

    private static final List<String> MAINPRODUCTCODE = Arrays.asList("100012926111", "100012926222", "100012926333",
            "100012926444", "100012926555");
    private static final String OLLAMA_API_URL = "http://192.168.88.4:11434/api/generate";

    @Override
    public Integer createPlatformScore(PlatformScoreSaveReqVO createReqVO) {
        // 插入
        // TODO: 2024/3/12 评分
        PlatformScoreDO platformScore = BeanUtils.toBean(createReqVO, PlatformScoreDO.class);
        // this.culGrade(createReqVO);
        LambdaQueryWrapper<PlatformScoreDO> queryWrapper1 = new LambdaQueryWrapper<>();
        queryWrapper1.eq(PlatformScoreDO::getScheduleId, createReqVO.getScheduleId())
                .eq(PlatformScoreDO::getTeamId, createReqVO.getTeamId())
                .eq(PlatformScoreDO::getType, createReqVO.getType());

        PlatformScoreDO platformScore1 = platformScoreMapper.selectOne(queryWrapper1);
        if (platformScore1 == null) {
            platformScoreMapper.insert(platformScore);
        }
        // 返回
        // step 4:根据当teamId获取竞赛信息
        QueryWrapper queryWrapper = new QueryWrapper();
        queryWrapper.eq("schedule_id", createReqVO.getScheduleId());
        queryWrapper.eq("team_id", createReqVO.getTeamId());
        List<ScoreDO> list = scoreMapper.selectList(queryWrapper);
        if (ObjectUtils.isEmpty(list)) {
            // 上传作品同时生成成绩记录
            ScoreDO scoreDO = new ScoreDO();
            scoreDO.setTeamId(Long.valueOf(createReqVO.getTeamId()));
            scoreDO.setScheduleId(createReqVO.getScheduleId());
            scoreDO.setMediaScore(BigDecimal.valueOf(createReqVO.getGrade()));
            scoreDO.setTotalScore(BigDecimal.valueOf(createReqVO.getGrade()));
            scoreMapper.insert(scoreDO);
        } else {
            ScoreDO scoreDO = list.get(0);
            List<PlatformScoreDO> platformScoreDOS = platformScoreMapper.selectList(new QueryWrapper<PlatformScoreDO>()
                    .eq("team_id", createReqVO.getTeamId()).eq("schedule_id", createReqVO.getScheduleId()));
            double asDouble = platformScoreDOS.stream().mapToInt(f -> f.getGrade().intValue()).average().getAsDouble();
            scoreDO.setMediaScore(new BigDecimal(asDouble));
            scoreDO.setTotalScore(new BigDecimal(asDouble));
            scoreMapper.updateById(scoreDO);
        }
        return platformScore.getId();
    }

    public BigDecimal culGrade(PlatformScoreSaveReqVO createReqVO, Long creator) {
        // 根据type 进行不同的评分 平台类型，0是亚马逊,1是速卖通,2是B2B国际站
        List<PlatformScoreDO> scoreDOS = platformScoreMapper.selectList(new QueryWrapper<PlatformScoreDO>()
                .eq("deleted", 0).eq("team_id", createReqVO.getTeamId())
                .eq("schedule_id", createReqVO.getScheduleId()));

        // 如果评分列表为空，则返回 0
        if (scoreDOS.isEmpty()) {
            return BigDecimal.ZERO;
        }
        if (!ObjectUtils.isEmpty(scoreDOS)) {
            scoreDOS.forEach(s -> {
                s.setGrade(new BigDecimal(0));
                if (s.getType() == 0) {
                    // 计算亚马逊分数
                    this.culAxazonGrade(s, creator);
                } else if (s.getType() == 1) {
                    // 计算速卖通分数
                    this.culAliexpressGrade(s, creator);
                } else if (s.getType() == 2) {
                    // 计算shopee分数
                    // s.setGrade(new BigDecimal(42));
                    this.culShopeeGrade(s);
                } else if (s.getType() == 4) {
                    // 计算OZON分数
                    this.culOzonGrade(s);
                }
                platformScoreMapper.updateById(s);
            });
        }
        return scoreDOS.stream().map(PlatformScoreDO::getGrade).reduce(BigDecimal::add).get();

    }

    public BigDecimal culGrade1(PlatformScoreSaveReqVO createReqVO, Long creator, SchedulesDO schedulesDO) {
        // 根据type 进行不同的评分 平台类型，0是亚马逊,1是速卖通,2是B2B国际站
        List<PlatformScoreDO> scoreDOS = platformScoreMapper.selectList(new QueryWrapper<PlatformScoreDO>()
                .eq("deleted", 0).eq("team_id", createReqVO.getTeamId())
                .eq("schedule_id", createReqVO.getScheduleId())
                .eq("creator", creator));
        if (!ObjectUtils.isEmpty(scoreDOS)) {
            scoreDOS.forEach(s -> {
                s.setGrade(new BigDecimal(0));
                if (s.getType() == 0) {
                    this.culAxazonGrade1(s, creator, schedulesDO);
                } else if (s.getType() == 1) {
                    this.culAliexpressGrade(s, creator);
                } else if (s.getType() == 2) {
                    s.setGrade(new BigDecimal(42));
                }
                platformScoreMapper.updateById(s);

            });
            return scoreDOS.stream().map(PlatformScoreDO::getGrade).reduce(BigDecimal::add).get();
        } else {
            // 未进行平台操作
            return BigDecimal.ZERO;
        }

    }

    private void culOzonGrade(PlatformScoreDO s) {
        // 转换为sid
        double grade = 0;
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        Integer scheduleId = ozonLoginMapper.selectSellInfo(loginUser.getId());
        Long teamId = ozonLoginMapper.selectTeamId(loginUser.getId());
        OzonLoginDO loginDO = null;
        if (!ObjectUtils.isEmpty(scheduleId)) {
            loginDO = ozonLoginMapper.selectOne(
                    new QueryWrapper<OzonLoginDO>().eq("match_id", scheduleId).eq("store_id", teamId));
        }
        if (!ObjectUtils.isEmpty(loginDO)) {
            // 店铺入驻流程
            grade = grade + this.culOzonSellInfo(loginDO, Long.valueOf(scheduleId), teamId ,s);
            log.info("总分：{}",grade);
            BigDecimal num1 = new BigDecimal("100");
            BigDecimal num2 = new BigDecimal("254");
            BigDecimal divide = num1.divide(num2, 10, RoundingMode.HALF_UP).multiply(BigDecimal.valueOf(grade))
                    .setScale(2, RoundingMode.HALF_UP);
//             BigDecimal divide = new BigDecimal(grade).multiply(new
//             BigDecimal(42).divide(new
//             BigDecimal(269),5,BigDecimal.ROUND_UP)).setScale(2,BigDecimal.ROUND_UP);
            if (divide.compareTo(new BigDecimal(100)) > 0) {
                s.setGrade(new BigDecimal("100.00"));
            } else {
                s.setGrade(divide);
            }

        } else {
            s.setGrade(BigDecimal.ZERO);
        }

    }
    public static String getCategoryByMainProduct(String mainProductCode) {
        if (mainProductCode == null) return "Unknown";

        switch (mainProductCode) {
            case "YANZ ROLA 256g (YANZ ROLA) Edge+ (2024)":
                return "Smartphone";
            case "YANZ SHOKZ OpenRun Pro S810 Bone Conduction Open-Ear Bluetooth Headphones":
                return "Earphone";
            case "YANZ Vipcase C200 Magnetic Wireless Portable Power Bank":
                return "Power Bank";
            case "YANZ ROLA Tab S9 FE 256GB 2023 Model Tablet 10.9-inch":
                return "Tablet";
            case "YANZ ROLA (YANZ ROLA) Banana MFi Certified Lightning Fast Charger Cable":
                return "Charging Cable";
            default:
                return "Unknown";
        }
    }
    private double culOzonSellInfo(OzonLoginDO loginDO, Long scheduleId, Long teamId ,PlatformScoreDO s) {
        double grade = 0;
        // 企业认证和店铺注册 10分
        Integer shopGrade =this.culOzonShop(loginDO);
        log.info("Ozon企业认证和店铺注册分：{}",shopGrade);
        // 品牌信息设置 45分
        Integer BrndGrade =this.culOzonBrand(scheduleId, teamId);
        log.info("Ozon品牌信息设置分：{}",BrndGrade);
        // 商品计算分数 120分
        Integer productGarde =this.culOzonProduct(scheduleId, teamId);
        log.info("Ozon商品计算分数：{}",productGarde);
        List<ProductDO> productList =  productMapper.selectList(new LambdaQueryWrapper<ProductDO>()
                .eq(ProductDO::getStoreId, teamId).eq(ProductDO::getMatchId, scheduleId).orderByDesc(ProductDO::getCreateTime).last("limit 5"));
        // 仓库与库存管理 20分
        Integer warehouseGrade =  this.culOzonWarehouse(scheduleId, teamId);
        log.info("Ozon仓库与库存管理：{}",warehouseGrade);
        // 质量证书 9分
        Integer certificateGrade = this.culOzonCertificate(scheduleId, teamId);
        log.info("Ozon质量证书：{}",certificateGrade);
        // 计算广告活动 8分
        Integer activityGrade =  this.culOzonActivity(scheduleId, teamId);
        log.info("Ozon计算广告活动：{}",activityGrade);
        // 仓库订单 6分
        Integer orderGrade = this.culOzonOrder(scheduleId, teamId);
        log.info("Ozon仓库订单：{}",orderGrade);
        // 促销活动 10+10+13 =36 分
        Integer PromotionGrade = this.culOzonPromotion(scheduleId, teamId);
        log.info("Ozon促销活动：{}",PromotionGrade);
        s.setGradeDetail(shopGrade+BrndGrade + ","  + productGarde + "," + warehouseGrade + "," + certificateGrade+activityGrade +"," + orderGrade + "," + PromotionGrade);

        grade = grade + shopGrade + BrndGrade + productGarde + warehouseGrade + certificateGrade + activityGrade + orderGrade + PromotionGrade;
        return grade;
    }
    private Integer culOzonShop(OzonLoginDO loginDO) {
        Integer grade = 0;
        if (!ObjectUtils.isEmpty(loginDO.getPhone()) && String.valueOf(loginDO.getPhone()).equals("13225860120")) {
            grade = grade + 1;
        }
        if (!ObjectUtils.isEmpty(loginDO.getEmail()) && loginDO.getEmail().equals("yanzhi2024@gmail.com")) {
            grade = grade + 1;
        }
        if (!ObjectUtils.isEmpty(loginDO.getNickName()) && loginDO.getNickName().equals("王小明")) {
            grade = grade + 1;
        }
        if (!ObjectUtils.isEmpty(loginDO.getCreditId()) && loginDO.getCreditId().equals("81441300MJ5F9GPQ48")) {
            grade = grade + 1;
        }
        if (!ObjectUtils.isEmpty(loginDO.getCountry()) && loginDO.getCountry().equals("颜值电子数码科技股份有限公司")) {
            grade = grade + 1;
        }
        if (!ObjectUtils.isEmpty(loginDO.getStoreName()) && loginDO.getStoreName().equals("颜值电子数码科技")) {
            grade = grade + 1;
        }
        if (!ObjectUtils.isEmpty(loginDO.getAddress()) && loginDO.getAddress().equals("厦门市湖里区湖里路22号")) {
            grade = grade + 1;
        }
        if (!ObjectUtils.isEmpty(loginDO.getSocialPhone()) && loginDO.getSocialPhone().equals("13225860120")) {
            grade = grade + 1;
        }
        if (!ObjectUtils.isEmpty(loginDO.getCertificateUrl())) {
            grade = grade + 1;
        }
        if (!ObjectUtils.isEmpty(loginDO.getEWallet()) && loginDO.getEWallet().equals("LianLian Pay")) {
            grade = grade + 1;
        }
        return grade;
    }

    private Integer culOzonBrand(Long scheduleId, Long teamId) {
        Integer grade = 0;
        List<ProductBrandDO> productBrandDO = productBrandMapper
                .selectList(new QueryWrapper<ProductBrandDO>().eq("deleted", 0).eq("store_id", teamId).eq("match_id", scheduleId).orderByDesc("create_time").last("limit 5"));
        if (productBrandDO != null) {
            for (ProductBrandDO brandDO : productBrandDO) {
                if (StringUtils.isNotEmpty(brandDO.getLogoUrl()) && brandDO.getLogoUrl().length()>10) {
                    grade = grade + 1;
                }
                if (StringUtils.isNotEmpty(brandDO.getProductUrl()) && brandDO.getProductUrl().length()>10) {
                    grade = grade + 1;
                }
                if (StringUtils.isNotEmpty(brandDO.getFileType()) && brandDO.getFileType().equals("商标注册证")) {
                    grade = grade + 1;
                }
                if (ObjectUtils.isNotEmpty(brandDO.getSignParty()) && ObjectUtils.isNotEmpty(brandDO.getEndTime())){
                    if (DateUtil.formatDate(brandDO.getSignParty()).equals("2025-09-01") && DateUtil.formatDate(brandDO.getEndTime()).equals("2035-09-02")) {
                        grade = grade + 1;
                    }
                }
                if(ObjectUtils.isNotEmpty(brandDO.getIsFile() )&& brandDO.getIsFile()==1){
                    grade = grade + 1;
                }
                if (ObjectUtils.isNotEmpty(brandDO.getName())) {
                    // getCategoryId 需要确定
                    if (brandDO.getName().equals("YANZ ROLA") && (brandDO.getCategoryId().equals(21946L) || brandDO.getCategoryId().equals(21904L) || brandDO.getCategoryId().equals(21942L))) {
                        grade = grade + 2;
                        if (!ObjectUtils.isEmpty(brandDO.getRegisterCode())
                                && brandDO.getRegisterCode().equals("EUIPOYANZ001")) {
                            grade = grade + 2;
                        }
                    }
                    if (brandDO.getName().equals("YANZ SHOKZ") && brandDO.getCategoryId().equals(21914L)) {
                        grade = grade + 2;
                        if (!ObjectUtils.isEmpty(brandDO.getRegisterCode())
                                && brandDO.getRegisterCode().equals("EUIPOYANZ002")) {
                            grade = grade + 2;
                        }
                    }
                    if (brandDO.getName().equals("YANZ Vipcase") && brandDO.getCategoryId().equals(21821L)) {
                        grade = grade + 2;
                        if (!ObjectUtils.isEmpty(brandDO.getRegisterCode())
                                && brandDO.getRegisterCode().equals("EUIPOYANZ003")) {
                            grade = grade + 2;
                        }
                    }
                }
            }
        }
        return grade;
    }

    private Integer culOzonProduct(Long scheduleId, Long teamId) {
        Integer grade = 0;
        List<ProductDO> productDOS = productMapper.selectList(new LambdaQueryWrapper<ProductDO>()
                .eq(ProductDO::getStoreId, teamId).eq(ProductDO::getMatchId, scheduleId).orderByDesc(ProductDO::getCreateTime).last("limit 5"));
        if (CollectionUtil.isNotEmpty(productDOS)) {
            Map<String, ProductDO> productDOMap = productDOS.stream().collect(Collectors.toMap(ProductDO::getName, productDO -> productDO));
            /**
             * 手机
             */
            if (productDOMap.containsKey("YANZ ROLA 256g Edge+ (2025)")) {
                ProductDO mobile = productDOMap.get("YANZ ROLA 256g Edge+ (2025)");
                //名称
                grade = grade + 1;
                //分类
                if (mobile.getCategoryId().equals(21946L)) {
                    grade = grade + 1;
                }
                //品牌
                ProductBrandDO brandDO = productBrandMapper.selectById(mobile.getBrandId());
                if (ObjectUtils.isNotEmpty(brandDO)) {
                    if (mobile.getCategoryId().equals(21946L) && brandDO.getName().equals("YANZ ROLA")) {
                        grade = grade + 1;
                    }
                }
                //属性
                if (StringUtils.isNotEmpty(mobile.getProperty())) {
                    //正确答案
                    String json = "{\"电话型号\":\"YANZ Edge+15\",\"电池容量\":\"3000mAh\",\"存储容量\":\"512GB\",\"屏幕尺寸\":\"5.5inches\",\"主相机解析度\":\"8MP\",\"保质期限\":\"3年\",\"保修种类\":\"国际保固\",\"状态\":\"其他\",\"处理器种类\":\"Banana A13 Bionic\",\"RAM\":\"4GB\",\"SIM卡插口数量\":\"2\",\"镜头数量\":\"2\",\"电话特点\":\"可增加内存\",\"电话种类\":\"智能电话\",\"蜂窝\":\"GSM\",\"支援作业系统\":\"BlackBerry\",\"充电线种类\":\"Type C\",\"SIM卡种类\":\"微型\",\"防爆镜种类\":\"其他\",\"电话壳种类\":\"其他\",\"ROM\":\"4GB\"}";
                    //直接比对json是否与正确答案一致
                    boolean isOk = false;
                    ObjectMapper objectMapper = new ObjectMapper();
                    try {
                        JsonNode jsonNode1 = objectMapper.readTree(mobile.getProperty());
                        JsonNode jsonNode2 = objectMapper.readTree(json);
                        if (jsonNode1.equals(jsonNode2)) {
                            isOk = true;
                        }
                    } catch (JsonProcessingException e) {
                        e.printStackTrace();
                    }
                    if (isOk) {
                        grade = grade + 5;
                    }
                }
                //商品规格
                List<ProductDetailDO> mobileDetailDOS = productDetailMapper.selectList(new LambdaQueryWrapper<ProductDetailDO>()
                        .eq(ProductDetailDO::getProductId, mobile.getId()).orderByDesc(ProductDetailDO::getCreateTime).last("limit 5"));
                if (CollectionUtil.isNotEmpty(mobileDetailDOS)) {
                    //规格颜色
                    Integer count = 0;
                    Set<String> features = mobileDetailDOS.stream().map(productDetailDO -> {
                        //处理json数据
                        ObjectMapper mapper = new ObjectMapper();
                        String f = "";
                        try {
                            JsonNode json = mapper.readTree(productDetailDO.getFeature());
                            if (json.isArray() && json.has(0)) {
                                JsonNode fist = json.get(0);
                                f = fist.asText();
                            }
                        } catch (JsonProcessingException e) {
                            e.printStackTrace();
                        }
                        return f;
                    }).collect(Collectors.toSet());
                    String[] FEATURES = {"Cosmic Blue", "Black", "Starlight White", "Mineral Gray", "Volcanic Gray"};
                    List<String> FEATURELIST = Arrays.asList(FEATURES);
                    for (String feature : features) {
                        if (FEATURELIST.contains(feature)) {
                            count++;
                        }
                    }
                    if (count == 5) {
                        grade = grade + 2;
                    }
                    //商品货号
                    if (mobileDetailDOS.stream().allMatch(productDetailDO -> productDetailDO.getCode().equals("100012926111"))) {
                        grade = grade + 1;
                    }
                    //价格
                    if (mobileDetailDOS.stream().allMatch(productDetailDO -> productDetailDO.getPrice().compareTo(new BigDecimal(52000)) == 0)) {
                        grade = grade + 1;
                    }
                    if (mobileDetailDOS.stream().allMatch(productDetailDO -> productDetailDO.getOriginalPrice().compareTo(new BigDecimal(104000)) == 0)) {
                        grade = grade + 1;
                    }
                    //尺寸和重量
                    if (ObjectUtils.isNotEmpty(mobileDetailDOS.get(0).getVolume()) && ObjectUtils.isNotEmpty(mobileDetailDOS.get(0).getWeight())) {
                        String cczl = mobileDetailDOS.get(0).getVolume() + "cm/" + mobileDetailDOS.get(0).getWeight() + "g";
                        if (cczl.equals("18*10*9cm/210g")) {
                            grade = grade + 1;
                        }
                    }
                    //图片
                    for (ProductDetailDO detailDO : mobileDetailDOS) {
                        if (StringUtils.isNotEmpty(detailDO.getImgUrl()) && detailDO.getImgUrl().length() > 10) {
                            grade = grade + 1;
                        }
                        if (StringUtils.isNotEmpty(detailDO.getColorSample())&& detailDO.getColorSample().length() > 10) {
                            grade = grade + 1;
                        }
                    }
                }
            }
            /**
             * 耳机和耳麦
             */
            if (productDOMap.containsKey("YANZ SHOKZ OpenRun Pro S810 Bone Conduction Open-Ear Bluetooth Headphones")) {
                ProductDO headset = productDOMap.get("YANZ SHOKZ OpenRun Pro S810 Bone Conduction Open-Ear Bluetooth Headphones");
                //名称
                grade = grade + 1;
                //分类
                if (headset.getCategoryId().equals(21914L)) {
                    grade = grade + 1;
                }
                //品牌
                ProductBrandDO brandDO = productBrandMapper.selectById(headset.getBrandId());
                if (ObjectUtils.isNotEmpty(brandDO)) {
                    if (headset.getCategoryId().equals(21914L) && brandDO.getName().equals("YANZ SHOKZ")) {
                        grade = grade + 1;
                    }
                }
                //属性
                if (StringUtils.isNotEmpty(headset.getProperty())) {
                    if (StringUtils.isNotEmpty(headset.getProperty())) {
                        //正确答案
                        String json = "{\"连接种类\":\"有线\",\"耳机\":\"骨传导式\",\"游戏专用\":\"否\",\"可匹配设备\":\"电话\",\"音响频率\":\"50000Hz\",\"最低频率响应\":\"45Hz\",\"灵敏度\":\"92dB\",\"运动专用\":\"是\",\"耳机配件\":\"耳机扩音器\",\"耳机功能\":\"音量控制、内置麦克风\",\"耳机链接种类\":\"蓝牙\",\"保质期\":\"1个月\",\"保修种类\":\"国际保固\",\"阻抗\":\"\"}";
                        //直接比对json是否与正确答案一致
                        boolean isOk = false;
                        ObjectMapper objectMapper = new ObjectMapper();
                        try {
                            JsonNode jsonNode1 = objectMapper.readTree(headset.getProperty());
                            JsonNode jsonNode2 = objectMapper.readTree(json);
                            if (jsonNode1.equals(jsonNode2)) {
                                isOk = true;
                            }
                        } catch (JsonProcessingException e) {
                            e.printStackTrace();
                        }
                        if (isOk) {
                            grade = grade + 5;
                        }
                    }
                }
                //商品规格
                List<ProductDetailDO> headsetDetailDOS = productDetailMapper.selectList(new LambdaQueryWrapper<ProductDetailDO>()
                        .eq(ProductDetailDO::getProductId, headset.getId()).orderByDesc(ProductDetailDO::getCreateTime).last("limit 5"));
                if (CollectionUtil.isNotEmpty(headsetDetailDOS)) {
                    //规格颜色
                    Integer count = 0;
                    Set<String> features = headsetDetailDOS.stream().map(productDetailDO -> {
                        //处理json数据
                        ObjectMapper mapper = new ObjectMapper();
                        String f = "";
                        try {
                            JsonNode json = mapper.readTree(productDetailDO.getFeature());
                            if (json.isArray() && json.has(0)) {
                                JsonNode fist = json.get(0);
                                f = fist.asText();
                            }
                        } catch (JsonProcessingException e) {
                            e.printStackTrace();
                        }
                        return f;
                    }).collect(Collectors.toSet());
                    String[] FEATURES = {"Knight Black", "Denim Blue", "Desert Yellow", "Grapefruit Pink", "EK Orange"};
                    List<String> FEATURELIST = Arrays.asList(FEATURES);
                    for (String feature : features) {
                        if (FEATURELIST.contains(feature)) {
                            count++;
                        }
                    }
                    if (count == 5) {
                        grade = grade + 2;
                    }
                    //商品货号
                    if (headsetDetailDOS.stream().allMatch(productDetailDO -> productDetailDO.getCode().equals("100012926222"))) {
                        grade = grade + 1;
                    }
                    //价格
                    if (headsetDetailDOS.stream().allMatch(productDetailDO -> productDetailDO.getPrice().compareTo(new BigDecimal(15480)) == 0)) {
                        grade = grade + 1;
                    }
                    if (headsetDetailDOS.stream().allMatch(productDetailDO -> productDetailDO.getOriginalPrice().compareTo(new BigDecimal(30960)) == 0)) {
                        grade = grade + 1;
                    }
                    //尺寸和重量
                    if (ObjectUtils.isNotEmpty(headsetDetailDOS.get(0).getVolume()) && ObjectUtils.isNotEmpty(headsetDetailDOS.get(0).getWeight())) {
                        String cczl = headsetDetailDOS.get(0).getVolume() + "cm/" + headsetDetailDOS.get(0).getWeight() + "g";
                        if (cczl.equals("28*8*9cm/40g")) {
                            grade = grade + 1;
                        }
                    }
                    //图片
                    for (ProductDetailDO detailDO : headsetDetailDOS) {
                        if (StringUtils.isNotEmpty(detailDO.getImgUrl()) && detailDO.getImgUrl().length() > 10) {
                            grade = grade + 1;
                        }
                        if (StringUtils.isNotEmpty(detailDO.getColorSample())) {
                            grade = grade + 1;
                        }
                    }
                }
            }
            /**
             * 移动电源
             */
            if (productDOMap.containsKey("YANZ Vipcase C200 Magnetic Wireless Portable Power Bank")) {
                ProductDO powerSupply = productDOMap.get("YANZ Vipcase C200 Magnetic Wireless Portable Power Bank");
                //名称
                grade = grade + 1;
                //分类
                if (powerSupply.getCategoryId().equals(21821L)) {
                    grade = grade + 1;
                }
                //品牌
                ProductBrandDO brandDO = productBrandMapper.selectById(powerSupply.getBrandId());
                if (ObjectUtils.isNotEmpty(brandDO)) {
                    if (powerSupply.getCategoryId().equals(21821L) && brandDO.getName().equals("YANZ Vipcase")) {
                        grade = grade + 1;
                    }
                }
                // 属性
                if (StringUtils.isNotEmpty(powerSupply.getProperty())) {
                    if (StringUtils.isNotEmpty(powerSupply.getProperty())) {
                        //正确答案
                        String json = "{\"充电宝容量\":\"4250mAh\",\"端口数量\":\"4\",\"充电宝特点\":\"内置电线\",\"连接口\":\"USB\",\"保修种类\":\"国际固保\",\"保质期限\":\"1个月\",\"充电线种类\":\"快充\"}";
                        //直接比对json是否与正确答案一致
                        boolean isOk = false;
                        ObjectMapper objectMapper = new ObjectMapper();
                        try {
                            JsonNode jsonNode1 = objectMapper.readTree(powerSupply.getProperty());
                            JsonNode jsonNode2 = objectMapper.readTree(json);
                            if (jsonNode1.equals(jsonNode2)) {
                                isOk = true;
                            }
                        } catch (JsonProcessingException e) {
                            e.printStackTrace();
                        }
                        if (isOk) {
                            grade = grade + 5;
                        }
                    }
                }
                //商品规格
                List<ProductDetailDO> powerSupplyDetailDOS = productDetailMapper.selectList(new LambdaQueryWrapper<ProductDetailDO>()
                        .eq(ProductDetailDO::getProductId, powerSupply.getId()).orderByDesc(ProductDetailDO::getCreateTime).last("limit 5"));
                if (CollectionUtil.isNotEmpty(powerSupplyDetailDOS)) {
                    //规格颜色
                    Integer count = 0;
                    Set<String> features = powerSupplyDetailDOS.stream().map(productDetailDO -> {
                        //处理json数据
                        ObjectMapper mapper = new ObjectMapper();
                        String f = "";
                        try {
                            JsonNode json = mapper.readTree(productDetailDO.getFeature());
                            if (json.isArray() && json.has(0)) {
                                JsonNode fist = json.get(0);
                                f = fist.asText();
                            }
                        } catch (JsonProcessingException e) {
                            e.printStackTrace();
                        }
                        return f;
                    }).collect(Collectors.toSet());
                    String[] FEATURES = {"Black", "White", "Pink", "Earth Green", "Ocean Blue"};
                    List<String> FEATURELIST = Arrays.asList(FEATURES);
                    for (String feature : features) {
                        if (FEATURELIST.contains(feature)) {
                            count++;
                        }
                    }
                    if (count == 5) {
                        grade = grade + 2;
                    }
                    //商品货号
                    if (powerSupplyDetailDOS.stream().allMatch(productDetailDO -> productDetailDO.getCode().equals("100012926333"))) {
                        grade = grade + 1;
                    }
                    //价格
                    if (powerSupplyDetailDOS.stream().allMatch(productDetailDO -> productDetailDO.getPrice().compareTo(new BigDecimal(3000)) == 0)) {
                        grade = grade + 1;
                    }
                    if (powerSupplyDetailDOS.stream().allMatch(productDetailDO -> productDetailDO.getOriginalPrice().compareTo(new BigDecimal(6000)) == 0)) {
                        grade = grade + 1;
                    }
                    //尺寸和重量
                    if (ObjectUtils.isNotEmpty(powerSupplyDetailDOS.get(0).getVolume()) && ObjectUtils.isNotEmpty(powerSupplyDetailDOS.get(0).getWeight())) {
                        String cczl = powerSupplyDetailDOS.get(0).getVolume() + "cm/" + powerSupplyDetailDOS.get(0).getWeight() + "g";
                        if (cczl.equals("12*8*4cm/250g")) {
                            grade = grade + 1;
                        }
                    }
                    //图片
                    for (ProductDetailDO detailDO : powerSupplyDetailDOS) {
                        if (StringUtils.isNotEmpty(detailDO.getImgUrl()) && detailDO.getImgUrl().length() > 10) {
                            grade = grade + 1;
                        }
                        if (StringUtils.isNotEmpty(detailDO.getColorSample())) {
                            grade = grade + 1;
                        }
                    }
                }
            }
            /**
             * 平板电脑
             */
            if (productDOMap.containsKey("YANZ ROLA Tab S9 FE 256GB 2023 Model Tablet 10.9-inch")) {
                ProductDO tablet = productDOMap.get("YANZ ROLA Tab S9 FE 256GB 2023 Model Tablet 10.9-inch");
                //名称
                grade = grade + 1;
                //分类
                if (tablet.getCategoryId().equals(21904L)) {
                    grade = grade + 1;
                }
                //品牌
                ProductBrandDO brandDO = productBrandMapper.selectById(tablet.getBrandId());
                if (ObjectUtils.isNotEmpty(brandDO)) {
                    if (tablet.getCategoryId().equals(21904L) && brandDO.getName().equals("YANZ ROLA")) {
                        grade = grade + 1;
                    }
                }
                //属性
                if (StringUtils.isNotEmpty(tablet.getProperty())) {
                    if (StringUtils.isNotEmpty(tablet.getProperty())) {
                        //正确答案
                        String json = "{\"平板型号\":\"Tab S9 FE\",\"电子阅读器\":\"是\",\"电池容量\":\"8000mAh\",\"存储容量\":\"512G\",\"屏幕尺寸\":\"5.5inches\",\"主相机解析度\":\"8MP\",\"保修种类\":\"国际保固\",\"质保期限\":\"1个月\",\"充电线种类\":\"Type C\"}";
                        //直接比对json是否与正确答案一致
                        boolean isOk = false;
                        ObjectMapper objectMapper = new ObjectMapper();
                        try {
                            JsonNode jsonNode1 = objectMapper.readTree(tablet.getProperty());
                            JsonNode jsonNode2 = objectMapper.readTree(json);
                            if (jsonNode1.equals(jsonNode2)) {
                                isOk = true;
                            }
                        } catch (JsonProcessingException e) {
                            e.printStackTrace();
                        }
                        if (isOk) {
                            grade = grade + 5;
                        }
                    }
                }
                //商品规格
                List<ProductDetailDO> tabletDetailDOS = productDetailMapper.selectList(new LambdaQueryWrapper<ProductDetailDO>()
                        .eq(ProductDetailDO::getProductId, tablet.getId()).orderByDesc(ProductDetailDO::getCreateTime).last("limit 5"));
                if (CollectionUtil.isNotEmpty(tabletDetailDOS)) {
                    //规格颜色
                    Integer count = 0;
                    Set<String> features = tabletDetailDOS.stream().map(productDetailDO -> {
                        //处理json数据
                        ObjectMapper mapper = new ObjectMapper();
                        String f = "";
                        try {
                            JsonNode json = mapper.readTree(productDetailDO.getFeature());
                            if (json.isArray() && json.has(0)) {
                                JsonNode fist = json.get(0);
                                f = fist.asText();
                            }
                        } catch (JsonProcessingException e) {
                            e.printStackTrace();
                        }
                        return f;
                    }).collect(Collectors.toSet());
                    String[] FEATURES = {"Graphite Gray", "Galaxy Silver", "Mint Green", "Girl Pink", "Chinese Red"};
                    List<String> FEATURELIST = Arrays.asList(FEATURES);
                    for (String feature : features) {
                        if (FEATURELIST.contains(feature)) {
                            count++;
                        }
                    }
                    if (count == 5) {
                        grade = grade + 2;
                    }
                    //商品货号
                    if (tabletDetailDOS.stream().allMatch(productDetailDO -> productDetailDO.getCode().equals("100012926444"))) {
                        grade = grade + 1;
                    }
                    //价格
                    if (tabletDetailDOS.stream().allMatch(productDetailDO -> productDetailDO.getPrice().compareTo(new BigDecimal(44700)) == 0)) {
                        grade = grade + 1;
                    }
                    if (tabletDetailDOS.stream().allMatch(productDetailDO -> productDetailDO.getOriginalPrice().compareTo(new BigDecimal(89400)) == 0)) {
                        grade = grade + 1;
                    }
                    //尺寸和重量
                    if (ObjectUtils.isNotEmpty(tabletDetailDOS.get(0).getVolume()) && ObjectUtils.isNotEmpty(tabletDetailDOS.get(0).getWeight())) {
                        String cczl = tabletDetailDOS.get(0).getVolume() + "cm/" + tabletDetailDOS.get(0).getWeight() + "g";
                        if (cczl.equals("25*12*3cm/640g")) {
                            grade = grade + 1;
                        }
                    }
                    //图片
                    for (ProductDetailDO detailDO : tabletDetailDOS) {
                        if (StringUtils.isNotEmpty(detailDO.getImgUrl()) && detailDO.getImgUrl().length() > 10) {
                            grade = grade + 1;
                        }
                        if (StringUtils.isNotEmpty(detailDO.getColorSample())) {
                            grade = grade + 1;
                        }
                    }
                }
            }
            /**
             * 手机线
             */
            if (productDOMap.containsKey("YANZ ROLA Banana MFi Certified Lightning Fast Charger Cable")) {
                ProductDO line = productDOMap.get("YANZ ROLA Banana MFi Certified Lightning Fast Charger Cable");
                //名称
                grade = grade + 1;
                //分类
                if (line.getCategoryId().equals(21942L)) {
                    grade = grade + 1;
                }
                //品牌
                ProductBrandDO brandDO = productBrandMapper.selectById(line.getBrandId());
                if (ObjectUtils.isNotEmpty(brandDO)) {
                    if (line.getCategoryId().equals(21942L) && brandDO.getName().equals("YANZ ROLA")) {
                        grade = grade + 1;
                    }
                }
                // 属性
                if (StringUtils.isNotEmpty(line.getProperty())) {
                    if (StringUtils.isNotEmpty(line.getProperty())) {
                        //正确答案
                        String json = "{\"充电线种类\":\"快充\",\"电力\":\"60W\",\"保质期\":\"1个月\",\"保修种类\":\"国际固保\",\"电缆长度\":\"1m\",\"电线特点\":\"防纠缠\",\"Has BSMI No.\":\"Yes\"}";
                        //直接比对json是否与正确答案一致
                        boolean isOk = false;
                        ObjectMapper objectMapper = new ObjectMapper();
                        try {
                            JsonNode jsonNode1 = objectMapper.readTree(line.getProperty());
                            JsonNode jsonNode2 = objectMapper.readTree(json);
                            if (jsonNode1.equals(jsonNode2)) {
                                isOk = true;
                            }
                        } catch (JsonProcessingException e) {
                            e.printStackTrace();
                        }
                        if (isOk) {
                            grade = grade + 5;
                        }
                    }
                }
                //商品规格
                List<ProductDetailDO> lineDetailDOS = productDetailMapper.selectList(new LambdaQueryWrapper<ProductDetailDO>()
                        .eq(ProductDetailDO::getProductId, line.getId()).orderByDesc(ProductDetailDO::getCreateTime).last("limit 5"));
                if (CollectionUtil.isNotEmpty(lineDetailDOS)) {
                    //规格颜色
                    Integer count = 0;
                    Set<String> features = lineDetailDOS.stream().map(productDetailDO -> {
                        //处理json数据
                        ObjectMapper mapper = new ObjectMapper();
                        String f = "";
                        try {
                            JsonNode json = mapper.readTree(productDetailDO.getFeature());
                            if (json.isArray() && json.has(0)) {
                                JsonNode fist = json.get(0);
                                f = fist.asText();
                            }
                        } catch (JsonProcessingException e) {
                            e.printStackTrace();
                        }
                        return f;
                    }).collect(Collectors.toSet());
                    String[] FEATURES = {"Purple", "Pink", "Yellow", "Red", "Fluorescent Green"};
                    List<String> FEATURELIST = Arrays.asList(FEATURES);
                    for (String feature : features) {
                        if (FEATURELIST.contains(feature)) {
                            count++;
                        }
                    }
                    if (count == 5) {
                        grade = grade + 2;
                    }
                    //商品货号
                    if (lineDetailDOS.stream().allMatch(productDetailDO -> productDetailDO.getCode().equals("100012926555"))) {
                        grade = grade + 1;
                    }
                    //价格
                    if (lineDetailDOS.stream().allMatch(productDetailDO -> productDetailDO.getPrice().compareTo(new BigDecimal(260)) == 0)) {
                        grade = grade + 1;
                    }
                    if (lineDetailDOS.stream().allMatch(productDetailDO -> productDetailDO.getOriginalPrice().compareTo(new BigDecimal(520)) == 0)) {
                        grade = grade + 1;
                    }
                    //尺寸和重量
                    if (ObjectUtils.isNotEmpty(lineDetailDOS.get(0).getVolume()) && ObjectUtils.isNotEmpty(lineDetailDOS.get(0).getWeight())) {
                        String cczl = lineDetailDOS.get(0).getVolume() + "cm/" + lineDetailDOS.get(0).getWeight() + "g";
                        if (cczl.equals("24*16*3cm/210g")) {
                            grade = grade + 1;
                        }
                    }
                    //图片
                    for (ProductDetailDO detailDO : lineDetailDOS) {
                        if (StringUtils.isNotEmpty(detailDO.getImgUrl()) && detailDO.getImgUrl().length() > 10) {
                            grade = grade + 1;
                        }
                        if (StringUtils.isNotEmpty(detailDO.getColorSample())) {
                            grade = grade + 1;
                        }
                    }
                }
            }
        }
        return grade;
    }

    private Integer culOzonWarehouse(Long scheduleId, Long teamId) {
        Integer grade = 0;
        //仓库
        WarehouseDO warehouseDO = ozonWarehouseMapper.selectOne(new LambdaQueryWrapper<WarehouseDO>()
                .eq(WarehouseDO::getStoreId, teamId).eq(WarehouseDO::getMatchId, scheduleId).eq(WarehouseDO::getIsLive, 0).orderByDesc(WarehouseDO::getCreateTime).last("limit 1"));
        if (ObjectUtils.isNotEmpty(warehouseDO)) {
            if (StringUtils.isNotEmpty(warehouseDO.getName()) && warehouseDO.getName().equals("YZ-cube01")) {
                grade = grade + 1;
            }
            if (StringUtils.isNotEmpty(warehouseDO.getPhone()) && warehouseDO.getPhone().equals("13225860120")) {
                grade = grade + 1;
            }
            //地址
            if (StringUtils.isNotEmpty(warehouseDO.getAddress())) {
                //正确答案
                String json = "{\"apartment\":\"\",\"building\":\"\",\"city\":\"厦门\",\"country\":\"中国\",\"floor\":\"\",\"street\":\"湖里区湖里路22号\",\"zipcode\":\"361000\"}";
                boolean isOk = false;
                ObjectMapper objectMapper = new ObjectMapper();
                try {
                    JsonNode jsonNode1 = objectMapper.readTree(warehouseDO.getAddress());
                    JsonNode jsonNode2 = objectMapper.readTree(json);
                    if (jsonNode1.equals(jsonNode2)) {
                        isOk = true;
                    }
                } catch (JsonProcessingException e) {
                    e.printStackTrace();
                }
                if (isOk) {
                    grade = grade + 3;
                }
            }
            if (ObjectUtils.isNotEmpty(warehouseDO.getPreparationTime()) && warehouseDO.getPreparationTime().equals(15)) {
                grade = grade + 1;
            }
            if (StringUtils.isNotEmpty(warehouseDO.getWorkDays())) {
                List<OzonDayVO> days = JSON.parseArray(warehouseDO.getWorkDays(), OzonDayVO.class);
                List<String> dayStrings = new ArrayList<>();
                for (OzonDayVO day : days) {
                    dayStrings.add(day.getDate() + " " + day.getMonth());
                }
                if (dayStrings.contains("2 May") && dayStrings.contains("31 Jan") && dayStrings.contains("4 Oct")) {
                    grade = grade + 3;
                }
            }
            if (StringUtils.isNotEmpty(warehouseDO.getReturnHandling()) && warehouseDO.getReturnHandling().equals("destroy")) {
                grade = grade + 1;
            }
            //确认与买家协议
            if (warehouseDO.getIsSamePhone() && warehouseDO.getIsSameAddress() && warehouseDO.getIsSameCompany()) {
                grade = grade + 3;
            }
            //配送方式
            DeliveryMethodDO deliveryMethodDO = deliveryMethodMapper.selectOne(new LambdaQueryWrapper<DeliveryMethodDO>()
                    .eq(DeliveryMethodDO::getWarehouseId,warehouseDO.getId()).orderByDesc(DeliveryMethodDO::getCreateTime).last("limit 1"));
            if (ObjectUtils.isNotEmpty(deliveryMethodDO)) {
                //承运商
                if (StringUtils.isNotEmpty(deliveryMethodDO.getCategoryName()) && StringUtils.isNotEmpty(deliveryMethodDO.getDeliveryServiceProvider())) {
                    if (deliveryMethodDO.getCategoryName().equals("Premium Small") && deliveryMethodDO.getDeliveryServiceProvider().equals("RETS Standard Premium Small")) {
                        grade = grade + 2;
                    }
                }
                if (StringUtils.isNotEmpty(deliveryMethodDO.getShippingPointAddress()) && deliveryMethodDO.getShippingPointAddress().equals("集美区灌口镇大路乾社41-1")) {
                    grade = grade + 1;
                }
                if (StringUtils.isNotEmpty(deliveryMethodDO.getShippingTime()) && deliveryMethodDO.getShippingTime().equals("01:00")) {
                    grade = grade + 1;
                }
                if (StringUtils.isNotEmpty(deliveryMethodDO.getName()) && deliveryMethodDO.getName().equals("小件标准运输")) {
                    grade = grade + 1;
                }
                // 库存数量
                List<StockDO> stockDOS = stockMapper.selectList(new LambdaQueryWrapper<StockDO>().eq(StockDO::getWarehouseId, warehouseDO.getId()));
                if (CollectionUtil.isNotEmpty(stockDOS)) {
                    List<Integer> stockNums = stockDOS.stream().map(StockDO::getStockQuantity).collect(Collectors.toList());
                    if (CollectionUtil.isNotEmpty(stockNums) && stockNums.stream().allMatch(n -> n.equals(1000))) {
                        grade = grade + 2;
                    }
                }
            }
        }
        return grade;
    }

    private Integer culOzonCertificate(Long scheduleId, Long teamId) {
        Integer grade = 0;
        ProductCertificateDO certificateDO = certificateMapper.selectOne(new LambdaQueryWrapper<ProductCertificateDO>()
                .eq(ProductCertificateDO::getStoreId, teamId).eq(ProductCertificateDO::getMatchId, scheduleId).eq(ProductCertificateDO::getDeleted, 0).orderByDesc(ProductCertificateDO::getCreateTime).last("limit 1"));
        if (ObjectUtils.isNotEmpty(certificateDO)) {
            //1表示合格证书
            if (ObjectUtils.isNotEmpty(certificateDO.getTypeId()) && certificateDO.getTypeId().equals(1L)) {
                grade = grade + 1;
            }
            //8表示合格证书下的国家标准
            if (ObjectUtils.isNotEmpty(certificateDO.getTypeChildrenId()) && certificateDO.getTypeChildrenId().equals(8L)) {
                grade = grade + 1;
            }
            if (StringUtils.isNotEmpty(certificateDO.getName()) && certificateDO.getName().equals("颜值CQC产品认证证书01")) {
                grade = grade + 1;
            }
            if (StringUtils.isNotEmpty(certificateDO.getCode()) && certificateDO.getCode().equals("CQCYZ000000001")) {
                grade = grade + 1;
            }
            if (ObjectUtils.isNotEmpty(certificateDO.getStartTime()) && ObjectUtils.isNotEmpty(certificateDO.getEndTime())) {
                String startDate = DateUtil.formatDate(certificateDO.getStartTime());
                String endDate = DateUtil.formatDate(certificateDO.getEndTime());
                if (startDate.equals("2025-05-01") && endDate.equals("2030-05-02")) {
                    grade = grade + 1;
                }
            }
            if (StringUtils.isNotEmpty(certificateDO.getDocUrl())) {
                grade = grade + 1;
            }
            List<CertificateProductVO> productVOS = ozonProductService.getCertificateList(certificateDO.getId());
            if (CollectionUtil.isNotEmpty(productVOS)) {
                List<String> certificateString = productVOS.stream().map(CertificateProductVO::getName).collect(Collectors.toList());
                if (certificateString.contains("YANZ ROLA Banana MFi Certified Lightning Fast Charger Cable") && certificateString.contains("YANZ ROLA 256g Edge+ (2025)") && certificateString.contains("YANZ ROLA Tab S9 FE 256GB 2023 Model Tablet 10.9-inch")) {
                    grade = grade + 3;
                }
            }
        }
        return grade;
    }

    private Integer culOzonActivity(Long scheduleId, Long teamId) {
        Integer grade = 0;
        List<AdvertDO> advertDOS = advertMapper.selectList(new LambdaQueryWrapper<AdvertDO>().eq(AdvertDO::getStoreId, teamId).eq(AdvertDO::getMatchId, scheduleId).eq(AdvertDO::getDeleted, 0).orderByDesc(AdvertDO::getCreateTime));
        if (CollectionUtil.isNotEmpty(advertDOS)) {
            //匹配名字+去重
            List<String> advertNames = advertDOS.stream().map(AdvertDO::getName).distinct().collect(Collectors.toList());
            if (CollectionUtil.isNotEmpty(advertNames)) {
                if (advertNames.contains("颜值罗拉手机广告")) {
                    grade = grade + 1;
                }
                if (advertNames.contains("颜值蓝音耳机广告")){
                    grade = grade + 1;
                }
            }
            //广告中商品
            List<Long> advertIds = advertDOS.stream().map(AdvertDO::getId).collect(Collectors.toList());
            List<AdvertGoodsDO> goodsDOS = advertGoodsMapper.selectList(new LambdaQueryWrapper<AdvertGoodsDO>().in(AdvertGoodsDO::getAdvertId, advertIds));
            if (CollectionUtil.isNotEmpty(goodsDOS)) {
                List<CertificateProductVO> productVOS = ozonProductService.getAdvertList(goodsDOS.stream().map(AdvertGoodsDO::getProductId).collect(Collectors.toList()));
                //去重
                List<String> productNames = productVOS.stream().map(CertificateProductVO::getName).distinct().collect(Collectors.toList());
                if (CollectionUtil.isNotEmpty(productNames)) {
                    if (productNames.contains("YANZ ROLA 256g Edge+ (2025)")) {
                        grade = grade + 1;
                    }
                    if (productNames.contains("YANZ SHOKZ OpenRun Pro S810 Bone Conduction Open-Ear Bluetooth Headphones")) {
                        grade = grade + 1;
                    }
                }
            }
            //匹配价格
            List<BigDecimal> advertWeeklyBudgets = advertDOS.stream().map(AdvertDO::getWeeklyBudget).collect(Collectors.toList());
            if (CollectionUtil.isNotEmpty(advertWeeklyBudgets)) {
                if (advertWeeklyBudgets.stream().anyMatch(bd -> bd.compareTo(new BigDecimal(8000)) == 0)) {
                    grade = grade + 1;
                }
                if (advertWeeklyBudgets.stream().anyMatch(bd -> bd.compareTo(new BigDecimal(5000)) == 0)) {
                    grade = grade + 1;
                }
            }
            //匹配增长率
            List<BigDecimal> advertGrowthRates = advertDOS.stream().map(AdvertDO::getGrowthRate).collect(Collectors.toList());
            if (CollectionUtil.isNotEmpty(advertGrowthRates)) {
                if (advertGrowthRates.stream().anyMatch(bd -> bd.compareTo(new BigDecimal(15)) == 0)) {
                    grade = grade + 1;
                }
                if (advertGrowthRates.stream().anyMatch(bd -> bd.compareTo(new BigDecimal(10)) == 0)) {
                    grade = grade + 1;
                }
            }
        }
        return grade;
    }

    private Integer culOzonOrder(Long scheduleId, Long teamId) {
        Integer grade = 0;
        List<OrderDO> orderDOS = ozonOrderMapper.selectList(new LambdaQueryWrapper<OrderDO>().eq(OrderDO::getStoreId, teamId).eq(OrderDO::getMatchId, scheduleId).eq(OrderDO::getIsLive, 0).orderByDesc(OrderDO::getCreateTime).last("limit 3"));
        if (CollectionUtil.isNotEmpty(orderDOS)) {
            Map<String, String> orderMap = orderDOS.stream().filter(orderDO -> StringUtils.isNotEmpty(orderDO.getShipmentId())&&StringUtils.isNotEmpty(orderDO.getTraceNumber())).collect(Collectors.toMap(OrderDO::getShipmentId, OrderDO::getTraceNumber));
            for (String key : orderMap.keySet()) {
                if (key.equals("EM2731") && orderMap.get(key).equals("71036WQPDD0E01")) {
                    grade = grade + 2;
                }
                if (key.equals("ZP5318") && orderMap.get(key).equals("71036WQPDD0E02")) {
                    grade = grade + 2;
                }
                if (key.equals("GI0593") && orderMap.get(key).equals("71036WQPDD0E04")) {
                    grade = grade + 2;
                }
            }
        }
        return grade;
    }

    private Integer culOzonPromotion(Long scheduleId, Long teamId) {
        Integer grade = 0;
        List<DiscountDO> discountDOS = discountMapper.selectList(new LambdaQueryWrapper<DiscountDO>().eq(DiscountDO::getStoreId, teamId).eq(DiscountDO::getMatchId, scheduleId).eq(DiscountDO::getDeleted, 0).orderByDesc(DiscountDO::getCreatedAt).last("limit 3"));
        //折扣活动
        DiscountDO discount = discountDOS.stream().filter(discountDO -> discountDO.getType().equals("discount")).max(Comparator.comparing(DiscountDO::getCreatedAt)).orElse(null);
        if (ObjectUtils.isNotEmpty(discount)) {
            if (StringUtils.isNotEmpty(discount.getName()) && discount.getName().equals("圣诞大促YANZ ROLA品牌折扣活动")) {
                grade = grade + 1;
            }
            if (ObjectUtils.isNotEmpty(discount.getStartDate()) && ObjectUtils.isNotEmpty(discount.getEndDate())) { 
                if (DateUtil.formatDateTime(discount.getStartDate()).equals("2025-12-25 00:00:01") && DateUtil.formatDateTime(discount.getEndDate()).equals("2025-12-25 23:59:59")) {
                    grade = grade + 2;
                }
            }
            //促销机制 折扣
            if (StringUtils.isNotEmpty(discount.getType()) && discount.getType().equals("discount")) {
                grade = grade + 1;
            }
            //折扣
            if (ObjectUtils.isNotEmpty(discount.getDiscount()) && discount.getDiscount().compareTo(new BigDecimal(5)) == 0) {
                grade = grade + 1;
            }
            if (StringUtils.isNotEmpty(discount.getAudienceType()) && discount.getAudienceType().equals("all")) {
                grade = grade + 1;
            }
            if (StringUtils.isNotEmpty(discount.getWarehouseType()) && discount.getWarehouseType().equals("all")) {
                grade = grade + 1;
            }
            if (StringUtils.isNotEmpty(discount.getCityType()) && discount.getCityType().equals("all")) {
                grade = grade + 1;
            }
            //查询商品
            if(StringUtils.isNotEmpty(discount.getProductIds())){
                List<String> ids = Arrays.asList(discount.getProductIds().split(","));
                List<ProductDO> productDOS = productMapper.selectBatchIds(ids);
                if (CollectionUtil.isNotEmpty(productDOS)) {
                    List<String> productNames = productDOS.stream().map(ProductDO::getName).distinct().collect(Collectors.toList());
                    if (productNames.contains("YANZ ROLA 256g Edge+ (2025)") && productNames.contains("YANZ ROLA Tab S9 FE 256GB 2023 Model Tablet 10.9-inch") && productNames.contains("YANZ ROLA Banana MFi Certified Lightning Fast Charger Cable")) {
                        grade = grade + 3;
                    }
                }
            }
        }
        //减满活动
        DiscountDO fullReduction = discountDOS.stream().filter(discountDO -> discountDO.getType().equals("full-reduction")).max(Comparator.comparing(DiscountDO::getCreatedAt)).orElse(null);
        if (ObjectUtils.isNotEmpty(fullReduction)) {
            if (StringUtils.isNotEmpty(fullReduction.getName()) && fullReduction.getName().equals("圣诞大促YANZ SHOKZ品牌折扣活动")) {
                grade = grade + 1;
            }
            //2025-10-01 00:00:00至2025-10-07 23:59:59
            if (ObjectUtils.isNotEmpty(fullReduction.getStartDate()) && ObjectUtils.isNotEmpty(fullReduction.getEndDate())) {
                if (DateUtil.formatDateTime(fullReduction.getStartDate()).equals("2025-12-25 00:00:01") && DateUtil.formatDateTime(fullReduction.getEndDate()).equals("2025-12-25 23:59:59")) {
                    grade = grade + 2;
                }
            }
            //促销机制 减满
            if (StringUtils.isNotEmpty(fullReduction.getType()) && fullReduction.getType().equals("full-reduction")) {
                grade = grade + 1;
            }
            //减满机制
            if (ObjectUtils.isNotEmpty(fullReduction.getDiscountAmount()) && ObjectUtils.isNotEmpty(fullReduction.getStartAmount())) {
                if (fullReduction.getDiscountAmount().compareTo(new BigDecimal(10)) == 0 && fullReduction.getStartAmount().compareTo(new BigDecimal(5000)) == 0) {
                    grade = grade + 3;
                }
            }
            if (StringUtils.isNotEmpty(fullReduction.getAudienceType()) && fullReduction.getAudienceType().equals("all")) {
                grade = grade + 1;
            }
            if (StringUtils.isNotEmpty(fullReduction.getWarehouseType()) && fullReduction.getWarehouseType().equals("all")) {
                grade = grade + 1;
            }
            if (StringUtils.isNotEmpty(fullReduction.getCityType()) && fullReduction.getCityType().equals("all")) {
                grade = grade + 1;
            }
            //查询商品
            if(StringUtils.isNotEmpty(fullReduction.getProductIds())){
                List<String> ids = Arrays.asList(fullReduction.getProductIds().split(","));
                List<ProductDO> productDOS = productMapper.selectBatchIds(ids);
                if (CollectionUtil.isNotEmpty(productDOS)) {
                    List<String> productNames = productDOS.stream().map(ProductDO::getName).distinct().collect(Collectors.toList());
                    if (productNames.size()==1&&productNames.contains("YANZ SHOKZ OpenRun Pro S810 Bone Conduction Open-Ear Bluetooth Headphones")) {
                        grade = grade + 2;
                    }
                }
            }
        }
        //优惠券活动
        DiscountDO gift = discountDOS.stream().filter(discountDO -> discountDO.getType().equals("gift")).max(Comparator.comparing(DiscountDO::getCreatedAt)).orElse(null);
        if (ObjectUtils.isNotEmpty(gift)) {
            if (StringUtils.isNotEmpty(gift.getName()) && gift.getName().equals("圣诞大促YANZ Vipcase品牌折扣活动")) {
                grade = grade + 1;
            }
            //2025-12-25 00:00:00至2025-12-25 23:59:59
            if (ObjectUtils.isNotEmpty(gift.getStartDate()) && ObjectUtils.isNotEmpty(gift.getEndDate())) {
                if (DateUtil.formatDateTime(gift.getStartDate()).equals("2025-12-25 00:00:01") && DateUtil.formatDateTime(gift.getEndDate()).equals("2025-12-25 23:59:59")) {
                    grade = grade + 2;
                }
            }
            //促销机制 优惠劵
            if (StringUtils.isNotEmpty(gift.getType()) && gift.getType().equals("gift")) {
                grade = grade + 1;
            }
            //促销
            if (ObjectUtils.isNotEmpty(gift.getCurrency()) && ObjectUtils.isNotEmpty(gift.getDiscountAmount()) && ObjectUtils.isNotEmpty(gift.getPromotionCode())&& ObjectUtils.isNotEmpty(gift.getCount())) {
                if (gift.getCurrency().equals("rub") && gift.getPromotionCode().equals("CUBER500") && gift.getDiscountAmount().compareTo(new BigDecimal(500)) == 0 && gift.getCount()==1000) {
                    grade = grade + 4;
                }
            }
            if (StringUtils.isNotEmpty(gift.getUsageCount()) && gift.getUsageCount().equals("unlimited")) {
                grade = grade + 1;
            }
            if (StringUtils.isNotEmpty(gift.getAudienceType()) && gift.getAudienceType().equals("all")) {
                grade = grade + 1;
            }
            if (StringUtils.isNotEmpty(gift.getWarehouseType()) && gift.getWarehouseType().equals("all")) {
                grade = grade + 1;
            }
            if (StringUtils.isNotEmpty(gift.getCityType()) && gift.getCityType().equals("all")) {
                grade = grade + 1;
            }
            //查询商品
            if(StringUtils.isNotEmpty(gift.getProductIds())){
                List<String> ids = Arrays.asList(gift.getProductIds().split(","));
                List<ProductDO> productDOS = productMapper.selectBatchIds(ids);
                if (CollectionUtil.isNotEmpty(productDOS)) {
                    List<String> productNames = productDOS.stream().map(ProductDO::getName).distinct().collect(Collectors.toList());
                    if (productNames.size()==1&&productNames.contains("YANZ Vipcase C200 Magnetic Wireless Portable Power Bank")) {
                        grade = grade + 2;
                    }
                }
            }
        }
        return grade;
    }

    private void culShopeeGrade(PlatformScoreDO s) {
        String uid = s.getCreator();

        // 转换为sid
        double grade = 0;
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        Integer scheduleId = loginMapper.selectSellInfo(loginUser.getId());
        Long teamId = loginMapper.selectTeamId(loginUser.getId());
        // Integer scheduleId=408;
        LoginDO loginDO = null;
        if (!ObjectUtils.isEmpty(scheduleId)) {
            loginDO = loginMapper.selectOne(
                    Wrappers.<LoginDO>lambdaQuery()
                            .eq(LoginDO::getTeamId, teamId)
                            .eq(LoginDO::getDeleted, false)
                            .eq(LoginDO::getScheduleId, scheduleId)
                            .last("LIMIT 1"));
        } else {
            loginDO = loginMapper.selectOne("uid", uid, "deleted", 0);
        }
        if (!ObjectUtils.isEmpty(loginDO)) {
            Long sid = loginDO.getId();
            // 店铺入驻流程
            grade = grade + this.culShopeeSellInfo(loginDO, sid,s);
            BigDecimal num1 = new BigDecimal("100");
            BigDecimal num2 = new BigDecimal("269");
            BigDecimal divide = num1.divide(num2, 10, RoundingMode.HALF_UP).multiply(BigDecimal.valueOf(grade))
                    .setScale(2, RoundingMode.HALF_UP);
            // BigDecimal divide = new BigDecimal(grade).multiply(new
            // BigDecimal(42).divide(new
            // BigDecimal(269),5,BigDecimal.ROUND_UP)).setScale(2,BigDecimal.ROUND_UP);
            if (divide.compareTo(new BigDecimal(100)) > 0) {
                s.setGrade(new BigDecimal("100.00"));
            } else {
                s.setGrade(divide);
            }

        } else {
            s.setGradeDetail("0,0,0,0,0,0");
            s.setGrade(BigDecimal.ZERO);
        }

    }

    private double culShopeeSellInfo(LoginDO loginDO, Long sid,PlatformScoreDO s) {
        // 店铺入驻流程 15
        Integer shopGrade=this.culShopeeGrade(loginDO) + + this.culShopeeStore();
        log.info("Shopee店铺入驻得分：{}",shopGrade);
        //商品 155
        Integer productGrade= this.culShopeeProduct(sid);
        log.info("Shopee商品得分：{}",productGrade);
        // 计算订单 13
        Integer orderGrade=this.culShopeeOrder(sid);
        log.info("Shopee订单得分：{}",orderGrade);
        // 计算优惠券 41
        Integer couponGrade=this.culShopeeCoupon(sid);
        log.info("Shopee优惠券得分：{}",couponGrade);
        // 计算营销活动 32
        Integer activityGrade=this.culShopeeActivity(sid);
        log.info("Shopee营销活动得分：{}",activityGrade);
        // 计算运费促销 7
        Integer freightGrade= this.culShopeeFreight(sid);
        log.info("Shopee运费得分：{}",freightGrade);
        // 计算银行账户 4
        Integer bankGrade = this.culShopeeBank(sid);
        log.info("Shopee银行账户得分：{}",bankGrade);
        // 计算自动回复 2
        Integer autoMessageGrade =this.culShopeeAutoMessage(sid);
        log.info("Shopee自动回复得分：{}",autoMessageGrade);
        s.setGradeDetail(shopGrade+"," + productGrade+"," + orderGrade+"," + couponGrade+activityGrade+"," + freightGrade+"," + bankGrade+autoMessageGrade);
        double grade=shopGrade+productGrade+orderGrade+couponGrade+activityGrade+freightGrade+bankGrade+autoMessageGrade;
        return grade;
    }
    private Integer culShopeeGrade(LoginDO loginDO) {
        Integer grade = 0;
        ShopeeSellerInfoDO seller = shopeeSellerInfo.getSellerData();
        if (!ObjectUtils.isEmpty(seller)) {
            // 填写手机号 填写/判定 填写“13225860120”得1分
            if (13225860120L == loginDO.getPhone()) {
                grade = grade + 1;
            }
            // 设置密码 填写/判定 填写“123456”得1分
            if (!ObjectUtils.isEmpty(loginDO.getPassword()) && "123456".equals(loginDO.getPassword())) {
                grade = grade + 1;
            }
            // 选择卖家类型 选择/判定 选择“注册企业”得1分，错误不得分
            if (!ObjectUtils.isEmpty(seller.getSellerType()) && seller.getSellerType() == 1) {
                grade = grade + 1;
            }
            // 填写公司名称 填写/判定 填写“颜值电子数码科技股份有限公司”得1分，错误不得分
            if (!ObjectUtils.isEmpty(seller.getCompanyName()) && COMPANYNAME.equals(seller.getCompanyName())) {
                grade = grade + 1;
            }
            // 填写商业登记号码 填写/判定 填写“81441300MJ5F9GPQ48”得1分，错误不得分
            if (!ObjectUtils.isEmpty(seller.getRegistration())
                    && "81441300MJ5F9GPQ48".equals(seller.getRegistration())) {
                grade = grade + 1;
            }
            // 填写店铺名称 填写/判定 填写“颜值电子数码科技”得1分，错误不得分
            if (!ObjectUtils.isEmpty(seller.getShopName())
                    && "YanZhi electronic digital technology".equals(seller.getShopName())) {
                grade = grade + 1;
            }
            // 添加取件地址 填写/判定 "填写全名“王小明”得1分，错误不得分
            // 填写手机号“13225860120”得1分，错误不得分
            // 填写发货地址“省：福建省；市：厦门市，街道地址：湖里区湖里路22号”得1分，未填/错误不得分
            // 填写邮编“361000”得1分"
            // [name,phone,address]
            if (!ObjectUtils.isEmpty(seller.getPickupAddress())) {
                if (seller.getPickupAddress().contains("WangXiaoMing")) {
                    grade = grade + 1;
                }
                if (seller.getPickupAddress().contains("福建省厦门市湖里区湖里路22号")) {
                    grade = grade + 1;
                }

                if (seller.getPickupAddress().contains("361000")) {
                    grade = grade + 1;
                }
                if (seller.getPickupAddress().contains("13225860120")) {
                    grade = grade + 1;
                }

            }

            // 选择物流渠道 选择/判定 "打开“Self Collection Point (SPX Express)”物流渠道得1分
            // 打开“Doorstep Delivery”物流渠道得1分
            // 打开其他物流渠道不得分，最高可得2分"
            if (!ObjectUtils.isEmpty(seller.getShippingChannel())) {
                JSONArray chanelFlag = JSONArray.parseArray(seller.getShippingChannel());
                if ((Boolean) chanelFlag.get(3)) {
                    grade = grade + 1;
                }
                if ((Boolean) chanelFlag.get(2)) {
                    grade = grade + 1;
                }

            }
        }
        return grade;
    }

    private Integer culShopeeAutoMessage(long sid) {
        Integer grade = 0;
        MessageDO messageData = shopeeMessageService.getMessageData(sid);
        if (!ObjectUtils.isEmpty(messageData)) {

            if (!ObjectUtils.isEmpty(messageData.getOfflineMessage())) {
                grade = grade + 1;
            }
            if (!ObjectUtils.isEmpty(messageData.getPreperyMessage())) {
                grade = grade + 1;
            }
        }
        return grade;
    }

    private Integer culShopeeBank(long sid) {
        final Integer[] grade = {0};
        List<BankDO> bankData = shopeeBank.getBankData(sid);
        if (!ObjectUtils.isEmpty(bankData)) {
            bankData.forEach(f -> {
                if ("YanZhi Electronic Digital Technology Co., Ltd".equals(f.getBankCount())) {
                    grade[0] = grade[0] + 1;
                }
                if (!ObjectUtils.isEmpty(f.getMoney())) {
                    if (Integer.parseInt(f.getMoney()) >= 1000) {
                        grade[0] = grade[0] + 1;
                    }
                }
                if ("6212261904123501241".equals(f.getBankNum())) {
                    grade[0] = grade[0] + 1;
                }
                if (f.getBankName().contains("STANDARD CHARTERED BANK BHD")) {
                    grade[0] = grade[0] + 1;
                }
            });
        }
        return grade[0];
    }

    private Integer culShopeeFreight(long sid) {
        Integer grade = 0;
        FreightDO freightData = shopeeFreight.getFreightData(sid);
        // 填写“51满百包邮促销活动”得1分，填错不得份
        if (!ObjectUtils.isEmpty(freightData)) {
            if (!ObjectUtils.isEmpty(freightData.getName()) && "圣诞满百包邮促销活动".equals(freightData.getName())) {
                grade = grade + 1;
            }
            // 选择“2024-05-01至2024-06-01”得1分，错误不得分
            if (!ObjectUtils.isEmpty(freightData.getBeginTime())
                    && (freightData.getBeginTime().contains("2024-12-25 00:00:00"))
                    && !ObjectUtils.isEmpty(freightData.getEndTime())
                    && freightData.getEndTime().contains("2024-12-25 23:59:59")) {
                grade = grade + 1;
            }
            // 选择”已选的预算限制“
            // 填写“50000”得1分，选错不得分
            if (!ObjectUtils.isEmpty(freightData.getDiscountValue()) && "5000".equals(freightData.getDiscountValue())) {
                grade = grade + 1;
            }
            // 选择“Self Collection Point (SPX Express)”和“Doorstep Delivery”两种物流渠道各得1分，选错不得分
            if (!ObjectUtils.isEmpty(freightData.getChanel())) {
                List<String> stringList = Arrays.asList(freightData.getChanel().split(","));
                if (stringList.contains(" Self Collection Point (SPX Express) ")) {
                    grade = grade + 1;
                }
                if (stringList.contains(" Doorstep Delivery ")) {
                    grade = grade + 1;
                }
            }
            // 填写“1000”得1分，填错不得分
            // [{"id":1,"minMoney":"1.00","discountBudget":"0","subsidy":"0.00"}]
            if (!ObjectUtils.isEmpty(freightData.getValue())) {
                List<ShopeeFreightMoney> result = JSONArray.parseArray(freightData.getValue(),
                        ShopeeFreightMoney.class);
                if (!ObjectUtils.isEmpty(result)) {
                    ShopeeFreightMoney freightMoney = result.get(0);
                    if (freightMoney.getMinMoney().equals("100")) {
                        grade = grade + 1;
                    }
                    if ("1".equals(freightMoney.getDiscountBudget())) {
                        grade = grade + 1;
                    }
                }
            }
        }
        return grade;
    }

    private Integer culShopeeActivity(long sid) {
        final Integer[] grade = {0};
        List<ShopeeActivityDO> shopeeActivity = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            if (!ObjectUtils.isEmpty(shopeeActivityService.getShopeeActivity(i, sid))) {
                shopeeActivity.add(shopeeActivityService.getShopeeActivity(i, sid));
            }
        }
        shopeeActivity.forEach(f -> {
            List<ActivityGoodsDO> goods = null;
            if (!ObjectUtils.isEmpty(f.getGoods())) {
                goods = f.getGoods();
            }
            if (f.getType() != 3) {
                if (!ObjectUtils.isEmpty(f.getBeginTime()) && !ObjectUtils.isEmpty(f.getEndTime())) {
                    if (f.getBeginTime().contains("2024-12-25 00:00:00")
                            && f.getEndTime().contains("2024-12-25 23:59:59")) {
                        grade[0] = grade[0] + 1;
                    }
                }
            }

            if (f.getType() == 0) {
                // 我的折扣活动
                if (!ObjectUtils.isEmpty(f.getName()) && "圣诞颜值蓝音耳机折扣活动".equals(f.getName())) {
                    grade[0] = grade[0] + 1;
                }
                // 选“颜值蓝音耳机”各得1分，选错不得分
                if (!ObjectUtils.isEmpty(goods)) {
                    List<String> goodsName = goods.stream().filter(g -> !ObjectUtils.isEmpty(g.getGoodName()))
                            .map(ActivityGoodsDO::getGoodName).collect(Collectors.toList());
                    long count = goodsName.stream().filter(
                                    y -> y.equals("YANZ SHOKZ OpenRun Pro S810 Bone Conduction Open-Ear Bluetooth Headphones"))
                            .count();
                    if (count >= 1) {
                        grade[0] = grade[0] + 1;
                    }
                    // 购买限制在外面
                    AtomicBoolean flag1 = new AtomicBoolean(false);
                    AtomicBoolean flag2 = new AtomicBoolean(false);
                    AtomicBoolean flag3 = new AtomicBoolean(false);
                    AtomicBoolean flag4 = new AtomicBoolean(false);
                    AtomicBoolean flag5 = new AtomicBoolean(false);
                    goods.stream().forEach(h -> {
                        if (h.getBuyFlag() != null) {
                            if (h.getBuyFlag() == 1) {
                                flag1.set(true);
                            }
                            if (h.getBuyLimit() != null) {
                                if (h.getBuyLimit() == 2) {
                                    flag4.set(true);
                                }
                            }
                        }
                        if (!ObjectUtils.isEmpty(h.getSpecifications())) {
                            JSONArray parse = (JSONArray) JSONArray.parse(h.getSpecifications());
                            if (!ObjectUtils.isEmpty(parse)) {
                                parse.forEach(p -> {
                                    Map<String, Object> tempMap = (Map<String, Object>) p;
                                    if (Integer.parseInt(tempMap.get("flag").toString()) == 0) {
                                        if (!ObjectUtils.isEmpty(tempMap.get("promotionAmount"))) {
                                            if (Integer.parseInt(tempMap.get("promotionAmount").toString()) == 1) {
                                                // 加购商品促销限制
                                                flag2.set(true);
                                            }
                                        }
                                        if (!ObjectUtils.isEmpty(tempMap.get("promotionAmountLimit"))) {
                                            if ("200".equals(tempMap.get("promotionAmountLimit"))) {
                                                flag3.set(true);
                                            }
                                        }
                                        if (!ObjectUtils.isEmpty(tempMap.get("rate"))) {
                                            if ("5".equals(tempMap.get("rate"))) {
                                                flag5.set(true);
                                            }
                                        }

                                    }
                                });

                            }
                        }

                    });
                    if (flag1.get()) {
                        grade[0] = grade[0] + 1;
                    }
                    if (flag2.get()) {
                        grade[0] = grade[0] + 1;
                    }
                    if (flag3.get()) {
                        grade[0] = grade[0] + 1;
                    }
                    if (flag4.get()) {
                        grade[0] = grade[0] + 1;
                    }
                    if (flag5.get()) {
                        grade[0] = grade[0] + 1;
                    }
                }
                // if (!ObjectUtils.isEmpty(f.getBatchDiscount()) &&
                // "5".equals(f.getBatchDiscount())) {
                // grade[0] = grade[0] + 1;
                // }

            } else if (f.getType() == 1) {
                // 套装优惠
                if (!ObjectUtils.isEmpty(f.getName()) && "圣诞颜值数码套装优惠活动".equals(f.getName())) {
                    grade[0] = grade[0] + 1;
                }
                // 选“颜值蓝音耳机”各得1分，选错不得分
                if (!ObjectUtils.isEmpty(goods)) {
                    List<String> goodsName = goods.stream().filter(g -> !ObjectUtils.isEmpty(g.getGoodName()))
                            .map(ActivityGoodsDO::getGoodName).collect(Collectors.toList());
                    long count1 = goodsName.stream().filter(y -> y.equals("YANZ ROLA 256g (YANZ ROLA) Edge+ (2024)"))
                            .count();
                    if (count1 >= 1) {
                        grade[0] = grade[0] + 1;
                    }
                    long count2 = goodsName.stream()
                            .filter(y -> y.equals("YANZ ROLA Tab S9 FE 256GB 2023 Model Tablet 10.9-inch")).count();
                    if (count2 >= 1) {
                        grade[0] = grade[0] + 1;
                    }
                    long count3 = goodsName.stream().filter(
                                    y -> y.contains("YANZ ROLA (YANZ ROLA) Banana MFi Certified Lightning Fast Charger Cable"))
                            .count();
                    if (count3 >= 1) {
                        grade[0] = grade[0] + 1;
                    }
                    long count4 = goodsName.stream()
                            .filter(y -> y.contains("YANZ Vipcase C200 Magnetic Wireless Portable Power Bank")).count();
                    if (count4 >= 1) {
                        grade[0] = grade[0] + 1;
                    }

                }
                if (!ObjectUtils.isEmpty(f.getLimited()) && 10 == f.getLimited()) {
                    grade[0] = grade[0] + 1;
                }

                if (!ObjectUtils.isEmpty(f.getDiscountValue())) {
                    // 2-10,3-20,8-30
                    List<Attribute> list = JSONArray.parseArray(f.getDiscountValue(), Attribute.class);
                    AtomicInteger tempGrade = new AtomicInteger();
                    list.forEach(l -> {
                        if (!ObjectUtils.isEmpty(l.getNum()) && !ObjectUtils.isEmpty(l.getPrice())
                                && "2".equals(l.getNum()) && "10".equals(l.getPrice())) {
                            tempGrade.set(tempGrade.get() + 1);
                        }
                        if (!ObjectUtils.isEmpty(l.getNum()) && !ObjectUtils.isEmpty(l.getPrice())
                                && "3".equals(l.getNum()) && "20".equals(l.getPrice())) {
                            tempGrade.set(tempGrade.get() + 1);
                        }
                        if (!ObjectUtils.isEmpty(l.getNum()) && !ObjectUtils.isEmpty(l.getPrice())
                                && "5".equals(l.getNum()) && "30".equals(l.getPrice())) {
                            tempGrade.set(tempGrade.get() + 1);
                        }
                    });
                    if (tempGrade.get() >= 3) {
                        grade[0] = grade[0] + 3;
                    } else {
                        grade[0] = grade[0] + tempGrade.get();
                    }
                }
            } else if (f.getType() == 2) {
                // 加购优惠
                if (!ObjectUtils.isEmpty(f.getName()) && "圣诞颜值罗拉平板电脑加购优惠活动".equals(f.getName())) {
                    grade[0] = grade[0] + 1;
                }
                // 折扣活动
                if (!ObjectUtils.isEmpty(f.getPromotion()) && f.getPromotion() == 0) {
                    grade[0] = grade[0] + 1;
                }
                // 选“颜值蓝音耳机”各得1分，选错不得分
                if (!ObjectUtils.isEmpty(goods)) {
                    // 先过滤主要商品
                    long mainGoodCount = goods.stream()
                            .filter(g -> !ObjectUtils.isEmpty(g.getGoodName())
                                    && "YANZ ROLA Tab S9 FE 256GB 2023 Model Tablet 10.9-inch".equals(g.getGoodName()))
                            .count();
                    if (mainGoodCount >= 1) {
                        grade[0] = grade[0] + 1;
                    }
                    List<ActivityGoodsDO> goodsDOS = goods.stream()
                            .filter(g -> !ObjectUtils.isEmpty(g.getGoodName()) && ObjectUtils.isEmpty(g.getProductId()))
                            .collect(Collectors.toList());
                    long count = goodsDOS.stream()
                            .filter(y -> y.getGoodName()
                                    .equals("YANZ ROLA (YANZ ROLA) Banana MFi Certified Lightning Fast Charger Cable"))
                            .count();
                    long count1 = goodsDOS.stream().filter(
                                    y -> y.getGoodName().equals("YANZ Vipcase C200 Magnetic Wireless Portable Power Bank"))
                            .count();
                    if (count >= 1 && count1 >= 1) {
                        grade[0] = grade[0] + 1;
                    }
                    List<String> parseData = goodsDOS.stream().filter(i -> !ObjectUtils.isEmpty(i.getSpecifications()))
                            .map(ActivityGoodsDO::getSpecifications).collect(Collectors.toList());
                    if (!ObjectUtils.isEmpty(parseData)) {
                        JSONArray parse = new JSONArray();
                        parseData.stream().forEach(h -> {
                            parse.add((JSONArray) JSONArray.parse(h));
                        });
                        if (!ObjectUtils.isEmpty(parse)) {
                            AtomicBoolean flag = new AtomicBoolean(false);
                            AtomicBoolean flag1 = new AtomicBoolean(false);
                            parse.forEach(p -> {
                                ((JSONArray) p).forEach(h -> {
                                    Map<String, Object> tempMap = (Map<String, Object>) h;
                                    if (Integer.parseInt(tempMap.get("flag").toString()) == 0) {
                                        if (!ObjectUtils.isEmpty(tempMap.get("buyFlag"))) {
                                            if (Integer.parseInt(tempMap.get("buyFlag").toString()) == 0) {
                                                // 加购商品购买限制
                                                if (!ObjectUtils.isEmpty(tempMap.get("buyLimit"))) {
                                                    if ("10".equals(tempMap.get("buyLimit"))) {
                                                        flag.set(true);
                                                    }
                                                }
                                                if (!ObjectUtils.isEmpty(tempMap.get("rate"))) {
                                                    if ("5".equals(tempMap.get("rate"))) {
                                                        flag1.set(true);
                                                    }
                                                }

                                            }
                                        }

                                    }
                                });

                            });
                            if (flag.get()) {
                                grade[0] = grade[0] + 1;
                            }
                            if (flag1.get()) {
                                grade[0] = grade[0] + 1;
                            }
                        }
                    }
                }
                // 加购商品购买限制
                if (!ObjectUtils.isEmpty(f.getLimited()) && 10 == f.getLimited()) {
                    grade[0] = grade[0] + 1;
                }

            } else if (f.getType() == 3) {
                // 商店的限时选购
                if (!ObjectUtils.isEmpty(f.getBeginTime()) && !ObjectUtils.isEmpty(f.getEndTime())) {

                    grade[0] = grade[0] + 1;
                }
                // 选“颜值蓝音耳机”各得1分，选错不得分
                if (!ObjectUtils.isEmpty(goods)) {
                    List<String> goodsName = goods.stream().filter(g -> !ObjectUtils.isEmpty(g.getGoodName()))
                            .map(ActivityGoodsDO::getGoodName).collect(Collectors.toList());
                    long count = goodsName.stream().filter(y -> y.equals("YANZ ROLA 256g (YANZ ROLA) Edge+ (2024)"))
                            .count();
                    long count1 = goodsName.stream().filter(
                                    y -> y.equals("YANZ SHOKZ OpenRun Pro S810 Bone Conduction Open-Ear Bluetooth Headphones"))
                            .count();
                    if (count >= 1) {
                        grade[0] = grade[0] + 1;
                    }
                    if (count1 >= 1) {
                        grade[0] = grade[0] + 1;
                    }
                    AtomicBoolean flag1 = new AtomicBoolean(false);
                    AtomicBoolean flag2 = new AtomicBoolean(false);

                    long limitCount = goods.stream().filter(y -> y.getBuyLimit() == 5).count();
                    if (limitCount >= 1) {
                        grade[0] = grade[0] + 1;
                    }
                    goods.stream().forEach(g -> {
                        if (!ObjectUtils.isEmpty(g.getSpecifications())) {
                            JSONArray parse = (JSONArray) JSONArray.parse(g.getSpecifications());
                            if (!ObjectUtils.isEmpty(parse)) {
                                parse.forEach(p -> {
                                    Map<String, Object> tempMap = (Map<String, Object>) p;
                                    if (Integer.parseInt(tempMap.get("flag").toString()) == 0) {
                                        if (!ObjectUtils.isEmpty(tempMap.get("buyFlag"))) {
                                            if (Integer.parseInt(tempMap.get("buyFlag").toString()) == 0) {
                                                if (!ObjectUtils.isEmpty(tempMap.get("buyFlag"))) {
                                                    if ("40".equals(tempMap.get("rate"))) {
                                                        flag1.set(true);
                                                    }
                                                }
                                                if (!ObjectUtils.isEmpty(tempMap.get("promotionAmount"))) {
                                                    if ("100".equals(tempMap.get("promotionAmount"))) {
                                                        flag2.set(true);
                                                    }
                                                }

                                            }
                                        }

                                    }
                                });
                            }
                        }
                    });
                    if (flag1.get()) {
                        grade[0] = grade[0] + 1;
                    }
                    if (flag2.get()) {
                        grade[0] = grade[0] + 1;
                    }

                }
            }

        });

        return grade[0];
    }

    private Integer culShopeeCoupon(long sid) {
        final Integer[] grade = {0};
        List<ShopeeCouponDO> shopeeCoupon = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            ShopeeCouponDO tempData = couponService.getShopeeCouponByType(i, sid);
            if (!ObjectUtils.isEmpty(tempData)) {
                shopeeCoupon.add(tempData);
            }
        }
        if (!ObjectUtils.isEmpty(shopeeCoupon)) {
            shopeeCoupon.forEach(f -> {
                List<ActivityGoodsDO> goods = null;
                if (!ObjectUtils.isEmpty(f.getGoods())) {
                    goods = f.getGoods();
                }
                if (!ObjectUtils.isEmpty(f.getUseBeginTime()) && !ObjectUtils.isEmpty(f.getUseEndTime())) {
                    if (f.getUseBeginTime().contains("2024-12-25 00:00:00")
                            && f.getUseEndTime().contains("2024-12-25 23:59:59")) {
                        grade[0] = grade[0] + 1;
                    }
                }
                if (f.getType() == 3) {
                    // 商店优惠券
                    if (!ObjectUtils.isEmpty(f.getName()) && "圣诞商店优惠券".equals(f.getName())) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getCode()) && "12345".equals(f.getCode())) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getRewardType()) && f.getRewardType() == 0) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getReward()) && f.getReward() == 0) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getRewardMoney()) && "10".equals(f.getRewardMoney())) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getLimitMax()) && "50".equals(f.getLimitMax())) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getLimitMin()) && "200".equals(f.getLimitMin())) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getCount()) && "999".equals(f.getCount())) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getQuota()) && "1".equals(f.getQuota())) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getShowType()) && f.getShowType() == 0) {
                        grade[0] = grade[0] + 1;
                    }
                } else if (f.getType() == 0) {
                    // 商品优惠券
                    if (!ObjectUtils.isEmpty(f.getName()) && "圣诞商品优惠券".equals(f.getName())) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getCode()) && "25252".equals(f.getCode())) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getRewardType()) && f.getRewardType() == 0) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getReward()) && f.getReward() == 1) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getRewardMoney()) && "50".equals(f.getRewardMoney())) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getLimitMin()) && "200".equals(f.getLimitMin())) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getCount()) && "999".equals(f.getCount())) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getQuota()) && "1".equals(f.getQuota())) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getShowType()) && f.getShowType() == 0) {
                        grade[0] = grade[0] + 1;
                    }
                    // 选择“颜值罗拉手机”和“颜值蓝音耳机”各得1分，选错不得分
                    if (!ObjectUtils.isEmpty(goods)) {
                        List<String> goodsName = goods.stream().filter(g -> !ObjectUtils.isEmpty(g.getGoodName()))
                                .map(ActivityGoodsDO::getGoodName).collect(Collectors.toList());
                        long count1 = goodsName.stream()
                                .filter(y -> y.contains("YANZ ROLA 256g (YANZ ROLA) Edge+ (2024)")).count();
                        long count2 = goodsName.stream()
                                .filter(y -> y.contains(
                                        "YANZ SHOKZ OpenRun Pro S810 Bone Conduction Open-Ear Bluetooth Headphones"))
                                .count();
                        if (count1 >= 1) {
                            grade[0] = grade[0] + 1;
                        }
                        if (count2 >= 1) {
                            grade[0] = grade[0] + 1;
                        }
                    }
                } else if (f.getType() == 1) {
                    // 新买家优惠券
                    if (!ObjectUtils.isEmpty(f.getName()) && "店铺新人优惠券".equals(f.getName())) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getCode()) && "XMJYH".equals(f.getCode())) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getRewardType()) && f.getRewardType() == 0) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getReward()) && f.getReward() == 1) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getRewardMoney()) && "20".equals(f.getRewardMoney())) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getLimitMin()) && "100".equals(f.getLimitMin())) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getCount()) && "88".equals(f.getCount())) {
                        grade[0] = grade[0] + 1;
                    }
                } else if (f.getType() == 2) {
                    // 回购买家优惠券
                    if (!ObjectUtils.isEmpty(f.getName()) && "店铺老客优惠券".equals(f.getName())) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getCode()) && "LKYHQ".equals(f.getCode())) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getShopParam()) && "30,2".equals(f.getShopParam())) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getRewardType()) && f.getRewardType() == 1) {
                        grade[0] = grade[0] + 1;
                    }

                    if (!ObjectUtils.isEmpty(f.getReward()) && f.getReward() == 0) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getRewardMoney()) && "10".equals(f.getRewardMoney())) {
                        grade[0] = grade[0] + 1;
                    }

                    if (!ObjectUtils.isEmpty(f.getLimitMax()) && "50".equals(f.getLimitMax())) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getLimitMin()) && "200".equals(f.getLimitMin())) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getCount()) && "99".equals(f.getCount())) {
                        grade[0] = grade[0] + 1;
                    }
                }
            });
        }
        return  grade[0];
    }

    private Integer culShopeeOrder(Long sid) {
        final Integer[] grade = {0};
        OrderPageReqVO pageReqVO = new OrderPageReqVO();
        pageReqVO.setSId(sid);
        PageResult<ShopeeOrderDO> orderPage = shopeeOrderService.getOrderAllPage(pageReqVO);
        if (!ObjectUtils.isEmpty(orderPage.getList())) {
            List<ShopeeOrderDO> list = orderPage.getList();
            // 判断发货
            // 发货方式 选择发货方式 选择/判定 选择“我将安排发货”得1分，选错不得分
            // 出货单 打印出货单 点击 点击得1分，无操作不得分
            List<ShopeeOrderDO> first = list.stream().filter(f -> !ObjectUtils.isEmpty(f.getStatus()))
                    .filter(f -> "1".equals(f.getStatus())).collect(Collectors.toList());
            if (!ObjectUtils.isEmpty(first)) {
                grade[0] = grade[0] + 1;
                List<ShopeeOrderDO> collect = first.stream()
                        .filter(i -> !ObjectUtils.isEmpty(i.getPrintFlag()) && "1".equals(i.getPrintFlag()))
                        .collect(Collectors.toList());
                if (!ObjectUtils.isEmpty(collect)) {
                    grade[0] = grade[0] + 1;
                }
            }
            // 姓名 填写退货负责人姓名 填写 填写“王小明”得1分，未填不得分
            // 电话号码 填写卖家退货负责人电话 填写/判定 填写“13225860120”得1分，错误不得分
            // 城市/地区 填写退货地址所在城市 填写/判定 选择“福建省”“厦门市”得1分，选错不得分
            // 详细地址 填写退货详细地址 填写/判定 填写“福建省厦门市湖里区湖里路22号”得1分，填错不得分
            // 邮政编码 填写邮政编码 填写/判定 填写“361000”得1分，填错不得分
            // 设为退货地址 将地址设置为退货地址 选择/判定 选择“设为退货地址”得1分，选错不得分
            // grade = grade+
            AddressDO returnAddress = addressService.getReturnAddress();
            if (!ObjectUtils.isEmpty(returnAddress)) {
                if (!ObjectUtils.isEmpty(returnAddress.getName()) && "WangXiaoMing".equals(returnAddress.getName())) {
                    grade[0] = grade[0] + 1;
                }
                if (!ObjectUtils.isEmpty(returnAddress.getPhone()) && "13225860120".equals(returnAddress.getPhone())) {
                    grade[0] = grade[0] + 1;
                }
                if (!ObjectUtils.isEmpty(returnAddress.getArea()) && returnAddress.getArea().contains("福建省")
                        && returnAddress.getArea().contains("厦门市")) {
                    grade[0] = grade[0] + 1;
                }
                if (!ObjectUtils.isEmpty(returnAddress.getAddress())
                        && returnAddress.getAddress().contains("福建省厦门市湖里区湖里路22号")) {
                    grade[0] = grade[0] + 1;
                }
                if (!ObjectUtils.isEmpty(returnAddress.getFlag3()) && returnAddress.getFlag3() == 1) {
                    grade[0] = grade[0] + 1;
                }
                if (!ObjectUtils.isEmpty(returnAddress.getPostalCode())
                        && "361000".equals(returnAddress.getPostalCode())) {
                    grade[0] = grade[0] + 1;
                }

            }
            // 买家仅退款订单，理由为包裹未送达：请选择“接受”的处理方式。 选择/判定 选择接受得1分，选错不得分
            // 买家仅退款订单，理由为收到错误的商品：请选择“争议”的处理方式。 选择/判定 "选择“争议”得1分，选错不得分
            // 选择“我寄出的商品正处于良好的状态”得1分，选错不得分
            // 填写说明得1分，未填不得分"
            // 买家退货退款订单 买家退货退款订单，理由为瑕疵品：请选择“接受”的处理方式。 选择/判定 选择“接受”得1分，选错不得分
            List<ShopeeOrderDO> returnList = list.stream().filter(f -> !ObjectUtils.isEmpty(f.getReason()))
                    .collect(Collectors.toList());
            if (!ObjectUtils.isEmpty(returnList)) {
                returnList.forEach(f -> {
                    if (!ObjectUtils.isEmpty(f.getStatus())) {
                        if ("包裹未送达".equals(f.getReason()) && "买家仅退款订单".equals(f.getRefundType())) {
                            if (f.getStatus().equals("-2")) {
                                grade[0] = grade[0] + 1;
                            }
                        } else if ("收到错误的商品".equals(f.getReason()) && "买家仅退款订单".equals(f.getRefundType())) {
                            if (f.getStatus().equals("-3")) {
                                grade[0] = grade[0] + 1;
                            }
                            if (!ObjectUtils.isEmpty(f.getStatusChinese())
                                    && f.getStatusChinese().contains("我寄出的商品正处于良好的状态")) {
                                grade[0] = grade[0] + 1;
                            }
                            if (!ObjectUtils.isEmpty(f.getChanel())) {
                                grade[0] = grade[0] + 1;
                            }
                        } else {
                            if (f.getStatus().equals("-2")) {
                                grade[0] = grade[0] + 1;
                            }
                        }
                    }

                });
            }

        }
        return  grade[0];
    }

    private Integer culShopeeProduct(long sid) {
        final double[] grade = {0};
        List<ShopeeProductDO> shoppeeProducts = shopeeProductService.getShoppeeProducts(sid);
        if (!ObjectUtils.isEmpty(shoppeeProducts)) {
            shoppeeProducts.forEach(f -> {
                // 商品图片 上传正确大小、格式的图片 上传 上传一张得1分，未上传不得分，最高可得6分
                if (!ObjectUtils.isEmpty(f.getProductImg())) {
                    String[] split = f.getProductImg().split(",");
                    if (split.length >= 6) {
                        grade[0] = grade[0] + 6;
                    } else {
                        grade[0] = grade[0] + split.length;
                    }

                }
                // 商品名称 填写商品名称

                if (Arrays.asList(PRODUCTS).contains(f.getProductName())) {
                    grade[0] = grade[0] + 1;
                }
                // 123
                // 主营业务 选择“手机”、“手机线（充电线&转换器）”、“耳机和耳麦（或耳机）”、“平板电脑”、“移动电源（或充电宝）”其中之一得1分，错误不得分
                if (!ObjectUtils.isEmpty(f.getProductCategory())) {
                    String category = f.getProductCategory();
                    if (category.equals("手机") | category.equals("耳机和耳麦") | category.equals("移动电源")
                            | category.equals("平板电脑") | category.equals("手机线") | category.equals("充电线")
                            | category.equals("耳机") | category.equals("充电宝")) {
                        grade[0] = grade[0] + 1;
                    }
                }
                // 商品描述 填写商品详情描述 填写 填写任意内容得1分，未填不得分
                if (!ObjectUtils.isEmpty(f.getProductDescript())) {
                    grade[0] = grade[0] + 1;
                }
                // 商品属性 填写商品属性（属性名称+数值） 填写 填写1个属性得0.5分，最高不超过5分
                grade[0] = grade[0] + this.culShpeeProdcutAttribute(f);
                // 规格 填写商品不同规格信息（并填写相应库存、价格和商品货号） 填写 填写1个规格得1分，最高不超过5分
                if (!ObjectUtils.isEmpty(f.getSpecifications())) {
                    JSONArray parse = (JSONArray) JSONArray.parse(f.getSpecifications());
                    if (!ObjectUtils.isEmpty(parse)) {
                        JSONObject o = (JSONObject) parse.get(0);
                        if (!ObjectUtils.isEmpty(o.get("list"))) {
                            JSONArray value = JSONArray.parseArray(JSONObject.toJSONString(o.get("list")));
                            if (!ObjectUtils.isEmpty(value)) {
                                AtomicInteger integer = new AtomicInteger();
                                if (!ObjectUtils.isEmpty(value)) {
                                    value.forEach(v -> {
                                        Map<String, Object> tempMap = (Map<String, Object>) v;
                                        if (!ObjectUtils.isEmpty(tempMap.get("code"))
                                                && !ObjectUtils.isEmpty(tempMap.get("price"))
                                                && !ObjectUtils.isEmpty(tempMap.get("num")))
                                            integer.getAndAdd(1);
                                    });
                                }
                                if (integer.get() >= 5) {
                                    grade[0] = grade[0] + 5;
                                } else {
                                    grade[0] = grade[0] + integer.get() * 0.5;
                                }
                            }

                        }

                    }

                }
                // 选择购买形式，填写最高购买数量 选择/填写/判定 "选择“每份订单”得1份，选错不得分。
                // 填写最高购买数量为“1000”得1分，错误不得分。"
                if (!ObjectUtils.isEmpty(f.getMaxNum())) {
                    JSONArray parse = (JSONArray) JSONArray.parse(f.getMaxNum());
                    if (parse.get(0).equals("每份订单")) {
                        grade[0] = grade[0] + 1;
                    }
                    if (parse.get(1).equals("1000")) {
                        grade[0] = grade[0] + 1;
                    }
                }
                // 批发价 填写批发的数量上限、下限及单价 填写 填写得1分，未填不得分
                // [{"numMin":"1","numMax":"2","price":"3","code":""}]

                if (!ObjectUtils.isEmpty(f.getWholesale())) {
                    JSONArray jsonArray = JSONArray.parseArray(f.getWholesale());
                    if (!ObjectUtils.isEmpty(jsonArray)) {
                        Map<String, Object> map = (Map<String, Object>) jsonArray.get(0);
                        if (!ObjectUtils.isEmpty(map.get("numMin")) && !ObjectUtils.isEmpty(map.get("numMax"))
                                && !ObjectUtils.isEmpty(map.get("price"))) {
                            grade[0] = grade[0] + 1;
                        }
                    }

                }
                if (!ObjectUtils.isEmpty(f.getWeight())) {
                    // 重量 填写正确的包裹重量（填写数字） 填写 填写“0.21”、“0.04”、“0.25”、“0.64”、“0.21”其中之一得1分，小于/等于不得分
                    if (f.getWeight().equals("0.21") | f.getWeight().equals("0.04") | f.getWeight().equals("0.25")
                            | f.getWeight().equals("0.64") | f.getWeight().equals("0.21")) {
                        grade[0] = grade[0] + 1;
                    }
                }

                if (!ObjectUtils.isEmpty(f.getPackageSize())) {
                    // 包裹尺寸大小 填写正确的包裹尺寸信息(填写数字) 填写
                    // 填写“18*10*9cm”、“28*8*9cm”、12*8*4cm、25*12*3cm、24*16*3cm其中之一正确的数值得1分，小于/等于不得分
                    if (f.getPackageSize().equals("18,10,9") | f.getPackageSize().equals("28,8,9")
                            | f.getPackageSize().equals("12,8,4") | f.getPackageSize().equals("25,12,3")
                            | f.getPackageSize().equals("24,16,3")) {
                        grade[0] = grade[0] + 1;
                    }
                }
                // 危险物品 选择是否危险物品 选择 选择“否”得1分，选错不得分
                if (!f.getDangerous()) {
                    grade[0] = grade[0] + 1;
                }
                // 运费 选择物流渠道 选择/判定 "打开“Self Collection Point (SPX Express)”物流渠道得1分
                // 打开“Doorstep Delivery”物流渠道得1分
                // 打开其他物流渠道不得分，最高可得2分"
                if (!ObjectUtils.isEmpty(f.getFreight())) {
                    String[] split = f.getFreight().split(",");
                    if (split[0].equals("true")) {
                        grade[0] = grade[0] + 1;
                    }
                    if (split[1].equals("true")) {
                        grade[0] = grade[0] + 1;
                    }
                }
                // 预购 选择是否预购 选择“是”，填写“15”得1分，选错和填错均不得分
                if (!ObjectUtils.isEmpty(f.getPreorder())) {
                    if (f.getPreorder()) {
                        if (f.getShippingDays() == 15)
                            grade[0] = grade[0] + 1;
                    }
                }
                // 商品状况 选择商品状况，可选择全新/二手 选择 选择“全新”得1分，选错不得分
                if (!ObjectUtils.isEmpty(f.getProductPreservation()) && "1".equals(f.getProductPreservation()))
                    grade[0] = grade[0] + 1;
                // 主商品货号 填写主商品货号 填写
                // 填写“100012926111”、“100012926222”、“100012926333”、“100012926444”、“100012926555”其中之一得1分，填错不得分
                if (!ObjectUtils.isEmpty(f.getMainProduct())) {
                    if (MAINPRODUCTCODE.contains(f.getMainProduct()))
                        grade[0] = grade[0] + 1;
                }
                // 信用卡分期付款 可选择是否信用卡分期付款 选择/判定 选择“否”得1分，选错不得分
                if (!ObjectUtils.isEmpty(f.getHirePurchase())) {
                    if (!f.getHirePurchase()) {
                        grade[0] = grade[0] + 1;
                    }
                }
            });
        }
        return (int) grade[0];
    }

    private double culShpeeProdcutAttribute(ShopeeProductDO f) {
        boolean d = true;
        // 根据类型判断
        if (f.getProductCategory().contains("手机")) {
            if (ObjectUtils.isEmpty(f.getBrand()) || !"YANZ ROLA".equals(f.getBrand())) {
                d = false;
            }
            // 电池容量
            if (ObjectUtils.isEmpty(f.getBatteryCapacity()) || 3000 != f.getBatteryCapacity()) {
                d = false;
            }
            // 电池容量单位
            if (ObjectUtils.isEmpty(f.getBatteryCapacityUnit()) || !"mAh".equals(f.getBatteryCapacityUnit())) {
                d = false;
            }
            // 电话型号
            if (ObjectUtils.isEmpty(f.getPhoneModel()) || !"YANZ Edge+15".equals(f.getPhoneModel())) {
                d = false;
            }
            // 存储容量
            if (ObjectUtils.isEmpty(f.getStorageCapacity()) || !"512GB".equals(f.getStorageCapacity())) {
                d = false;
            }
            // 屏幕尺寸
            if (ObjectUtils.isEmpty(f.getScreenSize()) || !"5.5inches".equals(f.getScreenSize())) {
                d = false;
            }
            // 主相机解释度
            if (ObjectUtils.isEmpty(f.getCameraResolution()) || !"8MP".equals(f.getCameraResolution())) {
                d = false;
            }

            // 保修种类
            if (ObjectUtils.isEmpty(f.getWarrantyType()) || !"国际保固".equals(f.getWarrantyType())) {
                d = false;
            }
            // 保修期限
            if (ObjectUtils.isEmpty(f.getWarrantyPeriod()) || !"3年".equals(f.getWarrantyPeriod())) {
                d = false;
            }
            // iphoneState
            if (ObjectUtils.isEmpty(f.getIphoneState()) || !"其他".equals(f.getIphoneState())) {
                d = false;
            }
            // 处理器种类
            if (ObjectUtils.isEmpty(f.getType()) || !"Banana A13 Bionic".equals(f.getType())) {
                d = false;
            }
            // ram
            if (ObjectUtils.isEmpty(f.getRam()) || !"4GB".equals(f.getRam())) {
                d = false;
            }
            // sim
            if (ObjectUtils.isEmpty(f.getSim()) || !"2".equals(f.getSim())) {
                d = false;
            }
            // 镜头数量
            if (ObjectUtils.isEmpty(f.getNumberOfLenses()) || !"2".equals(f.getNumberOfLenses())) {
                d = false;
            }
            // 电话种类
            if (ObjectUtils.isEmpty(f.getPhoneType()) || !"智能电话".equals(f.getPhoneType())) {
                d = false;
            }
            // 蜂窝
            if (ObjectUtils.isEmpty(f.getHoneycomb()) || !"GSM".equals(f.getHoneycomb())) {
                d = false;
            }
            // 电话特点
            if (ObjectUtils.isEmpty(f.getCharacteristics()) || !"可增加内存".equals(f.getCharacteristics())) {
                d = false;
            }
            // 支持作业系统
            if (ObjectUtils.isEmpty(f.getOperatingSystem()) || !"BlackBerry".equals(f.getOperatingSystem())) {
                d = false;
            }

            // 充电线特点
            if (ObjectUtils.isEmpty(f.getChargingCable()) || !"Type C".equals(f.getChargingCable())) {
                d = false;
            }
            // simka
            if (ObjectUtils.isEmpty(f.getSimType()) || !"微型".equals(f.getSimType())) {
                d = false;
            }
            // 防爆镜种类
            if (ObjectUtils.isEmpty(f.getMirrorsType()) || !"其他".equals(f.getMirrorsType())) {
                d = false;
            }
            // 电话壳种类
            if (ObjectUtils.isEmpty(f.getPhoneCase()) || !"其他".equals(f.getPhoneCase())) {
                d = false;
            }
            // 3*3*3
            if (ObjectUtils.isEmpty(f.getSize()) || !"16*7*8cm".equals(f.getSize())) {
                d = false;
            }
            if (ObjectUtils.isEmpty(f.getRom()) || !"4GB".equals(f.getRom())) {
                d = false;
            }
        }
        // 耳机
        if (f.getProductCategory().contains("耳机")) {
            if (ObjectUtils.isEmpty(f.getBrand()) || !"YANZ SHOKZ".equals(f.getBrand())) {
                d = false;
            }
            if (!ObjectUtils.isEmpty(f.getAttribute())) {
                AirProds airProds = JSONObject.parseObject(f.getAttribute(), AirProds.class);
                if (ObjectUtils.isEmpty(airProds.getEj_gn())) {
                    d = false;
                } else {
                    if (!airProds.getEj_gn().contains("音量控制") || !airProds.getEj_gn().contains("内置麦克风")) {
                        d = false;
                    }
                }
                if (ObjectUtils.isEmpty(airProds.getEj_zl()) || !"无线".equals(airProds.getEj_zl())) {
                    d = false;
                }
                if (ObjectUtils.isEmpty(airProds.getEj_lx()) || !"骨传导式".equals(airProds.getEj_lx())) {
                    d = false;
                }
                if (ObjectUtils.isEmpty(airProds.getEj_yxzy()) || !"否".equals(airProds.getEj_yxzy())) {
                    d = false;
                }
                if (ObjectUtils.isEmpty(airProds.getEj_kppsb()) || !"电话".equals(airProds.getEj_kppsb())) {
                    d = false;
                }
                if (ObjectUtils.isEmpty(airProds.getEj_zgpl()) || !"50000Hz".equals(airProds.getEj_zgpl())) {
                    d = false;
                }
                if (ObjectUtils.isEmpty(airProds.getEj_zdpl()) || !"45HZ".equals(airProds.getEj_zdpl())) {
                    d = false;
                }
                if (ObjectUtils.isEmpty(airProds.getEj_lmd()) || !"92dB".equals(airProds.getEj_lmd())) {
                    d = false;
                }
                if (ObjectUtils.isEmpty(airProds.getEj_ydzy()) || !"是".equals(airProds.getEj_ydzy())) {
                    d = false;
                }
                if (ObjectUtils.isEmpty(airProds.getEj_pj()) || !"耳机扩音器".equals(airProds.getEj_pj())) {
                    d = false;
                }
                if (ObjectUtils.isEmpty(airProds.getEj_ljljzl()) || !"蓝牙".equals(airProds.getEj_ljljzl())) {
                    d = false;
                }
                if (ObjectUtils.isEmpty(airProds.getEj_bzqx()) || !"1个月".equals(airProds.getEj_bzqx())) {
                    d = false;
                }
                if (ObjectUtils.isEmpty(airProds.getEj_bxzl()) || !"国际保固".equals(airProds.getEj_bxzl())) {
                    d = false;
                }
            }
        }
        // 充电宝
        if (f.getProductCategory().contains("充电宝")) {
            if (ObjectUtils.isEmpty(f.getBrand()) || !"YANZ Vipcase".equals(f.getBrand())) {
                d = false;
            }
            if (!ObjectUtils.isEmpty(f.getAttribute())) {
                Cdb cdbData = JSONObject.parseObject(f.getAttribute(), Cdb.class);

                if (ObjectUtils.isEmpty(cdbData.getCdb_rongliang())
                        || !"<5000 mAh".equals(cdbData.getCdb_rongliang())) {
                    d = false;
                }

                if (ObjectUtils.isEmpty(cdbData.getCdb_duankou()) || !"4".equals(cdbData.getCdb_duankou())) {
                    d = false;
                }
                if (ObjectUtils.isEmpty(cdbData.getCdb_tedian()) || !"内置电线".equals(cdbData.getCdb_tedian())) {
                    d = false;
                }

                if (ObjectUtils.isEmpty(cdbData.getCdb_bzqx()) || !"1个月".equals(cdbData.getCdb_bzqx())) {
                    d = false;
                }
                if (ObjectUtils.isEmpty(cdbData.getCdb_bxzl()) || !"国际保固".equals(cdbData.getCdb_bxzl())) {
                    d = false;
                }
                if (ObjectUtils.isEmpty(cdbData.getCdb_lianjiekou()) || !"USB".equals(cdbData.getCdb_lianjiekou())) {
                    d = false;
                }
                if (ObjectUtils.isEmpty(cdbData.getCdb_zhonglei()) || !"快充".equals(cdbData.getCdb_zhonglei())) {
                    d = false;
                }
            }
        }
        // 平板电脑
        if (f.getProductCategory().contains("平板电脑")) {
            if (ObjectUtils.isEmpty(f.getBrand()) || !"YANZ ROLA".equals(f.getBrand())) {
                d = false;
            }
            if (!ObjectUtils.isEmpty(f.getAttribute())) {
                NoteBookAir cdbData = JSONObject.parseObject(f.getAttribute(), NoteBookAir.class);

                if (ObjectUtils.isEmpty(cdbData.getPbdn_xinghao()) || !"Tab S9 FE".equals(cdbData.getPbdn_xinghao())) {
                    d = false;
                }

                if (ObjectUtils.isEmpty(cdbData.getPbdn_dzydq()) || !"是".equals(cdbData.getPbdn_dzydq())) {
                    d = false;
                }
                if (ObjectUtils.isEmpty(cdbData.getPbdn_dcrongliang())
                        || !"8000".equals(cdbData.getPbdn_dcrongliang())) {
                    d = false;
                }

                if (ObjectUtils.isEmpty(cdbData.getPbdn_dcrongliang_unit())
                        || !"mAh".equals(cdbData.getPbdn_dcrongliang_unit())) {
                    d = false;
                }
                if (ObjectUtils.isEmpty(cdbData.getPbdn_zxjjxd()) || !"8MP".equals(cdbData.getPbdn_zxjjxd())) {
                    d = false;
                }
                if (ObjectUtils.isEmpty(cdbData.getPbdn_bxzl()) || !"国际保固".equals(cdbData.getPbdn_bxzl())) {
                    d = false;
                }
                if (ObjectUtils.isEmpty(cdbData.getPbdn_bzqx()) || !"1个月".equals(cdbData.getPbdn_bzqx())) {
                    d = false;
                }
                if (ObjectUtils.isEmpty(cdbData.getSize()) || !"13*8*2cm".equals(cdbData.getSize())) {
                    d = false;
                }
                if (ObjectUtils.isEmpty(cdbData.getPbdn_chicun()) || !"5.5inches".equals(cdbData.getPbdn_chicun())) {
                    d = false;
                }
                if (ObjectUtils.isEmpty(cdbData.getPbdn_zhonglei()) || !"Type C".equals(cdbData.getPbdn_zhonglei())) {
                    d = false;
                }
            }
        }
        // 充电线
        if (f.getProductCategory().contains("充电线")) {
            if (ObjectUtils.isEmpty(f.getBrand()) || !"YANZ ROLA".equals(f.getBrand())) {
                d = false;
            }
            if (!ObjectUtils.isEmpty(f.getAttribute())) {
                PowerData cdbData = JSONObject.parseObject(f.getAttribute(), PowerData.class);

                if (ObjectUtils.isEmpty(cdbData.getCdx_zhonglei()) || !"国际保固".equals(cdbData.getCdx_zhonglei())) {
                    d = false;
                }

                if (ObjectUtils.isEmpty(cdbData.getCdx_dianxian()) || !"60W".equals(cdbData.getCdx_dianxian())) {
                    d = false;
                }
                if (ObjectUtils.isEmpty(cdbData.getCdx_changdu()) || !"1m".equals(cdbData.getCdx_changdu())) {
                    d = false;
                }

                if (ObjectUtils.isEmpty(cdbData.getCdx_hbn()) || !"Yes".equals(cdbData.getCdx_hbn())) {
                    d = false;
                }
                if (ObjectUtils.isEmpty(cdbData.getCdx_tedian()) || !"防纠缠".equals(cdbData.getCdx_tedian())) {
                    d = false;
                }
                if (ObjectUtils.isEmpty(cdbData.getCdx_bzqx()) || !"1个月".equals(cdbData.getCdx_bzqx())) {
                    d = false;
                }
                if (ObjectUtils.isEmpty(cdbData.getCdx_cdxzhonglei()) || !"快充".equals(cdbData.getCdx_cdxzhonglei())) {
                    d = false;
                }

            }
        }
        if (d) {
            return 5;
        } else {
            return 0;
        }

    }

    private Integer culShopeeStore() {
        double grade = 0;
        // 设置商店基本信息
        // 基本资料 上传Shop Logo 上传 上传完成得1分，未上传不得分
        StoreDO store = storeService.getStore();
        if (!ObjectUtils.isEmpty(store)) {
            if (!ObjectUtils.isEmpty(store.getLogo())) {
                grade = grade + 1;
            }
            // 商店介绍 填写商店介绍 填写 填写得1分，未填不得分
            if (!ObjectUtils.isEmpty(store.getDescription())) {
                grade = grade + 1;
            }
        }
        return (int) grade;
    }

    private void culB2bGrade(PlatformScoreSaveReqVO createReqVO) {
        // TODO: 2024/3/12 计算国际站
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();

        // 完善A&V认证
        BigDecimal avScore = this.culAVRegistration(loginUser.getId());
        // 完善公司认证
        BigDecimal companyScore = this.culCompany(loginUser.getId());
        // 设置产品分组
        BigDecimal groupScore = this.culGroup(loginUser.getId());
        createReqVO.setGrade(1L);
    }

    private BigDecimal culGroup(Long userId) {
        BigDecimal groupScore = new BigDecimal(BigInteger.ZERO);
        List<ProductInfoDO> infoDOS = productInfoMapper
                .selectList(new QueryWrapper<ProductInfoDO>().eq("creator", userId).orderByDesc("create_time"));
        GroupCategoryDO categoryDO = groupCategoryMapper.selectOne("name", "消费电子", "creator", userId);
        List<Long> categoryIds = Arrays.asList(21946L, 21814L, 21914L, 21904L, 21821L);
        List<String> productModel = Arrays.asList("YANZ Edge+15", "S180", "C200", "Tab S9 FE", "Yz-cord-05");
        List<String> productBrand = Arrays.asList("YANZ ROLA", "YANZ SHOKZ", "YANZ Vipcase");
        List<String> productName = Arrays.asList("颜值蓝音（YANZ SHOKZ）OpenRun Pro S810骨传导开放式蓝牙耳机",
                "颜值微咖（YANZ Vipcase）C200磁性无线便携式移动电源", "颜值罗拉（YANZ ROLA） Apple MFi 认证闪电快速充电器线",
                "颜值罗拉（YANZ ROLA) Edge+(2024)、颜值罗拉（YANZ ROLA）Tab S9 FE 2023款平板电脑10.9英寸");
        infoDOS.stream().forEach(f -> {
            // 产品分组 设置产品分组 设置产品分组，命名为：消费电子 设置 完成一级分组：消费电子分组设置得1分，未完成不得分
            if (!ObjectUtils.isEmpty(categoryDO)) {
                if (!ObjectUtils.isEmpty(categoryDO.getId())) {
                    if (!ObjectUtils.isEmpty(f.getProductGroup()) && categoryDO.getId().equals(f.getProductGroup())) {
                        groupScore.add(new BigDecimal("1"));
                    }
                }
            }
            // 产品类目 选择产品类目 选择正确类目（三级类目） 选择/判定 选择手机、手机线、耳机和耳麦、平板电脑、移动电源其中之一得1分，错误不得分
            if (categoryIds.contains(f.getProductCategoryId())) {
                groupScore.add(new BigDecimal("1"));
            }
            // 产品类型 选择产品类型 选择正确产品类型 选择/判定 选择“Ready to Ship”得1分，错误不得分
            if ("Ready to Ship".equals(f.getProductType())) {
                groupScore.add(new BigDecimal("1"));
            }
            // 产品名称 填写正确的产品名称 填写/判定 填写颜值蓝音（YANZ SHOKZ）OpenRun Pro S810骨传导开放式蓝牙耳机、颜值微咖（YANZ
            // Vipcase）C200磁性无线便携式移动电源、颜值罗拉（YANZ ROLA） Apple MFi 认证闪电快速充电器线、颜值罗拉（YANZ ROLA)
            // Edge+(2024)、颜值罗拉（YANZ ROLA）Tab S9 FE 2023款平板电脑10.9英寸其中之一得1分，错误不得分
            if (productName.contains(f.getProductName())) {
                groupScore.add(new BigDecimal("1"));
            }
            // 产品关键词 添加产品关键词 填写 填写得1分，最高不超过3分
            if (!ObjectUtils.isEmpty(f.getProductKeyword())) {
                groupScore.add(new BigDecimal("1"));
            }
            // 型号 填写型号 填写/判定 填写YANZ Edge+15、S180、C200、Tab S9 FE、Yz-cord-05其中之一得1分，错误不得分
            if (productModel.contains(f.getModel())) {
                groupScore.add(new BigDecimal("1"));
            }
            // 品牌 填写品牌 填写/判定 填写YANZ ROLA、YANZ SHOKZ、YANZ Vipcase其中之一得1分，错误不得分。
            if (productBrand.contains(f.getProductBrand())) {
                groupScore.add(new BigDecimal("1"));
            }
            // 原产地 填写原产地 选择/判定 选择China得1分，错误不得分
            if (!ObjectUtils.isEmpty(f.getProductOrigin()) && "China".equals(f.getProductOrigin())) {
                groupScore.add(new BigDecimal("1"));
            }
            // 自定义属性 根据产品资料包填写自定义属性 填写 填写1个属性得0.5分，最高不超过5分
            if (!ObjectUtils.isEmpty(f.getAttribute())) {
                List<Attribute> list = JSONArray.parseArray(f.getAttribute(), Attribute.class);
                if (list.size() == 10) {
                    groupScore.add(new BigDecimal("5"));
                } else {
                    groupScore.add(new BigDecimal(list.size() * 0.5));
                }
            }
            // 产品规格 选择所有颜色信息 填写 填写1个颜色得1分，最高不超过3分
            if (!ObjectUtils.isEmpty(f.getColor())) {
                List<Attribute> list = JSONArray.parseArray(f.getColor(), Attribute.class);
                if (list.size() == 3) {
                    groupScore.add(new BigDecimal("3"));
                } else {
                    groupScore.add(new BigDecimal(list.size()));
                }
            }
            // 产品图片 上传正确尺寸、大小、格式的图片 上传 上传一张图片得0.5分，未上传不得分，最高不超过3分
            if (!ObjectUtils.isEmpty(f.getProductSpecificationsImg())) {
                groupScore.add(new BigDecimal(f.getProductSpecificationsImg().split(",").length));
            }
            // 产品详情描述 填写产品详情描述 填写 填写得1分，未填不得分
            if (!ObjectUtils.isEmpty(f.getSampleDescription())) {
                groupScore.add(new BigDecimal("1"));
            }
            // 价格信息-----
        });
        return null;

    }

    private BigDecimal culCompany(Long userId) {
        BigDecimal companyDecimal = new BigDecimal(BigInteger.ZERO);
        List<CompanyDO> infoDOS = companyMapper
                .selectList(new QueryWrapper<CompanyDO>().eq("creator", userId).orderByDesc("create_time"));
        if (!ObjectUtils.isEmpty(infoDOS)) {
            CompanyDO infoDO = infoDOS.get(0);

            // 主营一级类目 填写主营一级类目信息 判定 填写消费电子得1分，错误不得分 21812
            if (!ObjectUtils.isEmpty(infoDO.getBusinessModel()) && "21812".equals(infoDO.getBusinessModel())) {
                companyDecimal.add(new BigDecimal("1"));
            }
            // 主营业务 填写主营业务（主要产品）信息 判定 填写手机、平板、耳机、快速充电器线、移动电源，填写一个正确0.5分，最高不超过2分
            if (!ObjectUtils.isEmpty(infoDO.getBusinessProduct())) {
                List<String> list = Arrays.asList(infoDO.getBusinessProduct().split(","));
                int flag = 0;
                if (list.contains("手机")) {
                    companyDecimal.add(new BigDecimal("0.5"));
                    flag += 1;
                }
                if (list.contains("平板")) {
                    companyDecimal.add(new BigDecimal("0.5"));
                    flag += 1;
                }
                if (list.contains("耳机")) {
                    companyDecimal.add(new BigDecimal("0.5"));
                    flag += 1;
                }
                if (list.contains("移动电源")) {
                    companyDecimal.add(new BigDecimal("0.5"));
                    flag += 1;
                }
                if (list.contains("快速充电器线")) {
                    companyDecimal.add(new BigDecimal("0.5"));
                    flag += 1;
                }
                if (flag == 5) {
                    companyDecimal.subtract(new BigDecimal("0.5"));
                }

            }
            // 公司员工总数 选择员工总数区间信息 判定 选择201-1000people区间得1分，错误不得分
            if (!ObjectUtils.isEmpty(infoDO.getStaffNum()) && "201 - 1000 People".equals(infoDO.getStaffNum())) {
                companyDecimal.add(new BigDecimal("1"));
            }
            // 办公面积 选择办公面积区间信息 判定 选择501-1000 square meters区间得1分，错误不得分
            if (!ObjectUtils.isEmpty(infoDO.getOfficeSpace())
                    && "501 - 1000 square meters".equals(infoDO.getOfficeSpace())) {
                companyDecimal.add(new BigDecimal("1"));
            }

            // 公司网址 按照资料包填写公司网址 判定 填写http://yanzhi.com得1分
            if (!ObjectUtils.isEmpty(infoDO.getCompanyWebsite())
                    && "http://yanzhi.com".equals(infoDO.getCompanyWebsite())) {
                companyDecimal.add(new BigDecimal("1"));
            }
            // 公司核心优势描述 自定义简要描述公司的核心优势 填写 填写得1分，错误/未填不得分
            if (!ObjectUtils.isEmpty(infoDO.getAdvantages())) {
                companyDecimal.add(new BigDecimal("1"));
            }

            if (!ObjectUtils.isEmpty(infoDO.getTeamFactoryId())) {
                String factoryId = infoDO.getTeamFactoryId();
                List<CompanyFactoryDO> factoryDOS = factoryMapper.selectBatchIds(Arrays.asList(factoryId.split(",")));
                factoryDOS.stream().forEach(f -> {
                    // 合作工厂名称 填写合作工厂名称信息 判定 填写SKY电子有限公司得1分，错误/未填不得分
                    if ("SKY电子有限公司".equals(f.getFactoryName())) {
                        companyDecimal.add(new BigDecimal("1"));
                    }
                    // 合作工厂证明合同 上传合作工厂证明合同（符合文件大小） 上传 上传得1分，未上传不得分
                    if (!ObjectUtils.isEmpty(f.getContract())) {
                        companyDecimal.add(new BigDecimal("1"));
                    }
                    // 合作工厂合作年限 选择合作年限 选择 选择9 Year得1分，错误不得分
                    if (!ObjectUtils.isEmpty(f.getCooperationYears()) && 9 == f.getCooperationYears()) {
                        companyDecimal.add(new BigDecimal("1"));
                    }
                    // 上一年合作金额 选择合作金额 选择 选择$100 Thousand-$300 Thousand得1分，错误不得分
                    if (!ObjectUtils.isEmpty(f.getCooperationAmount())
                            && "$100 Thousand - $300 Thousand".equals(f.getCooperationAmount())) {
                        companyDecimal.add(new BigDecimal("1"));
                    }
                    // 合作工厂供应详情 填写供应详情 填写 填写1年供应量，100Tray一个的1分，最高不超过3分

                    if (!ObjectUtils.isEmpty(f.getDetail())) {
                        List<UnitVol> result = JSONArray.parseArray(f.getDetail(), UnitVol.class);
                        AtomicInteger flag = new AtomicInteger(0);
                        result.stream().forEach(o -> {
                            if (o.getNum() == 1 && "Tray".equals(o.getUnit())) {
                                if (flag.get() < 3) {
                                    companyDecimal.add(new BigDecimal("1"));
                                    flag.getAndAdd(1);
                                }
                            }
                        });
                        companyDecimal.add(new BigDecimal(flag.get()));

                    }
                });

            }

            // 外贸出口能力
            if (!ObjectUtils.isEmpty(infoDO.getCompanyExhibition())) {
                List<CompanyExportCapacityDO> capacityDOS = exportCapacityMapper
                        .selectBatchIds(Arrays.asList(infoDO.getCompanyExhibition().split(",")));
                if (!ObjectUtils.isEmpty(capacityDOS)) {
                    capacityDOS.stream().forEach(f -> {
                        // 上一年销售额 选择上一年销售额区间 选择 选择$100 Thousand -$300 Thousand得1分，错误不得分
                        if (!ObjectUtils.isEmpty(f.getSalesAmount())
                                && "$100 Thousand -$300 Thousand".equals(f.getSalesAmount())) {
                            companyDecimal.add(new BigDecimal("1"));
                        }
                        // 出口比例 选择正确的出口比例 选择 选择51%-60%得1分，错误不得分
                        if (!ObjectUtils.isEmpty(f.getExportRatio()) && "51% - 60%".equals(f.getExportRatio())) {
                            companyDecimal.add(new BigDecimal("1"));
                        }
                        // 主要市场及占比 填写主要市场及占比 填写/判定 "North America填写50得1分，未填/错误不得分。
                        // South America填写20得1分，未填/错误不得分。
                        // Northern Europe填写30得1分，未填/错误不得分"
                        if (!ObjectUtils.isEmpty(f.getProportion())) {
                            List<ExportConvert> result = JSONArray.parseArray(f.getProportion(), ExportConvert.class);
                            if (!ObjectUtils.isEmpty(result)) {
                                result.forEach(r -> {
                                    if (r.getTitle().contains("North America") && r.getRatio().equals("50")) {
                                        companyDecimal.add(new BigDecimal("1"));
                                    }
                                    if (r.getTitle().contains("South America") && r.getRatio().equals("20")) {
                                        companyDecimal.add(new BigDecimal("1"));
                                    }
                                    if (r.getTitle().contains("Northern Europe") && r.getRatio().equals("30")) {
                                        companyDecimal.add(new BigDecimal("1"));
                                    }
                                });
                            }
                        }
                        // 公司出口年份 选择公司出口年份 选择 选择2024得1分，错误不得分
                        if (!ObjectUtils.isEmpty(f.getExportYears()) && 2024 == f.getExportYears()) {
                            companyDecimal.add(new BigDecimal("1"));
                        }
                        // 外贸部门员工 选择正确的员工范围 选择 选择Above 50 People得1分，错误不得分
                        if (!ObjectUtils.isEmpty(f.getDepartmentStaff())
                                && "Above 50 People".equals(f.getDepartmentStaff())) {
                            companyDecimal.add(new BigDecimal("1"));
                        }
                        // 研发人员数量 选择正确的人员范围 选择 选择11-20 People得1分，错误不得分
                        if (!ObjectUtils.isEmpty(f.getResearchNum()) && "11-20 People".equals(f.getResearchNum())) {
                            companyDecimal.add(new BigDecimal("1"));
                        }
                        // 质检人员数量 选择正确的人员范围 选择 选择3-5 People得1分，错误不得分
                        if (!ObjectUtils.isEmpty(f.getQualityTestingNum())
                                && "3-5 People".equals(f.getQualityTestingNum())) {
                            companyDecimal.add(new BigDecimal("1"));
                        }
                        // 出口方式 选择出口方式（选择代理出口不得分） 选择/填写 选择通过代理出口得1分，选择自营进出口不得分
                        if (!ObjectUtils.isEmpty(f.getExportType()) && 1 == f.getExportType()) {
                            companyDecimal.add(new BigDecimal("1"));
                        }
                        // 最近的出口港口 填写出口港口 填写 填写厦门港得1分，多填或填错不得分
                        if (!ObjectUtils.isEmpty(f.getExportPort()) && f.getExportPort().contains("厦门港")) {
                            companyDecimal.add(new BigDecimal("1"));
                        }
                        // 备货期 填写备货期 判定 填写15天得1分，错误/未填不得分
                        if (!ObjectUtils.isEmpty(f.getLeadTime()) && 15 == f.getLeadTime()) {
                            companyDecimal.add(new BigDecimal("1"));
                        }
                        // 备货期 填写备货期 判定 填写15天得1分，错误/未填不得分
                        if (!ObjectUtils.isEmpty(f.getLeadTime()) && 15 == f.getLeadTime()) {
                            companyDecimal.add(new BigDecimal("1"));
                        }
                        // 是否有海外办事处 选择否 选择/填写 填写否得1分，未添加不得分
                        if (ObjectUtils.isEmpty(infoDO.getOverseasBranch())) {
                            companyDecimal.add(new BigDecimal("1"));
                        }
                        // 贸易方式下的交货条款 选择交货条款 勾选判定 勾选CFR得1分，错误/多勾不得分

                        if (!ObjectUtils.isEmpty(f.getDeliveryTerms()) && "CFR".equals(f.getDeliveryTerms())) {
                            companyDecimal.add(new BigDecimal("1"));
                        }

                        // 接受的支付货币 选择接受的支付货币 勾选判定 勾选USD得1分，错误/多勾不得分

                        if (!ObjectUtils.isEmpty(f.getPaymentCurrency()) && "USD".equals(f.getPaymentCurrency())) {
                            companyDecimal.add(new BigDecimal("1"));
                        }

                        // 接受付款方式 选择接受付款方式 勾选判定 勾选T/T得1分，错误/多勾不得分

                        if (!ObjectUtils.isEmpty(f.getPayType()) && "T/T".equals(f.getPayType())) {
                            companyDecimal.add(new BigDecimal("1"));
                        }
                        // 语言能力 选择语言能力 勾选判定 勾选English、Chinese正确得1分，错误/多勾不得分

                        if (!ObjectUtils.isEmpty(f.getLanguage()) && "English,Chinese".equals(f.getLanguage())) {
                            companyDecimal.add(new BigDecimal("1"));
                        }

                    });
                }
            }

            // 公司标志 上传符合尺寸/格式的公司标志 上传 上传得1分，未上传不得分
            if (!ObjectUtils.isEmpty(infoDO.getCompanyLogo())) {
                companyDecimal.add(new BigDecimal("1"));
            }
            // 公司详细信息 填写公司详细信息 填写 填写得1分，未填写不得分
            if (!ObjectUtils.isEmpty(infoDO.getCompanyDetails())) {
                companyDecimal.add(new BigDecimal("1"));
            }
            // 公司形象展示图 上传符合尺寸/格式的公司形象展示图 上传 上传得1分，未上传不得分，最高不超过3分
            if (!ObjectUtils.isEmpty(infoDO.getCompanyDisplayImage())) {
                companyDecimal.add(new BigDecimal("1"));
            }

        }
        return companyDecimal;
    }

    private BigDecimal culAVRegistration(Long userId) {
        BigDecimal avInfoDecimal = new BigDecimal(BigInteger.ZERO);
        List<RegistrationInfoDO> infoDOS = registrationInfoMapper
                .selectList(new QueryWrapper<RegistrationInfoDO>().eq("creator", userId).orderByDesc("create_time"));
        if (!ObjectUtils.isEmpty(infoDOS)) {
            RegistrationInfoDO infoDO = infoDOS.get(0);
            if (!ObjectUtils.isEmpty(infoDO.getEnterpriseRegName())
                    && "颜值电子数码科技股份有限公司".equals(infoDO.getEnterpriseRegName())) {
                avInfoDecimal.add(new BigDecimal("1"));
            }
            if (!ObjectUtils.isEmpty(infoDO.getCompanyType()) && "股份有限公司".equals(infoDO.getCompanyType())) {
                avInfoDecimal.add(new BigDecimal("1"));
            }
            if (!ObjectUtils.isEmpty(infoDO.getLegalPerson()) && "王小明".equals(infoDO.getLegalPerson())) {
                avInfoDecimal.add(new BigDecimal("1"));
            }
            if (!ObjectUtils.isEmpty(infoDO.getAddress()) && "福建省厦门市湖里区湖里路22号".equals(infoDO.getLegalPerson())) {
                avInfoDecimal.add(new BigDecimal("1"));
            }
            // 注册资本 填写注册资本信息 判定 填写100万/1000000得1分，错误/未填不得分
            if (!ObjectUtils.isEmpty(infoDO.getRegCapitalMoney())
                    && new BigDecimal("1000000").compareTo(infoDO.getRegCapitalMoney()) == 0) {
                avInfoDecimal.add(new BigDecimal("1"));
            }
            SimpleDateFormat format = new SimpleDateFormat("yyyy");
            if (!ObjectUtils.isEmpty(infoDO.getLicenseStartTime())
                    && format.format(infoDO.getLicenseStartTime()).compareTo(format.format("2024")) == 0) {
                avInfoDecimal.add(new BigDecimal("1"));
            }
            if (!ObjectUtils.isEmpty(infoDO.getLicenseEnTime())
                    && format.format(infoDO.getLicenseEnTime()).compareTo(format.format("2099")) == 0) {
                avInfoDecimal.add(new BigDecimal("1"));
            }
            if (!ObjectUtils.isEmpty(infoDO.getBusinessLicenseImg())) {
                avInfoDecimal.add(new BigDecimal("1"));
            }
            if (!ObjectUtils.isEmpty(infoDO.getBusinessAddress())
                    && "福建省厦门市湖里区湖里路22号".equals(infoDO.getBusinessAddress())) {
                avInfoDecimal.add(new BigDecimal("1"));
            }
            if (!ObjectUtils.isEmpty(infoDO.getEnterpriseRegEnglishName())
                    && "YanZhi Electronic Digital Technology Co, Ltd".equals(infoDO.getEnterpriseRegEnglishName())) {
                avInfoDecimal.add(new BigDecimal("1"));
            }
            if (!ObjectUtils.isEmpty(infoDO.getAddressEnglish())
                    && "No.22, Huli Road, Huli District, Xiamen City, Fujian Province"
                    .equals(infoDO.getAddressEnglish())) {
                avInfoDecimal.add(new BigDecimal("1"));
            }
            if (!ObjectUtils.isEmpty(infoDO.getBusinessAddressEnglish())
                    && "No.22, Huli Road, Huli District, Xiamen City, Fujian Province"
                    .equals(infoDO.getBusinessAddressEnglish())) {
                avInfoDecimal.add(new BigDecimal("1"));
            }
            // 认证人姓名（中文） 填写认证人姓名（中文）信息 填写姓：王 名：小明得1分，错误/未填不得分
            if (!ObjectUtils.isEmpty(infoDO.getCertifierName()) && "王小明".equals(infoDO.getCertifierName())) {
                avInfoDecimal.add(new BigDecimal("1"));
            }
            // 认证人职位（中文） 填写认证人职位（中文）信息 判定 填写法人代表得1分，错误/未填不得分
            if (!ObjectUtils.isEmpty(infoDO.getCertifierPosition()) && "法人代表".equals(infoDO.getCertifierPosition())) {
                avInfoDecimal.add(new BigDecimal("1"));
            }
            // 认证人部门（中文） 填写认证人部门（中文）信息 填写总经办得1分，错误/未填不得分
            if (!ObjectUtils.isEmpty(infoDO.getDepartment()) && "总经办".equals(infoDO.getDepartment())) {
                avInfoDecimal.add(new BigDecimal("1"));
            }
            // 认证人手机号 填写认证人手机号信息 判定 填写13225860120得1分，错误/未填不得分
            if (!ObjectUtils.isEmpty(infoDO.getCertifierTel()) && "13225860120".equals(infoDO.getCertifierTel())) {
                avInfoDecimal.add(new BigDecimal("1"));
            }
            // 认证人邮箱 填写认证人邮箱信息 判定 填写yanzhi2024@gmail.com得1分，错误/未填不得分
            if (!ObjectUtils.isEmpty(infoDO.getCertifierEmail())
                    && "yanzhi2024@gmail.com".equals(infoDO.getCertifierEmail())) {
                avInfoDecimal.add(new BigDecimal("1"));
            }

        }
        return avInfoDecimal;
    }

    private void culAliexpressGrade(PlatformScoreDO createReqVO, Long uid) {
        // TODO: 2024/3/12 计算速卖通
        LoginUser loginUser = new LoginUser();
        loginUser.setId(uid);
        Long teamId=loginMapper.selectTeamId(uid);
        Integer grade = 0;
        Integer shopGrade =0;
        Integer freightGrade =0;
        Integer goodsGrade =0;
        Integer returnGrade =0;
        Integer activityGrade =0;
        Integer couponGrade =0;
        Integer bankGrade =0;


        // 公司/店铺计分 25分
        SellerInfoDO sellerInfoDO = sellerInfoMapper.selectOne(new QueryWrapper<SellerInfoDO>()
                .eq("team_id", teamId).orderByDesc("create_time").last(" limit 1"));
        if (!ObjectUtils.isEmpty(sellerInfoDO)) {
            shopGrade = this.culSellerInfo(sellerInfoDO);
            log.info("速卖通企业认证和店铺注册分：{}",shopGrade);
        }

        // 运费模板计分 6分
        List<AliExpFreightTemplateDO> templateDO = aliExpFreightTemplateMapper
                .selectList(new QueryWrapper<AliExpFreightTemplateDO>().eq("team_id", teamId)
                        .orderByDesc("create_time").last(" limit 2"));
        if (!ObjectUtils.isEmpty(templateDO)) {
             freightGrade = this.culSellerTemplate(templateDO);
            log.info("速卖通运费模板计分：{}",freightGrade);
        }

        // 完成商品上架 100分
        List<AliExpGoodsDO> aliExpGoodsDOS = goodsMapper.selectList(new QueryWrapper<AliExpGoodsDO>()
                .eq("team_id", teamId).orderByDesc("create_time").last(" limit 5 "));
        if (!ObjectUtils.isEmpty(templateDO)) {
            goodsGrade = (this.culSellerGoods(aliExpGoodsDOS));
            log.info("速卖通商品计分：{}",goodsGrade);
        }

        // 退货和发货 7分 判断是否有订单，有就给分
        ScoresDO scoresDO = scoresMapper.selectOne(new LambdaQueryWrapperX<ScoresDO>()
                .eq(ScoresDO::getTeamId, teamId).orderByDesc(ScoresDO::getCreateTime).last(" limit 1"));
        if (!ObjectUtils.isEmpty(scoresDO)) {
            BigDecimal bigDecimal = scoresDO.getFScore().add(scoresDO.getTScore()).add(scoresDO.getTScore1())
                    .add(scoresDO.getTScore2());
           returnGrade = (int) bigDecimal.doubleValue();
            log.info("速卖通退货计分：{}",returnGrade);
        }

        // 店铺活动
        List<ActivityDO> activityDOS = activityMapper.selectList(new QueryWrapper<ActivityDO>()
                .eq("team_id", teamId).eq("deleted", 0).orderByDesc("create_time").last(" limit 4 "));
        if (!ObjectUtils.isEmpty(activityDOS)) {
            activityGrade = this.culActivity(activityDOS, loginUser.getId());
            log.info("速卖通店铺活动计分：{}", activityGrade);
        }
        // 优惠券

        AliExpGoodsDO goodsDO1 = goodsMapper.selectOne(new LambdaQueryWrapperX<AliExpGoodsDO>()
                .eq(AliExpGoodsDO::getTitle,
                        "YANZ SHOKZ OpenRun Pro S810 Bone Conduction Open-Ear Bluetooth Headphones")
                .eq(AliExpGoodsDO::getTeamId, teamId).orderByDesc(AliExpGoodsDO::getCreateTime).last(" limit 1"));

        List<CouponDO> couponDOS = couponMapper.selectList(new QueryWrapper<CouponDO>() .eq("team_id", teamId)
                .eq("deleted", 0).orderByDesc("create_time").last(" limit 4 "));
        if (!ObjectUtils.isEmpty(couponDOS)||!ObjectUtils.isEmpty(goodsDO1)) {
            couponGrade = this.culCoupon(goodsDO1, couponDOS);
            log.info("速卖通优惠券计分：{}", couponGrade);
        }
        // 银行信息
        AccountDO accountDO = accountMapper.selectOne(new QueryWrapper<AccountDO>().eq("account_type", 1)
                .eq("team_id", teamId).eq("deleted", 0).orderByDesc("create_time").last(" limit 1"));
        if (!ObjectUtils.isEmpty(accountDO)) {
            bankGrade =this.culAccount(accountDO);
            log.info("速卖通银行计分：{}",bankGrade);
        }

        grade= shopGrade+freightGrade+goodsGrade+returnGrade+activityGrade+couponGrade+bankGrade;
        createReqVO.setGradeDetail(shopGrade +","+ freightGrade +","+ goodsGrade +","+ returnGrade +","+ activityGrade+couponGrade  +","+ bankGrade);
        if (!ObjectUtils.isEmpty(grade) && grade > 0) {
            BigDecimal num1 = new BigDecimal("100");
            BigDecimal num2 = new BigDecimal("196");
            BigDecimal divide = num1.divide(num2, 10, RoundingMode.HALF_UP).multiply(BigDecimal.valueOf(grade))
                    .setScale(2, RoundingMode.HALF_UP);
            if (divide.compareTo(BigDecimal.valueOf(100)) > 0) {
                createReqVO.setGrade(BigDecimal.valueOf(100));
            } else {
                createReqVO.setGrade(divide);
            }
        } else {
            createReqVO.setGrade(BigDecimal.ZERO);
        }

    }

    private Integer culAccount(AccountDO accountDO) {
        double grade = 0;
        // 填写ICBKCNBJSMM得1分，未填不得分
        if (!ObjectUtils.isEmpty(accountDO.getSwiftCode()) && "ICBKCNBJSMM".equals(accountDO.getSwiftCode())) {

            grade = grade + 1;
        }
        // 填写账户名 根据操作手册规定，填写账户名 填写 填写YanZhi Electronic Digital Technology Co.,
        // Ltd得1分，未填不得分
        if (!ObjectUtils.isEmpty(accountDO.getAccountName())
                && "YanZhi Electronic Digital Technology Co., Ltd".equals(accountDO.getAccountName())) {
            grade = grade + 1;
        }
        // 银行账号 根据操作手册规定，填写银行账号 填写 填写6212261904123501241每空1分，未填不得分
        if (!ObjectUtils.isEmpty(accountDO.getBankAccount())
                && "6212261904123501241".equals(accountDO.getBankAccount())) {
            grade = grade + 1;
        }
        // 提现 提现 根据操作手册规定，提现指定金额至已添加账户 填写 提现1000提交，得1分，未填不得分
        if (accountDO.getTotalAmount().compareTo(BigDecimal.ZERO) == 0) {
            grade = grade + 1;
        }
        return (int) grade;
    }

    private Integer culCoupon(AliExpGoodsDO goodsDO1,  List<CouponDO> couponDOS) {
        final double[] grade = {0};
        // AliExpGoodsDO goodsDO = goodsMapper.selectOne("title", "颜值蓝音耳机");
        // AliExpGoodsDO goodsDO = goodsMapper.selectOne(new
        // LambdaQueryWrapperX<AliExpGoodsDO>().eq(AliExpGoodsDO::getTitle,"颜值罗拉256g（YANZ
        // ROLA)
        // Edge+(2024)").eq(AliExpGoodsDO::getCreator,uid).orderByDesc(AliExpGoodsDO::getCreateTime).last("
        // limit 1"));        if (!ObjectUtils.isEmpty(couponDOS)) {
            couponDOS.forEach(f -> {
                String beginTime = f.getActiveBeginTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

                if (!ObjectUtils.isEmpty(f.getType()) && f.getType() == 1) {
                    if (!ObjectUtils.isEmpty(f.getName()) && f.getName().equals("圣诞颜值蓝音耳机优惠券")) {

                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getUseRange()) && f.getUseRange() == 2) {
                        grade[0] = grade[0] + 1;
                    }
                    String beginTime1 = f.getActiveBeginTime()
                            .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                    String beginTime2 = f.getActiveEndTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                    if (!ObjectUtils.isEmpty(beginTime1) && !ObjectUtils.isEmpty(beginTime2)
                            && beginTime1.equals("2024-12-25 00:00:00") && beginTime2.equals("2024-12-25 23:59:59")) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(goodsDO1)) {
                        Long count = couGoodsRef.selectCount(new QueryWrapper<CouponGoodsRefDO>()
                                .eq("goods_id", goodsDO1.getId()).eq("coupon_id", f.getId()).eq("deleted", 0));
                        if (count == 1) {
                            grade[0] = grade[0] + 1;
                        }
                    }
                    if (!ObjectUtils.isEmpty(f.getQuota()) && f.getQuota().compareTo(new BigDecimal(5)) == 0) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getAstrict()) && f.getAstrict() == 1) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getTotal()) && f.getTotal() == 100) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getUseConditionType()) && f.getUseConditionType() == 1
                            && f.getOrderAmount().compareTo(new BigDecimal(100)) == 0) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getUseTimeType()) && f.getUseTimeType() == 1 && f.getUseDays() == 30) {
                        grade[0] = grade[0] + 1;
                    }

                } else if (f.getType() == 2) {
                    if (!ObjectUtils.isEmpty(f.getName()) && f.getName().equals("圣诞定向发放型优惠券")) {
                        grade[0] = grade[0] + 1;
                    }

                    String beginTime1 = f.getActiveBeginTime()
                            .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                    String beginTime2 = f.getActiveEndTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                    if (!ObjectUtils.isEmpty(beginTime1) && !ObjectUtils.isEmpty(beginTime2)
                            && beginTime1.equals("2024-12-25 00:00:00") && beginTime2.equals("2024-12-25 23:59:59")) {
                        grade[0] = grade[0] + 1;
                    }
                    // 判断用户程子韬、龚岚,5,8 id
                    Long id = f.getId();
                    List<CouponUserRefDO> couponUserRefDOS = couponUserRefMapper
                            .selectList(new LambdaQueryWrapper<CouponUserRefDO>().eq(CouponUserRefDO::getCouponId, id));
                    if (couponUserRefDOS.size() == 2) {
                        List<Long> collect = couponUserRefDOS.stream().map(CouponUserRefDO::getUserId)
                                .collect(Collectors.toList());
                        if (collect.get(0) == 5 || collect.get(0) == 8) {
                            if (collect.get(1) == 5 || collect.get(1) == 8) {
                                grade[0] = grade[0] + 1;
                            }
                        }
                    }
                    if (!ObjectUtils.isEmpty(f.getUseRange()) && f.getUseRange() == 1) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getQuota()) && f.getQuota().compareTo(new BigDecimal(5)) == 0) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getAstrict()) && f.getAstrict() == 1) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getTotal()) && f.getTotal() == 2) {
                        grade[0] = grade[0] + 1;
                    }
                    if (f.getUseDays() != null) {
                        if (f.getUseDays() == 20) {
                            grade[0] = grade[0] + 1;
                        }
                    }
                    if (!ObjectUtils.isEmpty(f.getUseConditionType()) && f.getUseConditionType() == 1) {
                        if (!ObjectUtils.isEmpty(f.getOrderAmount())
                                && f.getOrderAmount().compareTo(BigDecimal.valueOf(10)) == 0) {
                            grade[0] = grade[0] + 1;
                        }
                    }
                } else if (f.getType() == 3) {
                    if (!ObjectUtils.isEmpty(f.getName()) && f.getName().equals("圣诞秒抢优惠券")) {
                        grade[0] = grade[0] + 1;
                    }

                    if (!ObjectUtils.isEmpty(beginTime) && beginTime.equals("2024-12-25 00:00:00")) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getQuota()) && f.getQuota().compareTo(new BigDecimal(5)) == 0) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getAstrict()) && f.getAstrict() == 1) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getTotal()) && f.getTotal() == 50) {
                        grade[0] = grade[0] + 1;
                    }
                    String beginTime1 = null;
                    String beginTime2 = null;
                    if (!ObjectUtils.isEmpty(f.getValidBeginTime())) {
                        beginTime1 = f.getValidBeginTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                    }
                    if (!ObjectUtils.isEmpty(f.getValidEndTime())) {
                        beginTime2 = f.getValidEndTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                    }
                    if (!ObjectUtils.isEmpty(beginTime1) && !ObjectUtils.isEmpty(beginTime2)
                            && beginTime1.equals("2024-12-25 00:00:00") && beginTime2.equals("2024-12-25 23:59:59")) {
                        grade[0] = grade[0] + 1;
                    }
                } else {
                    if (!ObjectUtils.isEmpty(f.getName()) && f.getName().equals("圣诞聚人气优惠券")) {
                        grade[0] = grade[0] + 1;
                    }
                    String beginTime1 = null;
                    String beginTime2 = null;
                    if (!ObjectUtils.isEmpty(f.getValidBeginTime())) {
                        beginTime1 = f.getValidBeginTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                    }
                    if (!ObjectUtils.isEmpty(f.getValidEndTime())) {
                        beginTime2 = f.getValidEndTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                    }

                    if (!ObjectUtils.isEmpty(beginTime1) && !ObjectUtils.isEmpty(beginTime2)
                            && beginTime1.equals("2024-12-25 00:00:00") && beginTime2.equals("2024-12-25 23:59:59")) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getQuota()) && f.getQuota().compareTo(new BigDecimal(10)) == 0) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getAstrict()) && f.getAstrict() == 2) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getTotal()) && f.getTotal() == 20) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(f.getActiveBeginTime())) {
                        String format = f.getActiveBeginTime()
                                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                        if (!ObjectUtils.isEmpty(format) && format.equals("2024-12-25 00:00:00")) {
                            grade[0] = grade[0] + 1;
                        }
                    }
                }
            });

        return (int) grade[0];
    }

    private Integer culActivity(List<ActivityDO> activityDOS, Long uid) {
        final double[] grade = {0};
        // AliExpGoodsDO goodsDO = goodsMapper.selectOne("title", "颜值罗拉256g（YANZ ROLA)
        // Edge+(2024)");
        AliExpGoodsDO goodsDO = goodsMapper.selectOne(new LambdaQueryWrapperX<AliExpGoodsDO>()
                .eq(AliExpGoodsDO::getTitle, "YANZ ROLA 256g (YANZ ROLA) Edge+ (2024)")
                .eq(AliExpGoodsDO::getCreator, uid).orderByDesc(AliExpGoodsDO::getCreateTime).last(" limit 1"));
        AliExpGoodsDO goodsDO1 = goodsMapper.selectOne(new LambdaQueryWrapperX<AliExpGoodsDO>()
                .eq(AliExpGoodsDO::getTitle,
                        "YANZ SHOKZ OpenRun Pro S810 Bone Conduction Open-Ear Bluetooth Headphones")
                .eq(AliExpGoodsDO::getCreator, uid).orderByDesc(AliExpGoodsDO::getCreateTime).last(" limit 1"));

        for (ActivityDO activityDO : activityDOS) {
            // 活动基本信息 填写活动名称，至少1个字符，最长不超过32个字符 填写 填写圣诞限时限量打折活动得1分，未填不得分
            if (!ObjectUtils.isEmpty(activityDO.getName()) && "圣诞限时限量打折活动".equals(activityDO.getName())) {

                grade[0] = grade[0] + 1;
            }
            // 活动开始时间 选择开始时间，开始时间不得晚于结束时间 选择 选择（时间为：2024-05-01任意时间，且符合平台时间设置规则得1分
            String activeBeginformat = activityDO.getActiveBeginTime()
                    .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

            String activeEndformat = activityDO.getActiveEndTime()
                    .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            if (!ObjectUtils.isEmpty(activeBeginformat) && activeBeginformat.equals("2024-12-25 00:00:00")) {
                grade[0] = grade[0] + 1;
            }
            if (!ObjectUtils.isEmpty(activeEndformat) && activeEndformat.equals("2024-12-25 23:59:59")) {
                grade[0] = grade[0] + 1;
            }
            if (!ObjectUtils.isEmpty(activityDO.getName()) && activityDO.getName().equals("圣诞全店铺打折活动")) {
                grade[0] = grade[0] + 1;
                if (!ObjectUtils.isEmpty(activityDO.getDiscount())
                        && activityDO.getDiscount().compareTo(new BigDecimal(10)) == 0) {
                    grade[0] = grade[0] + 1;
                }
            }
            if (!ObjectUtils.isEmpty(activityDO.getName()) && activityDO.getName().equals("圣诞全店满立减活动")) {
                grade[0] = grade[0] + 1;
                // 选择全店满立减得1分，错误不得分
                if (!ObjectUtils.isEmpty(activityDO.getActiveGoodsType()) && activityDO.getActiveGoodsType() == 1) {
                    grade[0] = grade[0] + 1;
                }
                // 选择多梯度满减得1分 1
                if (!ObjectUtils.isEmpty(activityDO.getCondition()) && activityDO.getCondition() == 1) {
                    grade[0] = grade[0] + 1;
                    if (!ObjectUtils.isEmpty(activityDO.getSecActualPrice())
                            && activityDO.getSecActualPrice().compareTo(new BigDecimal(200)) == 0) {
                        grade[0] = grade[0] + 0.5;
                    }
                    if (!ObjectUtils.isEmpty(activityDO.getSecDiscountPrice())
                            && activityDO.getSecDiscountPrice().compareTo(new BigDecimal(50)) == 0) {
                        grade[0] = grade[0] + 0.5;
                    }
                    if (!ObjectUtils.isEmpty(activityDO.getFirActualPrice())
                            && activityDO.getFirActualPrice().compareTo(new BigDecimal(100)) == 0) {
                        grade[0] = grade[0] + 0.5;
                    }
                    if (!ObjectUtils.isEmpty(activityDO.getFirDiscountPrice())
                            && activityDO.getFirDiscountPrice().compareTo(new BigDecimal(10)) == 0) {
                        grade[0] = grade[0] + 0.5;
                    }
                }
                if (!ObjectUtils.isEmpty(activityDO.getCondition()) && activityDO.getCondition() == 2) {
                    if (!ObjectUtils.isEmpty(activityDO.getSecActualPrice())
                            && activityDO.getSecActualPrice().compareTo(new BigDecimal(200)) == 0) {
                        grade[0] = grade[0] + 0.5;
                    }
                    if (!ObjectUtils.isEmpty(activityDO.getSecDiscountPrice())
                            && activityDO.getSecDiscountPrice().compareTo(new BigDecimal(50)) == 0) {
                        grade[0] = grade[0] + 0.5;
                    }
                    if (!ObjectUtils.isEmpty(activityDO.getFirActualPrice())
                            && activityDO.getFirActualPrice().compareTo(new BigDecimal(100)) == 0) {
                        grade[0] = grade[0] + 0.5;
                    }
                    if (!ObjectUtils.isEmpty(activityDO.getFirDiscountPrice())
                            && activityDO.getFirDiscountPrice().compareTo(new BigDecimal(10)) == 0) {
                        grade[0] = grade[0] + 0.5;
                    }
                }

            }
            if (!ObjectUtils.isEmpty(activityDO.getName()) && activityDO.getName().equals("圣诞商品满立减活动")) {
                grade[0] = grade[0] + 1;
                // 选择多梯度满减得1分 1
                if (!ObjectUtils.isEmpty(activityDO.getCondition()) && activityDO.getCondition() == 1) {
                    grade[0] = grade[0] + 1;
                    if (!ObjectUtils.isEmpty(activityDO.getSecActualPrice())
                            && activityDO.getSecActualPrice().compareTo(new BigDecimal(200)) == 0) {
                        grade[0] = grade[0] + 0.5;
                    }
                    if (!ObjectUtils.isEmpty(activityDO.getSecDiscountPrice())
                            && activityDO.getSecDiscountPrice().compareTo(new BigDecimal(50)) == 0) {
                        grade[0] = grade[0] + 0.5;
                    }
                    if (!ObjectUtils.isEmpty(activityDO.getFirActualPrice())
                            && activityDO.getFirActualPrice().compareTo(new BigDecimal(100)) == 0) {
                        grade[0] = grade[0] + 0.5;
                    }
                    if (!ObjectUtils.isEmpty(activityDO.getFirDiscountPrice())
                            && activityDO.getFirDiscountPrice().compareTo(new BigDecimal(10)) == 0) {
                        grade[0] = grade[0] + 0.5;
                    }
                }

                if (!ObjectUtils.isEmpty(activityDO.getCondition()) && activityDO.getCondition() == 2) {
                    if (!ObjectUtils.isEmpty(activityDO.getFirActualPrice())
                            && activityDO.getFirActualPrice().compareTo(new BigDecimal(100)) == 0) {
                        grade[0] = grade[0] + 0.5;
                    }
                    if (!ObjectUtils.isEmpty(activityDO.getFirDiscountPrice())
                            && activityDO.getFirDiscountPrice().compareTo(new BigDecimal(10)) == 0) {
                        grade[0] = grade[0] + 0.5;
                    }
                    if (!ObjectUtils.isEmpty(activityDO.getFirActualPrice())
                            && activityDO.getFirActualPrice().compareTo(new BigDecimal(100)) == 0) {
                        grade[0] = grade[0] + 0.5;
                    }
                    if (!ObjectUtils.isEmpty(activityDO.getFirDiscountPrice())
                            && activityDO.getFirDiscountPrice().compareTo(new BigDecimal(10)) == 0) {
                        grade[0] = grade[0] + 0.5;
                    }
                }
            }

            // 添加商品 添加操作手册中的商品 添加/判定 添加颜值罗拉手机得1分，错误不得分
            List<ActivityGoodsRefDO> activityGoodsRefDOS = activityGoodsRefMapper.selectList(
                    new QueryWrapper<ActivityGoodsRefDO>().eq("activity_id", activityDO.getId()).eq("deleted", 0));
            activityGoodsRefDOS.stream().forEach(s -> {

                // 商品数 添加商品数 填写 填写50得1分，填错或未填不得分
                // 折扣率 添加商品折扣率 填写 填写30得1分，填错或未填不得分

                if (!ObjectUtils.isEmpty(activityDO.getType()) && activityDO.getType() == 1) {
                    if (!ObjectUtils.isEmpty(s.getDiscount()) && s.getDiscount().compareTo(new BigDecimal(30)) == 0) {
                        grade[0] = grade[0] + 1;
                    }
                    if (!ObjectUtils.isEmpty(s.getNum()) && 50 == s.getNum()) {
                        grade[0] = grade[0] + 1;
                    }
                    // 添加颜值罗拉手机得1分，错误不得分
                    if (!ObjectUtils.isEmpty(goodsDO)) {
                        if (!ObjectUtils.isEmpty(goodsDO.getId()) && goodsDO.getId().equals(s.getGoodsId())) {
                            grade[0] = grade[0] + 1;
                        }
                    }
                } else if (!ObjectUtils.isEmpty(activityDO.getType()) && activityDO.getType() == 3) {
                    if (!ObjectUtils.isEmpty(goodsDO)) {
                        if (!ObjectUtils.isEmpty(goodsDO.getId()) && goodsDO.getId().equals(s.getGoodsId())) {
                            grade[0] = grade[0] + 0.5;
                        }
                    }
                    if (!ObjectUtils.isEmpty(goodsDO1)) {
                        if (!ObjectUtils.isEmpty(goodsDO1.getId()) && goodsDO1.getId().equals(s.getGoodsId())) {
                            grade[0] = grade[0] + 0.5;
                        }
                    }

                }
            });

        }
        return (int) grade[0];

    }

    private Integer culSellerGoods(List<AliExpGoodsDO> aliExpGoodsDOS) {
        final AtomicDouble[] grade = {new AtomicDouble(0)};
        List<Long> categoryIds = Arrays.asList(21946L, 21814L, 21914L, 21904L, 21821L);
        List<String> productName = Arrays.asList(
                "YANZ SHOKZ OpenRun Pro S810 Bone Conduction Open-Ear Bluetooth Headphones",
                "YANZ Vipcase C200 Magnetic Wireless Portable Power Bank",
                "YANZ ROLA (YANZ ROLA) Banana MFi Certified Lightning Fast Charger Cable",
                "YANZ ROLA 256g (YANZ ROLA) Edge+ (2024)", "YANZ ROLA Tab S9 FE 256GB 2023 Model Tablet 10.9-inch");
        aliExpGoodsDOS.stream().forEach(f -> {
            // 产品类目 选择/搜索类目 选择正确类目（三级类目） 选择/判定 选择手机、手机线、耳机和耳麦、平板电脑、移动电源其中之一得1分，错误不得分
            if (categoryIds.contains(f.getCategory())) {
                grade[0].getAndAdd(1L);

            }
            // 01产品标题 填写正确的产品标题 填写/判定 选择颜值蓝音（YANZ SHOKZ）OpenRun Pro S810骨传导开放式蓝牙耳机、颜值微咖（YANZ
            // Vipcase）C200磁性无线便携式移动电源、颜值罗拉（YANZ ROLA） Apple MFi 认证闪电快速充电器线、颜值罗拉（YANZ ROLA)
            // Edge+(2024)、颜值罗拉（YANZ ROLA）Tab S9 FE 2023款平板电脑10.9英寸其中之一得1分，错误不得分
            if (productName.contains(f.getTitle())) {
                grade[0].getAndAdd(1L);
            }
            // 自定义属性 填写任务书里的产品属性（属性名称+数值） 填写 填写一个属性0.5分，最高不超过5分
            Long count = basicAttrMapper
                    .selectCount(new QueryWrapper<GoodsBasicAttrDO>().eq("goods_id", f.getId()).eq("deleted", 0));
            if (count >= 10) {
                grade[0].getAndAdd(5L);
            } else {
                grade[0].getAndAdd(count * 0.5);

            }
            // 7
            // 产品规格 填写任务书里的产品规格 填写 填写一个规格值0.5分，最高不超过2分
            // JSONArray list=JSONArray.parseArray(f.getGoodsSpec());
            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode jsonArray = null;
            try {
                jsonArray = objectMapper.readTree(f.getGoodsSpec());
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }

            if (jsonArray.isArray() && jsonArray.get(0).get(0).has("children")) {
                int childrenLength = jsonArray.get(0).get(0).get("children").size();
                if (childrenLength >= 4) {
                    grade[0].getAndAdd(2L);
                } else {
                    grade[0].getAndAdd(childrenLength * 0.5);
                }

            } else {
                System.out.println("未找到 \"children\" 属性或数组为空。");
            }
            // String s = JSONObject.toJSONString(list.get(0));
            // JSONObject parse = (JSONObject) JSONObject.parse(s);

            // 产品图片 上传6张图片 上传 上传一张图片0.5分，最高不超过3分
            if (!ObjectUtils.isEmpty(f.getImg())) {
                String[] split = f.getImg().split(",");
                if (split.length >= 6) {

                    grade[0].getAndAdd(3L);
                } else {
                    grade[0].getAndAdd(split.length * 0.5);

                }
            }
            // 计量单位 选择计量单位 选择/判定 选择台、副、条、个其中之一正确得1分，错误不得分
            if (f.getUnit() == 1 || f.getUnit() == 2 || f.getUnit() == 3 || f.getUnit() == 7) {

                grade[0].getAndAdd(1L);
            }
            // 销售方式 选择正确的销售方式 选择/判定 选择按件出售得1分，错误不得分
            if (f.getSaleType() == 1) {
                grade[0].getAndAdd(1L);

            }
            // 库存减扣方式 选择库存减扣方式 选择 选择付款减库存得1分
            if (f.getInventoryReduceType() == 2) {

                grade[0].getAndAdd(1L);
            }
            // 发货期 填写发货期 填写/判定 填写15天得1分，其他数字不得分
            if (f.getDeliveryDate() == 15) {

                grade[0].getAndAdd(1L);
            }
            // 产品描述 填写产品描述详情 填写 填写得1分，未填不得分
            if (!ObjectUtils.isEmpty(f.getDescription())) {
                grade[0].getAndAdd(1L);
            }
            // 重量（包装后） 填写重量 填写/判定 填写0.21、0.04、0.25、0.64其中之一得1分，小于/等于不得分
            if (!ObjectUtils.isEmpty(f.getWeight())) {
                if (f.getWeight().compareTo(BigDecimal.valueOf(0.21)) == 0
                        || f.getWeight().compareTo(BigDecimal.valueOf(0.04)) == 0
                        || f.getWeight().compareTo(BigDecimal.valueOf(0.25)) == 0
                        || f.getWeight().compareTo(BigDecimal.valueOf(0.64)) == 0)
                    grade[0].getAndAdd(1L);
            }
            // 尺寸（包装后） 填写尺寸（3个数都要填） 填写/判定
            // 填写18.6*10.2*6cm、28*74*9cm、12.85*9.54*1.96cm、25.43*16.58*1.96cm、24.6*16.58*2.35cm其中之一正确的数值得1分，小于/等于不得分
            if (!ObjectUtils.isEmpty(f.getSize())) {
                List<String> sizeList = Arrays.asList(f.getSize().split(","));
                if (sizeList.get(0).equals("18") && sizeList.get(1).equals("10") && sizeList.get(2).equals("9")) {
                    grade[0].getAndAdd(1L);
                }
                if (sizeList.get(0).equals("28") && sizeList.get(1).equals("8") && sizeList.get(2).equals("9")) {
                    grade[0].getAndAdd(1L);
                }
                if (sizeList.get(0).equals("12") && sizeList.get(1).equals("8") && sizeList.get(2).equals("4")) {
                    grade[0].getAndAdd(1L);
                }
                if (sizeList.get(0).equals("25") && sizeList.get(1).equals("12") && sizeList.get(2).equals("3")) {
                    grade[0].getAndAdd(1L);
                }
                if (sizeList.get(0).equals("24") && sizeList.get(1).equals("16") && sizeList.get(2).equals("3")) {
                    grade[0].getAndAdd(1L);
                }
            }
            // 产品运费模版 选择正确的产品运费模板 选择/判定 选择官方物流得1分，错误不得分
            AliExpFreightTemplateDO templateDO = aliExpFreightTemplateMapper.selectById(f.getFreightTemplateId());
            if (!ObjectUtils.isEmpty(templateDO)) {
                if (templateDO.getName().equals("官方物流模板")) {
                    grade[0].getAndAdd(1L);
                }
                if (templateDO.getFreightTemplateType() == 2) {
                    grade[0].getAndAdd(1L);
                }
            }

        });
        return (int) grade[0].get();
    }

    private Integer culSellerTemplate(List<AliExpFreightTemplateDO> infoDO) {
        double templateGrade = 0;
        // 判断官方物流还是自定义物流
        if (!ObjectUtils.isEmpty(infoDO) && infoDO.size() == 1) {
            if (!ObjectUtils.isEmpty(infoDO.get(0).getName()) && infoDO.get(0).getName().equals("官方物流模板")) {
                AliExpFreightTemplateDO infoDOs = infoDO.get(0);
                templateGrade = templateGrade + culTemplate(infoDOs);
            } else if (!ObjectUtils.isEmpty(infoDO.get(0).getName()) && infoDO.get(0).getName().equals("自定义物流模板")) {
                AliExpFreightTemplateDO infoDOs = infoDO.get(0);
                templateGrade = templateGrade + culTemplateOne(infoDOs);
            }
        } else {
            if (!ObjectUtils.isEmpty(infoDO.get(0).getName()) && infoDO.get(0).getName().equals("官方物流模板")) {
                AliExpFreightTemplateDO infoDOs = infoDO.get(0);
                templateGrade = templateGrade + culTemplate(infoDOs);
                if (infoDO.size() > 1) {
                    templateGrade = templateGrade + culTemplateOne(infoDO.get(1));
                }
            } else {
                AliExpFreightTemplateDO infoDOs = infoDO.get(0);
                if (infoDO.size() > 1) {
                    templateGrade = templateGrade + culTemplateOne(infoDOs);
                }
                templateGrade = templateGrade + culTemplate(infoDO.get(1));
            }
        }

        return (int) templateGrade;
    }

    private double culTemplateOne(AliExpFreightTemplateDO infoDOs) {
        double templateGrade = 0;
        // 物流模板名称 填写正确的物流模板名称 选择 填写官方物流模板得1分，错误/未填不得分
        if (!ObjectUtils.isEmpty(infoDOs.getName()) && "自定义物流模板".equals(infoDOs.getName())) {

            templateGrade = templateGrade + 1;
        }

        // 到达时间设置 设置官方物流模板到达时间 填写/选择 设置5-7得1分，错误/未填不得分
        if (!ObjectUtils.isEmpty(infoDOs.getArrivalDay())) {
            if (infoDOs.getArrivalDay() >= 5 && infoDOs.getArrivalDay() <= 7)
                templateGrade = templateGrade + 1;
        }

        // 运费设置 选择运费模式 选择/判定 选择标准运费得1分，错误不得分
        if (!ObjectUtils.isEmpty(infoDOs.getFreightPrice())
                && infoDOs.getFreightPrice().compareTo(new BigDecimal("12")) == 0) {
            templateGrade = templateGrade + 1;
        }
        return templateGrade;
    }

    private double culTemplate(AliExpFreightTemplateDO infoDOs) {
        double templateGrade = 0;
        // 物流模板名称 填写正确的物流模板名称 选择 填写官方物流模板得1分，错误/未填不得分
        if (!ObjectUtils.isEmpty(infoDOs.getName()) && "官方物流模板".equals(infoDOs.getName())) {
            templateGrade = templateGrade + 1;
        }
        // 到达时间设置 设置官方物流模板到达时间 填写/选择 设置5-7得1分，错误/未填不得分
        if (!ObjectUtils.isEmpty(infoDOs.getArrivalDay())) {
            if (infoDOs.getArrivalDay() >= 5 && infoDOs.getArrivalDay() <= 7)
                templateGrade = templateGrade + 1;
        }
        // 运费设置 选择运费模式 选择/判定 选择标准运费得1分，错误不得分
        if (!ObjectUtils.isEmpty(infoDOs.getFreightTemplateType()) && 1 == infoDOs.getFreightTemplateType()) {
            templateGrade = templateGrade + 1;
        }
        return templateGrade;
    }

    private Integer culSellerInfo(SellerInfoDO infoDO) {
        double sellInfoGrade = 0;
        // 任务一：完善账户信息
        // 公司全称（中） 填写公司全称（中）信息 填写/判定 填写颜值电子数码科技股份有限公司得1分，错误/未填不得分
        if (!ObjectUtils.isEmpty(infoDO.getCompanyCnhName()) && "颜值电子数码科技股份有限公司".equals(infoDO.getCompanyCnhName())) {
            sellInfoGrade = sellInfoGrade + 1;
        }

        // 公司全称（英） 填写公司全称（英）信息 填写/判定 填写YanZhi Electronic Digital Technology Co.,
        // Ltd得1分，错误/未填不得分
        if (!ObjectUtils.isEmpty(infoDO.getCompanyEngName())
                && "YanZhi Electronic Digital Technology Co., Ltd".equals(infoDO.getCompanyEngName())) {
            sellInfoGrade = sellInfoGrade + 1;
        }
        // 企业法人（中） 填写企业法人（中）信息 填写/判定 填写王小明得1分，错误/未填不得分
        if (!ObjectUtils.isEmpty(infoDO.getCompanyCnhLegalPerson())
                && "王小明".equals(infoDO.getCompanyCnhLegalPerson())) {
            sellInfoGrade = sellInfoGrade + 1;
        }
        // 企业法人（英） 填写企业法人（英）信息 填写/判定 填写WangXiaoMing得1分，错误/未填不得分
        if (!ObjectUtils.isEmpty(infoDO.getCompanyEngLegalPerson())
                && "WangXiaoMing".equals(infoDO.getCompanyEngLegalPerson())) {
            sellInfoGrade = sellInfoGrade + 1;
        }
        // 地址（中） 填写地址（中）信息 填写/判定 填写福建省厦门市湖里区湖里路22号得1分，错误/未填不得分
        if (!ObjectUtils.isEmpty(infoDO.getCompanyCnhAddress())
                && "福建省厦门市湖里区湖里路22号".equals(infoDO.getCompanyCnhAddress())) {
            sellInfoGrade = sellInfoGrade + 1;
        }
        // 地址（英） 填写地址（英）信息 填写/判定 填写No.22, Huli Road, Huli District, Xiamen City, Fujian
        // Province得1分，错误/未填不得分
        if (!ObjectUtils.isEmpty(infoDO.getCompanyEngAddress())
                && "No.22, Huli Road, Huli District, Xiamen City, Fujian Province"
                .equals(infoDO.getCompanyEngAddress())) {
            sellInfoGrade = sellInfoGrade + 1;
        }
        // 联系方式 填写联系方式信息 填写/判定 填写13225860120得1分，错误/未填不得分
        if (!ObjectUtils.isEmpty(infoDO.getTelephone()) && "13225860120".equals(infoDO.getTelephone())) {
            sellInfoGrade = sellInfoGrade + 1;
        }
        // 传真 填写传真信息 填写/判定 填写010-42333507得1分，错误/未填不得分
        if (!ObjectUtils.isEmpty(infoDO.getFax()) && "010-42333507".equals(infoDO.getFax())) {
            sellInfoGrade = sellInfoGrade + 1;
        }
        // Email 填写Email信息 填写/判定 填写yanzhi2024@gmail.com得1分，错误/未填不得分
        if (!ObjectUtils.isEmpty(infoDO.getEmail()) && "yanzhi2024@gmail.com".equals(infoDO.getEmail())) {
            sellInfoGrade = sellInfoGrade + 1;
        }

        // 店铺英文名字 填写店铺英文名字 填写/判定 填写YanZhi electronic digital technology得1分，错误/未填不得分
        if (!ObjectUtils.isEmpty(infoDO.getStoreEngName())
                && "YanZhi electronic digital technology".equals(infoDO.getStoreEngName())) {
            sellInfoGrade = sellInfoGrade + 1;
        }

        // 店铺标志 上传店铺标志 上传 上传得1分，未上传不得分
        if (!ObjectUtils.isEmpty(infoDO.getStoreLogoUrl())) {
            sellInfoGrade = sellInfoGrade + 1;
        }
        // 店铺推广语 填写推广语 填写 填写得1分，未填不得分
        if (!ObjectUtils.isEmpty(infoDO.getStoreAd())) {
            sellInfoGrade = sellInfoGrade + 1;
        }

        // 店铺介绍 填写店铺介绍 填写 填写得1分，未填不得分
        if (!ObjectUtils.isEmpty(infoDO.getStoreIntroduce())) {
            sellInfoGrade = sellInfoGrade + 1;
        }
        // 公司名称 填写公司名称 填写/判定 填写YanZhi Electronic Digital Technology Co., Ltd得1分，错误不得分
        if (!ObjectUtils.isEmpty(infoDO.getCompanyEngName())
                && "YanZhi Electronic Digital Technology Co., Ltd".equals(infoDO.getCompanyEngName())) {
            sellInfoGrade = sellInfoGrade + 1;
        }
        // 商业类型 填写商业类型 填写/判定 填写零售业得1分，错误不得分
        if (!ObjectUtils.isEmpty(infoDO.getCompanyBusinessType()) && "零售业".equals(infoDO.getCompanyBusinessType())) {
            sellInfoGrade = sellInfoGrade + 1;
        }
        // 创建时间 选择创建时间 选择/判定 选择2018-10-18得1分，错误不得分
        if (!ObjectUtils.isEmpty(infoDO.getCompanyCreateTime())) {
            String format = infoDO.getCompanyCreateTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            if (format.equals("2018-10-18"))
                sellInfoGrade = sellInfoGrade + 1;
        }

        // 注册地址 填写注册地址 填写/判定 填写福建省厦门市湖里区湖里路22号得1分，错误不得分
        if (!ObjectUtils.isEmpty(infoDO.getCompanyCnhAddress())
                && "福建省厦门市湖里区湖里路22号".equals(infoDO.getCompanyCnhAddress())) {
            sellInfoGrade = sellInfoGrade + 1;
        }
        // 公司规模 填写公司规模 填写 填写220人得1分，未填不得分
        if (!ObjectUtils.isEmpty(infoDO.getCompanyScale()) && "220人".equals(infoDO.getCompanyScale())) {
            sellInfoGrade = sellInfoGrade + 1;
        }
        // 产品关键词 填写产品关键词 填写 填写一个得0.5分，最高不超过3分
        if (!ObjectUtils.isEmpty(infoDO.getStoreBuyKeyword())) {
            String[] split = infoDO.getStoreBuyKeyword().split(",");
            if (split.length >= 6) {
                sellInfoGrade = sellInfoGrade + 3;

            } else {
                sellInfoGrade = sellInfoGrade + split.length * 0.5;

            }

        }
        // 店铺关键词 填写店铺关键词 填写 填写一个得0.5分，最高不超过3分
        if (!ObjectUtils.isEmpty(infoDO.getStoreSellKeyword())) {
            String[] split = infoDO.getStoreSellKeyword().split(",");
            if (split.length >= 6) {
                sellInfoGrade = sellInfoGrade + 3;
            } else {
                sellInfoGrade = sellInfoGrade + split.length * 0.5;
            }

        }
        // 横幅得分
        if (!ObjectUtils.isEmpty(infoDO.getStoreBannerUrl())) {
            sellInfoGrade = sellInfoGrade + 1;
        }
        return (int) sellInfoGrade;
    }

    private void culAxazonGrade(PlatformScoreDO createReqVO, Long uid) {
        // TODO: 2024/3/12 计算亚马逊
        BigDecimal allScore = this.getAllScore(uid,createReqVO);
        if (!ObjectUtils.isEmpty(allScore) && allScore.compareTo(BigDecimal.ZERO) > 0) {
            if (allScore.compareTo(BigDecimal.valueOf(100)) > 0) {
                createReqVO.setGrade(BigDecimal.valueOf(100));
            } else {
                createReqVO.setGrade(allScore);
            }
        } else {
            createReqVO.setGrade(BigDecimal.ZERO);
        }

    }

    private void culAxazonGrade1(PlatformScoreDO createReqVO, Long uid, SchedulesDO schedulesDO) {
        // TODO: 2024/3/12 计算亚马逊
        BigDecimal allScore = this.getAllScore1(uid, schedulesDO);
        if (!ObjectUtils.isEmpty(allScore) && allScore.compareTo(BigDecimal.ZERO) > 0) {
            if (allScore.compareTo(BigDecimal.valueOf(28)) > 0) {
                createReqVO.setGrade(BigDecimal.valueOf(28));
            } else {
                createReqVO.setGrade(allScore);
            }

        } else {
            createReqVO.setGrade(BigDecimal.ZERO);
        }

    }

    private BigDecimal getAllScore(Long uId,PlatformScoreDO createReqVO) {
//        Time.sleep(20000);
        String phone = adminUserMapper.selectById(uId).getUsername();
        // 获取当前赛程时间
        SchedulesDO times = schedulesMapper.getTimes(phone);

        // 获取当前卖家信息new QueryWrapperX<SellersDO>().eq("team_id",sellersMapper.selectTeamId(Long.valueOf(uid)))
        SellersDO amazonSellers = sellersMapper
                .selectOne(new QueryWrapperX<SellersDO>().eq("team_id",loginMapper.selectTeamId(uId)).orderByDesc("create_time").limitN(1));

        BigDecimal productGared = BigDecimal.ZERO;
        Integer shopGrade = 0;
        Integer addressGrade =0;
        Integer returnGrade = 0;
        Integer taxGaGrade = 0;
        Integer freightGrade = 0;
        Integer activityGrade = 0;
        if (!ObjectUtils.isEmpty(amazonSellers)) {
            // 商品分数 满分125
            productGared = productGared.add(getGS(amazonSellers.getId(), times.getStartTime(), times.getPendTime()));
            log.info("亚马逊商品分数：{}",productGared);
            // gs =
            // gs.add(getGS(amazonSellers.getId(),LocalDateTime.parse("2024-08-22T09:00:00"),LocalDateTime.parse("2024-08-23T09:00:00")));
            // 卖家信息 满分17
            shopGrade = sellersService.getScore(amazonSellers, times.getStartTime(), times.getPendTime());
            log.info("亚马逊买家信息分数：{}",shopGrade);
            // 地址信息分数 满分2分
            addressGrade = addressesService.bScore(amazonSellers.getId(), times.getStartTime(), times.getPendTime()) +addressesService.zcScore(amazonSellers.getId(), times.getStartTime(), times.getPendTime());
            log.info("亚马逊地址分数：{}",addressGrade);
            // 退货信息以及退货地址分数，满分8分
            returnGrade = addressesService.thScore(amazonSellers.getId(), times.getStartTime(), times.getPendTime()) +returnPolicyService.getRS(amazonSellers.getId(), times.getStartTime(), times.getPendTime());
            log.info("亚马逊退货分数：{}",returnGrade);
            // 税务信息满分4分
            taxGaGrade = taxInfoService.getTS(amazonSellers.getId(), times.getStartTime(), times.getPendTime());
            log.info("亚马逊税务分数：{}",taxGaGrade);
            // 运费模板满分11分
            freightGrade = freightTemplateService.getFreS(amazonSellers.getId(), times.getStartTime(), times.getPendTime());
            log.info("亚马逊运费分数：{}",freightGrade);
            // 广告和优惠券满分14分
            activityGrade = couponsService.getCS(amazonSellers.getId(), times.getStartTime(), times.getPendTime()) +advertisesService.getAS(amazonSellers.getId(), times.getStartTime(), times.getPendTime());
            log.info("亚马逊广告优惠券分数：{}",activityGrade);

        }
        createReqVO.setGradeDetail(shopGrade+addressGrade + "," + returnGrade +","+ taxGaGrade + ","+freightGrade +","+ activityGrade+","+productGared);
        BigDecimal totalScore = BigDecimal.valueOf(shopGrade + addressGrade + returnGrade + taxGaGrade + freightGrade + activityGrade )
                .add(productGared);

        BigDecimal num1 = new BigDecimal("100");
        BigDecimal num2 = new BigDecimal("181");
        return num1.divide(num2, 10, RoundingMode.HALF_UP).multiply(totalScore).setScale(2, RoundingMode.HALF_UP);
    }

    private BigDecimal getAllScore1(Long uId, SchedulesDO schedulesDO) {
        String phone = adminUserMapper.selectById(uId).getUsername();
        // 获取这个人的赛程时间
        // 获取当前卖家信息
        SellersDO amazonSellers = sellersMapper
                .selectOne(new QueryWrapperX<SellersDO>().eq("uid", uId).orderByDesc("create_time").limitN(1));
        // if (times==null ||amazonSellers==null){
        // throw exception(ErrorCodeConstants.NO_COUNT);
        // }
        // BigDecimal m6 = BigDecimal.valueOf(1.19).divide(BigDecimal.valueOf(8), 2,
        // RoundingMode.HALF_UP);

        BigDecimal gs = BigDecimal.ZERO;
        Integer score = 0;
        Integer integer2 = 0;
        Integer integer1 = 0;
        Integer integer = 0;
        Integer rs = 0;
        Integer ts = 0;
        Integer freS = 0;
        Integer cs = 0;
        Integer as = 0;
        if (!ObjectUtils.isEmpty(amazonSellers)) {
            // 商品分数 满分125
            gs = gs.add(getGS(amazonSellers.getId(), schedulesDO.getStartTime(), schedulesDO.getPendTime()));
            // 卖家信息 满分17
            score = sellersService.getScore(amazonSellers, schedulesDO.getStartTime(), schedulesDO.getPendTime());

            // 地址信息分数 满分2分
            integer2 = addressesService.bScore(amazonSellers.getId(), schedulesDO.getStartTime(),
                    schedulesDO.getPendTime());
            integer1 = addressesService.zcScore(amazonSellers.getId(), schedulesDO.getStartTime(),
                    schedulesDO.getPendTime());
            // 退货信息以及退货地址分数，满分8分
            integer = addressesService.thScore(amazonSellers.getId(), schedulesDO.getStartTime(),
                    schedulesDO.getPendTime());
            rs = returnPolicyService.getRS(amazonSellers.getId(), schedulesDO.getStartTime(),
                    schedulesDO.getPendTime());
            // 税务信息满分4分
            ts = taxInfoService.getTS(amazonSellers.getId(), schedulesDO.getStartTime(), schedulesDO.getPendTime());
            // 运费模板满分11分
            freS = freightTemplateService.getFreS(amazonSellers.getId(), schedulesDO.getStartTime(),
                    schedulesDO.getPendTime());
            // 广告和优惠券满分14分
            cs = couponsService.getCS(amazonSellers.getId(), schedulesDO.getStartTime(), schedulesDO.getPendTime());
            as = advertisesService.getAS(amazonSellers.getId(), schedulesDO.getStartTime(), schedulesDO.getPendTime());
        }

        BigDecimal totalScore = BigDecimal.valueOf(score + integer2 + integer1 + integer + rs + ts + freS + cs + as)
                .add(gs);
        // BigDecimal res = totalScore.multiply(m1).setScale(2, RoundingMode.HALF_UP);
        return totalScore.multiply(new BigDecimal(100).divide(new BigDecimal(28), 20, BigDecimal.ROUND_UP)).setScale(2,
                BigDecimal.ROUND_UP);
    }

    public BigDecimal getGS(Integer sellerId, LocalDateTime startTime, LocalDateTime endTime) {
        BigDecimal s = BigDecimal.ZERO;
        // 5个商品是满分
        List<GoodsDO> goodsDOList = goodsAmazonMapper
                .selectList(new LambdaQueryWrapperX<GoodsDO>().eq(GoodsDO::getSellerId, sellerId)
                        .between(GoodsDO::getCreateTime, startTime, endTime).orderByDesc(GoodsDO::getCreateTime)
                        .last(" limit 5"));
        if (goodsDOList.size() != 0) {
            // 每一个25分满分
            for (GoodsDO goodsDO : goodsDOList) {
                // 分类id
                if (isInFIDS(goodsDO.getCategoryId())) {
                    s = s.add(new BigDecimal(1));
                }
                // 产品名称
                if (isTitle(goodsDO.getTitle())) {
                    s = s.add(new BigDecimal(1));
                }
                // 品牌名称
                AttributesDO attributesDO = attributesMapper
                         .selectOne(new LambdaQueryWrapperX<AttributesDO>().eq(AttributesDO::getSpuId, goodsDO.getId())
                                .eq(AttributesDO::getIsCustom, 0).in(AttributesDO::getAttributeValue, NAME));
                if (attributesDO != null) {
                    s = s.add(new BigDecimal(1));
                }
                // 自定义属性个数分 满分5分
                List<AttributesDO> collect = attributesMapper.selectList(
                        new LambdaQueryWrapperX<AttributesDO>().eq(AttributesDO::getSpuId, goodsDO.getId()));
                if (collect.size() >= 10) {
                    s = s.add(new BigDecimal(5));
                }
                if (collect.size() > 0 && collect.size() < 10) {
                    BigDecimal bigDecimal = new BigDecimal("0.5").multiply(new BigDecimal(collect.size() - 1));
                    s = s.add(bigDecimal);
                }
                // 规格数量
                Long aLong = skusMapper
                        .selectCount(new LambdaQueryWrapperX<SkusDO>().eq(SkusDO::getGoodsId, goodsDO.getId()));
                if (aLong >= 5) {
                    s = s.add(new BigDecimal(5));
                }
                if (aLong > 0 && aLong < 5) {
                    BigDecimal bigDecimal = new BigDecimal("1").multiply(new BigDecimal(aLong));
                    s = s.add(bigDecimal);
                }
                Integer freightTemplateId = goodsDO.getFreightTemplateId();
                if (freightTemplateId != null) {

                    FreightTemplateDO freightTemplateDao = freightTemplateMapper.selectById(freightTemplateId);
                    if (freightTemplateDao != null) {
                        String title = freightTemplateDao.getTitle();
                        if (title != null) {
                            if ("中美小包".equals(title)) {
                                s = s.add(new BigDecimal(1));
                            }
                        }
                    }
                }

                if (goodsDO.getDeliveryDate() >= 0 && goodsDO.getDeliveryDate() <= 15) {
                    s = s.add(new BigDecimal(1));
                }
                if (goodsDO.getMaxOrderNum() == 1000) {
                    s = s.add(new BigDecimal(1));
                }
                if (goodsDO.getAgreement() == 1) {
                    s = s.add(new BigDecimal(1));
                }
                if (isInSize(goodsDO.getSize())) {
                    s = s.add(new BigDecimal(1));
                }
                if (isInWeight(goodsDO.getWeight())) {
                    s = s.add(new BigDecimal(1));
                }
                Long aLong1 = spuImagesMapper
                        .selectCount(new LambdaQueryWrapperX<SpuImagesDO>().eq(SpuImagesDO::getSpuId, goodsDO.getId()));
                if (aLong1 >= 6) {
                    s = s.add(new BigDecimal(6));
                }
                if (aLong1 > 0 && aLong1 < 6) {
                    BigDecimal bigDecimal = new BigDecimal("1").multiply(new BigDecimal(aLong1));
                    s = s.add(bigDecimal);
                }

            }

        }
        return s;
    }
    public static int getProductGrade(String category, String content) {
        try (CloseableHttpClient client = HttpClients.createDefault()) {
            HttpPost post = new HttpPost(OLLAMA_API_URL);
            post.setHeader("Content-Type", "application/json;charset=UTF-8");

            // 构建 Prompt 文本
            String prompt = String.format(
                    "你是一位资深的电商产品评审专家。请根据下列输入内容进行评价，并给出一个0到100之间的整数质量分数。注意：这是英文的考试。请只输出数字，不附带任何解释说明。产品类别：%s；输入类型：Title；内容：'%s'；评分：",
                    category, content
            );

            String json = String.format(
                    "{ \"model\": \"deepseek-r1\", \"prompt\": \"%s\", \"stream\": false }",
                    prompt.replace("\"", "\\\"")
            );

            StringEntity entity = new StringEntity(json, "UTF-8");
            post.setEntity(entity);

            try (CloseableHttpResponse response = client.execute(post)) {
                HttpEntity responseEntity = response.getEntity();
                String responseString = EntityUtils.toString(responseEntity, "UTF-8");

                // 打印原始 JSON 响应（调试用）
                System.out.println("原始响应：" + responseString);

                ObjectMapper objectMapper = new ObjectMapper();
                JsonNode rootNode = objectMapper.readTree(responseString);

                // 提取 response 字符串内容
                String rawResponse = rootNode.path("response").asText().trim();
                System.out.println("模型返回 response：" + rawResponse);

                // 用正则匹配最后一个数字（0~100 分）
                Pattern pattern = Pattern.compile("\\b\\d{1,3}\\b");
                Matcher matcher = pattern.matcher(rawResponse);

                int lastNumber = 0;
                while (matcher.find()) {
                    lastNumber = Integer.parseInt(matcher.group());
                }

                System.out.println("评分是：" + lastNumber);
                return lastNumber;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
    public static int getDescriptionGrade(String category, String description) {
        try (CloseableHttpClient client = HttpClients.createDefault()) {
            HttpPost post = new HttpPost(OLLAMA_API_URL);
            post.setHeader("Content-Type", "application/json;charset=UTF-8");

            // 构建 Prompt
            String prompt = String.format(
                    "你是一位资深的电商产品评审专家。请根据下列输入内容进行评价，现在是在进行电商比赛，你需要根据实际情况打分，并给出一个0到100之间的整数质量分数。" +
                            "注意：请只输出数字，不附带任何解释说明。" +
                            "产品类别：%s；输入类型：Description；内容：'%s'；评分：",
                    category, description
            );
            prompt = prompt.replaceAll("[\\r\\n]", " ");

            String json = String.format(
                    "{ \"model\": \"deepseek-r1\", \"prompt\": \"%s\", \"stream\": false }",
                    prompt.replace("\"", "\\\"")
            );

            StringEntity entity = new StringEntity(json, "UTF-8");
            post.setEntity(entity);

            try (CloseableHttpResponse response = client.execute(post)) {
                HttpEntity responseEntity = response.getEntity();
                String responseString = EntityUtils.toString(responseEntity, "UTF-8");

                System.out.println("原始响应：" + responseString);

                ObjectMapper objectMapper = new ObjectMapper();
                JsonNode rootNode = objectMapper.readTree(responseString);
                String rawResponse = rootNode.path("response").asText().trim();
                System.out.println("模型返回 response：" + rawResponse);

                Pattern pattern = Pattern.compile("\\b\\d{1,3}\\b");
                Matcher matcher = pattern.matcher(rawResponse);

                int lastNumber = 0;
                while (matcher.find()) {
                    lastNumber = Integer.parseInt(matcher.group());
                }

                System.out.println("评分是：" + lastNumber);
                return lastNumber;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
    /**
     * 尺寸是否符合
     *
     * @param size 尺寸
     * @return boolean
     */
    public static boolean isInSize(String size) {
        for (String s : SIZE) {
            if (s.equals(size)) {
                return true;
            }
        }
        return false;
    }

    /**
     * 产品名是否符合
     *
     * @param title 产品名
     * @return boolean
     */
    public static boolean isTitle(String title) {
        for (String product : PRODUCTS) {
            if (product.equals(title)) {
                return true;
            }
        }
        return false;
    }

    /**
     * 是否总量符合
     *
     * @param weight 重量
     * @return boolean
     */
    public static boolean isInWeight(BigDecimal weight) {
        if (weight == null) {
            return false; // 或者根据业务逻辑返回其他值
        }
        for (Integer fid : WEIGHT) {
            if (new BigDecimal(fid).compareTo(weight) == 0) {
                return true;
            }
        }
        return false;
    }

    /**
     * 是否分类id符合
     *
     * @param categoryId 分类id
     * @return boolean
     */
    public static boolean isInFIDS(Long categoryId) {
        for (Integer fid : FIDS) {
            if (fid.equals(categoryId.intValue())) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void updatePlatformScore(PlatformScoreSaveReqVO updateReqVO) {
        // 校验存在
        validatePlatformScoreExists(updateReqVO.getId());
        // 更新
        PlatformScoreDO updateObj = BeanUtils.toBean(updateReqVO, PlatformScoreDO.class);
        platformScoreMapper.updateById(updateObj);
        ScoreDO scoreDO = scoreMapper.selectOne(new QueryWrapper<ScoreDO>().eq("team_id", updateReqVO.getTeamId())
                .eq("schedule_id", updateReqVO.getScheduleId()));
        List<PlatformScoreDO> platformScoreDOS = platformScoreMapper.selectList(new QueryWrapper<PlatformScoreDO>()
                .eq("team_id", updateReqVO.getTeamId()).eq("schedule_id", updateReqVO.getScheduleId()));
        double asDouble = platformScoreDOS.stream().mapToInt(f -> f.getGrade().intValue()).average().getAsDouble();
        scoreDO.setMediaScore(new BigDecimal(asDouble));
        scoreDO.setTotalScore(new BigDecimal(asDouble));
        scoreMapper.updateById(scoreDO);

    }

    @Override
    public void deletePlatformScore(Integer id) {
        // 校验存在
        validatePlatformScoreExists(id);
        // 删除
        platformScoreMapper.deleteById(id);
    }

    private void validatePlatformScoreExists(Integer id) {
        if (platformScoreMapper.selectById(id) == null) {
            throw exception(PLATFORM_SCORE_NOT_EXISTS);
        }
    }

    @Override
    public PlatformScoreDO getPlatformScore(Integer id) {
        return platformScoreMapper.selectById(id);
    }

    @Override
    public PageResult<PlatformScoreDO> getPlatformScorePage(PlatformScorePageReqVO pageReqVO) {
        return platformScoreMapper.selectPage(pageReqVO);
    }

    @Override
    public Boolean updateStatus(PlatformScoreSaveReqVO createReqVO) {
        try {
            Integer teamId = createReqVO.getTeamId();
            Integer scheduleId = createReqVO.getScheduleId();
            BigDecimal decimal = this.culGrade(createReqVO, SecurityFrameworkUtils.getLoginUser().getId());
            platformScoreMapper.update(new UpdateWrapper<PlatformScoreDO>().set("status", 1)
                    .eq("schedule_id", scheduleId).eq("team_id", teamId));
            // 更新选品方案
            worksMapper.update(
                    new UpdateWrapper<WorksDO>().set("status", 1).eq("schedule_id", scheduleId).eq("team_id", teamId));
            // 更新基础模块总分数
            ScoreDO scoreDO = scoreMapper
                    .selectOne(new QueryWrapper<ScoreDO>().eq("schedule_id", scheduleId).eq("team_id", teamId));
            if (scoreDO != null) {
                scoreDO.setTotalScore(decimal.multiply(new BigDecimal("0.5")));
                scoreDO.setMediaScore(decimal.multiply(new BigDecimal("0.5")));
                scoreMapper.updateById(scoreDO);
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }

    }

    @Override
    public Boolean updateEvaluateAi(PlatformScoreSaveReqVO createReqVO) {
        try {
            this.culEvaluateAi(createReqVO, SecurityFrameworkUtils.getLoginUser().getId());
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private void culEvaluateAi(PlatformScoreSaveReqVO createReqVO, Long id) {
        List<PlatformScoreDO> scoreDOS = platformScoreMapper.selectList(new QueryWrapper<PlatformScoreDO>()
                .eq("deleted", 0).eq("team_id", createReqVO.getTeamId())
                .eq("schedule_id", createReqVO.getScheduleId()));

        // 如果评分列表为空，则返回 0
        if (scoreDOS.isEmpty()) {
            return;
        }
        if (!ObjectUtils.isEmpty(scoreDOS)) {
            scoreDOS.forEach(s -> {
                if (s.getType() == 0) {
                    // 计算亚马逊分数
                    this.culAxazonAI(s, id,createReqVO);
                } else if (s.getType() == 1) {
                    // 计算速卖通分数
                    this.culAliexpressAi(s, id);
                } else if (s.getType() == 2) {
                    // 计算shopee分数
                    // s.setGrade(new BigDecimal(42));
                    this.culShopeeAi(s,id,createReqVO);
                } else if (s.getType() == 4) {
                    // 计算OZON分数
                    this.culOzonAi(s);
                }
                platformScoreMapper.updateById(s);
            });
        }
    }

    private void culShopeeAi(PlatformScoreDO s,Long id,PlatformScoreSaveReqVO createReqVO) {
        int totalTitleScore = 0;
        int totalDescScore = 0;
        int totalImageScore = 0;
        int count = 0;
        LoginDO loginDO = loginMapper.selectOne(
                Wrappers.<LoginDO>lambdaQuery()
                        .eq(LoginDO::getTeamId, createReqVO.getTeamId())
                        .eq(LoginDO::getDeleted, false)
                        .eq(LoginDO::getScheduleId, createReqVO.getScheduleId())
                        .last("LIMIT 1"));
        List<ShopeeProductDO> shoppeeProducts = shopeeProductService.getShoppeeProducts(loginDO.getId());
        if (shoppeeProducts != null && !shoppeeProducts.isEmpty()) {
            for (ShopeeProductDO shoppeeProduct : shoppeeProducts){
                String category = getCategoryByMainProduct(shoppeeProduct.getProductName());
                int titleScore = getProductGrade(category, shoppeeProduct.getProductName());
                int descScore = getDescriptionGrade(category, shoppeeProduct.getProductDescript());
                try {
                    String imageUrls = shoppeeProduct.getProductImg(); // 原始字符串
                    String[] urlArray = imageUrls.split(",");

                    if (urlArray.length == 0) return;

                    String imageUrl = urlArray[0].trim();
                    byte[] imageBytes = downloadImageBytes(imageUrl);


                    // ✅ 使用 LLaVA 模型评分
                    int imgScore = getImageScore(imageBytes);
                    totalImageScore += imgScore;
                    totalTitleScore += titleScore;
                    totalDescScore += descScore;
                    count++;
                } catch (Exception e) {
                    e.printStackTrace();
                }

            }
        }

        double avgTitleScore = count > 0 ? (double) totalTitleScore / count : 0;
        double avgDescScore = count > 0 ? (double) totalDescScore / count : 0;
        double avgImgScore   = count > 0 ? (double) totalImageScore / count : 0;
        s.setTitleGrade(avgTitleScore);
        s.setDetailGrade(avgDescScore);
        s.setImgGrade(avgImgScore);
        s.setEvaluated(1);
    }

    private void culAliexpressAi(PlatformScoreDO s, Long id) {
        int totalTitleScore = 0;
        int totalDescScore = 0;
        int totalImageScore = 0;
        int count = 0;
        Long teamId = ozonLoginMapper.selectTeamId(id);
        List<AliExpGoodsDO> aliExpGoodsDOS = goodsMapper.selectList(new QueryWrapper<AliExpGoodsDO>()
                .eq("team_id", teamId).orderByDesc("create_time").last(" limit 5 "));
        if (!ObjectUtils.isEmpty(aliExpGoodsDOS)) {
            for (AliExpGoodsDO aliExpGoodsDO : aliExpGoodsDOS){
                String category = getCategoryByMainProduct(aliExpGoodsDO.getTitle());
                int titleScore = getProductGrade(category, aliExpGoodsDO.getTitle());
                int descScore = getDescriptionGrade(category, aliExpGoodsDO.getDescription());
                try {

                    String imageUrl = aliExpGoodsDO.getImg();
                    byte[] imageBytes = downloadImageBytes(imageUrl);

                    // ✅ 使用 LLaVA 模型评分
                    int imgScore = getImageScore(imageBytes);
                    totalImageScore += imgScore;
                    totalTitleScore += titleScore;
                    totalDescScore += descScore;
                    count++;
                } catch (Exception e) {
                    e.printStackTrace();
                }


            }
        }

        double avgTitleScore = count > 0 ? (double) totalTitleScore / count : 0;
        double avgDescScore = count > 0 ? (double) totalDescScore / count : 0;
        double avgImgScore   = count > 0 ? (double) totalImageScore / count : 0;
        s.setTitleGrade(avgTitleScore);
        s.setDetailGrade(avgDescScore);
        s.setImgGrade(avgImgScore);
        s.setEvaluated(1);
    }

    private void culOzonAi(PlatformScoreDO s) {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        Integer scheduleId = ozonLoginMapper.selectSellInfo(loginUser.getId());
        Long teamId = ozonLoginMapper.selectTeamId(loginUser.getId());

        List<ProductDO> productList = productMapper.selectList(
                new LambdaQueryWrapper<ProductDO>()
                        .eq(ProductDO::getStoreId, teamId)
                        .eq(ProductDO::getMatchId, scheduleId)
                        .orderByDesc(ProductDO::getCreateTime)
                        .last("limit 5")
        );

        int totalTitleScore = 0;
        int totalDescScore = 0;
        int totalImageScore = 0;
        int productCount = 0;
        int imageCount = 0;

        for (ProductDO product : productList) {
            String category = getCategoryByMainProduct(product.getName());
            int titleScore = getProductGrade(category, product.getName());
            int descScore = getDescriptionGrade(category, product.getInfo());

            totalTitleScore += titleScore;
            totalDescScore += descScore;
            productCount++;

            List<ProductDetailDO> headsetDetailDOS = productDetailMapper.selectList(
                    new LambdaQueryWrapper<ProductDetailDO>()
                            .eq(ProductDetailDO::getProductId, product.getId())
                            .orderByDesc(ProductDetailDO::getCreateTime)
                            .last("limit 5")
            );

            for (ProductDetailDO productDetail : headsetDetailDOS) {
                try {
                    String imageUrlJson = productDetail.getImgUrl();
                    List<String> urls = new ObjectMapper().readValue(imageUrlJson, new TypeReference<List<String>>() {});
                    String imageUrl = urls.get(0); // 获取第一个有效图片地址
                    byte[] imageBytes = downloadImageBytes(imageUrl);
                    int imgScore = getImageScore(imageBytes);

                    totalImageScore += imgScore;
                    imageCount++;
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        double avgTitleScore = productCount > 0 ? (double) totalTitleScore / productCount : 0;
        double avgDescScore  = productCount > 0 ? (double) totalDescScore / productCount : 0;
        double avgImgScore   = imageCount  > 0 ? (double) totalImageScore / imageCount  : 0;

        s.setTitleGrade(avgTitleScore);
        s.setDetailGrade(avgDescScore);
        s.setImgGrade(avgImgScore);
        s.setEvaluated(1);
    }

    private void culAxazonAI(PlatformScoreDO s, Long id,PlatformScoreSaveReqVO createReqVO) {
        int totalTitleScore = 0;
        int totalDescScore = 0;
        int totalImageScore = 0;
        int count = 0;
        int imageCount = 0;
        String phone = adminUserMapper.selectById(id).getUsername();
        // 获取当前赛程时间
        SchedulesDO times = schedulesMapper.selectById(createReqVO.getScheduleId());

        // 获取当前卖家信息new QueryWrapperX<SellersDO>().eq("team_id",sellersMapper.selectTeamId(Long.valueOf(uid)))
        SellersDO amazonSellers = sellersMapper
                .selectOne(new QueryWrapperX<SellersDO>().eq("team_id",loginMapper.selectTeamId(id)).orderByDesc("create_time").limitN(1));
        List<GoodsDO> goodsDOList = goodsAmazonMapper
                .selectList(new LambdaQueryWrapperX<GoodsDO>().eq(GoodsDO::getSellerId, amazonSellers.getId())
                        .between(GoodsDO::getCreateTime, times.getStartTime(), times.getEndTime()).orderByDesc(GoodsDO::getCreateTime)
                        .last(" limit 5"));
        if (!ObjectUtils.isEmpty(goodsDOList)) {
            for (GoodsDO product : goodsDOList) {
                String category = getCategoryByMainProduct(product.getTitle());
                int titleScore = getProductGrade(category, product.getTitle());
                List<SpuImagesDO> list = spuImagesMapper
                        .selectList(new LambdaQueryWrapperX<SpuImagesDO>().eq(SpuImagesDO::getSpuId, product.getId()));
                if (list.size() > 0){
                    for (SpuImagesDO productDetail : list) {
                        try {
                            String imageUrlJson = productDetail.getImgUrl();

                            byte[] imageBytes = downloadImageBytes(imageUrlJson);
                            int imgScore = getImageScore(imageBytes);

                            totalImageScore += imgScore;
                            imageCount++;
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
//                int descScore = getDescriptionGrade(category, product.g());
                totalTitleScore += titleScore;
//                totalDescScore += descScore;
                count++;
            }
        }
        double avgTitleScore = count > 0 ? (double) totalTitleScore / count : 0;
        double avgDescScore = count > 0 ? (double) totalDescScore / count : 0;
        double avgImgScore   = imageCount  > 0 ? (double) totalImageScore / imageCount  : 0;
        s.setTitleGrade(avgTitleScore);
        s.setDetailGrade(avgDescScore);
        s.setImgGrade(avgImgScore);
        s.setEvaluated(1);
    }
    public static byte[] downloadImageBytes(String imageUrl) throws Exception {
        URL url = new URL(imageUrl);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setConnectTimeout(5000);

        try (InputStream in = conn.getInputStream();
             ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            byte[] buffer = new byte[4096];
            int len;
            while ((len = in.read(buffer)) != -1) {
                out.write(buffer, 0, len);
            }
            return out.toByteArray();
        }
    }
    public static int getImageScore(byte[] imageBytes) {
        try (CloseableHttpClient client = HttpClients.createDefault()) {
            HttpPost post = new HttpPost("http://192.168.88.4:11434/api/generate");
            post.setHeader("Content-Type", "application/json");

            String base64 = Base64.getEncoder().encodeToString(imageBytes);
            String prompt = "你是一位电商平台的资深视觉审核专家，请对下图商品图片的质量进行评分。评分范围是 0 到 100，评分标准包括清晰度、美观度、背景是否干净。请**只返回最终的综合评分数字，不需要解释、分析、标点、单位或文字说明，只输出一个整数。**";


            String json = String.format(
                    "{ \"model\": \"llava:13b\", \"prompt\": \"%s\", \"images\": [\"%s\"], \"stream\": false }",
                    prompt.replace("\"", "\\\""), base64
            );

            StringEntity entity = new StringEntity(json, "UTF-8");
            post.setEntity(entity);

            try (CloseableHttpResponse response = client.execute(post)) {
                String responseString = EntityUtils.toString(response.getEntity(), "UTF-8");
                JsonNode rootNode = new ObjectMapper().readTree(responseString);
                String rawResponse = rootNode.path("response").asText().trim();

                // 提取评分数字
                Pattern pattern = Pattern.compile("\\b\\d{1,3}\\b");
                Matcher matcher = pattern.matcher(rawResponse);
                int lastNumber = 0;
                while (matcher.find()) {
                    lastNumber = Integer.parseInt(matcher.group());
                }

                System.out.println("模型原始响应：" + rawResponse);
                return lastNumber;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

}