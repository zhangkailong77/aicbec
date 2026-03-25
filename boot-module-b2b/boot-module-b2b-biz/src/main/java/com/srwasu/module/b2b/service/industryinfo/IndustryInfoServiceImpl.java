package com.srwasu.module.b2b.service.industryinfo;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.google.common.collect.Lists;
import com.srwasu.framework.common.util.json.JsonUtils;
import com.srwasu.module.b2b.dal.dataobject.productinfo.ProductInfoDO;
import com.srwasu.module.b2b.dal.mysql.productinfo.ProductInfoMapper;
import com.srwasu.module.b2b.enums.DictTypeConstants;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import com.srwasu.module.b2b.controller.admin.industryinfo.vo.*;
import com.srwasu.module.b2b.dal.dataobject.industryinfo.IndustryInfoDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.b2b.dal.mysql.industryinfo.IndustryInfoMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * b2b-类目数据 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class IndustryInfoServiceImpl implements IndustryInfoService {

    @Resource
    private IndustryInfoMapper industryInfoMapper;

    @Resource
    private ProductInfoMapper productInfoMapper;

    @Resource
    private RedisTemplate redisTemplate;

    @Override
    public Integer createIndustryInfo(IndustryInfoSaveReqVO createReqVO) {
        // 插入
        IndustryInfoDO industryInfo = BeanUtils.toBean(createReqVO, IndustryInfoDO.class);
        industryInfoMapper.insert(industryInfo);
        // 返回
        return industryInfo.getId();
    }

    @Override
    public void updateIndustryInfo(IndustryInfoSaveReqVO updateReqVO) {
        // 校验存在
        validateIndustryInfoExists(updateReqVO.getId());
        // 更新
        IndustryInfoDO updateObj = BeanUtils.toBean(updateReqVO, IndustryInfoDO.class);
        industryInfoMapper.updateById(updateObj);
    }

    @Override
    public void deleteIndustryInfo(Integer id) {
        // 校验存在
        validateIndustryInfoExists(id);
        // 删除
        industryInfoMapper.deleteById(id);
    }

    private void validateIndustryInfoExists(Integer id) {
        if (industryInfoMapper.selectById(id) == null) {
//            throw exception(INDUSTRY_INFO_NOT_EXISTS);
        }
    }

    @Override
    public List<IndustryInfoDO> getIndustryInfo(String keywords, Integer level, Integer id) {
        boolean noCondition = true;
        QueryWrapper<IndustryInfoDO> queryWrapper = new QueryWrapper<>();

        if (!ObjectUtils.isEmpty(keywords)) {
            queryWrapper.like("keywords", keywords);
            noCondition = false;
        }
        if (!ObjectUtils.isEmpty(level)) {
            queryWrapper.eq("level", level);
            noCondition = false;
        }
        if (!ObjectUtils.isEmpty(id)) {
            queryWrapper.eq("id", id);
            noCondition = false;
        }

        if (noCondition) {
            // 尝试读取 Redis 中的 "_ALL" 数据
            String key = DictTypeConstants.INDUSTRY_TYPE + "_ALL";
            if (redisTemplate.hasKey(key)) {
                String json = redisTemplate.opsForValue().get(key).toString();
                List<IndustryInfoDO> list = JsonUtils.parseArray(json, IndustryInfoDO.class);
                return filterLevelTwo(list); // 默认只返回 level == 2 的数据
            } else {
                // 没有缓存，走数据库并缓存所有数据
                return fetchAndCacheData(new QueryWrapper<>(), true);
            }
        } else {
            // 有查询条件，直接查库
            return fetchAndCacheData(queryWrapper, false);
        }
    }


    // 查询数据库并缓存数据到 Redis
    private List<IndustryInfoDO> fetchAndCacheData(QueryWrapper<IndustryInfoDO> queryWrapper, boolean filterLevelTwo) {
        // 从数据库查询
        List<IndustryInfoDO> list = industryInfoMapper.selectList(queryWrapper);
        List<IndustryInfoDO> allData = industryInfoMapper.selectList(null);

        // 构建树形结构
        List<IndustryInfoDO> result = buildTree(list, allData);

        // 缓存到 Redis
        if(filterLevelTwo) {
            cacheToRedis(result);
        }

        // 根据需求决定是否只返回 level 为 2 的数据
        return filterLevelTwo ? filterLevelTwo(result) : result;
    }

    // 过滤只返回 level 为 2 的数据
    private List<IndustryInfoDO> filterLevelTwo(List<IndustryInfoDO> list) {
        return list.stream()
                .filter(item -> item.getLevel() == 2)
                .collect(Collectors.toList());
    }

    // 构建树结构
    private List<IndustryInfoDO> buildTree(List<IndustryInfoDO> roots, List<IndustryInfoDO> allData) {
        // 使用 Map 来避免重复和加速查找
        Map<Integer, IndustryInfoDO> map = allData.stream().collect(Collectors.toMap(IndustryInfoDO::getId, item -> item));

        // 遍历根节点，找到每个节点的子节点
        for (IndustryInfoDO root : roots) {
            root.setChildren(getChild(root.getId(), map));
        }

        return roots;
    }

    // 递归获取子节点并避免重复
    private List<IndustryInfoDO> getChild(Integer parentId, Map<Integer, IndustryInfoDO> map) {
        List<IndustryInfoDO> children = new ArrayList<>();

        for (IndustryInfoDO item : map.values()) {
            if (item.getParentId().equals(parentId)) {
                // 递归设置子节点
                item.setChildren(getChild(item.getId(), map));
                children.add(item);
            }
        }

        return children;
    }

    // 缓存到 Redis
    private void cacheToRedis(List<IndustryInfoDO> data) {
        // 直接以一个 key 存全部数据
        redisTemplate.opsForValue().set(
                DictTypeConstants.INDUSTRY_TYPE + "_ALL",
                JsonUtils.toJsonString(data)
        );
    }

    @Override
    public PageResult<IndustryInfoDO> getIndustryInfoPage(IndustryInfoPageReqVO pageReqVO) {
        return industryInfoMapper.selectPage(pageReqVO);
    }

    @Override
    public List<IndustryInfoDO> selectBatch() {
        return industryInfoMapper.selectList();
    }

    @Override
    public void batchUp(List<IndustryInfoDO> temps) {
        industryInfoMapper.updateBatch(temps);
    }

    @Override
    public List<IndustryInfoDO> getRecommendCategory(String creator) {
        QueryWrapper queryWrapper = new QueryWrapper();
        if (!ObjectUtils.isEmpty(creator)) {
            queryWrapper.eq("creator", creator);
        }
        List<ProductInfoDO> list = productInfoMapper.selectList(queryWrapper);
        if (!ObjectUtils.isEmpty(list)) {
            List<Long> ids = new ArrayList<>();
            list.forEach(l -> {
                ids.add(l.getProductCategoryId());
            });
            return industryInfoMapper.selectList("id", ids);
        }

        return null;
    }

    @Override
    public List<IndustryInfoDO> getIndustry(String id, Long userId) {

        List<IndustryInfoDO> infoDO = industryInfoMapper.selectBatchIds(Arrays.asList(id.split(",")));
        List<IndustryInfoDO> list = industryInfoMapper.selectList();
        List<IndustryInfoDO> results = new ArrayList<>();
        if (!ObjectUtils.isEmpty(infoDO)) {
            infoDO.stream().forEach(f -> {
                if (!ObjectUtils.isEmpty(f.getParentId())) {
                    if (f.getLevel() == 4) {
                        Integer parentIdThree = f.getParentId();
                        Optional<IndustryInfoDO> three = list.stream().filter(t -> t.getId().equals(parentIdThree)).findFirst();
                        if (!three.equals(Optional.empty())) {
                            IndustryInfoDO parentDo = three.get();
                            List<IndustryInfoDO> children = new ArrayList<>();
                            children.add(f);
                            parentDo.setChildren(children);
                            if (!ObjectUtils.isEmpty(parentDo.getParentId())) {
                                Integer parentIdTwo = parentDo.getParentId();
                                Optional<IndustryInfoDO> two = list.stream().filter(i -> i.getId().equals(parentIdTwo)).findFirst();
                                if (!two.equals(Optional.empty())) {
                                    IndustryInfoDO parenTwo = two.get();
                                    List<IndustryInfoDO> childrenTwo = new ArrayList<>();
                                    childrenTwo.add(parentDo);
                                    parenTwo.setChildren(childrenTwo);
                                    results.add(parenTwo);
                                }
                            }
                        }
                    } else {
                        Integer parentIdTwo = f.getParentId();
                        Optional<IndustryInfoDO> two = list.stream().filter(t -> t.getId().equals(parentIdTwo)).findFirst();
                        if (!two.equals(Optional.empty())) {
                            IndustryInfoDO infoTwo = two.get();
                            List<IndustryInfoDO> childrenTwo = new ArrayList<>();
                            childrenTwo.add(f);
                            infoTwo.setChildren(childrenTwo);
                            results.add(infoTwo);
                        }
                    }

                }
            });

        }
        return results;
    }


}