package com.srwasu.module.b2b.controller.admin;

import com.srwasu.module.b2b.service.B2bCooperativeFactoryService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@Tag(name = "用户")
@RestController
@RequestMapping("/b2b/get")
@Validated
public class B2bCooperativeFactoryController {
    @Resource
    private B2bCooperativeFactoryService b2bCooperativeFactoryService;

}
