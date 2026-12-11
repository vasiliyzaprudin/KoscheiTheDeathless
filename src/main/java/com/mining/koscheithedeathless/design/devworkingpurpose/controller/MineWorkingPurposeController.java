package com.mining.koscheithedeathless.design.devworkingpurpose.controller;

import com.mining.koscheithedeathless.design.devworkingpurpose.dto.MineWorkingPurposeSchemeDto;
import com.mining.koscheithedeathless.design.devworkingpurpose.model.WorkingCategory;
import com.mining.koscheithedeathless.design.devworkingpurpose.model.WorkingPurpose;
import com.mining.koscheithedeathless.design.devworkingpurpose.repository.WorkingCategoryRepository;
import com.mining.koscheithedeathless.design.devworkingpurpose.repository.WorkingPurposeRepository;
import com.mining.koscheithedeathless.design.devworkingpurpose.service.MineWorkingPurposeService;
import com.mining.koscheithedeathless.organization.model.Organization;
import com.mining.koscheithedeathless.organization.repository.OrganizationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/working-purpose")
@RequiredArgsConstructor
public class MineWorkingPurposeController {

    private final MineWorkingPurposeService service;
    private final OrganizationRepository organizationRepository;
    private final WorkingCategoryRepository categoryRepository;
    private final WorkingPurposeRepository purposeRepository;


    @GetMapping("/organizations")
    public List<Organization> getUndergroundMines() {
        return organizationRepository.findAll().stream()
                .filter(org -> org.getOrganizationType().getOrganizationTypeCode().equals("UNDERGROUND_MINE"))
                .collect(Collectors.toList());
    }

    @GetMapping("/categories")
    public List<WorkingCategory> getCategories() {
        return categoryRepository.findAll();
    }

    @GetMapping("/purposes")
    public List<WorkingPurpose> getPurposes() {
        return purposeRepository.findAll();
    }

    @PostMapping("/scheme")
    public ResponseEntity<?> saveScheme(@RequestBody MineWorkingPurposeSchemeDto dto) {
        try {
            service.saveScheme(dto);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}