package com.mining.koscheithedeathless.design.devclassification.dto;

import lombok.Data;

@Data
public class StabilityPropertyDto {
    private Long stabilityPropertyId;
    private String stabilityPropertyNameEn;
    private String stabilityPropertyNameRu;
    private String stabilityPropertyDescription;
    private boolean isRequired;
}