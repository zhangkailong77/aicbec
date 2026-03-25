package com.srwasu.module.b2b.service.dictinfo;

import com.srwasu.framework.common.util.date.LocalDateTimeUtils;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;
import com.srwasu.module.b2b.controller.admin.dictinfo.vo.*;
import com.srwasu.module.b2b.dal.dataobject.dictinfo.DictInfoDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.b2b.dal.mysql.dictinfo.DictInfoMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.b2b.enums.ErrorCodeConstants.*;

/**
 * b2b -字典值 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class DictInfoServiceImpl implements DictInfoService {

    @Resource
    private DictInfoMapper dictInfoMapper;

    @Override
    public Integer createDictInfo(DictInfoSaveReqVO createReqVO) {
        // 插入
//        DictInfoDO dictInfo = BeanUtils.toBean(createReqVO, DictInfoDO.class);
//        dictInfoMapper.insert(dictInfo);
        String s="Afghanistan,Aland Islands,Albania,Alderney,Algeria,American Samoa,Andorra,Angola,Anguilla,Antarctica,Antigua and Barbuda,Argentina,Armenia,Aruba,Ascension Island,Australia,Austria,Azerbaijan,Bahamas,Bahrain,Bangladesh,Barbados,Belarus,Belgium,Belize,Benin,Bermuda,Bhutan,Bolivia,Bosnia and Herzegovina,Botswana,Bouvet Island,Brazil,British Indian Ocean Territory,Brunei Darussalam,Bulgaria,Burkina Faso,Burundi,Cambodia,Cameroon,Canada,Cape Verde,Cayman Islands,Central African Republic,Chad,Chile,China,Christmas Island,Cocos (Keeling) Islands,Colombia,Comoros,Congo,  The Democratic Republic Of The,Congo,  The Republic of Congo,Cook Islands,Costa Rica,Cote D'Ivoire,Croatia (local name: Hrvatska),Cuba,Cyprus,Czech Republic,Denmark,Djibouti,Dominica,Dominican Republic,East Timor,Ecuador,Egypt,El Salvador,Equatorial Guinea,Eritrea,Estonia,Ethiopia,Falkland Islands (Malvinas),Faroe Islands,Fiji,Finland,France,France Metropolitan,French Guiana,French Polynesia,French Southern Territories,Gabon,Gambia,Georgia,Germany,Ghana,Gibraltar,Greece,Greenland,Grenada,Guadeloupe,Guam,Guatemala,Guernsey,Guinea,Guinea-Bissau,Guyana,Haiti,Heard and Mc Donald Islands,Honduras,Hong Kong S.A.R.,Hungary,Iceland,India,Indonesia,Iran (Islamic Republic of),Iraq,Ireland,Isle of Man,Israel,Italy,Jamaica,Japan,Jersey,Jordan,Kazakhstan,Kenya,Kiribati,Kosovo,Kuwait,Kyrgyzstan,Lao People's Democratic Republic,Latvia,Lebanon,Lesotho,Liberia,Libya,Liechtenstein,Lithuania,Luxembourg,Macao S.A.R.,Macedonia,Madagascar,Malawi,Malaysia,Maldives,Mali,Malta,Marshall Islands,Martinique,Mauritania,Mauritius,Mayotte,Mexico,Micronesia,Moldova,Monaco,Mongolia,Montenegro,Montserrat,Morocco,Mozambique,Myanmar,Namibia,Nauru,Nepal,Netherlands,Netherlands Antilles,New Caledonia,New Zealand,Nicaragua,Niger,Nigeria,Niue,Norfolk Island,North Korea,Northern Mariana Islands,Norway,Oman,Pakistan,Palau,Palestine,Panama,Papua New Guinea,Paraguay,Peru,Philippines,Pitcairn,Poland,Portugal,Qatar,Reunion,Romania,Russian Federation,Rwanda,Saint Barthelemy,Saint Kitts and Nevis,Saint Lucia,Saint Martin,Saint Vincent and the Grenadines,Samoa,San Marino,Sao Tome and Principe,Saudi Arabia,Scotland,Senegal,Serbia,Seychelles,Sierra Leone,Singapore,Slovakia (Slovak Republic),Slovenia,Solomon Islands,Somalia,South Africa,South Georgia and the South Sandwich Islands,South Korea,South Sudan,Spain,Sri Lanka,St. Helena,St. Pierre and Miquelon,Sudan,Suriname,Svalbard and Jan Mayen Islands,Swaziland,Sweden,Switzerland,Syrian Arab Republic,Taiwan,Tajikistan,Tanzania,Thailand,Timor-Leste,Togo,Tokelau,Tonga,Trinidad and Tobago,Tunisia,Turkey,Turkmenistan,Turks and Caicos Islands,Tuvalu,Uganda,Ukraine,United Arab Emirates,United Kingdom,United States,United States Minor Outlying Islands,Uruguay,Uzbekistan,Vanuatu,Vatican City State (Holy See),Venezuela,Vietnam,Virgin Islands (British),Virgin Islands (U.S.),Wallis And Futuna Islands,Western Sahara,Yemen,Yugoslavia,Zambia,Zanzibar,Zimbabwe,Curacao,Sint Maarten";
        String[] split = s.split(",");
        List<DictInfoDO> list=new ArrayList<>();
        Arrays.stream(split).forEach(f->{
            DictInfoDO infoDO=new DictInfoDO();
            infoDO.setName(f);
            infoDO.setType(10);
            list.add(infoDO);
        });
        dictInfoMapper.insertBatch(list);
        return  null;
//        return dictInfo.getId();
    }

    @Override
    public void updateDictInfo(DictInfoSaveReqVO updateReqVO) {
        // 校验存在
        validateDictInfoExists(updateReqVO.getId());
        // 更新
        DictInfoDO updateObj = BeanUtils.toBean(updateReqVO, DictInfoDO.class);
        dictInfoMapper.updateById(updateObj);
    }

    @Override
    public void deleteDictInfo(Integer id) {
        // 校验存在
        validateDictInfoExists(id);
        // 删除
        dictInfoMapper.deleteById(id);
    }

    private void validateDictInfoExists(Integer id) {
        if (dictInfoMapper.selectById(id) == null) {
//            throw exception(DICT_INFO_NOT_EXISTS);
        }
    }

    @Override
    public DictInfoDO getDictInfo(Integer id) {
        return dictInfoMapper.selectById(id);
    }

    @Override
    public PageResult<DictInfoDO> getDictInfoPage(DictInfoPageReqVO pageReqVO) {
        pageReqVO.setPageSize(1000);
        return dictInfoMapper.selectPage(pageReqVO);
    }

}