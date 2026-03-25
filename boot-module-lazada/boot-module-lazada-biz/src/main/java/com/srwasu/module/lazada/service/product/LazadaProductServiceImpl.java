package com.srwasu.module.lazada.service.product;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.srwasu.module.lazada.dal.dataobject.order.LazadaOrderDO;
import com.srwasu.module.lazada.dal.mysql.order.LazadaOrderMapper;
import com.srwasu.module.lazada.utils.LazadaUserUtil;

import org.apache.commons.lang3.ObjectUtils;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import com.srwasu.module.lazada.controller.admin.product.vo.*;
import com.srwasu.module.lazada.dal.dataobject.product.LazadaProductDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.lazada.dal.mysql.product.LazadaProductMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;


/**
 * lazada商品 Service 实现类
 *
 * @author 管理员账号
 */
@Service("LAZADAPRODUCT")
@Validated
public class LazadaProductServiceImpl implements LazadaProductService {

    @Resource
    private LazadaProductMapper lazadaProductMapper;

    @Resource
    private LazadaUserUtil userUtil;

    @Resource
    private LazadaOrderMapper lazadaOrderMapper;

    @Override
    public Long createProduct(ProductSaveReqVO createReqVO) {
        // 插入
        LazadaProductDO product = BeanUtils.toBean(createReqVO, LazadaProductDO.class);
        lazadaProductMapper.insert(product);
        // 返回
        // 返回
        Long orderCount = lazadaOrderMapper.selectCount(new QueryWrapper<LazadaOrderDO>()
                .eq("s_id",  userUtil.getSid()));
//        Long orderCount=0l;
        if (orderCount==0){

            //创建商品成功上架后 模拟待发货订单数据和退货数据
            List<LazadaOrderDO> batchParam=new ArrayList<>();
            String orderNum= LocalDateTime.now().getYear()+"";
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
                LazadaOrderDO lazadaOrderDO1 =new LazadaOrderDO();
                if (!ObjectUtils.isEmpty(product.getSpecifications())){
                    lazadaOrderDO1.setSpecifications(product.getSpecifications());
                }
                if (!ObjectUtils.isEmpty(product.getProductImg())){
                    lazadaOrderDO1.setProductImg(product.getProductImg());
                }
                if (!ObjectUtils.isEmpty(createReqVO.getPrice()) && BigDecimal.ZERO.compareTo(createReqVO.getPrice())!=0){
                    lazadaOrderDO1.setPrice(createReqVO.getPrice());
                }
                lazadaOrderDO1.setOwner("颜值电子数码科技股份有限公司");
                lazadaOrderDO1.setChanel("Self Collection Point (SPX Express)");
                lazadaOrderDO1.setBank(applyNum+"AP0"+(i+3));
                lazadaOrderDO1.setStatus("-5");
                lazadaOrderDO1.setSId(product.getSId());
                lazadaOrderDO1.setTitle(orderNum+product.getProductName());
                lazadaOrderDO1.setOrderNumber(orderNum+"RG0"+(i+2));
                lazadaOrderDO1.setRefundAmount(createReqVO.getPrice()+"");
                lazadaOrderDO1.setNum(i+1);
                lazadaOrderDO1.setTotalPrice(createReqVO.getPrice().multiply(new BigDecimal(i+1)).setScale(2));
                lazadaOrderDO1.setOrderUser("颜值电子数码科技股份有限公司");
                if (i==0){
                    lazadaOrderDO1.setRefundType("买家仅退款订单");
                    lazadaOrderDO1.setReason("包裹未送达");
                }
                if (i==1){
                    lazadaOrderDO1.setRefundType("买家仅退款订单");
                    lazadaOrderDO1.setReason("收到错误的商品");
                }
                if (i==2){
                    lazadaOrderDO1.setRefundType("买家退货退款订单");
                    lazadaOrderDO1.setReason("瑕疵品");
                }
                lazadaOrderDO1.setLogistics("已送达");
                batchParam.add(lazadaOrderDO1);

            }

            lazadaOrderMapper.insertBatch(batchParam);
        }

        return product.getId();
    }

    private LazadaOrderDO getSgoOrderDO(ProductSaveReqVO createReqVO, int size) {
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

        LazadaOrderDO lazadaOrderDO =new LazadaOrderDO();
        if (!ObjectUtils.isEmpty(createReqVO.getProductImg())){
            lazadaOrderDO.setProductImg(createReqVO.getProductImg());
        }
        if (!ObjectUtils.isEmpty(createReqVO.getPrice()) && BigDecimal.ZERO.compareTo(createReqVO.getPrice())!=0){
            lazadaOrderDO.setPrice(createReqVO.getPrice());
        }
        if (!ObjectUtils.isEmpty(createReqVO.getSpecifications())){
            lazadaOrderDO.setSpecifications(createReqVO.getSpecifications());
        }

        lazadaOrderDO.setChanel("Self Collection Point (SPX Express)");
        lazadaOrderDO.setBank(applyNum);
        lazadaOrderDO.setSId(createReqVO.getSId());
        int flag=size+1;
        lazadaOrderDO.setOrderNumber(orderNum+"SG0"+flag);
        lazadaOrderDO.setTitle(orderNum+createReqVO.getProductName());
        lazadaOrderDO.setNum(flag);
        lazadaOrderDO.setTotalPrice(createReqVO.getPrice().multiply(new BigDecimal(flag)).setScale(2));
        lazadaOrderDO.setStatus("-6");
        lazadaOrderDO.setBank(applyNum+"AP0"+flag);
        lazadaOrderDO.setOwner("颜值电子数码科技股份有限公司");
        lazadaOrderDO.setPrintFlag("0");
        lazadaOrderDO.setOrderUser("颜值电子数码科技股份有限公司");
        return lazadaOrderDO;
    }

    @Override
    public void updateProduct(ProductSaveReqVO updateReqVO) {
        // 校验存在
        validateProductExists(updateReqVO.getId());
        // 更新
        LazadaProductDO updateObj = BeanUtils.toBean(updateReqVO, LazadaProductDO.class);
        lazadaProductMapper.updateById(updateObj);
    }

    @Override
    public void deleteProduct(Long id) {
        // 校验存在
        validateProductExists(id);
        // 删除
        lazadaProductMapper.deleteById(id);
    }

    private void validateProductExists(Long id) {

    }

    @Override
    public LazadaProductDO getProduct(Long id) {
        return lazadaProductMapper.selectById(id);
    }

    @Override
    public PageResult<LazadaProductDO> getProductPage(ProductPageReqVO pageReqVO) {
        return lazadaProductMapper.selectPage(pageReqVO);
    }

}