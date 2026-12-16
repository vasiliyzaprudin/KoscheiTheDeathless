package com.mining.koscheithedeathless.design.devsupport.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

// DTO значения характеристики в схеме рудника — выбранная характеристика и её значение
@Getter
@Setter
public class AttributeValueSaveRequest {

    @NotNull
    private Long supportAttributeId;

    @NotNull
    private Long supportAttributeValueId;
}