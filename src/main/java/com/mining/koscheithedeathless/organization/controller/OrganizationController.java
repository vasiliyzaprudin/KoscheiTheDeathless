package com.mining.koscheithedeathless.organization.controller;

import com.mining.koscheithedeathless.organization.dto.OrganizationResponse;
import com.mining.koscheithedeathless.organization.repository.OrganizationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/organizations")
@RequiredArgsConstructor
public class OrganizationController {

    private final OrganizationRepository organizationRepository;

    @GetMapping
    public List<OrganizationResponse> getAll() {
        return organizationRepository.findAll().stream()
                .map(OrganizationResponse::from)
                .collect(Collectors.toList());
    }
}