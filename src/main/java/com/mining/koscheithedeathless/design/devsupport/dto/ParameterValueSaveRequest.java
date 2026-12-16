package com.mining.koscheithedeathless.design.devsupport.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

// DTO значения параметра в схеме рудника — параметр и введённое вручную числовое значение
@Getter
@Setter
public class ParameterValueSaveRequest {

    @NotNull
    private Long supportParameterId;

    @NotNull
    private BigDecimal value;
}