package com.mining.koscheithedeathless.design.devsupport.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

// DTO заполненного значения параметра в деталях схемы — параметр и введённое числовое значение
@Getter
@Setter
public class MineSupportParameterValueDetailDto {
    private Long supportParameterId;
    private BigDecimal value;
}