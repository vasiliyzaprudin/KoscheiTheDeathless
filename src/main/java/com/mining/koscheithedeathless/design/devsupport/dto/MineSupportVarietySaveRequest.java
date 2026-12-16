package com.mining.koscheithedeathless.design.devsupport.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

// DTO разновидности крепи в схеме рудника — выбранная разновидность и заполненные
// значения её характеристик и параметров
@Getter
@Setter
public class MineSupportVarietySaveRequest {

    @NotNull
    private Long supportVarietyId;

    @Valid
    private List<AttributeValueSaveRequest> attributeValues;

    @Valid
    private List<ParameterValueSaveRequest> parameterValues;
}