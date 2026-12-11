package com.mining.koscheithedeathless.design.devworkingpurpose.service;

import com.mining.koscheithedeathless.design.devworkingpurpose.dto.MineWorkingPurposeDto;
import com.mining.koscheithedeathless.design.devworkingpurpose.dto.MineWorkingPurposeSchemeDto;
import com.mining.koscheithedeathless.design.devworkingpurpose.model.*;
import com.mining.koscheithedeathless.design.devworkingpurpose.repository.*;
import com.mining.koscheithedeathless.organization.model.Organization;
import com.mining.koscheithedeathless.organization.repository.OrganizationRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MineWorkingPurposeService {

    private final MineWorkingPurposeSchemeRepository schemeRepository;
    private final WorkingCategoryRepository categoryRepository;
    private final WorkingPurposeRepository purposeRepository;
    private final OrganizationRepository organizationRepository;

    @Transactional
    public void saveScheme(MineWorkingPurposeSchemeDto dto) {
        Organization org = organizationRepository.findById(dto.getOrganizationId())
                .orElseThrow(() -> new RuntimeException("Organization not found"));

        MineWorkingPurposeScheme scheme = new MineWorkingPurposeScheme();
        scheme.setOrganization(org);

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
}