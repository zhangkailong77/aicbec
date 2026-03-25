package com.srwasu.module.aliexpress.service.goods.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
import com.srwasu.module.aliexpress.controller.admin.goods.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.goods.*;
import com.srwasu.module.aliexpress.dal.mysql.goods.*;
import com.srwasu.module.aliexpress.dal.mysql.sellerinfo.SellerInfoMapper;
import com.srwasu.module.aliexpress.service.goods.AliExpGoodsService;
import com.srwasu.module.infra.api.file.FileApi;
import com.srwasu.module.infra.api.file.dto.FileRespDTO;
import com.srwasu.module.system.api.user.AdminUserApi;
import com.srwasu.module.system.api.user.dto.AdminUserRespDTO;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.aliexpress.enums.ErrorCodeConstants.*;

/**
 * 速卖通-商品 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
@Slf4j
public class AliExpGoodsServiceImpl implements AliExpGoodsService {

    @Resource
    private AliExpGoodsMapper aliExpGoodsMapper;

    @Resource
    private AdminUserApi adminUserApi;

    @Resource
    private GoodsImgRefMapper imgRefMapper;

    @Resource
    private GoodsBasicAttrMapper basicAttrMapper;

    @Resource
    private GoodsSpecsMapper specsMapper;

    @Resource
    private GoodsSpecsSkuMapper specsSkuMapper;

    @Resource
    private FileApi fileApi;
    @Resource
    private SellerInfoMapper sellerInfoMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createGoods(AliExpGoodsSaveReqVO createReqVO) {
        AdminUserRespDTO user = adminUserApi.getUser(SecurityFrameworkUtils.getLoginUserId());
        // 插入
        AliExpGoodsDO goods = BeanUtils.toBean(createReqVO, AliExpGoodsDO.class);
        goods.setCreateName(user.getNickname());
        String imgs = Optional.ofNullable(createReqVO.getImgs().stream().map(AliExpGoodsImgsVO::getUrl).collect(Collectors.joining(","))).orElse("");
        goods.setImg(imgs);
        // 默认橱窗不推荐
        goods.setRecommend(0);
        // 默认不上架
        goods.setPutAway(0);
        goods.setSize(exchange(createReqVO.getSize()));
        if (user.getDeptId()!=101){
            goods.setTeamId(sellerInfoMapper.selectTeamId(user.getId()));
        }
        aliExpGoodsMapper.insert(goods);
        // 图片
        if (CollUtil.isNotEmpty(createReqVO.getImgs())) {
            this.saveOrUpdImgs(createReqVO.getImgs(), user.getNickname(), goods.getId());
        }
        // 基本属性
        if (CollUtil.isNotEmpty(createReqVO.getBasicAttrs())) {
            this.saveOrUpdBasicAttrs(createReqVO.getBasicAttrs(), user.getNickname(), goods.getId());
        }
        // TODO 先注释前端先传过来一个json字段保存 方便回显
        // goodsSpecHandle(createReqVO, user, goods);
        return goods.getId();
    }
    public String exchange(String old){
        String[] numbers = old.split(",");

        // 调整数字的顺序
        String temp = numbers[1];
        numbers[1] = numbers[2];
        numbers[2] = temp;

        // 将数字重新组合成新的字符串

        return String.join(",", numbers);
    }

    private void goodsSpecHandle(AliExpGoodsSaveReqVO createReqVO, AdminUserRespDTO user, AliExpGoodsDO goods) {
        // 商品规格
        if (CollUtil.isNotEmpty(createReqVO.getSpecs())) {
            List<AliExpGoodsSpecsVO> specs = createReqVO.getSpecs();
            specs.forEach(item -> {
                String specValue = item.getSpecValue();
                if (StringUtils.isEmpty(specValue)) {
                    throw exception(PRODUCT_SPEC_VALUE_NOT_EXISTS);
                }
                String[] specValues = specValue.split(",");
                HashSet<String> specList = new HashSet<>(Arrays.asList(specValues));
                if (specList.size() != specValues.length) {
                    throw exception(PRODUCT_SPEC_VALUE_NOT_REPEAT);
                }
            });
            this.saveOrUpdBasicSpecs(createReqVO.getSpecs(), user.getNickname(), goods.getId());
        }
        // // 商品规格最小颗粒
        if (CollUtil.isNotEmpty(createReqVO.getSpecSkus())) {
            List<AliExpGoodsSpecsSkuVO> specSkus = createReqVO.getSpecSkus();
            // 校验 库存 价格 有效性
            boolean effective = specSkus.stream().anyMatch(item -> Integer.valueOf(0).compareTo(item.getStock()) >= 0 || BigDecimal.ZERO.compareTo(item.getOriginalPrice()) >= 0 || BigDecimal.ZERO.compareTo(item.getCurrentPrice()) >= 0);
            if(effective){
                throw exception(PRODUCT_SPEC_VALUE_IN_VAIN);
            }
            this.saveOrUpdSpecSkus(createReqVO.getSpecSkus(), user.getNickname(), goods.getId());
        }
    }

    private void saveOrUpdSpecSkus(List<AliExpGoodsSpecsSkuVO> specSkus, String nickname, Long goodsId) {
        specsSkuMapper.delete(Wrappers.<GoodsSpecsSkuDO>lambdaQuery().eq(GoodsSpecsSkuDO::getGoodsId, goodsId));
        List<GoodsSpecsSkuDO> collect = specSkus.stream().map(specSku -> {
            GoodsSpecsSkuDO specsSkuDO = new GoodsSpecsSkuDO();
            specsSkuDO.setGoodsId(goodsId);
            specsSkuDO.setCreateName(nickname);
            specsSkuDO.setContent(specSku.getContent());
            specsSkuDO.setOriginalPrice(specSku.getOriginalPrice());
            specsSkuDO.setCurrentPrice(specSku.getCurrentPrice());
            specsSkuDO.setStock(specSku.getStock());
            specsSkuDO.setSpecsId(specSku.getSpecsId());
            specsSkuDO.setDeleted(specSku.getDeleted());
            return specsSkuDO;
        }).collect(Collectors.toList());
        specsSkuMapper.insertBatch(collect);
    }

    private void saveOrUpdBasicSpecs(List<AliExpGoodsSpecsVO> specs, String nickname, Long goodsId) {
        specsMapper.delete(Wrappers.<GoodsSpecsDO>lambdaQuery().eq(GoodsSpecsDO::getGoodsId, goodsId));
        List<GoodsSpecsDO> goodsSpecs = specs.stream().map(spec -> {
            GoodsSpecsDO specsDO = new GoodsSpecsDO();
            specsDO.setGoodsId(goodsId);
            specsDO.setCreateName(nickname);
            specsDO.setSpecCode(spec.getSpecCode());
            specsDO.setSpecName(spec.getSpecName());
            specsDO.setSpecValue(spec.getSpecValue());
            specsDO.setDeleted(spec.getDeleted());
            return specsDO;
        }).collect(Collectors.toList());
        specsMapper.insertBatch(goodsSpecs);

    }

    private void saveOrUpdBasicAttrs(List<AliExpGoodsBasicAttrsVO> basicAttrs, String nickname, Long goodsId) {
        basicAttrMapper.delete(Wrappers.<GoodsBasicAttrDO>lambdaQuery().eq(GoodsBasicAttrDO::getGoodsId, goodsId));
        List<GoodsBasicAttrDO> collect = basicAttrs.stream().map(basicAttr -> {
            GoodsBasicAttrDO basicAttrDO = new GoodsBasicAttrDO();
            basicAttrDO.setAttribute(basicAttr.getAttribute());
            basicAttrDO.setAttributeValue(basicAttr.getAttributeValue());
            basicAttrDO.setGoodsId(goodsId);
            basicAttrDO.setCreateName(nickname);
            basicAttrDO.setDeleted(basicAttr.getDeleted());
            return basicAttrDO;
        }).collect(Collectors.toList());
        basicAttrMapper.insertBatch(collect);

    }

    private void saveOrUpdImgs(List<AliExpGoodsImgsVO> imgs, String nickname, Long goodsId) {
        imgRefMapper.delete(Wrappers.<GoodsImgRefDO>lambdaQuery().eq(GoodsImgRefDO::getGoodsId, goodsId));
        List<GoodsImgRefDO> collect = imgs.stream().map(img -> {
            GoodsImgRefDO goodsImgRefDO = new GoodsImgRefDO();
            goodsImgRefDO.setGoodsId(goodsId);
            goodsImgRefDO.setIsMain(Boolean.TRUE);
            goodsImgRefDO.setFileId(img.getFileId());
            goodsImgRefDO.setDeleted(img.getDeleted());
            goodsImgRefDO.setCreateName(nickname);
            return goodsImgRefDO;
        }).collect(Collectors.toList());
        imgRefMapper.insertBatch(collect);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateGoods(AliExpGoodsSaveReqVO updateReqVO) {
        // 校验存在
        validateGoodsExists(updateReqVO.getId());
        // 更新
        AliExpGoodsDO goods = BeanUtils.toBean(updateReqVO, AliExpGoodsDO.class);
        String imgs = Optional.ofNullable(updateReqVO.getImgs().stream().map(AliExpGoodsImgsVO::getUrl).collect(Collectors.joining(","))).orElse("");
        goods.setImg(imgs);
        goods.setSize(exchange(updateReqVO.getSize()));
        aliExpGoodsMapper.updateById(goods);
        AdminUserRespDTO user = adminUserApi.getUser(SecurityFrameworkUtils.getLoginUserId());
        // 图片
        if (CollUtil.isNotEmpty(updateReqVO.getImgs())) {
            this.saveOrUpdImgs(updateReqVO.getImgs(), user.getNickname(), goods.getId());
        }
        // 基本属性
        if (CollUtil.isNotEmpty(updateReqVO.getBasicAttrs())) {
            this.saveOrUpdBasicAttrs(updateReqVO.getBasicAttrs(), user.getNickname(), goods.getId());
        }
        // TODO 先注释前端先传过来一个json字段保存 方便回显
        // goodsSpecHandle(updateReqVO, user, goods);
    }

    @Override
    public void deleteGoods(Long id) {
        // 校验存在
        validateGoodsExists(id);
        // 逻辑删除
        aliExpGoodsMapper.deleteBatchIds(Arrays.asList(id.toString()));
    }

    private void validateGoodsExists(Long id) {
        if (aliExpGoodsMapper.selectById(id) == null) {
            throw exception(GOODS_NOT_EXISTS);
        }
    }

    @Override
    public AliExpGoodsDetailsVO getGoods(Long id) {
        validateGoodsExists(id);
        AliExpGoodsDO aliExpGoodsDO = aliExpGoodsMapper.selectById(id);
        AliExpGoodsDetailsVO detailsVO = BeanUtil.copyProperties(aliExpGoodsDO, AliExpGoodsDetailsVO.class);
        detailsVO.setWeight(aliExpGoodsDO.getWeight());
        // imgList
        List<GoodsImgRefDO> goodsImgRefDOS = imgRefMapper.selectList(Wrappers.<GoodsImgRefDO>lambdaQuery().eq(GoodsImgRefDO::getGoodsId, id));
        if (CollUtil.isNotEmpty(goodsImgRefDOS)) {
            goodsImgRefDOS.forEach(img -> {
                AliExpGoodsImgsVO aliExpGoodsImgsVO =  BeanUtil.copyProperties(img, AliExpGoodsImgsVO.class);
                // 防止出现因文件被删除导致的报错
                try {
                    FileRespDTO fileById = fileApi.getFileById(img.getFileId());
                    aliExpGoodsImgsVO.setUrl(fileById.getUrl());
                } catch (Exception e) {
                    log.error("图片不存在可能已被删除，图片ID：{}",img.getFileId());
                }
                detailsVO.getImgs().add(aliExpGoodsImgsVO);
            });
        }
        // basicAttrs
        List<GoodsBasicAttrDO> goodsBasicAttrDOS = basicAttrMapper.selectList(Wrappers.<GoodsBasicAttrDO>lambdaQuery().eq(GoodsBasicAttrDO::getGoodsId, id));
        if (CollUtil.isNotEmpty(goodsBasicAttrDOS)) {
            goodsBasicAttrDOS.forEach(basicAttr -> {
                AliExpGoodsBasicAttrsVO aliExpGoodsBasicAttrsVO = BeanUtil.copyProperties(basicAttr, AliExpGoodsBasicAttrsVO.class);
                detailsVO.getBasicAttrs().add(aliExpGoodsBasicAttrsVO);
            });
        }
        // specs
        List<GoodsSpecsDO> goodsSpecsDOS = specsMapper.selectList(Wrappers.<GoodsSpecsDO>lambdaQuery().eq(GoodsSpecsDO::getGoodsId, id));
        if (CollUtil.isNotEmpty(goodsSpecsDOS)) {
            goodsSpecsDOS.forEach(spec -> {
                AliExpGoodsSpecsVO aliExpGoodsSpecsVO = BeanUtil.copyProperties(spec, AliExpGoodsSpecsVO.class);
                detailsVO.getSpecs().add(aliExpGoodsSpecsVO);
            });
        }
        // specssku
        List<GoodsSpecsSkuDO> goodsSpecsSkuDOS = specsSkuMapper.selectList(Wrappers.<GoodsSpecsSkuDO>lambdaQuery().eq(GoodsSpecsSkuDO::getGoodsId, id));
        goodsSpecsSkuDOS.forEach(sku -> {
            AliExpGoodsSpecsSkuVO aliExpGoodsSpecsSkuVO = BeanUtil.copyProperties(sku, AliExpGoodsSpecsSkuVO.class);
            detailsVO.getSpecSkus().add(aliExpGoodsSpecsSkuVO);
        });
        return detailsVO;
    }

    @Override
    public PageResult<AliExpGoodsRespVO> getGoodsPage(GoodsPageReqVO pageReqVO) {
        AdminUserRespDTO user = adminUserApi.getUser(SecurityFrameworkUtils.getLoginUserId());
        if (user.getDeptId()==101){
            pageReqVO.setCreator(user.getId());

        }else {
            Date startTime = sellerInfoMapper.getStartTimeByUid(user.getId());
            if (startTime!=null) {
                pageReqVO.setStartTime(startTime);
            }
                pageReqVO.setTeamId(sellerInfoMapper.selectTeamId(user.getId()));
        }

        PageResult<AliExpGoodsDO> aliExpGoodsDOPageResult = aliExpGoodsMapper.selectPage(pageReqVO);
        List<AliExpGoodsDO> list = aliExpGoodsDOPageResult.getList();
        List<AliExpGoodsRespVO> aliExpGoodsRespVOS = list.stream().map(item -> {
            AliExpGoodsRespVO aliExpGoodsRespVO = BeanUtils.toBean(item, AliExpGoodsRespVO.class);
            String imgUrl = imgRefMapper.queryGoodsFirstImg(aliExpGoodsRespVO.getId().toString());
            aliExpGoodsRespVO.setFirstImg(imgUrl);
            return aliExpGoodsRespVO;
        }).collect(Collectors.toList());
        PageResult<AliExpGoodsRespVO> aliExpGoodsRespVOPageResult = new PageResult<>();
        aliExpGoodsRespVOPageResult.setList(aliExpGoodsRespVOS);
        aliExpGoodsRespVOPageResult.setTotal(aliExpGoodsDOPageResult.getTotal());
        return aliExpGoodsRespVOPageResult;
    }

    @Override
    public Boolean productOnOffShelf(String id, String status) {
        // 校验存在
        validateGoodsExists(Long.valueOf(id));
        int update = aliExpGoodsMapper.update(null, Wrappers.<AliExpGoodsDO>lambdaUpdate().eq(AliExpGoodsDO::getId, id).set(AliExpGoodsDO::getPutAway, status));
        return update > 0;
    }

    @Override
    public Boolean batchDeleted(List<String> ids) {
        aliExpGoodsMapper.batchDeleted(ids);
        return Boolean.TRUE;
    }

    @Override
    public Boolean productWindowRecommend(String id, String status) {
        // 校验存在
        validateGoodsExists(Long.valueOf(id));
        int update = aliExpGoodsMapper.update(null, Wrappers.<AliExpGoodsDO>lambdaUpdate().eq(AliExpGoodsDO::getId, id).set(AliExpGoodsDO::getRecommend, status));
        return update > 0;
    }

}