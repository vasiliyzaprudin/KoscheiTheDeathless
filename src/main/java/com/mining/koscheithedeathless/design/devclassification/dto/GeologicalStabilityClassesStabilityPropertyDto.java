package com.mining.koscheithedeathless.design.devclassification.dto;

import lombok.Data;
import java.util.List;
import java.util.Map;

@Data
public class GeologicalStabilityClassesStabilityPropertyDto {
    private Long mineGeologicalStabilityClassId;
    private String mineGeologicalStabilityClassCode;
    private String mineGeologicalStabilityClassDescription;

    private Long organizationId;
    private String organizationName;

    private Long geologicalStabilityClassId;
    private String geologicalStabilityClassCodeRu;
    private String geologicalStabilityClassCodeDescription;

    private List<StabilityPropertyDto> properties;
    private Map<Long, List<StabilityPropertyValueDto>> availableValues; // ключ — propertyStabilityId
    private List<MinePropertyStabilityValuesDto> savedValues;
}