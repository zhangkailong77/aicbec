package com.srwasu.module.amazon.service.goods;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.query.QueryWrapperX;
import com.srwasu.framework.mybatis.core.util.MyBatisUtils;
import com.srwasu.module.amazon.controller.admin.attributes.vo.AttributesSaveReqVO;
import com.srwasu.module.amazon.controller.admin.goods.vo.GoodsPageReqVO;
import com.srwasu.module.amazon.controller.admin.goods.vo.GoodsRespVO;
import com.srwasu.module.amazon.controller.admin.goods.vo.GoodsSaveReqVO;
import com.srwasu.module.amazon.controller.admin.skus.vo.SkusRespVO;
import com.srwasu.module.amazon.controller.admin.skus.vo.SkusSaveReqVO;
import com.srwasu.module.amazon.controller.admin.spuimages.vo.SpuImagesRespVO;
import com.srwasu.module.amazon.controller.admin.spuimages.vo.SpuImagesSaveReqVO;
import com.srwasu.module.amazon.dal.dataobject.attributes.AttributesDO;
import com.srwasu.module.amazon.dal.dataobject.goods.GoodsDO;
import com.srwasu.module.amazon.dal.dataobject.sellers.SellersDO;
import com.srwasu.module.amazon.dal.dataobject.skus.SkusDO;
import com.srwasu.module.amazon.dal.dataobject.spuimages.SpuImagesDO;
import com.srwasu.module.amazon.dal.mysql.attributes.AttributesMapper;
import com.srwasu.module.amazon.dal.mysql.goods.GoodsMapper;
import com.srwasu.module.amazon.dal.mysql.sellers.SellersMapper;
import com.srwasu.module.amazon.dal.mysql.skus.SkusMapper;
import com.srwasu.module.amazon.dal.mysql.spuimages.SpuImagesMapper;
import com.srwasu.module.amazon.service.sellers.SellersService;
import org.apache.poi.ss.formula.functions.T;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

import java.math.BigDecimal;
import java.sql.Time;
import java.util.Date;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.amazon.enums.ErrorCodeConstants.GOODS_NOT_EXISTS;

/**
 * 亚马逊库存商品 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class GoodsServiceImpl implements GoodsService {

    @Resource
    private GoodsMapper goodsMapper;
    @Resource
    private SkusMapper skusMapper;
    @Resource
    private SpuImagesMapper spuImagesMapper;
    @Resource
    private AttributesMapper attributesMapper;
    @Resource
    private SellersMapper sellersMapper;

    @Override
    public Long createGoods(GoodsSaveReqVO createReqVO) {
        // 插入
        GoodsDO goods = BeanUtils.toBean(createReqVO, GoodsDO.class);
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 18; i++) {
            int digit = random.nextInt(10);
            sb.append(digit);
        }

        List<SkusSaveReqVO> ymxSkuList = createReqVO.getYmxSkuList();
        //填充商品编号
        goods.setSpuNumber(sb.toString());
        // 获取最大价格
        BigDecimal maxPrice = ymxSkuList.stream()
                .map(SkusSaveReqVO::getPrice)
                .max(BigDecimal::compareTo)
                .orElse(BigDecimal.ZERO);

        // 获取最小价格
        BigDecimal minPrice = ymxSkuList.stream()
                .map(SkusSaveReqVO::getPrice)
                .min(BigDecimal::compareTo)
                .orElse(BigDecimal.ZERO);

        // 获取总库存容量
        Long totalStock = ymxSkuList.stream()
                .mapToLong(SkusSaveReqVO::getStock)
                .sum();
        goods.setGoodsStatus(1);
        goods.setMaxPrice(maxPrice);
        goods.setMinPrice(minPrice);
        goods.setStock(totalStock);
        //添加商品
        goodsMapper.insert(goods);

        Long goodsId = goods.getId();
        //规格插入
        List<SkusDO> skusDOList = ymxSkuList.stream()
                .map(skusSaveReqVO -> {
                    SkusDO skusDO = BeanUtils.toBean(skusSaveReqVO, SkusDO.class);
                    skusDO.setGoodsId(Math.toIntExact(goodsId)); // 添加 goods_id 属性值
                    return skusDO;
                })
                .collect(Collectors.toList());
        skusMapper.insertBatch(skusDOList);
        //图片插入
        List<SpuImagesSaveReqVO> spuImgsList = createReqVO.getSpuImgsList();

        List<SpuImagesDO> spuImagesList = spuImgsList.stream()
                .map(spuImagesSaveReqVO -> {
                    SpuImagesDO spuImagesDO = BeanUtils.toBean(spuImagesSaveReqVO, SpuImagesDO.class);
                    spuImagesDO.setSpuId(Math.toIntExact(goodsId));
                    return spuImagesDO;
                })
                .collect(Collectors.toList());
        spuImagesMapper.insertBatch(spuImagesList);
        //自定义属性插入
        List<AttributesSaveReqVO> spuAttributeList = createReqVO.getSpuAttributeList();
        List<AttributesDO> attributesList = spuAttributeList.stream()
                .map(attributesSaveReqVO -> {
                    AttributesDO attributesDO = BeanUtils.toBean(attributesSaveReqVO, AttributesDO.class);
                    attributesDO.setSpuId(Math.toIntExact(goodsId));
                    return attributesDO;
                })
                .collect(Collectors.toList());
        attributesMapper.insertBatch(attributesList);
        // 返回
        return goodsId;
    }

    @Override
    public void updateGoods(GoodsSaveReqVO updateReqVO) {
        // 校验存在
        validateGoodsExists(updateReqVO.getId());
        // 更新
        GoodsDO goodsDO = BeanUtils.toBean(updateReqVO, GoodsDO.class);

        List<SkusSaveReqVO> ymxSkuList = updateReqVO.getYmxSkuList();
        // 获取最大价格
        BigDecimal maxPrice = ymxSkuList.stream()
                .map(SkusSaveReqVO::getPrice)
                .max(BigDecimal::compareTo)
                .orElse(BigDecimal.ZERO);

        // 获取最小价格
        BigDecimal minPrice = ymxSkuList.stream()
                .map(SkusSaveReqVO::getPrice)
                .min(BigDecimal::compareTo)
                .orElse(BigDecimal.ZERO);

        // 获取总库存容量
        Long totalStock = ymxSkuList.stream()
                .mapToLong(SkusSaveReqVO::getStock)
                .sum();
        goodsDO.setMaxPrice(maxPrice);
        goodsDO.setMinPrice(minPrice);
        goodsDO.setStock(totalStock);
        goodsDO.setUpdateTime(new Date());
        //商品信息修改
        goodsMapper.updateById(goodsDO);
        //替换规格列表
        skusMapper.delete(new LambdaQueryWrapperX<SkusDO>().eq(SkusDO::getGoodsId, updateReqVO.getId()));
        List<SkusDO> skusDOList = ymxSkuList.stream()
                .map(skusSaveReqVO -> {
                    SkusDO skusDO=BeanUtils.toBean(skusSaveReqVO,SkusDO.class);
                    skusDO.setUpdateTime(new Date());
                    skusDO.setGoodsId(Math.toIntExact(updateReqVO.getId()));
                    return skusDO;
                })
                .collect(Collectors.toList());
        skusMapper.insertBatch(skusDOList);

        //图片修改
        if (updateReqVO.getSpuImgsList()!=null){
            List<SpuImagesDO> spuImagesList = updateReqVO.getSpuImgsList().stream()
                    .map(spuImagesSaveReqVO -> {
                        SpuImagesDO spuImagesDO = BeanUtils.toBean(spuImagesSaveReqVO, SpuImagesDO.class);
                        spuImagesDO.setSpuId(Math.toIntExact(updateReqVO.getId()));
                        spuImagesDO.setUpdateTime(new Date());
                        return spuImagesDO;
                    }).collect(Collectors.toList());
            spuImagesMapper.updateBatch(spuImagesList);
        }
    }

    @Override
    public void updateAgreement(Long id) {

        validateGoodsExists(id);
        //修改送货类型，改为卖家自送
        GoodsDO goodsDO = new GoodsDO();
        goodsDO.setId(id);
        goodsDO.setAgreement(0);
        goodsDO.setUpdateTime(new Date());
        goodsMapper.updateById(goodsDO);
    }

    @Override
    public void deleteGoods(Long id) {
        // 校验存在
        validateGoodsExists(id);
        // 删除
        goodsMapper.deleteById(id);
        skusMapper.delete(new LambdaQueryWrapperX<SkusDO>().eq(SkusDO::getGoodsId,id));
        spuImagesMapper.delete(new LambdaQueryWrapperX<SpuImagesDO>().eq(SpuImagesDO::getSpuId,id));
    }
    @Override
    public void deleteGoodsIds(Long[] ids) {
        for (Long id:ids){
            // 校验存在
            validateGoodsExists(id);
            // 删除
            goodsMapper.deleteById(id);
            skusMapper.delete(new LambdaQueryWrapperX<SkusDO>().eq(SkusDO::getGoodsId,id));
            spuImagesMapper.delete(new LambdaQueryWrapperX<SpuImagesDO>().eq(SpuImagesDO::getSpuId,id));

        }
    }

    private void validateGoodsExists(Long id) {
        if (goodsMapper.selectById(id) == null) {
            throw exception(GOODS_NOT_EXISTS);
        }
    }

    @Override
    public GoodsRespVO getGoods(Long id) {
        validateGoodsExists(id);
        //商品查询
        GoodsDO goodsDO = goodsMapper.selectById(id);
        GoodsRespVO goodsRespVO = BeanUtils.toBean(goodsDO, GoodsRespVO.class);
        //规格列表
        goodsRespVO.setYmxSkuList(BeanUtils.toBean(skusMapper.selectList(new QueryWrapperX<SkusDO>().eq("goods_id",id)), SkusRespVO.class));
        //图床列表
        goodsRespVO.setSpuImgsList(BeanUtils.toBean(spuImagesMapper.selectList(new QueryWrapperX<SpuImagesDO>().eq("spu_id",id)), SpuImagesRespVO.class));

        return goodsRespVO;
    }

    @Override
    public PageResult<GoodsRespVO> getGoodsPage(GoodsPageReqVO pageReqVO) {
        PageResult<GoodsDO> goodsDOPageResult = goodsMapper.selectPage(pageReqVO);
        List<GoodsRespVO> respVOList = goodsDOPageResult.getList().stream().map(goodsDO -> {
            GoodsRespVO goodsRespVO = BeanUtils.toBean(goodsDO, GoodsRespVO.class);
            //添加图片
            goodsRespVO.setSpuImgsList(BeanUtils.toBean(
                    spuImagesMapper.selectList(new LambdaQueryWrapperX<SpuImagesDO>()
                            .eq(SpuImagesDO::getSpuId,goodsRespVO.getId())),SpuImagesRespVO.class
            ));
            return goodsRespVO;
        }).collect(Collectors.toList());
        // MyBatis Plus 查询
        IPage<GoodsRespVO> mpPage = MyBatisUtils.buildPage(pageReqVO);
        mpPage.setRecords(respVOList);
        mpPage.setTotal(goodsDOPageResult.getTotal());
        // 转换返回
        return new PageResult<>(mpPage.getRecords(), mpPage.getTotal());
//        return new PageResult<>(respVOList, (long) respVOList.size());
    }
    @Override
    public PageResult<GoodsRespVO> getPageExceptId(GoodsPageReqVO pageReqVO) {
        PageResult<GoodsDO> goodsDOPageResult = goodsMapper.selectPage(pageReqVO);
        List<GoodsRespVO> filteredList = goodsDOPageResult.getList().stream()
                .filter(goods -> !goods.getId().equals(pageReqVO.getId()))
                .map(goodsDO -> {
                    GoodsRespVO goodsRespVO = BeanUtils.toBean(goodsDO, GoodsRespVO.class);
                    //添加图片
                    goodsRespVO.setSpuImgsList(BeanUtils.toBean(
                            spuImagesMapper.selectList(new LambdaQueryWrapperX<SpuImagesDO>()
                                    .eq(SpuImagesDO::getSpuId,goodsRespVO.getId())),SpuImagesRespVO.class
                    ));
                    return goodsRespVO;
                })
                .collect(Collectors.toList());
        IPage<GoodsRespVO> mpPage = MyBatisUtils.buildPage(pageReqVO);
        mpPage.setRecords(filteredList);
        mpPage.setTotal(goodsDOPageResult.getTotal());
        // 转换返回
        return new PageResult<>(mpPage.getRecords(), mpPage.getTotal()-1);
    }

    @Override
    public PageResult<GoodsRespVO> getPageIds(Long[] ids) {
        GoodsPageReqVO goodsPageReqVO = new GoodsPageReqVO();
        PageResult<GoodsDO> page = goodsMapper.selectPage(goodsPageReqVO, new QueryWrapperX<GoodsDO>().in("id",ids));
        List<GoodsRespVO> collect = page.getList().stream().
                map(goodsDO -> {
                    GoodsRespVO goodsRespVO = BeanUtils.toBean(goodsDO, GoodsRespVO.class);
                    //添加规格
                    goodsRespVO.setYmxSkuList(BeanUtils.toBean(
                            skusMapper.selectList(new QueryWrapperX<SkusDO>()
                                    .eq("goods_id",goodsRespVO.getId())),SkusRespVO.class));
                    //图片地址
                    goodsRespVO.setSpuImgsList(BeanUtils.toBean(
                            spuImagesMapper.selectList(new QueryWrapperX<SpuImagesDO>()
                                    .eq("spu_id",goodsRespVO.getId())),SpuImagesRespVO.class));
                    //公司名字
                    goodsRespVO.setCompanyName(sellersMapper.selectOne(new QueryWrapperX<SellersDO>().orderByDesc("create_time").limitN(1)).getCompanyName());
                    return goodsRespVO;
                })
                .collect(Collectors.toList());
        IPage<GoodsRespVO> mpPage = MyBatisUtils.buildPage(goodsPageReqVO);
        mpPage.setRecords(collect);
        mpPage.setTotal(page.getTotal());
        // 转换返回
        return new PageResult<>(mpPage.getRecords(), mpPage.getTotal());
//        return new PageResult<>(collect, (long) collect.size());
    }

}
