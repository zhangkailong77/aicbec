package com.srwasu.module.race.dal.dataobject.country;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * @author yxs
 * @description 队伍国家信息
 * @create 2025/7/7 13:47
 */
@TableName("race_country")
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RaceCountryDO {
    /**
     * 国家代码
     */
    private String countryCode;
    /**
     * 国家名称（中文）
     */
    private String countryNameZh;
    /**
     * 国家名称（英文）
     */
    private String countryNameEn;
    /**
     * 电话区号
     */
    private String dialCode;
}
