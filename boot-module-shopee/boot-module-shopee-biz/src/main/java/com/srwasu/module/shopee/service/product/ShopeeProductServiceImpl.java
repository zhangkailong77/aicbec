package com.srwasu.module.shopee.service.product;



import com.alibaba.fastjson.JSONArray;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.srwasu.module.shopee.dal.dataobject.activitygoods.ActivityGoodsDO;
import com.srwasu.module.shopee.dal.dataobject.order.ShopeeOrderDO;
import com.srwasu.module.shopee.dal.dataobject.shopeeactivity.ShopeeActivityDO;
import com.srwasu.module.shopee.dal.mysql.activity.ShopeeActivityMapper;
import com.srwasu.module.shopee.dal.mysql.activitygoods.ActivityGoodsMapper;
import com.srwasu.module.shopee.dal.mysql.order.ShopeeOrderMapper;
import com.srwasu.module.shopee.utils.ShopeeUserUtil;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;

import com.srwasu.module.shopee.controller.admin.product.vo.*;
import com.srwasu.module.shopee.dal.dataobject.product.ShopeeProductDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.shopee.dal.mysql.product.ShopeeProductMapper;

import javax.annotation.Resource;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;


/**
 * shopee商品 Service 实现类
 *
 * @author 管理员账号
 */
@Service
@Validated
public class ShopeeProductServiceImpl implements ShopeeProductService {

    @Resource
    private ShopeeProductMapper shopeeProductMapper;

    @Resource
    private ShopeeUserUtil userUtil;

    @Autowired
    private ShopeeOrderMapper orderMapper;

    @Autowired
    private ShopeeActivityMapper shopeeActivityMapper;

    @Autowired
    private ActivityGoodsMapper activityGoodsMapper;

    @Override
    public Long createProduct(ShopeeProductSaveReqVO createReqVO) {
        // 插入

        ShopeeProductDO product = BeanUtils.toBean(createReqVO, ShopeeProductDO.class);
        shopeeProductMapper.insert(product);
        // 返回
        Long orderCount = orderMapper.selectCount(new QueryWrapper<ShopeeOrderDO>()
                .eq("s_id",  userUtil.getSid()));
        if (orderCount==0){

            //创建商品成功上架后 模拟待发货订单数据和退货数据
            List<ShopeeOrderDO> batchParam=new ArrayList<>();
            String orderNum=LocalDateTime.now().getYear()+"";
            String applyNum=LocalDateTime.now().getYear()+"";
            int monthValue = LocalDateTime.now().getMonthValue();
            if (monthValue<10){
                orderNum=orderNum+"0"+monthValue+""+LocalDateTime.now().getDayOfMonth();
                applyNum=applyNum+"0"+monthValue+""+LocalDateTime.now().getDayOfMonth();
            }else {
                orderNum=orderNum+""+monthValue+""+LocalDateTime.now().getDayOfMonth();
                applyNum=applyNum+""+monthValue+""+LocalDateTime.now().getDayOfMonth();
            }

            //退货订单
            batchParam.add(this.getSgoOrderDO(createReqVO,batchParam.size()));
            batchParam.add(this.getSgoOrderDO(createReqVO, batchParam.size()));

            for(int i=0;i<3;i++){
                ShopeeOrderDO orderDO1=new ShopeeOrderDO();
                if (!ObjectUtils.isEmpty(product.getSpecifications())){
                    orderDO1.setSpecifications(product.getSpecifications());
                }
                if (!ObjectUtils.isEmpty(product.getProductImg())){
                    orderDO1.setProductImg(product.getProductImg());
                }
                if (!ObjectUtils.isEmpty(createReqVO.getPrice()) && BigDecimal.ZERO.compareTo(createReqVO.getPrice())!=0){
                    orderDO1.setPrice(createReqVO.getPrice());
                }
                orderDO1.setOwner("颜值电子数码科技股份有限公司");
                orderDO1.setChanel("Self Collection Point (SPX Express)");
                orderDO1.setBank(applyNum+"AP0"+(i+3)+"DTH");
                orderDO1.setStatus("-5");
                orderDO1.setSId(product.getSId());
                orderDO1.setTitle(orderNum+product.getProductName());
                orderDO1.setOrderNumber(orderNum+"RG0"+(i+2)+"DTH");
                orderDO1.setRefundAmount(createReqVO.getPrice()+"");
                if (i==0){
                    orderDO1.setRefundType("买家仅退款订单");
                    orderDO1.setReason("包裹未送达");
                }
                if (i==1){
                    orderDO1.setRefundType("买家仅退款订单");
                    orderDO1.setReason("收到错误的商品");
                }
                if (i==2){
                    orderDO1.setRefundType("买家退货退款订单");
                    orderDO1.setReason("瑕疵品");
                }
                orderDO1.setLogistics("已送达");
                batchParam.add(orderDO1);

            }

            orderMapper.insertBatch(batchParam);
        }

        return product.getId();
    }

    private ShopeeOrderDO getSgoOrderDO(ShopeeProductSaveReqVO createReqVO, int size) {
        String orderNum=LocalDateTime.now().getYear()+"";
        String applyNum=LocalDateTime.now().getYear()+"";
        int monthValue = LocalDateTime.now().getMonthValue();
        if (monthValue<10){
            orderNum=orderNum+"0"+monthValue+""+LocalDateTime.now().getDayOfMonth();
            applyNum=applyNum+"0"+monthValue+""+LocalDateTime.now().getDayOfMonth();
        }else {
            orderNum=orderNum+""+monthValue+""+LocalDateTime.now().getDayOfMonth();
            applyNum=applyNum+""+monthValue+""+LocalDateTime.now().getDayOfMonth();
        }

        ShopeeOrderDO orderDO=new ShopeeOrderDO();
        if (!ObjectUtils.isEmpty(createReqVO.getProductImg())){
            orderDO.setProductImg(createReqVO.getProductImg());
        }
        if (!ObjectUtils.isEmpty(createReqVO.getPrice()) && BigDecimal.ZERO.compareTo(createReqVO.getPrice())!=0){
            orderDO.setPrice(createReqVO.getPrice());
        }
        if (!ObjectUtils.isEmpty(createReqVO.getSpecifications())){
            orderDO.setSpecifications(createReqVO.getSpecifications());
        }
        orderDO.setChanel("Self Collection Point (SPX Express)");
        orderDO.setBank(applyNum);
        orderDO.setSId(createReqVO.getSId());
        int flag=size+1;
        orderDO.setOrderNumber(orderNum+"SG0"+flag+"DSH");
        orderDO.setTitle(orderNum+createReqVO.getProductName());
        orderDO.setStatus("-4");
        orderDO.setBank(applyNum+"AP0"+flag+"DSH");
        orderDO.setOwner("颜值电子数码科技股份有限公司");
        orderDO.setPrintFlag("0");
        return orderDO;
    }

    @Override
    public void updateProduct(ShopeeProductSaveReqVO updateReqVO) {
        // 校验存在
        validateProductExists(updateReqVO.getId());
        System.out.println(updateReqVO);
        // 更新
        ShopeeProductDO updateObj = BeanUtils.toBean(updateReqVO, ShopeeProductDO.class);
        shopeeProductMapper.updateById(updateObj);
    }

    @Override
    public void deleteProduct(String id) {
        // 校验存在

        // 删除
        shopeeProductMapper.deleteBatchIds(Arrays.asList(id.split(",")));
    }

    private void validateProductExists(Long id) {
        if (shopeeProductMapper.selectById(id) == null) {
            //throw exception(PRODUCT_NOT_EXISTS);
        }
    }

    @Override
    public List<ShopeeProductDO> getProduct(String ids) {
        return shopeeProductMapper.selectBatchIds(Arrays.asList(ids.split(",")));
    }

    @Override
    public PageResult<ShopeeProductDO> getProductPage(ShopeeProductPageReqVO pageReqVO) {
        PageResult<ShopeeProductDO> result = shopeeProductMapper.selectPage(pageReqVO);
        if (!ObjectUtils.isEmpty(result)){
            List<ShopeeProductDO> list = result.getList();
            list.stream().forEach(o->{
                List<ShopeeActivityDO> activityDOS = shopeeActivityMapper.selectList(new QueryWrapper<ShopeeActivityDO>().eq("s_id",userUtil.getSid()).eq("deleted",0).eq("type",0).orderByDesc("create_time").last(" limit 1"));
                if (!ObjectUtils.isEmpty(activityDOS)){
                    activityDOS.stream().forEach(s->{
                        List<ActivityGoodsDO> goodsDOS = activityGoodsMapper.selectList("activity_id", s.getId());
                        if (!ObjectUtils.isEmpty(goodsDOS)){
                            ActivityGoodsDO goodsDO = goodsDOS.get(0);
                            if (!ObjectUtils.isEmpty(goodsDO.getSpecifications())){
                                    JSONArray parse = (JSONArray) JSONArray.parse(goodsDO.getSpecifications());
                                    if (!ObjectUtils.isEmpty(parse)) {
                                        parse.forEach(p -> {
                                            Map<String, Object> tempMap = (Map<String, Object>) p;
                                            if (Integer.parseInt(tempMap.get("flag").toString()) == 0) {
                                                if (Integer.parseInt(tempMap.get("buyFlag").toString()) == 0) {
                                                    if (!ObjectUtils.isEmpty(tempMap.get("rate"))) {
                                                         o.setRate(tempMap.get("rate").toString());
                                                    }
                                                }
                                            }
                                        });
                                    }
                            }
                        }
                    });
                }
            });
            result.setList(list);
        }
        return result;

    }

    @Override
    public List<ShopeeProductDO> getShoppeeProducts(long sid) {
        return shopeeProductMapper.selectList(new QueryWrapper<ShopeeProductDO>()
                .eq("deleted",0)
                .eq("s_id",sid)
                .orderByDesc("create_time")
                .last(" limit 5 "));

    }

    @Override
    public void upsweptProducts(String id,Integer status) {

            List<ShopeeProductDO> productDOS = shopeeProductMapper.selectBatchIds(Arrays.asList(id.split(",")));
            if (!ObjectUtils.isEmpty(productDOS)){
                productDOS.forEach(f->{
                    f.setStatus(status);
                });
                shopeeProductMapper.updateBatch(productDOS);
            }
    }

    @Override
    public ShopeeProductDO getProductData(Long ids) {
        return shopeeProductMapper.selectById(ids);
    }

}