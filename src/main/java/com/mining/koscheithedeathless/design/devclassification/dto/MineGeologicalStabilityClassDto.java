package com.mining.koscheithedeathless.design.devclassification.dto;

import lombok.Data;

@Data
public class MineGeologicalStabilityClassDto {
    private Long mineGeologicalStabilityClassId;
    private String mineGeologicalStabilityClassCode;
    private String mineGeologicalStabilityClassDescription;

    private Long geologicalStabilityClassId;
    private String geologicalStabilityClassCodeRu;

    private Long organizationId;
    private String organizationName;
}