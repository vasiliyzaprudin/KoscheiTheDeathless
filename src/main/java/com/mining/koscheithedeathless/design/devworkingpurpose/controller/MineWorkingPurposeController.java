package com.mining.koscheithedeathless.design.devworkingpurpose.controller;

import com.mining.koscheithedeathless.design.devworkingpurpose.dto.MineWorkingPurposeSchemeDto;
import com.mining.koscheithedeathless.design.devworkingpurpose.model.WorkingCategory;
import com.mining.koscheithedeathless.design.devworkingpurpose.model.WorkingPurpose;
import com.mining.koscheithedeathless.design.devworkingpurpose.repository.MineWorkingPurposeSchemeRepository;
import com.mining.koscheithedeathless.design.devworkingpurpose.repository.WorkingCategoryRepository;
import com.mining.koscheithedeathless.design.devworkingpurpose.repository.WorkingPurposeRepository;
import com.mining.koscheithedeathless.design.devworkingpurpose.service.MineWorkingPurposeService;
import com.mining.koscheithedeathless.organization.model.Organization;
import com.mining.koscheithedeathless.organization.repository.OrganizationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/working-purpose")
@RequiredArgsConstructor
public class MineWorkingPurposeController {

    private final MineWorkingPurposeService service;
    private final OrganizationRepository organizationRepository;
    private final WorkingCategoryRepository categoryRepository;
    private final WorkingPurposeRepository purposeRepository;
    private final MineWorkingPurposeSchemeRepository schemeRepository;

    // 1. Возвращаем только Map (ID и Name), чтобы не тянуть ленивые связи Organization
    @GetMapping("/organizations")
    @Transactional(readOnly = true)
    public List<Map<String, Object>> getUndergroundMines() {
        return organizationRepository.findAll().stream()
                .filter(org -> "UNDERGROUND_MINE".equals(org.getOrganizationType().getOrganizationTypeCode()))
                .map(org -> Map.<String, Object>of(
                        "organizationId", org.getOrganizationId(),
                        "organizationName", org.getOrganizationName()
                ))
                .collect(Collectors.toList());
    }

    @GetMapping("/categories")
    public List<WorkingCategory> getCategories() {
        return categoryRepository.findAll();
    }

    // 2. Здесь важно, чтобы отработал JOIN FETCH в репозитории
    // Или мы используем @Transactional, чтобы сессия была открыта при сериализации
    @GetMapping("/purposes")
    @Transactional(readOnly = true)
    public List<WorkingPurpose> getPurposes() {
        return purposeRepository.findAll();
        // ВНИМАНИЕ: Если здесь вылетит LazyInitializationException на workingCategory,
        // нужно добавить в WorkingPurposeRepository метод findAllWithCategory() c @Query JOIN FETCH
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

    @GetMapping("/schemes")
    public List<MineWorkingPurposeSchemeDto> getSchemes(@RequestParam Long organizationId) {
        return service.getSchemesByOrganization(organizationId);
    }

    @DeleteMapping("/scheme/{id}")
    public ResponseEntity<?> deleteScheme(@PathVariable Long id) {
        if (!schemeRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        schemeRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/scheme/{id}")
    public ResponseEntity<?> updateScheme(@PathVariable Long id,
                                          @RequestBody MineWorkingPurposeSchemeDto dto) {
        try {
            service.updateScheme(id, dto);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}