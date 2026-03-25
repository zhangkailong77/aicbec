package com.srwasu.module.ozon.dal.mysql.stock;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.srwasu.module.ozon.controller.admin.stock.vo.StockProductVO;
import com.srwasu.module.ozon.dal.dataobject.stock.StockDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * <p>
 * ozon库存表 Mapper 接口
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@Mapper
public interface OzonStockMapper extends BaseMapper<StockDO> {

    @Select("SELECT COUNT(DISTINCT product_detail_id) " +
            "FROM ozon_stock st " +
            "WHERE warehouse_id = #{warehouseId} " +
            "  AND st.stock_quantity > 0 " +
            "  AND st.store_id = #{storeId} " +
            "  AND st.match_id = #{matchId} " +
            "  AND is_live = 0")
    Integer countDistinctProductDetailByWarehouseId(@Param("warehouseId") Long warehouseId,
                                                    @Param("storeId") Long storeId,
                                                    @Param("matchId") Long matchId);

    // 查询特定商品在特定仓库的库存信息
    @Select("SELECT " +
            "st.id, " +
            "pd.id AS productId, " +
            "pdt.id AS productDetailId, " +
            "st.warehouse_id AS warehouseId, " +
            "pdt.img_url AS photo, " +
            "pdt.sku AS catalogNumber, " +
            "pd.name AS name, " +
            "pdt.original_price AS originalPrice, " +
            "pdt.price AS sellingPrice, " +
            "st.create_time AS createTime, " +
            "st.stock_quantity AS quantity, " +
            "(SELECT SUM(stock_quantity) FROM ozon_stock " +
            "WHERE product_detail_id = pdt.id AND is_live = 0 " +
            "  AND store_id = #{storeId} AND match_id = #{matchId}) AS totalQuantity " +
            "FROM ozon_stock st " +
            "LEFT JOIN ozon_product_detail pdt ON st.product_detail_id = pdt.id " +
            "LEFT JOIN ozon_product pd ON pdt.product_id = pd.id " +
            "WHERE st.warehouse_id = #{warehouseId} " +
            "  AND st.product_detail_id = #{productDetailId} " +
            "  AND st.is_live = 0 " +
            "  AND st.match_id = #{matchId} " +
            "  AND st.store_id = #{storeId}")
    StockProductVO selectWarehouseStockProductByDetailId(@Param("warehouseId") Long warehouseId,
                                                         @Param("productDetailId") Long productDetailId,
                                                         @Param("storeId") Long storeId,
                                                         @Param("matchId") Long matchId);

    // 查询指定仓库的所有商品库存信息
    @Select("SELECT " +
            "st.id, " +
            "pd.id AS productId, " +
            "pdt.id AS productDetailId, " +
            "st.warehouse_id AS warehouseId, " +
            "pdt.img_url AS photo, " +
            "pdt.sku AS catalogNumber, " +
            "pd.name AS name, " +
            "pdt.original_price AS originalPrice, " +
            "pdt.price AS sellingPrice, " +
            "st.create_time AS createTime, " +
            "st.stock_quantity AS quantity, " +
            "(SELECT SUM(stock_quantity) FROM ozon_stock " +
            "WHERE product_detail_id = pdt.id AND is_live = 0 " +
            "  AND store_id = #{storeId} AND match_id = #{matchId}) AS totalQuantity " +
            "FROM ozon_stock st " +
            "LEFT JOIN ozon_product_detail pdt ON st.product_detail_id = pdt.id " +
            "LEFT JOIN ozon_product pd ON pdt.product_id = pd.id " +
            "WHERE st.warehouse_id = #{warehouseId} " +
            "  AND st.store_id = #{storeId} " +
            "  AND st.match_id = #{matchId}")
    List<StockProductVO> selectWarehouseStockProductList(@Param("warehouseId") Long warehouseId,
                                                         @Param("storeId") Long storeId,
                                                         @Param("matchId") Long matchId);

    // 查询指定商品详情的库存信息
    @Select("SELECT " +
            "st.id, " +
            "pd.id AS productId, " +
            "pdt.id AS productDetailId, " +
            "st.warehouse_id AS warehouseId, " +
            "pdt.img_url AS photo, " +
            "pdt.sku AS catalogNumber, " +
            "pd.name AS name, " +
            "pdt.original_price AS originalPrice, " +
            "pdt.price AS sellingPrice, " +
            "st.create_time AS createTime, " +
            "st.stock_quantity AS quantity, " +
            "(SELECT SUM(stock_quantity) FROM ozon_stock " +
            "WHERE product_detail_id = pdt.id AND is_live = 0 " +
            "  AND store_id = #{storeId} AND match_id = #{matchId}) AS totalQuantity " +
            "FROM ozon_stock st " +
            "LEFT JOIN ozon_product_detail pdt ON st.product_detail_id = pdt.id " +
            "LEFT JOIN ozon_product pd ON pdt.product_id = pd.id " +
            "WHERE st.store_id = #{storeId} " +
            "  AND st.match_id = #{matchId} " +
            "  AND st.product_detail_id = #{productDetailId} " +
            "  AND st.is_live = 0")
    List<StockProductVO> selectStockProductListByDetailId(@Param("productDetailId") Long productDetailId,
                                                          @Param("storeId") Long storeId,
                                                          @Param("matchId") Long matchId);

    // 查询所有商品的库存信息
    @Select("SELECT " +
            "pd.id AS productId, " +
            "pdt.id AS productDetailId, " +
            "pdt.img_url AS photo, " +
            "pdt.sku AS catalogNumber, " +
            "pd.name AS name, " +
            "pdt.original_price AS originalPrice, " +
            "pdt.price AS sellingPrice, " +
            "(SELECT SUM(stock_quantity) " +
            " FROM ozon_stock st " +
            " WHERE st.product_detail_id = pdt.id " +
            "  AND st.is_live = 0 " +
            "  AND st.store_id = #{storeId} " +
            "  AND st.match_id = #{matchId}) AS totalQuantity " +
            "FROM ozon_product pd " +
            "LEFT JOIN ozon_product_detail pdt ON pd.id = pdt.product_id " +
            "WHERE pdt.store_id = #{storeId} " +
            "  AND pdt.match_id = #{matchId}")
    List<StockProductVO> selectAllProducts(
            @Param("storeId") Long storeId,
            @Param("matchId") Long matchId);


    @Update({
            "UPDATE ozon_stock " +
            "SET stock_quantity = 0 " +
            "WHERE warehouse_id = #{warehouseId} " +
            "AND is_live = 0 " +
            "AND store_id = #{storeId} " +
            "AND match_id = #{matchId} "
    })
    Integer setStockQuantityToZeroByWarehouseId(@Param("warehouseId") Long warehouseId,
                                                @Param("storeId") Long storeId,
                                                @Param("matchId") Long matchId);



}
