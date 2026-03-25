package com.srwasu.module.ozon.convert.warehouse;

import com.srwasu.module.ozon.controller.admin.warehouse.dto.WarehouseRespDTO;
import com.srwasu.module.ozon.controller.admin.warehouse.dto.WarehouseSaveReqDTO;
import com.srwasu.module.ozon.dal.dataobject.warehouse.WarehouseDO;
import com.srwasu.module.ozon.controller.admin.warehouse.vo.OzonAddressVO;
import com.srwasu.module.ozon.controller.admin.warehouse.vo.OzonDayVO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * srwasu-cbec-null.java
 *
 * @author 这货不是酷盖
 * @date 2025/02/05
 **/
@Mapper(componentModel = "spring")
public interface WarehouseConvert {

    WarehouseConvert INSTANCE = Mappers.getMapper(WarehouseConvert.class);

    /**
     * 将 WarehouseSaveReqVO 转换为 WarehouseDO
     */
    @Mapping(target = "address", source = "address", qualifiedByName = "serializeAddress")
    @Mapping(target = "workDays", source = "workDays", qualifiedByName = "serializeWorkDays")
    @Mapping(target = "returnAddress", source = "returnAddress", qualifiedByName = "serializeAddress")
    @Mapping(target = "isSamePhone", source = "isSamePhone")
    @Mapping(target = "isSameAddress", source = "isSameAddress")
    @Mapping(target = "isSameCompany", source = "isSameCompany")
    WarehouseDO toWarehouseDO(WarehouseSaveReqDTO warehouseSaveReqDTO);

    /**
     * 将 WarehouseDO 转换为 WarehouseRespVO
     */
    @Mapping(target = "address", source = "address", qualifiedByName = "deserializeAddress")
    @Mapping(target = "workDays", source = "workDays", qualifiedByName = "deserializeWorkDays")
    @Mapping(target = "returnAddress", source = "returnAddress", qualifiedByName = "deserializeAddress")
    WarehouseRespDTO toWarehouseRespVO(WarehouseDO warehouseDO);

    // 自定义序列化方法
    @Named("serializeAddress")
    default String serializeAddress(OzonAddressVO addressObject) {
        return com.alibaba.fastjson.JSON.toJSONString(addressObject);
    }

    @Named("serializeWorkDays")
    default String serializeWorkDays(List<OzonDayVO> workDays) {
        return com.alibaba.fastjson.JSON.toJSONString(workDays);
    }

    // 自定义反序列化方法
    @Named("deserializeAddress")
    default OzonAddressVO deserializeAddress(String addressJson) {
        return com.alibaba.fastjson.JSON.parseObject(addressJson, OzonAddressVO.class);
    }

    @Named("deserializeWorkDays")
    default List<OzonDayVO> deserializeWorkDays(String workDaysJson) {
        return com.alibaba.fastjson.JSON.parseObject(workDaysJson, new com.alibaba.fastjson.TypeReference<List<OzonDayVO>>() {});
    }

}
