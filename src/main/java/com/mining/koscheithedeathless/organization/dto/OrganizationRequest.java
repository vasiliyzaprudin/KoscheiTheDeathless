package com.mining.koscheithedeathless.organization.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class OrganizationRequest {
    @NotBlank(message = "Код организации обязателен.")
    @Size(max = 50)
    private String organizationCode;

    @NotBlank(message = "Название обязательно.")
    private String organizationName;

    private String organizationAddress;

    private String organizationDescription;
}