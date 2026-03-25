package com.srwasu.module.tiktok.service.product;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
import com.srwasu.module.infra.api.file.FileApi;
import com.srwasu.module.race.dal.dataobject.teammenbers.TeamMenbersDO;
import com.srwasu.module.race.dal.dataobject.worksgrade.WorksGradeDO;
import com.srwasu.module.race.dal.mysql.teammenbers.TeamMenbersMapper;
import com.srwasu.module.race.dal.mysql.worksgrade.WorksGradeMapper;
import com.srwasu.module.system.api.user.AdminUserApi;
import com.srwasu.module.system.api.user.dto.AdminUserRespDTO;
import com.srwasu.module.system.dal.mysql.permission.RoleMapper;
import com.srwasu.module.system.dal.mysql.permission.UserRoleMapper;
import com.srwasu.module.tiktok.controller.admin.product.vo.TikTokProductPageReqVO;
import com.srwasu.module.tiktok.controller.admin.product.vo.TikTokProductRespVO;
import com.srwasu.module.tiktok.controller.admin.product.vo.TikTokProductSaveReqVO;
import com.srwasu.module.tiktok.controller.admin.productsku.vo.TikTokProductSkuRespVO;
import com.srwasu.module.tiktok.controller.admin.productspec.vo.TikTokProductSpecRespVO;
import com.srwasu.module.tiktok.controller.admin.productspecdetail.vo.TikTokProductSpecDetailRespVO;
import com.srwasu.module.tiktok.dal.dataobject.orders.TiktokOrdersDO;
import com.srwasu.module.tiktok.dal.dataobject.product.TikTokProductDO;
import com.srwasu.module.tiktok.dal.dataobject.productsku.TikTokProductSkuDO;
import com.srwasu.module.tiktok.dal.dataobject.productspec.TikTokProductSpecDO;
import com.srwasu.module.tiktok.dal.dataobject.productspecdetail.TikTokProductSpecDetailDO;
import com.srwasu.module.tiktok.dal.dataobject.sellers.TiktokSellersDO;
import com.srwasu.module.tiktok.dal.mysql.orders.TiktokOrdersMapper;
import com.srwasu.module.tiktok.dal.mysql.product.TikTokProductMapper;
import com.srwasu.module.tiktok.dal.mysql.productcategorybrand.TikTokProductCategoryBrandMapper;
import com.srwasu.module.tiktok.dal.mysql.productimgref.TikTokProductImgRefMapper;
import com.srwasu.module.tiktok.dal.mysql.productsku.TikTokProductSkuMapper;
import com.srwasu.module.tiktok.dal.mysql.productspec.TikTokProductSpecMapper;
import com.srwasu.module.tiktok.dal.mysql.productspecdetail.TikTokProductSpecDetailMapper;
import com.srwasu.module.tiktok.dal.mysql.sellers.TiktokSellersMapper;
import com.srwasu.module.tiktok.enums.ErrorCodeConstants;
import com.srwasu.module.tiktok.service.sellers.TiktokSellersService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * 商品 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
@Slf4j
public class TikTokProductServiceImpl implements TikTokProductService {

    @Resource
    private TikTokProductMapper productMapper;
    @Resource
    private TikTokProductCategoryBrandMapper brandMapper;
    @Resource
    private AdminUserApi adminUserApi;
    @Resource
    private TikTokProductImgRefMapper imgRefMapper;
    @Resource
    private TikTokProductSpecMapper productSpecMapper;
    @Resource
    private TikTokProductSpecDetailMapper specDetailMapper;
    @Resource
    private TikTokProductSkuMapper skuMapper;
    @Resource
    private FileApi fileApi;

    @Resource
    private UserRoleMapper userRoleMapper;
    @Resource
    private TiktokOrdersMapper tiktokOrdersMapper;
    @Resource
    private TiktokSellersService tiktokSellersService;
    @Resource
    private RoleMapper roleMapper;
    @Resource
    private WorksGradeMapper worksGradeMapper;
    @Resource
    private TeamMenbersMapper teamMenbersMapper;
    @Resource
    private TiktokSellersMapper tiktokSellersMapper;


    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createProduct(TikTokProductSaveReqVO createReqVO) {
        AdminUserRespDTO currentUser = adminUserApi.getUser(SecurityFrameworkUtils.getLoginUserId());
        //当前seller信息
//        TiktokSellersDO seller = tiktokSellersService.getSellerId();
//        String brand = createReqVO.getBrand();
        // 插入
        TikTokProductDO product = BeanUtils.toBean(createReqVO, TikTokProductDO.class);
        String imgs = String.join(",", createReqVO.getImgList());
        product.setProductImages(imgs);
        product.setCreator(currentUser.getId().toString());
        product.setCreateName(currentUser.getNickname());
        productMapper.insert(product);
//        // 品牌相关处理逻辑
//        Long brandCount = brandMapper.selectCount(Wrappers.<TikTokProductCategoryBrandDO>lambdaQuery().eq(TikTokProductCategoryBrandDO::getCategoryId, createReqVO.getProductCategory()).eq(TikTokProductCategoryBrandDO::getBrandName, brand));
//        if (brandCount.equals(Long.valueOf(0))) {
//            TikTokProductCategoryBrandDO brandDO = new TikTokProductCategoryBrandDO();
//            brandDO.setCategoryId(createReqVO.getProductCategory());
//            brandDO.setBrandName(brand);
//            brandDO.setCreator(currentUser.getId().toString());
//            brandDO.setCreateName(currentUser.getNickname());
//            brandMapper.insert(brandDO);
//        }
        // 商品关联图片处理逻辑
//        List<String> imgList = createReqVO.getImgList();
//        if (CollectionUtils.isNotEmpty(imgList)) {
//            List<TikTokProductImgRefDO> imgRefDOList = imgList.stream().map(id -> {
//                TikTokProductImgRefDO item = new TikTokProductImgRefDO();
//                item.setFileId(Long.valueOf(id));
//                item.setProductId(product.getId());
//                item.setCreator(currentUser.getId().toString());
//                item.setCreateName(currentUser.getNickname());
//                return item;
//            }).collect(Collectors.toList());
//            imgRefMapper.insertBatch(imgRefDOList);
//        }
        // 商品规格处理逻辑
//        List<TikTokProductSpecSaveReqVO> specList = createReqVO.getSpecList();
//        if (CollectionUtils.isNotEmpty(specList)) {
//            specList.forEach(item -> {
//                TikTokProductSpecDO specDO = BeanUtils.toBean(item, TikTokProductSpecDO.class);
//                specDO.setProductId(product.getId());
//                specDO.setCreator(currentUser.getId().toString());
//                specDO.setCreateName(currentUser.getNickname());
//                productSpecMapper.insert(specDO);
//                // 规格明细处理逻辑
//                List<TikTokProductSpecDetailSaveReqVO> specDetailList = item.getSpecDetailList();
//                List<TikTokProductSpecDetailDO> specDetailDOS = BeanUtils.toBean(specDetailList, TikTokProductSpecDetailDO.class);
//                specDetailDOS.forEach(detail -> {
//                    detail.setSpecId(specDO.getId());
//                    detail.setProductId(product.getId());
//                    detail.setCreator(currentUser.getId().toString());
//                    detail.setCreateName(currentUser.getNickname());
//                });
//                specDetailMapper.insertBatch(specDetailDOS);
//            });
//        }
//        // 规格组合SKU处理逻辑
//        List<TikTokProductSkuSaveReqVO> skuList = createReqVO.getSkuList();
//        if (CollectionUtils.isNotEmpty(skuList)) {
//            List<TikTokProductSkuDO> skuDOList = BeanUtils.toBean(skuList, TikTokProductSkuDO.class);
//            skuDOList.forEach(item -> {
//                item.setProductId(product.getId());
//                item.setCreator(currentUser.getId().toString());
//                item.setCreateName(currentUser.getNickname());
//            });
//            skuMapper.insertBatch(skuDOList);
//        }
        //订单创建
        TiktokOrdersDO ordersDO=new TiktokOrdersDO();
        ordersDO.setProductId(Math.toIntExact(product.getId()));
        ordersDO.setOwner("买家1号");
        ordersDO.setStatus(0);
        ordersDO.setSellerId(product.getSellerId());
        ordersDO.setOrderNumber(number());
        ordersDO.setCreator(String.valueOf(SecurityFrameworkUtils.getLoginUserId()));
        tiktokOrdersMapper.insert(ordersDO);
        //取消和退货
        TiktokOrdersDO ordersDO1=new TiktokOrdersDO();
        ordersDO1.setProductId(Math.toIntExact(product.getId()));
        ordersDO1.setOrderNumber(number());
        ordersDO1.setSellerId(product.getSellerId());
        ordersDO1.setOwner("买家1号");
        ordersDO1.setStatus(1);
        ordersDO1.setCancelFlag(0);
        ordersDO1.setReason("Order created by mistake");
        tiktokOrdersMapper.insert(ordersDO1);
        TiktokOrdersDO ordersDO2=new TiktokOrdersDO();
        ordersDO2.setSellerId(product.getSellerId());
        ordersDO2.setOrderNumber(number());
        ordersDO2.setProductId(Math.toIntExact(product.getId()));
        ordersDO2.setOwner("买家1号");
        ordersDO2.setReturnFlag(0);
        ordersDO2.setStatus(2);
        ordersDO2.setReason("Product is defective or doesn't work");
        tiktokOrdersMapper.insert(ordersDO2);
        // 返回
        return product.getId();
    }
    public String number() {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();

        sb.append(1); // 开头从1开始
        for (int i = 1; i < 18; i++) {
            sb.append(random.nextInt(10)); // 生成随机数字
        }
        return sb.toString();
    }

    @Override
    public void updateProduct(TikTokProductSaveReqVO updateReqVO) {
        // 校验存在
        validateProductExists(updateReqVO.getId());
        String imgs = String.join(",", Optional.ofNullable(updateReqVO.getImgList()).orElse(new ArrayList<>())).toString();
        // 更新
        TikTokProductDO updateObj = BeanUtils.toBean(updateReqVO, TikTokProductDO.class);

        updateObj.setProductImages(imgs);

        productMapper.updateById(updateObj);

//        AdminUserRespDTO currentUser = adminUserApi.getUser(SecurityFrameworkUtils.getLoginUserId());
//        String brand = updateReqVO.getBrand();
//        Long brandCount = brandMapper.selectCount(Wrappers.<TikTokProductCategoryBrandDO>lambdaQuery().eq(TikTokProductCategoryBrandDO::getCategoryId, updateReqVO.getProductCategory()).eq(TikTokProductCategoryBrandDO::getBrandName, brand));
//        if (brandCount.equals(Long.valueOf(0))) {
//            TikTokProductCategoryBrandDO brandDO = new TikTokProductCategoryBrandDO();
//            brandDO.setCategoryId(updateReqVO.getProductCategory());
//            brandDO.setBrandName(brand);
//            brandDO.setCreator(currentUser.getId().toString());
//            brandDO.setCreateName(currentUser.getNickname());
//            brandMapper.insert(brandDO);
//        }
//
//        // 商品关联图片处理逻辑
//        List<String> imgList = updateReqVO.getImgList();
//        if (CollectionUtils.isNotEmpty(imgList)) {
//            imgRefMapper.delete(Wrappers.<TikTokProductImgRefDO>lambdaQuery().eq(TikTokProductImgRefDO::getProductId, updateObj.getId()));
//            List<TikTokProductImgRefDO> imgRefDOList = imgList.stream().map(id -> {
//                TikTokProductImgRefDO item = new TikTokProductImgRefDO();
//                item.setFileId(Long.valueOf(id));
//                item.setProductId(updateObj.getId());
//                item.setCreator(currentUser.getId().toString());
//                item.setCreateName(currentUser.getNickname());
//                return item;
//            }).collect(Collectors.toList());
//            imgRefMapper.insertBatch(imgRefDOList);
//        }
//        // 商品规格处理逻辑
//        List<TikTokProductSpecSaveReqVO> specList = updateReqVO.getSpecList();
//        if (CollectionUtils.isNotEmpty(specList)) {
//            productSpecMapper.delete(Wrappers.<TikTokProductSpecDO>lambdaQuery().eq(TikTokProductSpecDO::getProductId, updateObj.getId()));
//            specList.forEach(item -> {
//                TikTokProductSpecDO specDO = BeanUtils.toBean(item, TikTokProductSpecDO.class);
//                specDO.setCreator(currentUser.getId().toString());
//                specDO.setProductId(updateObj.getId());
//                specDO.setCreateName(currentUser.getNickname());
//                productSpecMapper.insert(specDO);
//                // 规格明细处理逻辑
//                List<TikTokProductSpecDetailSaveReqVO> specDetailList = item.getSpecDetailList();
//                if (CollectionUtils.isNotEmpty(specDetailList)) {
//                    specDetailMapper.delete(Wrappers.<TikTokProductSpecDetailDO>lambdaQuery().eq(TikTokProductSpecDetailDO::getProductId, updateObj.getId()));
//                    List<TikTokProductSpecDetailDO> specDetailDOS = BeanUtils.toBean(specDetailList, TikTokProductSpecDetailDO.class);
//                    specDetailDOS.forEach(detail -> {
//                        detail.setSpecId(specDO.getId());
//                        detail.setCreator(currentUser.getId().toString());
//                        detail.setProductId(updateObj.getId());
//                        detail.setCreateName(currentUser.getNickname());
//                    });
//                    specDetailMapper.insertBatch(specDetailDOS);
//                }
//            });
//        }
//        // 规格组合SKU处理逻辑
//        List<TikTokProductSkuSaveReqVO> skuList = updateReqVO.getSkuList();
//        if (CollectionUtils.isNotEmpty(skuList)) {
//            skuMapper.delete(Wrappers.<TikTokProductSkuDO>lambdaQuery().eq(TikTokProductSkuDO::getProductId, updateObj.getId()));
//            List<TikTokProductSkuDO> skuDOList = BeanUtils.toBean(skuList, TikTokProductSkuDO.class);
//            skuDOList.forEach(item -> {
//                item.setCreator(currentUser.getId().toString());
//                item.setCreateName(currentUser.getNickname());
//                item.setProductId(updateObj.getId());
//            });
//            skuMapper.insertBatch(skuDOList);
//        }
    }

    @Override
    public void deleteProduct(Long id) {
        // 校验存在
        validateProductExists(id);
        // 删除
        productMapper.deleteById(id);
    }

    private void validateProductExists(Long id) {
        if (productMapper.selectById(id) == null) {
            throw exception(ErrorCodeConstants.TIKTOK_PRODUCT_NOT_EXISTS);
        }
    }

    @Override
    public TikTokProductRespVO getProduct(Long id) {
        TikTokProductDO product = productMapper.selectById(id);
        TikTokProductRespVO productRespVO = BeanUtils.toBean(product, TikTokProductRespVO.class);

  //      List<TikTokProductImgRefDO> tikTokProductImgRefDOS = imgRefMapper.selectList(Wrappers.<TikTokProductImgRefDO>lambdaQuery().eq(TikTokProductImgRefDO::getProductId, product.getId()));
//        List<TikTokProductImgRefRespVO> imgRefRespVOList = BeanUtils.toBean(tikTokProductImgRefDOS, TikTokProductImgRefRespVO.class);
//        imgRefRespVOList.forEach(item -> {
//            try {
//                FileRespDTO file = fileApi.getFileById(item.getFileId());
//                item.setFileUrl(file.getUrl());
//            } catch (Exception e) {
//                log.error("文件不存在，文件ID:{}", item.getFileId());
//            }
//        });
        //productRespVO.setImgList(imgRefRespVOList);
        List<TikTokProductSkuDO> tikTokProductSkuDOS = skuMapper.selectList(Wrappers.<TikTokProductSkuDO>lambdaQuery().eq(TikTokProductSkuDO::getProductId, product.getId()));
        productRespVO.setSkuList(BeanUtils.toBean(tikTokProductSkuDOS, TikTokProductSkuRespVO.class));
        List<TikTokProductSpecDO> tikTokProductSpecDOS = productSpecMapper.selectList(Wrappers.<TikTokProductSpecDO>lambdaQuery().eq(TikTokProductSpecDO::getProductId, product.getId()));
        List<TikTokProductSpecRespVO> specRespVOList = BeanUtils.toBean(tikTokProductSpecDOS, TikTokProductSpecRespVO.class);
        specRespVOList.forEach(item -> {
            List<TikTokProductSpecDetailDO> tikTokProductSpecDetailDOS = specDetailMapper.selectList(Wrappers.<TikTokProductSpecDetailDO>lambdaQuery().eq(TikTokProductSpecDetailDO::getSpecId, item.getId()));
            item.setSpecDetailList(BeanUtils.toBean(tikTokProductSpecDetailDOS, TikTokProductSpecDetailRespVO.class));
        });
        productRespVO.setSpecList(specRespVOList);
        return productRespVO;
    }

    @Override
    public PageResult<TikTokProductDO> getProductPage(TikTokProductPageReqVO pageReqVO) {
//        List<UserRoleDO> userRole = userRoleMapper.selectList("user_id", pageReqVO.getCreator());
//        List<Long> ids = userRole.stream().map(UserRoleDO::getRoleId).collect(Collectors.toList());
//        List<RoleDO> roleDO = roleMapper.selectList("id", ids);
//        roleDO.stream().forEach(f->{
//            if (f.getCode().equals("super_admin")){
//                pageReqVO.setCreator(null);
//            }
//        });
//        TiktokSellersDO sellerId = tiktokSellersService.getSellerId();
//        pageReqVO.setSellerId(sellerId.getId());
        return productMapper.selectPage(pageReqVO);
    }
    @Override
    public PageResult<TikTokProductDO> getProductPageByWorkId(TikTokProductPageReqVO pageReqVO) {
        Integer workGid = pageReqVO.getWorkGid();

        WorksGradeDO worksGradeDO = worksGradeMapper.selectById(workGid);
        if (worksGradeDO!=null){
            //获得团队id
            Integer teamId = worksGradeDO.getTeamId();
            TeamMenbersDO teamMenbersDO = teamMenbersMapper.selectOne(new LambdaQueryWrapperX<TeamMenbersDO>().eq(TeamMenbersDO::getTid, teamId).orderByDesc(TeamMenbersDO::getCreateTime).last(" limit 1"));
            //获得uid
            Integer uid = teamMenbersDO.getUid();
            TiktokSellersDO tiktokSellersDO=null;
            tiktokSellersDO = tiktokSellersMapper.selectOne(new LambdaQueryWrapperX<TiktokSellersDO>().eq(TiktokSellersDO::getUid, uid)
                    .orderByDesc(TiktokSellersDO::getCreateTime)
                    .last(" limit 1"));
            pageReqVO.setCreator(uid);
            if (tiktokSellersDO!=null){
            pageReqVO.setSellerId(tiktokSellersDO.getId());
            }

            return productMapper.selectPage(pageReqVO);
        }else {
            return new PageResult<>(null);
        }


    }

}