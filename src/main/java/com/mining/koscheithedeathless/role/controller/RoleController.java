package com.mining.koscheithedeathless.role.controller;


import com.mining.koscheithedeathless.role.repository.RoleRepository;
import com.mining.koscheithedeathless.role.dto.RoleDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/roles")
@RequiredArgsConstructor
public class RoleController {
    private final RoleRepository roleRepository;

    @GetMapping
    public List<RoleDto> getAllRoles() {
        return roleRepository.findAll().stream()
                .map(role -> {
                    RoleDto dto = new RoleDto();
                    dto.setRoleId(role.getRoleId());
                    dto.setRoleCode(role.getRoleCode());
                    dto.setRoleName(role.getRoleName());
                    if (role.getOrganizationType() != null) {
                        dto.setOrganizationTypeId(role.getOrganizationType().getOrganizationTypeId());
                    }
                    return dto;
                })
                .collect(Collectors.toList());
    }
}