package com.mining.koscheithedeathless.design.devsupport.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

// DTO типа крепи в схеме рудника — содержит выбранный тип, отставание от забоя (м/сутки)
// и выбранную разновидность с её значениями характеристик и параметров
@Getter
@Setter
public class MineSupportTypeSaveRequest {
    @NotNull
    private Long supportTypeId;

    @NotNull
    private Integer sequenceNumber;

    @NotNull
    private BigDecimal lagDistance;

    @NotNull
    private BigDecimal lagTime;

    @Valid
    @NotNull
    private MineSupportVarietySaveRequest variety;
}