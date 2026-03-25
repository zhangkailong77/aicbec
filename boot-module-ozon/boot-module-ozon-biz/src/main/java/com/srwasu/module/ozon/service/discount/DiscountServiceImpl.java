package com.srwasu.module.ozon.service.discount;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.srwasu.module.ozon.dal.dataobject.discount.DiscountDO;
import com.srwasu.module.ozon.dal.mysql.discount.DiscountMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * @author Pear
 */
@Service
public class DiscountServiceImpl extends ServiceImpl<DiscountMapper, DiscountDO> implements DiscountService {

    @Autowired
    private DiscountMapper discountMapper;


    /**
     * 获取全部促销列表
     * @return List<DiscountDO>
     */
    @Override
    public List<DiscountDO> getListByParams(Long storeId, Long matchId) {
        QueryWrapper<DiscountDO> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("store_id", storeId)
                .eq("match_id", matchId)
                .eq("deleted", 0);

        return discountMapper.selectList(queryWrapper);
    }

    /**
     * 根据促销ID获取促销详情
     * @param id 促销活动ID
     * @return DiscountDO
     */
    @Override
    public DiscountDO getPromotionDetail(Long id, Long storeId, Long matchId) {
        QueryWrapper<DiscountDO> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", id)
                .eq("store_id", storeId)
                .eq("match_id", matchId)
                .eq("deleted", 0);

        DiscountDO discount = discountMapper.selectOne(queryWrapper);
        if (discount == null) {
            throw new IllegalArgumentException("Promotion not found");
        }

        return discount;
    }

    /**
     * 创建新的促销活动
     *
     * @param promotion 促销活动对象
     * @return boolean 创建结果
     */
    @Override
    public DiscountDO createPromotion(DiscountDO promotion) {
        if (promotion == null) {
            throw new IllegalArgumentException("Promotion object cannot be null");
        }

        // 设置时间戳（由后端处理更准确）
        promotion.setCreatedAt(new Date());
        promotion.setUpdatedAt(new Date());

        // 保存到数据库
        boolean success = this.save(promotion);
        if (!success) {
            throw new RuntimeException("Failed to create promotion");
        }

        return promotion;
    }



    /**
     * 删除促销活动
     * @param id 促销活动ID
     * @return boolean 删除结果
     */
    @Override
    public boolean deletePromotion(Long id, Long storeId, Long matchId) {
        // 增加调试日志，确认接收到的参数
        System.out.println("Deleting promotion with ID: " + id + ", Store ID: " + storeId + ", Match ID: " + matchId);

        // 检查促销活动是否存在
        QueryWrapper<DiscountDO> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", id)
                .eq("store_id", storeId)
                .eq("match_id", matchId);
        DiscountDO promotion = discountMapper.selectOne(queryWrapper);

        // 输出当前查询结果用于调试
        if (promotion == null) {
            throw new IllegalArgumentException("Promotion not found");
        }

        // 更新 deleted 字段为 1
        promotion.setDeleted(1);
        return this.updateById(promotion);
    }


}
