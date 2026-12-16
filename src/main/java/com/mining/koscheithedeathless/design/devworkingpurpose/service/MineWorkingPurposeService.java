package com.mining.koscheithedeathless.design.devworkingpurpose.service;

import com.mining.koscheithedeathless.design.devsupport.repository.MineSupportSchemeRepository;
import com.mining.koscheithedeathless.design.devworkingpurpose.dto.MineWorkingPurposeDto;
import com.mining.koscheithedeathless.design.devworkingpurpose.dto.MineWorkingPurposeSchemeDto;
import com.mining.koscheithedeathless.design.devworkingpurpose.model.*;
import com.mining.koscheithedeathless.design.devworkingpurpose.repository.*;
import com.mining.koscheithedeathless.organization.model.Organization;
import com.mining.koscheithedeathless.organization.repository.OrganizationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MineWorkingPurposeService {

    private final MineWorkingPurposeSchemeRepository schemeRepository;
    private final WorkingCategoryRepository categoryRepository;
    private final WorkingPurposeRepository purposeRepository;
    private final OrganizationRepository organizationRepository;
    private final MineSupportSchemeRepository mineSupportSchemeRepository;

    @Transactional(readOnly = true)
    public List<MineWorkingPurposeSchemeDto> getSchemesByOrganization(Long organizationId) {
        List<MineWorkingPurposeScheme> schemes = schemeRepository.findByOrganization_OrganizationId(organizationId);

        return schemes.stream().map(scheme -> {
            MineWorkingPurposeSchemeDto dto = new MineWorkingPurposeSchemeDto();
            dto.setMineWorkingPurposeSchemeId(scheme.getMineWorkingPurposeSchemeId());
            dto.setMineWorkingPurposeSchemeCode(scheme.getMineWorkingPurposeSchemeCode());
            dto.setMineWorkingPurposeSchemeDescription(scheme.getMineWorkingPurposeSchemeDescription());

            List<MineWorkingPurposeDto> purposeDtos = scheme.getPurposes().stream()
                    .sorted(Comparator.comparing(MineWorkingPurpose::getSequenceNumber))
                    .map(p -> {
                        MineWorkingPurposeDto pDto = new MineWorkingPurposeDto();
                        pDto.setWorkingCategoryId(p.getWorkingCategory().getWorkingCategoryId());
                        pDto.setWorkingCategoryName(p.getWorkingCategory().getWorkingCategoryName());
                        pDto.setWorkingPurposeId(p.getWorkingPurpose().getWorkingPurposeId());
                        pDto.setWorkingPurposeName(p.getWorkingPurpose().getWorkingPurposeName());
                        pDto.setSequenceNumber(p.getSequenceNumber());
                        return pDto;
                    }).collect(Collectors.toList());

            dto.setPurposes(purposeDtos);
            return dto;
        }).collect(Collectors.toList());
    }

    @Transactional
    public void saveScheme(MineWorkingPurposeSchemeDto dto) {
        if (dto.getMineWorkingPurposeSchemeCode() == null
                || dto.getMineWorkingPurposeSchemeCode().isBlank()) {
            throw new RuntimeException("Код схемы обязателен");
        }
        if (dto.getMineWorkingPurposeSchemeDescription() == null
                || dto.getMineWorkingPurposeSchemeDescription().isBlank()) {
            throw new RuntimeException("Описание схемы обязательно");
        }

        Organization org = organizationRepository.findById(dto.getOrganizationId())
                .orElseThrow(() -> new RuntimeException("Organization not found"));

        MineWorkingPurposeScheme scheme = new MineWorkingPurposeScheme();
        scheme.setOrganization(org);
        scheme.setMineWorkingPurposeSchemeCode(dto.getMineWorkingPurposeSchemeCode());
        scheme.setMineWorkingPurposeSchemeDescription(dto.getMineWorkingPurposeSchemeDescription());

        List<MineWorkingPurpose> purposes = new ArrayList<>();
        for (MineWorkingPurposeDto pDto : dto.getPurposes()) {
            WorkingCategory category = categoryRepository.findById(pDto.getWorkingCategoryId())
                    .orElseThrow(() -> new RuntimeException("Category not found"));
            WorkingPurpose purpose = purposeRepository.findById(pDto.getWorkingPurposeId())
                    .orElseThrow(() -> new RuntimeException("Purpose not found"));

            MineWorkingPurpose mwp = new MineWorkingPurpose();
            mwp.setScheme(scheme);
            mwp.setWorkingCategory(category);
            mwp.setWorkingPurpose(purpose);
            mwp.setSequenceNumber(pDto.getSequenceNumber());
            purposes.add(mwp);
        }
        scheme.setPurposes(purposes);
        schemeRepository.save(scheme);
    }

    @Transactional
    public void updateScheme(Long id, MineWorkingPurposeSchemeDto dto) {
        if (dto.getMineWorkingPurposeSchemeCode() == null
                || dto.getMineWorkingPurposeSchemeCode().isBlank()) {
            throw new RuntimeException("Код схемы обязателен");
        }
        if (dto.getMineWorkingPurposeSchemeDescription() == null
                || dto.getMineWorkingPurposeSchemeDescription().isBlank()) {
            throw new RuntimeException("Описание схемы обязательно");
        }

        MineWorkingPurposeScheme scheme = schemeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Scheme not found"));

        scheme.setMineWorkingPurposeSchemeCode(dto.getMineWorkingPurposeSchemeCode());
        scheme.setMineWorkingPurposeSchemeDescription(dto.getMineWorkingPurposeSchemeDescription());


        scheme.getPurposes().clear();

        for (MineWorkingPurposeDto pDto : dto.getPurposes()) {
            WorkingCategory category = categoryRepository.findById(pDto.getWorkingCategoryId())
                    .orElseThrow(() -> new RuntimeException("Category not found"));
            WorkingPurpose purpose = purposeRepository.findById(pDto.getWorkingPurposeId())
                    .orElseThrow(() -> new RuntimeException("Purpose not found"));

            MineWorkingPurpose mwp = new MineWorkingPurpose();
            mwp.setScheme(scheme);
            mwp.setWorkingCategory(category);
            mwp.setWorkingPurpose(purpose);
            mwp.setSequenceNumber(pDto.getSequenceNumber());
            scheme.getPurposes().add(mwp);
        }
        schemeRepository.save(scheme);
    }

    // Удаляет схему назначения, если на неё нет ссылок из схем крепи рудников
    @Transactional
    public void deleteScheme(Long schemeId) {
        // Проверка существования
        if (!schemeRepository.existsById(schemeId)) {
            throw new IllegalArgumentException("Схема назначения не найдена: " + schemeId);
        }

        // Проверка: есть ли схемы крепи, ссылающиеся на эту схему назначения
        if (mineSupportSchemeRepository
                .existsByMineWorkingPurposeScheme_MineWorkingPurposeSchemeId(schemeId)) {
            throw new IllegalArgumentException(
                    "Нельзя удалить схему назначения: к ней привязаны схемы крепи. " +
                            "Сначала удалите все схемы крепи, использующие эту схему назначения.");
        }

        schemeRepository.deleteById(schemeId);
    }
}