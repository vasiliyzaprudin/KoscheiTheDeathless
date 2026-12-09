package com.mining.koscheithedeathless.organizationtype.service;


import com.mining.koscheithedeathless.organizationtype.dto.OrganizationTypeDto;
import com.mining.koscheithedeathless.organizationtype.model.OrganizationType;
import com.mining.koscheithedeathless.organizationtype.repository.OrganizationTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrganizationTypeService {

    private final OrganizationTypeRepository repository;

    // Добавь этот метод
    public List<OrganizationTypeDto> getAllOrganizationTypes() {
        return repository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    private OrganizationTypeDto mapToDto(OrganizationType entity) {
        OrganizationTypeDto dto = new OrganizationTypeDto();
        dto.setOrganizationTypeId(entity.getOrganizationTypeId());
        dto.setOrganizationTypeCode(entity.getOrganizationTypeCode());
        dto.setOrganizationTypeName(entity.getOrganizationTypeName());
        return dto;
    }
}