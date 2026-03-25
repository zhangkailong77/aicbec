package com.srwasu.module.ozon.dal.mysql.advert;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.srwasu.module.ozon.dal.dataobject.advert.AdvertGoodsDO;
import com.srwasu.module.ozon.dal.dataobject.product.ProductDO;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * <p>
 * ozon广告关联商品表 Mapper 接口
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@Mapper
public interface AdvertGoodsMapper extends BaseMapper<AdvertGoodsDO> {

    @Insert({
            "<script>",
            "INSERT INTO ozon_advert_goods (advert_id, product_id) VALUES ",
            "<if test='list != null and list.size() > 0'>",
            "<foreach collection='list' item='item' separator=','>",
            "(#{item.advertId}, #{item.productId})",
            "</foreach>",
            "</if>",
            "</script>"
    })
    void insertBatch(List<AdvertGoodsDO> advertGoodsList);

    @Select("SELECT p.* FROM ozon_advert_goods ag JOIN ozon_product_detail p ON ag.product_id = p.id WHERE ag.advert_id = #{advertId}")
    List<ProductDO> selectProductsByAdvertId(Long advertId);

    // 新增方法示例：根据广告ID和产品状态查询产品列表
    @Select("SELECT p.* FROM ozon_advert_goods ag JOIN ozon_product_detail p ON ag.product_id = p.id WHERE ag.advert_id = #{advertId} AND p.status = #{status}")
    List<ProductDO> selectProductsByAdvertIdAndStatus(@Param("advertId") Long advertId, @Param("status") Integer status);
}
