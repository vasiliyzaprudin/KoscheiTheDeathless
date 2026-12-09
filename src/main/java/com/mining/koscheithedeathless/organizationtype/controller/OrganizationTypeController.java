package com.mining.koscheithedeathless.organizationtype.controller;


import com.mining.koscheithedeathless.organizationtype.dto.OrganizationTypeDto;
import com.mining.koscheithedeathless.organizationtype.service.OrganizationTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/organization-types")
@RequiredArgsConstructor
public class OrganizationTypeController {

    private final OrganizationTypeService organizationTypeService;

    @GetMapping
    public List<OrganizationTypeDto> getAll() {
        return organizationTypeService.getAllOrganizationTypes();
    }
}