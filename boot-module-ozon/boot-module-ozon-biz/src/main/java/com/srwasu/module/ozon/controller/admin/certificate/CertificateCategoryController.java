package com.srwasu.module.ozon.controller.admin.certificate;


import com.srwasu.framework.common.pojo.CommonResult;
import static com.srwasu.framework.common.pojo.CommonResult.success;
import com.srwasu.module.ozon.controller.admin.certificate.vo.CertificateCategoryVO;
import com.srwasu.module.ozon.service.certificate.ICertificateCategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.security.PermitAll;
import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author lambyang
 * @since 2025-01-20
 */
@RestController("OzonCertificateCategoryController")
@RequestMapping("/ozon/certificateCategory")
@Tag(name = "ozon -证书分类接口")
@Validated
public class CertificateCategoryController {

    @Autowired
    private ICertificateCategoryService certificateCategoryService;

    @GetMapping("/list")
    @Operation(summary = "获取所有证书分类")
    @PermitAll
    public CommonResult<List<CertificateCategoryVO>> getList(){
        return success(certificateCategoryService.getAllList());
    }
}
