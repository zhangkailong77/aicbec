package com.srwasu.module.ozon.controller.admin.company;


import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@RestController("OzonProductCompanyController")
@RequestMapping("/ozon/company")
@Tag(name = "ozon -公司接口")
@Validated
public class CompanyController {

}
