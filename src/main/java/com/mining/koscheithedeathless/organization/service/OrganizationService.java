package com.mining.koscheithedeathless.organization.service;

import com.mining.koscheithedeathless.organization.dto.OrganizationRequest;
import com.mining.koscheithedeathless.organization.model.Organization;
import com.mining.koscheithedeathless.organization.repository.OrganizationRepository;
import com.mining.koscheithedeathless.organizationtype.model.OrganizationType;
import com.mining.koscheithedeathless.organizationtype.repository.OrganizationTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrganizationService {
    private final OrganizationRepository organizationRepository;
    private final OrganizationTypeRepository organizationTypeRepository;

    @Transactional(readOnly = true)
    public List<Organization> getAllOrganizations() {
        return organizationRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Organization> getActiveOrganizations() {
        return organizationRepository.findAll().stream()
                .filter(Organization::isOrganizationEnabled)
                .toList();
    }

    @Transactional(readOnly = true)
    public Organization getOrganizationById(Long organizationId) {
        return organizationRepository.findById(organizationId)
                .orElseThrow(() -> new RuntimeException("Организация не найдена: " + organizationId));
    }

    // @Transactional — всё, что происходит внутри метода, выполняется как одна транзакция
    @Transactional
    public Organization createOrganization(OrganizationRequest request) {
        Organization organization = new Organization();
        organization.setOrganizationCode(request.getOrganizationCode());
        organization.setOrganizationName(request.getOrganizationName());
        organization.setOrganizationAddress(request.getOrganizationAddress());
        organization.setOrganizationDescription(request.getOrganizationDescription());

        OrganizationType type = organizationTypeRepository.findById(request.getOrganizationTypeId())
                .orElseThrow(() -> new RuntimeException("Тип организации не найден: " + request.getOrganizationTypeId()));
        organization.setOrganizationType(type);

        return organizationRepository.save(organization);
    }

    @Transactional
    public Organization updateOrganization(Long organizationId, OrganizationRequest request) {
        Organization organization = organizationRepository.findById(organizationId)
                .orElseThrow(() -> new RuntimeException("Организация не найдена: " + organizationId));

        organization.setOrganizationCode(request.getOrganizationCode());
        organization.setOrganizationName(request.getOrganizationName());
        organization.setOrganizationAddress(request.getOrganizationAddress());
        organization.setOrganizationDescription(request.getOrganizationDescription());

        OrganizationType type = organizationTypeRepository.findById(request.getOrganizationTypeId())
                .orElseThrow(() -> new RuntimeException("Тип организации не найден: " + request.getOrganizationTypeId()));
        organization.setOrganizationType(type);

        return organizationRepository.save(organization);
    }

    // Переключение статуса (вместо удаления)
    @Transactional
    public void toggleOrganizationStatus(Long organizationId) {
        Organization organization = organizationRepository.findById(organizationId)
                .orElseThrow(() -> new RuntimeException("Организация не найдена: " + organizationId));
        organization.setOrganizationEnabled(!organization.isOrganizationEnabled());
        organizationRepository.save(organization);
    }
}