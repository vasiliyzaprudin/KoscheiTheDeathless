package com.mining.koscheithedeathless.organization.dto;

import com.mining.koscheithedeathless.organization.model.Organization;
import lombok.Data;

@Data
public class OrganizationResponse {
    private Long organizationId;
    private Long organizationTypeId;
    private String organizationCode;
    private String organizationName;
    private boolean organizationEnabled;
    private String organizationAddress;
    private String organizationDescription;

    public static OrganizationResponse from(Organization organization) {
        OrganizationResponse response = new OrganizationResponse();
        response.setOrganizationId(organization.getOrganizationId());

        if (organization.getOrganizationType() != null) {
            response.setOrganizationTypeId(organization.getOrganizationType().getOrganizationTypeId());
        }

        response.setOrganizationCode(organization.getOrganizationCode());
        response.setOrganizationName(organization.getOrganizationName());
        response.setOrganizationEnabled(organization.isOrganizationEnabled());
        response.setOrganizationAddress(organization.getOrganizationAddress());
        response.setOrganizationDescription(organization.getOrganizationDescription());
        return response;
    }
}