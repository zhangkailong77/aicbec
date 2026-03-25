package com.srwasu.module.amazon.service.advertises;

import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.amazon.controller.admin.advertises.vo.AdvertisesPageReqVO;
import com.srwasu.module.amazon.controller.admin.advertises.vo.AdvertisesRespVO;
import com.srwasu.module.amazon.controller.admin.advertises.vo.AdvertisesSaveReqVO;
import com.srwasu.module.amazon.controller.admin.goodsadvertises.vo.GoodsAdvertisesRespVO;
import com.srwasu.module.amazon.controller.admin.keywords.vo.KeywordsRespVO;
import com.srwasu.module.amazon.dal.dataobject.advertises.AdvertisesDO;
import com.srwasu.module.amazon.dal.dataobject.goodsadvertises.GoodsAdvertisesDO;
import com.srwasu.module.amazon.dal.dataobject.keywords.KeywordsDO;
import com.srwasu.module.amazon.dal.mysql.advertises.AdvertisesMapper;
import com.srwasu.module.amazon.dal.mysql.goodsadvertises.GoodsAdvertisesMapper;
import com.srwasu.module.amazon.dal.mysql.keywords.KeywordsMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.amazon.enums.ErrorCodeConstants.ADVERTISES_NOT_EXISTS;

/**
 * 广告 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class AdvertisesServiceImpl implements AdvertisesService {

    @Resource
    private AdvertisesMapper advertisesMapper;
    @Resource
    private GoodsAdvertisesMapper goodsAdvertisesMapper;
    @Resource
    private KeywordsMapper keywordsMapper;


    public static final String ADVERT_TITLE = "圣诞颜值罗拉手机广告";
    public static final String GOODS_TITLE = "YANZ ROLA 256g (YANZ ROLA) Edge+ (2024)";
    public static final BigDecimal DAILY_BUDGET_VALUE = new BigDecimal(40);
    public static final String GROUP_NAME = "圣诞手机促销广告";
    public static final String START_DATE = "2024-12-25 00:00:00";
    public static final String END_DATE = "2024-12-25 23:59:59";
    public static final String[] KEYWORDS = {"Curved Screen", "red"};
    @Override
    public Integer getAS(Integer sellerId, LocalDateTime startTime, LocalDateTime endTime) {
        int s = 0;
        AdvertisesDO advertisesDO = advertisesMapper.selectOne(new LambdaQueryWrapperX<AdvertisesDO>()
                .eq(AdvertisesDO::getSellerId, sellerId) .between(AdvertisesDO::getCreateTime, startTime, endTime)
                .orderByDesc(AdvertisesDO::getCreateTime) .last(" limit 1"));

        if (advertisesDO != null) {
            if (ADVERT_TITLE.equals(advertisesDO.getTitle()) && StringUtils.isNotBlank(advertisesDO.getTitle())) {
                s += 1;
            }

            if (advertisesDO.getStartTime() != null && advertisesDO.getEndTime() != null) {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                String formattedDate = advertisesDO.getStartTime().format(formatter);
                String end = advertisesDO.getEndTime().format(formatter);
                if (StringUtils.isNotBlank(formattedDate) && StringUtils.isNotBlank(end) &&formattedDate.equals(START_DATE) && end.equals(END_DATE)) {
                    s++;
                }
            }

            if ( advertisesDO.getDailyBudget() != null && advertisesDO.getDailyBudget().compareTo(DAILY_BUDGET_VALUE) == 0 ) {
                s += 1;
            }

            if (StringUtils.isNotBlank(advertisesDO.getGroupName()) && GROUP_NAME.equals(advertisesDO.getGroupName())) {
                s += 1;
            }

            //判断商品名称
            List<GoodsAdvertisesDO> collect = goodsAdvertisesMapper.selectList(new LambdaQueryWrapperX<GoodsAdvertisesDO>()
                    .eq(GoodsAdvertisesDO::getRefAdvertiseId, advertisesDO.getId())
                    .eq(GoodsAdvertisesDO::getGoodsTitle, GOODS_TITLE));
            if (collect.size() != 0) {
                s += 1;
            }

            //关键字得分
            List<KeywordsDO> keywordsDOS = keywordsMapper.selectList(new LambdaQueryWrapperX<KeywordsDO>()
                    .eq(KeywordsDO::getRefAdvertiseId, advertisesDO.getId())
                    .in(KeywordsDO::getKeyword, KEYWORDS));
            if (keywordsDOS.size() != 0) {
                for (KeywordsDO keywordsDO : keywordsDOS) {
                    if (StringUtils.isNotBlank(keywordsDO.getKeyword()) && "Curved Screen".equals(keywordsDO.getKeyword())) {
                        s += 1;
                    }
                    if (StringUtils.isNotBlank(keywordsDO.getKeyword()) && "red".equals(keywordsDO.getKeyword())) {
                        s += 1;
                    }
                }
            }
        }

        return s;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public AdvertisesRespVO createAdvertises(AdvertisesSaveReqVO createReqVO) {
        // 插入
        AdvertisesDO advertises = BeanUtils.toBean(createReqVO, AdvertisesDO.class);
        advertisesMapper.insert(advertises);
        //广告id
        Integer refAdvertiseId = advertises.getId();
        if (refAdvertiseId!=0){
//            createReqVO.getKeywordList().forEach(keywordsDO -> {
//                KeywordsDO k1 = keywordsMapper.selectOne(new LambdaQueryWrapperX<KeywordsDO>().eq(KeywordsDO::getKeyword, keywordsDO.getKeyword()).eq(KeywordsDO::getRefAdvertiseId,refAdvertiseId).last(" limit 1"));
//                if (k1!=null){
//                    throw exception(AMAZON_ORDER_NOT_EXISTS);
//                }
//            });
            //关键字
            keywordsMapper.insertBatch(createReqVO.getKeywordList().stream()
                    .peek(keywordsDO -> keywordsDO.setRefAdvertiseId(refAdvertiseId))
                    .collect(Collectors.toList()));
            //关联表
            goodsAdvertisesMapper.insertBatch(createReqVO.getGoodsList().stream()
                    .peek(goodsAdvertisesDO -> goodsAdvertisesDO.setRefAdvertiseId(refAdvertiseId))
                    .collect(Collectors.toList()));
        }
        // 返回
        return getAdvertises(refAdvertiseId);
    }

    @Override
    public void updateAdvertises(AdvertisesSaveReqVO updateReqVO) {
        // 校验存在
        validateAdvertisesExists(updateReqVO.getId());
        // 更新
        AdvertisesDO updateObj = BeanUtils.toBean(updateReqVO, AdvertisesDO.class);
        advertisesMapper.updateById(updateObj);
    }

    @Override
    public void deleteAdvertises(Integer id) {
        // 校验存在
        validateAdvertisesExists(id);
        // 删除
        advertisesMapper.deleteById(id);
        //删除关联表
        goodsAdvertisesMapper.delete(new LambdaQueryWrapperX<GoodsAdvertisesDO>().eq(GoodsAdvertisesDO::getRefAdvertiseId,id));
        keywordsMapper.delete(new LambdaQueryWrapperX<KeywordsDO>().eq(KeywordsDO::getRefAdvertiseId,id));
    }
    @Override
    public void deleteAdvertisesIds(Integer[] ids) {
        for (Integer id:ids){
            deleteAdvertises(id);
        }
    }

    private void validateAdvertisesExists(Integer id) {
        if (advertisesMapper.selectById(id) == null) {
            throw exception(ADVERTISES_NOT_EXISTS);
        }
    }

    @Override
    public AdvertisesRespVO getAdvertises(Integer id) {
        // 校验存在
        validateAdvertisesExists(id);
        AdvertisesDO advertisesDO = advertisesMapper.selectById(id);
        AdvertisesRespVO advertisesRespVO = BeanUtils.toBean(advertisesDO, AdvertisesRespVO.class);
        advertisesRespVO.setGoodsList(
                BeanUtils.toBean(goodsAdvertisesMapper.selectList(new LambdaQueryWrapperX<GoodsAdvertisesDO>().
                        eq(GoodsAdvertisesDO::getRefAdvertiseId,id)), GoodsAdvertisesRespVO.class));
        advertisesRespVO.setKeywordList(BeanUtils.toBean(keywordsMapper.selectList(new LambdaQueryWrapperX<KeywordsDO>()
                        .eq(KeywordsDO::getRefAdvertiseId,id)), KeywordsRespVO.class));
        return advertisesRespVO;
    }

    @Override
    public PageResult<AdvertisesDO> getAdvertisesPage(AdvertisesPageReqVO pageReqVO) {
        return advertisesMapper.selectPage(pageReqVO);
    }

}
