package com.srwasu.module.tiktok.service.categoryapplication;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.util.MyBatisUtils;
import com.srwasu.module.tiktok.controller.admin.categoryapplication.vo.CategoryApplicationPageReqVO;
import com.srwasu.module.tiktok.controller.admin.categoryapplication.vo.CategoryApplicationRespVO;
import com.srwasu.module.tiktok.controller.admin.categoryapplication.vo.CategoryApplicationSaveReqVO;
import com.srwasu.module.tiktok.dal.dataobject.categoryapplication.CategoryApplicationDO;
import com.srwasu.module.tiktok.dal.dataobject.categoryapplicationdetail.CategoryApplicationDetailDO;
import com.srwasu.module.tiktok.dal.mysql.categoryapplication.CategoryApplicationMapper;
import com.srwasu.module.tiktok.dal.mysql.categoryapplicationdetail.CategoryApplicationDetailMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.tiktok.enums.ErrorCodeConstants.CATEGORY_APPLICATION_NOT_EXISTS;

/**
 * tiktok商品分类资质申请 Service 实现类
 *
 * @author 管理员账号
 */
@Service
@Validated
public class CategoryApplicationServiceImpl implements CategoryApplicationService {

    @Resource
    private CategoryApplicationMapper categoryApplicationMapper;
    @Resource
    private CategoryApplicationDetailMapper categoryApplicationDetailMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createCategoryApplication(CategoryApplicationSaveReqVO createReqVO) {
        // 插入
        CategoryApplicationDO categoryApplication = BeanUtils.toBean(createReqVO, CategoryApplicationDO.class);
        categoryApplicationMapper.insert(categoryApplication);
        //关联资质申请数据列表
        Long id = categoryApplication.getId();

        List<CategoryApplicationDetailDO> collect = createReqVO.getCategoryApplicationDetailDOList().stream().peek(categoryApplicationDetailDO ->
                categoryApplicationDetailDO.setCategoryId(id)).collect(Collectors.toList());
        if (collect.size()!=0){
            categoryApplicationDetailMapper.insertBatch(collect);
        }

        // 返回
        return categoryApplication.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateCategoryApplication(CategoryApplicationSaveReqVO updateReqVO) {
        // 校验存在
        validateCategoryApplicationExists(updateReqVO.getId());
        // 更新
        CategoryApplicationDO updateObj = BeanUtils.toBean(updateReqVO, CategoryApplicationDO.class);
        categoryApplicationMapper.updateById(updateObj);
        categoryApplicationDetailMapper.updateBatch(updateReqVO.getCategoryApplicationDetailDOList());
    }

    @Override
    public void deleteCategoryApplication(Long id) {
        // 校验存在
        validateCategoryApplicationExists(id);
        // 删除
        categoryApplicationMapper.deleteById(id);
    }

    private void validateCategoryApplicationExists(Long id) {
        if (categoryApplicationMapper.selectById(id) == null) {
            throw exception(CATEGORY_APPLICATION_NOT_EXISTS);
        }
    }

    @Override
    public CategoryApplicationDO getCategoryApplication(Long id) {
        return categoryApplicationMapper.selectById(id);
    }

    @Override
    public PageResult<CategoryApplicationRespVO> getCategoryApplicationPage(CategoryApplicationPageReqVO pageReqVO) {
        PageResult<CategoryApplicationDO> result = categoryApplicationMapper.selectPage(pageReqVO);
        List<CategoryApplicationRespVO> collect = result.getList().stream().map(categoryApplicationDO -> {
            CategoryApplicationRespVO categoryApplicationRespVO = BeanUtils.toBean(categoryApplicationDO, CategoryApplicationRespVO.class);
            List<CategoryApplicationDetailDO> categoryApplicationDetailDOList = categoryApplicationDetailMapper.selectList(new LambdaQueryWrapperX<CategoryApplicationDetailDO>()
                    .eq(CategoryApplicationDetailDO::getCategoryId, categoryApplicationDO.getId()));
            categoryApplicationRespVO.setCategoryApplicationDetailDOList(categoryApplicationDetailDOList);
            return categoryApplicationRespVO;
        }).collect(Collectors.toList());
        // MyBatis Plus 查询
        IPage<CategoryApplicationRespVO> mpPage = MyBatisUtils.buildPage(pageReqVO);
        mpPage.setRecords(collect);
        mpPage.setTotal(result.getTotal());
        // 转换返回
        return new PageResult<>(mpPage.getRecords(), mpPage.getTotal());
    }

}