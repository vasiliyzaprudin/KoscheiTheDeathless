package com.mining.koscheithedeathless.design.devsupport.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

// DTO типа крепи в деталях схемы — тип, отставания, разновидность и её заполненные значения
@Getter
@Setter
public class MineSupportTypeDetailDto {
    private Long mineSupportTypeId;
    private Long supportTypeId;
    private BigDecimal lagDistance;
    private BigDecimal lagTime;
    private Integer sequenceNumber;

    private Long supportVarietyId;
    private List<MineSupportAttributeValueDetailDto> attributeValues;
    private List<MineSupportParameterValueDetailDto> parameterValues;
}