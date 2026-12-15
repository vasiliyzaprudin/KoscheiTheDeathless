package com.mining.koscheithedeathless.organization.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class OrganizationRequest {
    @NotBlank(message = "Код организации обязателен.")
    @Size(max = 50)
    private String organizationCode;
    @NotNull(message = "Тип организации обязателен")
    private Long organizationTypeId;
    @NotBlank(message = "Название обязательно.")
    private String organizationName;

    private String organizationAddress;

    private String organizationDescription;
}