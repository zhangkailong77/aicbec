package com.srwasu.module.tiktok.service.warehouses;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.module.tiktok.controller.admin.warehouses.vo.WarehousesPageReqVO;
import com.srwasu.module.tiktok.controller.admin.warehouses.vo.WarehousesSaveReqVO;
import com.srwasu.module.tiktok.dal.dataobject.warehouses.TiktokWarehousesDO;
import com.srwasu.module.tiktok.dal.mysql.warehouses.TiktokWarehousesMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.tiktok.enums.ErrorCodeConstants.WAREHOUSES_NOT_EXISTS1;

/**
 * tiktok仓库 Service 实现类
 *
 * @author 管理员账号
 */
@Service
@Validated
public class TiktokWarehousesServiceImpl implements TiktokWarehousesService {

    @Resource
    private TiktokWarehousesMapper tiktokWarehousesMapper;

    @Override
    public Integer createWarehouses(WarehousesSaveReqVO createReqVO) {
        // 插入
        TiktokWarehousesDO warehouses = BeanUtils.toBean(createReqVO, TiktokWarehousesDO.class);
        tiktokWarehousesMapper.insert(warehouses);
        // 返回
        return warehouses.getId();
    }

    @Override
    public void updateWarehouses(WarehousesSaveReqVO updateReqVO) {
        // 校验存在
        validateWarehousesExists(updateReqVO.getId());
        // 更新
        TiktokWarehousesDO updateObj = BeanUtils.toBean(updateReqVO, TiktokWarehousesDO.class);
        tiktokWarehousesMapper.updateById(updateObj);
    }

    @Override
    public void deleteWarehouses(Integer id) {
        // 校验存在
        validateWarehousesExists(id);
        // 删除
        tiktokWarehousesMapper.deleteById(id);
    }

    private void validateWarehousesExists(Integer id) {
        if (tiktokWarehousesMapper.selectById(id) == null) {
            throw exception(WAREHOUSES_NOT_EXISTS1);
        }
    }

    @Override
    public TiktokWarehousesDO getWarehouses(Integer id) {
        return tiktokWarehousesMapper.selectById(id);
    }

    @Override
    public PageResult<TiktokWarehousesDO> getWarehousesPage(WarehousesPageReqVO pageReqVO) {
        return tiktokWarehousesMapper.selectPage(pageReqVO);
    }

}